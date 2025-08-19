package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06aV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1675606aV implements C078W {
    public C1675806aX a;
    public C1888507Lc b;
    public DataCenter c;
    public HSImageView d;
    public TextView e;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1675606aV.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        Object objCreateFailure;
        C1675806aX c1675806aX;
        IImageModel iImageModel;
        List<String> urls;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        String str = null;
        if (c1888507Lc != null) {
            try {
                objCreateFailure = GsonHelper.get().fromJson(c1888507Lc.LIZLLL, C1675806aX.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.too19", "os", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c1675806aX = (C1675806aX) objCreateFailure;
        } else {
            c1675806aX = null;
        }
        this.a = c1675806aX;
        this.b = c1888507Lc;
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            C1888507Lc c1888507Lc2 = this.b;
            if (c1888507Lc2 != null && (iImageModel = c1888507Lc2.LIZJ) != null && (urls = iImageModel.getUrls()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.06aW
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    Integer numValueOf;
                    String strRelease;
                    super.onFinalImageSet(str2, obj, animatable);
                    C1675606aV c1675606aV = this.LIZ;
                    C1675806aX c1675806aX2 = c1675606aV.a;
                    if (c1675806aX2 != null) {
                        numValueOf = Integer.valueOf(c1675806aX2.LIZ());
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null || numValueOf.intValue() <= 0 || numValueOf.intValue() >= 100) {
                        strRelease = "¥";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((char) 165);
                        sb.append(numValueOf);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    if (Intrinsics.areEqual("¥", strRelease)) {
                        TextView textView = c1675606aV.e;
                        if (textView != null) {
                            textView.setTextSize(1, 14.0f);
                        }
                    } else {
                        TextView textView2 = c1675606aV.e;
                        if (textView2 != null) {
                            textView2.setTextSize(1, 9.0f);
                        }
                    }
                    TextView textView3 = c1675606aV.e;
                    if (textView3 != null) {
                        textView3.setText(strRelease);
                    }
                }
            });
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        LIZJ("coupon_bottom_icon_show");
        LIZIZ("live_coupon_bottom_icon_show");
    }

    public final void LIZIZ(String str) {
        String str2;
        Room room;
        DataCenter dataCenter = this.c;
        Unit unit = null;
        if (dataCenter != null) {
            str2 = (String) dataCenter.get("log_enter_params", "{}");
        } else {
            str2 = null;
        }
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 != null) {
            room = DataCenterExtensionsKt.room(dataCenter2);
        } else {
            room = null;
        }
        if (str2 != null && str2.length() != 0 && room != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("creative_id");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    return;
                }
                String strOptString2 = jSONObject.optString("log_extra", "{}");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("anchor_id", room.getOwnerUserIdString());
                jSONObject2.put("room_id", String.valueOf(room.getRoomId()));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                if (iLiveDouPlusService != null) {
                    iLiveDouPlusService.logEvent(false, str, "", MapsKt__MapsKt.mapOf(TuplesKt.to("tag", "live_ad"), TuplesKt.to("is_ad_event", ProfileManager.VERSION), TuplesKt.to("category", "umeng"), TuplesKt.to("log_extra", strOptString2), TuplesKt.to("value", strOptString), TuplesKt.to("ad_extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.too19", "senade", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LIZJ(String str) {
        String string;
        String ownerUserIdString;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        String str5;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Room room;
        Room room2;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DataCenter dataCenter = this.c;
        if (dataCenter == null || (room2 = DataCenterExtensionsKt.room(dataCenter)) == null || (string = Long.valueOf(room2.getRoomId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("anchor_id", string);
        DataCenter dataCenter2 = this.c;
        if (dataCenter2 == null || (room = DataCenterExtensionsKt.room(dataCenter2)) == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("room_id", ownerUserIdString);
        if (filter == null || (map3 = filter.getMap()) == null || (str2 = map3.get("enter_from_merge")) == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_from_merge", str2);
        if (filter == null || (map2 = filter.getMap()) == null || (str3 = map2.get("enter_method")) == null) {
            str3 = "";
        }
        linkedHashMap.put("enter_method", str3);
        if (filter == null || (map = filter.getMap()) == null || (str4 = map.get("action_type")) == null) {
            str4 = "";
        }
        linkedHashMap.put("action_type", str4);
        C1675806aX c1675806aX = this.a;
        if (c1675806aX != null) {
            numValueOf = Integer.valueOf(c1675806aX.LIZ());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("bubble_text", String.valueOf(numValueOf));
        DataCenter dataCenter3 = this.c;
        if (dataCenter3 != null && (str5 = (String) dataCenter3.get("qcpx_coupon_point_info", "")) != null && str5.length() > 0) {
            JSONObject jSONObject = new JSONObject(str5);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string2 = jSONObject.get(next).toString();
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, string2);
            }
            linkedHashMap.put("scene_id", "live_bar_exchange_coupon");
        }
        C2359291HGy.LIZLLL().sendLog(str, linkedHashMap, new Object[0]);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.c = dataCenter;
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_5);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_6);
    }

    public static void LIZ(C1675606aV c1675606aV, View view) {
        String simpleName;
        String str;
        String string;
        String ownerUserIdString;
        String str2;
        String str3;
        Map<String, String> map;
        String str4;
        Map<String, String> map2;
        Map<String, String> map3;
        Room room;
        Room room2;
        if (view != null) {
            c1675606aV.getClass();
            Context context = view.getContext();
            if (context != null) {
                ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                C1888507Lc c1888507Lc = c1675606aV.b;
                String str5 = "";
                if (c1888507Lc == null || (str = c1888507Lc.LJ) == null) {
                    str = "";
                }
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                DataCenter dataCenter = c1675606aV.c;
                if (dataCenter == null || (room2 = DataCenterExtensionsKt.room(dataCenter)) == null || (string = Long.valueOf(room2.getRoomId()).toString()) == null) {
                    string = "";
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("anchor_id", string);
                DataCenter dataCenter2 = c1675606aV.c;
                if (dataCenter2 == null || (room = DataCenterExtensionsKt.room(dataCenter2)) == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("room_id", ownerUserIdString);
                if (filter == null || (map3 = filter.getMap()) == null || (str2 = map3.get("enter_from_merge")) == null) {
                    str2 = "";
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enter_from_merge", str2);
                if (filter == null || (map2 = filter.getMap()) == null || (str3 = map2.get("enter_method")) == null) {
                    str3 = "";
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("enter_method", str3);
                if (filter != null && (map = filter.getMap()) != null && (str4 = map.get("action_type")) != null) {
                    str5 = str4;
                }
                String string2 = builderAppendQueryParameter4.appendQueryParameter("action_type", str5).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iLiveActionHandlerActionHandler.handle(context, string2);
            }
        }
        c1675606aV.LIZJ("coupon_bottom_icon_click");
        c1675606aV.LIZIZ("live_coupon_bottom_icon_click");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1675606aV.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too19", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolBarCouponBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
