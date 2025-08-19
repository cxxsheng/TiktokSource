package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.PdpMonitorSetting;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.ISlcActionAbilityProvider;
import com.bytedance.android.ecom.arch.slice.action.actions.schema.SchemaParams;
import com.bytedance.android.ecom.arch.slice.action.actions.toast.ToastParams;
import com.bytedance.android.ecom.arch.slice.action.actions.tracker.LogData;
import com.bytedance.android.shopping.anchorv4.containers.page.PdContext;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.0Cs1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331300Cs1 implements ISlcActionAbilityProvider {
    public static final boolean LIZJ = ECSettingKeys.getECOM_PDP_SLICE_EVENT_FIX_SETTING();
    public final Context LIZ;
    public final AnchorV4VM LIZIZ;

    public C331300Cs1(Context context, AnchorV4VM anchorV4Vm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4Vm, "anchorV4Vm");
        this.LIZ = context;
        this.LIZIZ = anchorV4Vm;
    }

    public static LogData LIZIZ(LogData logData, String str) {
        String strReplace$default;
        String id = logData.getId();
        if (id != null) {
            String eventName = logData.getEventName();
            if (eventName == null) {
                eventName = "";
            }
            strReplace$default = StringsKt__StringsJVMKt.replace$default(id, eventName, str, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return LogData.LIZ(logData, str, strReplace$default);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.ISlcActionAbilityProvider
    public final void toast(Context context, ToastParams toastParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastParam, "toastParam");
        ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
        String msg = toastParam.getMsg();
        if (msg == null) {
            msg = "";
        }
        eCHostUIService.showToast(context, msg, toastParam.isLong(), false);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.ISlcActionAbilityProvider
    public final void openSchema(Activity context, SchemaParams param) throws JSONException {
        C334710CxW c334710CxW;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        String url = param.getUrl();
        if (url == null) {
            return;
        }
        PdContext pdContext = this.LIZIZ.L;
        if (pdContext != null && (c334710CxW = pdContext.LJIIJ) != null && (strLIZ = c334710CxW.LIZ(url)) != null) {
            url = strLIZ;
        }
        boolean z = C335980CzZ.LIZ;
        String strLIZ2 = C335980CzZ.LIZ(this.LIZIZ, url);
        if (ECLiveHybridUtil.INSTANCE.isLiveHybridSchema(strLIZ2)) {
            ECLiveHybridUtil.LIZLLL(context, strLIZ2, null, false, false);
        } else {
            ECRouterService.INSTANCE.openAllSchema(strLIZ2, context);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.ISlcActionAbilityProvider
    public final void logEvent(LogData logData, Map<String, ? extends Object> map, View view) {
        LogData logDataLIZIZ;
        Intrinsics.checkNotNullParameter(logData, "logData");
        LIZ(logData, map, view);
        Integer numLIZJ = logData.LIZJ();
        if (numLIZJ != null) {
            if (numLIZJ.intValue() == 1) {
                logDataLIZIZ = LIZIZ(logData, "pdp_module_show");
            } else if (numLIZJ.intValue() != 2) {
                return;
            } else {
                logDataLIZIZ = LIZIZ(logData, "pdp_module_click");
            }
            if (logDataLIZIZ != null) {
                LIZ(logDataLIZIZ, map, view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    public final void LIZ(final LogData logData, final Map<String, ? extends Object> map, View view) {
        boolean z;
        ECAdLogExtra adLogExtra;
        String productId;
        long jLongValue;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.LIZIZ.im1();
        if (linkedTreeMapIm1 != null) {
            linkedHashMap.putAll(linkedTreeMapIm1);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Integer bstReportType = logData.getBstReportType();
        boolean z2 = true;
        if (bstReportType != null && bstReportType.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            if (view != null) {
                BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                String btmId = logData.getBtmId();
                if (btmId != null) {
                    str = btmId;
                }
                bstItemBuilder.setBtm(str);
                bstItemBuilder.setEvent(logData.getEventName());
                bstItemBuilder.setUniqueKey(logData.getId());
                bstItemBuilder.setRuleKey("shopping");
                bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0Chz
                    @Override // com.bytedance.android.bst.api.IBstReporter
                    public final void report(String eventName, Map<Object, ? extends Object> params) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.LIZIZ;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Map<String, Object> map2 = map;
                            LogData logData2 = logData;
                            if (map2 != null) {
                                linkedHashMap2.putAll(map2);
                            }
                            Map<String, String> params2 = logData2.getParams();
                            if (params2 != null) {
                                linkedHashMap2.putAll(params2);
                            }
                            ArrayList arrayList = new ArrayList(params.size());
                            for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                                arrayList.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                            }
                            MapsKt__MapsKt.putAll(linkedHashMap2, arrayList);
                            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap2;
                            anchorV4TrackerImplLIZIZ.LIZ(eventName, true, "", false, null);
                        }
                    }
                });
                BstItem bstItemBuild = bstItemBuilder.build();
                Integer bstReportType2 = logData.getBstReportType();
                if (bstReportType2 != null && bstReportType2.intValue() == 1) {
                    BstSDK.INSTANCE.autoShowTrack(bstItemBuild);
                    return;
                }
                Integer bstReportType3 = logData.getBstReportType();
                if (bstReportType3 == null || bstReportType3.intValue() != 2) {
                    return;
                }
                BstSDK.INSTANCE.clickTrack(bstItemBuild);
                return;
            }
            return;
        }
        String adLabel = logData.getAdLabel();
        if (adLabel != null && adLabel.length() != 0) {
            z2 = false;
        }
        LinkedHashMap linkedHashMap2 = null;
        if (z2) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            boolean z3 = LIZJ;
            if (z3) {
                linkedHashMap2 = new LinkedHashMap();
                if (map != null) {
                    linkedHashMap2.putAll(map);
                }
                Map<String, String> params = logData.getParams();
                if (params != null) {
                    linkedHashMap2.putAll(params);
                }
            } else {
                Map<String, String> params2 = logData.getParams();
                if (params2 != null) {
                    linkedHashMap2 = MapsKt__MapsKt.toMutableMap(params2);
                }
                LinkedTreeMap<String, Object> linkedTreeMapIm12 = this.LIZIZ.im1();
                if (linkedTreeMapIm12 != null) {
                    linkedHashMap3.putAll(linkedTreeMapIm12);
                }
                if (map != null) {
                    linkedHashMap3.putAll(map);
                }
            }
            String btmId2 = logData.getBtmId();
            if (btmId2 != null && linkedHashMap2 != null) {
                linkedHashMap2.put("btm", btmId2);
            }
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.LIZIZ;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ == null) {
                return;
            }
            if (!z3) {
                anchorV4TrackerImplLIZIZ.LJ = linkedHashMap3;
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap2;
            anchorV4TrackerImplLIZIZ.LIZ(logData.getEventNameNotNull(), logData.getAllowDuplicate(), logData.getId(), false, PageFinder.via(view));
            return;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedTreeMap<String, Object> linkedTreeMapIm13 = this.LIZIZ.im1();
        if (linkedTreeMapIm13 != null) {
            linkedHashMap4.putAll(linkedTreeMapIm13);
        }
        if (map != null) {
            linkedHashMap4.putAll(map);
        }
        CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
        if (commonMetaBl1 == null || (adLogExtra = commonMetaBl1.getAdLogExtra()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
        if (commonMetaBl12 == null || (productId = commonMetaBl12.getProductId()) == null) {
            productId = "";
        }
        linkedHashMap5.put("product_id", productId);
        LinkedTreeMap<String, Object> linkedTreeMapIm14 = this.LIZIZ.im1();
        if (linkedTreeMapIm14 != null && (obj = linkedTreeMapIm14.get("button_status")) != null) {
            linkedHashMap5.put("button_status", obj);
        }
        linkedHashMap5.put("duration", Long.valueOf(this.LIZIZ.kl1()));
        linkedHashMap5.put("commodity_duration", Long.valueOf(this.LIZIZ.kl1()));
        for (Map.Entry entry : linkedHashMap4.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap5.put(key, value);
            }
        }
        Map<String, String> params3 = logData.getParams();
        if (params3 != null) {
            linkedHashMap5.putAll(params3);
        }
        ECEventService eCEventService = ECEventService.INSTANCE;
        Context context = this.LIZ;
        String eventNameNotNull = logData.getEventNameNotNull();
        String adLabel2 = logData.getAdLabel();
        if (adLabel2 != null) {
            str = adLabel2;
        }
        String creativeId = adLogExtra.getCreativeId();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        C0DCU c0dcu = C0DCU.LIZ;
        String logExtra = adLogExtra.getLogExtra();
        String adExtraData = adLogExtra.getAdExtraData();
        c0dcu.getClass();
        eCEventService.logV1(context, eventNameNotNull, str, creativeId, jLongValue, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, linkedHashMap5), null));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.ISlcActionAbilityProvider
    public final void reportAction(IAction action, ActionUIContext actionUIContext, Map<String, String> map, int i) {
        String sliceId;
        PdpMonitorSetting pdpMonitorSetting;
        List<String> actionALogBlockList;
        ISlice slice;
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            if (actionUIContext != null && (slice = ActionExtensionKt.getSlice(actionUIContext)) != null) {
                sliceId = slice.getSliceId();
            } else {
                sliceId = null;
            }
            linkedHashMap.put("slice_id", sliceId);
            linkedHashMap.put("log_id", this.LIZIZ.vl1().LIZIZ);
            linkedHashMap.put("pdp_session_id", this.LIZIZ.c);
            linkedHashMap.put("product_type", C331310Cs2.LIZ(this.LIZIZ));
            if (i != 0) {
                if (i == 1) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("fields", action.getParams());
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    linkedHashMap2.put("bcm_chain", btmSDK.getBcmChainByFinder(PageFinder.via(this.LIZIZ.d), 20, false));
                    PageFinder pageFinderVia = PageFinder.via(this.LIZIZ.d);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    linkedHashMap2.putAll(btmSDK.createReportParams("a1.b8094.c0.d0", pageFinderVia));
                    ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "ec_product_detail", "pdp_action", null, ECHybridGsonUtilKt.toJSONObject(linkedHashMap), ECHybridGsonUtilKt.toJSONObject(linkedHashMap2), ".Action", this.LIZIZ.c, 12);
                }
            } else {
                ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
                String actionType = action.getType();
                eCProcessMonitor.getClass();
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                if (ECProcessMonitor.LIZLLL == null) {
                    ECProcessMonitor.LIZLLL = ECProcessMonitor.LJI();
                }
                if (ECProcessMonitor.LIZ() && ((pdpMonitorSetting = ECProcessMonitor.LIZLLL) == null || (actionALogBlockList = pdpMonitorSetting.getActionALogBlockList()) == null || !actionALogBlockList.contains(actionType))) {
                    ECLogService.INSTANCE.tag(ECProcessMonitor.LJIILLIIL("ec_product_detail", ".Action")).i(linkedHashMap.toString());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.anc57", "ract", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
