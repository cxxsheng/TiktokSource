package X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.DislikeFeedbackRequest;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.poi.ExtraInfo;
import com.ss.android.ugc.aweme.feed.model.poi.MallCardColorStyle;
import com.ss.android.ugc.aweme.feed.model.poi.PoiEntryStruct;
import com.ss.android.ugc.aweme.feed.model.poi.PoiEntryType;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0cIT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010620cIT {
    public static final C1010620cIT LIZ = new C1010620cIT();

    @JvmStatic
    public static final String LIZJ(PoiMallCardStruct poiMallCardStruct) {
        Integer numValueOf;
        ExtraInfo extraInfo;
        if (poiMallCardStruct != null && (extraInfo = poiMallCardStruct.getExtraInfo()) != null) {
            numValueOf = Integer.valueOf(extraInfo.getBackgroundColorCode());
        } else {
            numValueOf = null;
        }
        int code = MallCardColorStyle.COLOR_PURPLE.getCode();
        if (numValueOf != null && numValueOf.intValue() == code) {
            return "purple";
        }
        int code2 = MallCardColorStyle.COLOR_BLUE.getCode();
        if (numValueOf != null && numValueOf.intValue() == code2) {
            return "blue";
        }
        int code3 = MallCardColorStyle.COLOR_GREEN.getCode();
        if (numValueOf != null && numValueOf.intValue() == code3) {
            return "green";
        }
        return "orange";
    }

    @JvmStatic
    public static final void LIZIZ(String str, EventMapBuilder param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1005770cAe c1005770cAeLIZIZ = C1003550c74.LIZIZ("mall", str);
        if (c1005770cAeLIZIZ != null) {
            long j = c1005770cAeLIZIZ.LIZ;
            if (j > 0) {
                param.appendParam("first_arrive_time_away", String.valueOf(j));
            }
            long j2 = c1005770cAeLIZIZ.LIZIZ;
            if (j2 > 0) {
                param.appendParam("natural_day_time_away", String.valueOf(j2));
            }
            long j3 = c1005770cAeLIZIZ.LIZJ;
            if (j3 > 0) {
                param.appendParam("time_away_with_expiration", String.valueOf(j3));
            }
        }
    }

    @JvmStatic
    public static final Uri LIZ(Uri uri, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.isEmpty()) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String value = entry.getValue();
            if (value != null && value.length() != 0 && !uri.getQueryParameterNames().contains(entry.getKey())) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return builderBuildUpon.build();
    }

    @JvmStatic
    public static final void LJ(final PoiMallCardStruct poiMallCardStruct, final String eventName, final String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1010680cIZ.LIZ(new Callable() { // from class: X.0cIS
            public final /* synthetic */ String d = "mall";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                SimplePoiInfoStruct mainPoiInfo;
                String mainPoiId;
                String poiBackendType;
                String distance;
                String mainPoiId2;
                String str2;
                ExtraInfo extraInfo;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                PoiMallCardStruct poiMallCardStruct2 = poiMallCardStruct;
                String backgroundImgUrl = null;
                if (poiMallCardStruct2 != null) {
                    mainPoiInfo = poiMallCardStruct2.getMainPoiInfo();
                } else {
                    mainPoiInfo = null;
                }
                PoiMallCardStruct poiMallCardStruct3 = poiMallCardStruct;
                if (poiMallCardStruct3 != null) {
                    mainPoiId = poiMallCardStruct3.getMainPoiId();
                } else {
                    mainPoiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", mainPoiId);
                if (mainPoiInfo != null) {
                    poiBackendType = mainPoiInfo.getPoiBackendType();
                } else {
                    poiBackendType = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
                if (mainPoiInfo != null) {
                    distance = mainPoiInfo.getDistance();
                } else {
                    distance = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", distance);
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                String str3 = str;
                String str4 = this.d;
                PoiMallCardStruct poiMallCardStruct4 = poiMallCardStruct;
                if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                    eventMapBuilderNewBuilder.appendParam("action_type", str3);
                }
                if (StringUtilsKt.isNonNullOrEmpty(str4)) {
                    eventMapBuilderNewBuilder.appendParam("module_type", str4);
                }
                if (poiMallCardStruct4 != null) {
                    mainPoiId2 = poiMallCardStruct4.getMainPoiId();
                } else {
                    mainPoiId2 = null;
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1010620cIT.LIZIZ(mainPoiId2, eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("background_color", C1010620cIT.LIZJ(poiMallCardStruct));
                PoiMallCardStruct poiMallCardStruct5 = poiMallCardStruct;
                if (poiMallCardStruct5 != null && (extraInfo = poiMallCardStruct5.getExtraInfo()) != null) {
                    backgroundImgUrl = extraInfo.getBackgroundImgUrl();
                }
                if (StringUtilsKt.isNonNullOrEmpty(backgroundImgUrl)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("has_head_pic", str2);
                String str5 = eventName;
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ(str5, mapBuilder);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final PoiMallCardDislikeDialog LJFF(final Context context, Aweme aweme, final InterfaceC836150WkM interfaceC836150WkM) {
        final PoiMallCardStruct poiMallCardStruct;
        final String string;
        if (context == null || aweme == null || (poiMallCardStruct = aweme.getPoiMallCardStruct()) == null) {
            return null;
        }
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(aweme);
        builder.LJII("homepage_hot");
        final LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
        PoiMallCardDislikeDialog.Companion.getClass();
        PoiMallCardDislikeDialog poiMallCardDislikeDialogLIZ = C836110WkI.LIZ(context, longPressDialogConfig);
        if (poiMallCardStruct.getMallType() == 2) {
            string = context.getString(R.string.__res_0x7f1161d0);
        } else {
            string = context.getString(R.string.__res_0x7f1161d1);
        }
        Intrinsics.checkNotNull(string);
        final String string2 = context.getString(R.string.__res_0x7f1161c9, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C823780WDd c823780WDd = new C823780WDd(R.drawable.__res_0x7f082a06, string2, 0, new InterfaceC823770WDc() { // from class: X.0cIa
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010620cIT.LJ(poiMallCardStruct, "life_offline_feedback_click", string2);
                DislikeFeedbackRequest dislikeFeedbackRequest = new DislikeFeedbackRequest();
                Context context2 = context;
                LongPressDialogConfig longPressDialogConfig2 = longPressDialogConfig;
                String mainPoiId = poiMallCardStruct.getMainPoiId();
                if (mainPoiId == null) {
                    mainPoiId = "";
                }
                String string3 = context.getString(R.string.__res_0x7f1161ca, string);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                dislikeFeedbackRequest.LIZ(context2, longPressDialogConfig2, mainPoiId, 1, string3);
            }
        });
        String string3 = context.getString(R.string.__res_0x7f1161cb);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        C823780WDd c823780WDd2 = new C823780WDd(R.drawable.__res_0x7f082a07, string3, 1, new InterfaceC823770WDc() { // from class: X.0cIb
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010620cIT.LJ(poiMallCardStruct, "life_offline_feedback_click", context.getString(R.string.__res_0x7f1161cb));
                DislikeFeedbackRequest dislikeFeedbackRequest = new DislikeFeedbackRequest();
                Context context2 = context;
                LongPressDialogConfig longPressDialogConfig2 = longPressDialogConfig;
                String mainPoiId = poiMallCardStruct.getMainPoiId();
                if (mainPoiId == null) {
                    mainPoiId = "";
                }
                String string4 = context.getString(R.string.__res_0x7f111a4e);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                dislikeFeedbackRequest.LIZ(context2, longPressDialogConfig2, mainPoiId, 0, string4);
            }
        });
        String string4 = context.getString(R.string.__res_0x7f1161c7);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = context.getString(R.string.__res_0x7f1161c8);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        final String string6 = context.getString(R.string.__res_0x7f1161cc);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string4);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) string4, string5, 0, false, 6, (Object) null);
        int[] iArr = {iLastIndexOf$default, iLastIndexOf$default + string5.length()};
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), iArr[0], iArr[1], 34);
        poiMallCardDislikeDialogLIZ.setData(CollectionsKt__CollectionsKt.mutableListOf(c823780WDd, c823780WDd2, new C823780WDd(R.drawable.__res_0x7f082a08, string6, 2, new InterfaceC823770WDc() { // from class: X.0cIe
            @Override // X.InterfaceC823770WDc
            public final void onClick(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C1010620cIT.LJ(poiMallCardStruct, "life_offline_feedback_click", string6);
            }
        }, new C0WOS(spannableStringBuilder, string6))));
        poiMallCardDislikeDialogLIZ.setDismissListener(new InterfaceC836150WkM() { // from class: X.0WkN
            @Override // X.InterfaceC836150WkM
            public final void dismiss() {
                InterfaceC836150WkM interfaceC836150WkM2 = interfaceC836150WkM;
                if (interfaceC836150WkM2 != null) {
                    interfaceC836150WkM2.dismiss();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(poiMallCardDislikeDialogLIZ);
        return poiMallCardDislikeDialogLIZ;
    }

    @JvmStatic
    public static final void LJI(Context context, int i, String str, String logId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("poi_id", C547560LSt.LJFF(str));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        MsgUploadManager.LIZ(MsgUploadManager.LIZ, context, i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, logId, null, 16);
    }

    @JvmStatic
    public static final void LIZLLL(Context context, PoiEntryStruct poiEntryStruct, SimplePoiInfoStruct simplePoiInfoStruct, String str) {
        String url;
        String url2;
        if (context != null && poiEntryStruct != null && (url = poiEntryStruct.getUrl()) != null && url.length() != 0) {
            Uri uriLIZ = null;
            if (poiEntryStruct.getEntryType() == PoiEntryType.ENTRY_TYPE_POI_DETAIL.getType()) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, poiEntryStruct.getUrl());
                if (simplePoiInfoStruct != null) {
                    PoiBundle poiBundle = new PoiBundle();
                    poiBundle.poiId = simplePoiInfoStruct.getPoiId();
                    poiBundle.poiName = simplePoiInfoStruct.getPoiName();
                    poiBundle.from = "homepage_hot";
                    poiBundle.enterMethod = str;
                    poiBundle.enterSource = null;
                    poiBundle.poiBackendTypeCode = simplePoiInfoStruct.getPoiBackendType();
                    poiBundle.distanceInfo = simplePoiInfoStruct.getDistance();
                    smartRouteBuildRoute.withParam("poi_bundle", poiBundle);
                }
                smartRouteBuildRoute.open();
                return;
            }
            try {
                Uri uri = Uri.parse(poiEntryStruct.getUrl());
                HashMap map = new HashMap();
                map.put("enter_method", str);
                Intrinsics.checkNotNull(uri);
                uriLIZ = LIZ(uri, map);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.ut.poi169", "juten", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (uriLIZ == null || (url2 = uriLIZ.toString()) == null) {
                url2 = poiEntryStruct.getUrl();
            }
            SmartRouter.buildRoute(context, url2).open();
        }
    }
}
