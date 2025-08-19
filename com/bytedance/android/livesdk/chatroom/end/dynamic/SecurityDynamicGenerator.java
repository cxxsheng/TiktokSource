package com.bytedance.android.livesdk.chatroom.end.dynamic;

import X.C04YF;
import X.C0DZ4;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C945080aal;
import X.C950980akH;
import X.C956230ask;
import X.C956320ast;
import X.C956340asv;
import X.InterfaceC1702406ep;
import X.InterfaceC950030aik;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS0S1300000_2;
import Y.ACListenerS2S2300000_2;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.dsl.view.VideoPlayViewProvider;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_DSL_TEMPLATE_DATA_FORCE_MOCK;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_DSL_TEMPLATE_FORCE_MOCK;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_SECURITY_CARD_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_SECURITY_CARD_HIDE_VIEWS;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_SECURITY_LOG_FIX;
import com.bytedance.android.livesdk.config.LIVE_SECURITY_CONTAINER_FORCE_NATIVE;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.end.SafeCardInfo;
import com.bytedance.android.livesdk.end.WindowCardType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS296S0300000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SecurityDynamicGenerator implements InterfaceC950030aik {
    public Disposable LIZ;

    public static void LJFF(HashMap map) {
        HashMap mapLJIIIIZZ;
        String strLIZLLL;
        if (map != null && (strLIZLLL = C950980akH.LIZLLL("track_data.click_params", map)) != null) {
            mapLJIIIIZZ = C950980akH.LJIIIIZZ(strLIZLLL);
        } else {
            mapLJIIIIZZ = null;
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_end_punish_perception_click", mapLJIIIIZZ, new Object[0]);
    }

    @Override // X.InterfaceC950030aik
    public final boolean LIZ(EndingPageGuideCardInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Long cardType = info.getCardType();
        long type = WindowCardType.SECURITY_CARD.getType();
        if (cardType != null && cardType.longValue() == type && !PadConfigUtils.LIZJ() && LIVE_END_PAGE_SECURITY_CARD_ENABLE.INSTANCE.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    public final C956340asv LIZJ(Context context, String str) throws Throwable {
        boolean z;
        Map mapLIZIZ;
        String strLJIILL;
        Map mutableMap;
        String strLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e68, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return null;
        }
        HashMap mapLJII = C950980akH.LJII(str);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl__res_0x7f0a9a5f);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl9);
        final LiveVideoPreviewView liveVideoPreviewView = (LiveVideoPreviewView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl7);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl8);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xl2);
        if (textView != null) {
            textView.setText(LIZLLL(MiPushMessage.KEY_TITLE, "抖音直播「严厉打击色情低俗擦边内容」处罚公示", mapLJII));
        }
        if (textView2 != null) {
            textView2.setText(LIZLLL("sub_title", "平台倡导绿色直播，坚决禁止发布色情诱惑内容", mapLJII));
        }
        if (mapLJII != null && (strLIZLLL = C950980akH.LIZLLL("video.play_url", mapLJII)) != null && strLIZLLL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (liveVideoPreviewView != null) {
                UIUtils.setViewVisibility(liveVideoPreviewView, 0);
                if (mapLJII != null && (mapLIZIZ = C950980akH.LIZIZ(UGCMonitor.TYPE_VIDEO, mapLJII)) != null) {
                    String strLIZLLL2 = LIZLLL("play_url", "", mapLIZIZ);
                    boolean zLIZJ = C950980akH.LIZJ(mapLIZIZ, "auto_play");
                    boolean zLIZJ2 = C950980akH.LIZJ(mapLIZIZ, "is_mute");
                    String strLIZLLL3 = LIZLLL("first_frame_img", "", mapLIZIZ);
                    Object obj = mapLIZIZ.get("track_event_name");
                    if (obj == null || (strLJIILL = C0DZ4.LJIILL(obj)) == null) {
                        strLJIILL = "";
                    }
                    Map mapLJFF = C950980akH.LJFF(mapLIZIZ, "track_params");
                    if (mapLJFF != null) {
                        mutableMap = MapsKt__MapsKt.toMutableMap(mapLJFF);
                    } else {
                        mutableMap = null;
                    }
                    Object obj2 = mapLIZIZ.get("hw_ratio");
                    final float fLIZJ = 0.0f;
                    if (obj2 != null) {
                        fLIZJ = C0DZ4.LIZJ(0.0f, obj2);
                    }
                    liveVideoPreviewView.setTag("VideoPlayView");
                    liveVideoPreviewView.setDataSource(strLIZLLL2);
                    TimonTransmit.android_view_View_post(liveVideoPreviewView, new Runnable() { // from class: X.05oC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int iLJIIJ;
                            LiveVideoPreviewView liveVideoPreviewView2 = liveVideoPreviewView;
                            if (liveVideoPreviewView2.getMeasuredWidth() > 0 && fLIZJ > 0.0f) {
                                iLJIIJ = (int) (liveVideoPreviewView.getMeasuredWidth() * fLIZJ);
                            } else {
                                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(192);
                            }
                            liveVideoPreviewView2.setViewSize(-1, iLJIIJ);
                        }
                    });
                    liveVideoPreviewView.enableReSet = false;
                    liveVideoPreviewView.setRadius(UtilityKotlinExtentionsKt.LJIIJ(2));
                    liveVideoPreviewView.setViewBg(null);
                    liveVideoPreviewView.setTimeVisible(4);
                    if (strLIZLLL3.length() > 0) {
                        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(ImageModel.genBy(strLIZLLL3));
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.LIZ = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(liveVideoPreviewView, 151), 52));
                    }
                    liveVideoPreviewView.setMute(zLIZJ2);
                    liveVideoPreviewView.isAutoPlay = zLIZJ;
                    liveVideoPreviewView.proxyOnClickToPause = new ACListenerS0S1200000_2(this, mutableMap, strLJIILL, 7);
                    liveVideoPreviewView.enableFullPlay(true, new ACListenerS2S2300000_2(this, strLJIILL, strLIZLLL2, mutableMap, liveVideoPreviewView, 2));
                }
            }
            String strLIZLLL4 = LIZLLL("short_notice", "", mapLJII);
            if (strLIZLLL4.length() > 0) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                textView3.setText(strLIZLLL4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS0S1300000_2(this, LIZLLL("notice_scheme", "", mapLJII), mapLJII, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 1));
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            }
        } else if (viewGroup != null) {
            UIUtils.setViewVisibility(viewGroup, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS0S1300000_2(this, LIZLLL("notice_scheme", "", mapLJII), mapLJII, viewGroup, 2));
            String strLIZLLL5 = LIZLLL("big_notice_img", "", mapLJII);
            if (strLIZLLL5.length() > 0) {
                Observable<Bitmap> observableLJIIJ2 = LiveImageUtils.LJIIJ(ImageModel.genBy(strLIZLLL5));
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                this.LIZ = observableLJIIJ2.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS885S0100000_1(viewGroup, 13), 52));
            }
        }
        return new C956340asv(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public static String LIZLLL(String str, String str2, Map map) {
        String strLJ;
        if (map != null && (strLJ = C950980akH.LJ(map, str)) != null) {
            return strLJ;
        }
        return str2;
    }

    public static void LJ(String str, String str2, Map map) {
        if (map != null) {
            map.put("click_position", str2);
        }
        if (str != null && str.length() > 0) {
            MiddlewareLiveLogger.inst().sendLog(str, map, Room.class, C274780Aj3.class);
        }
    }

    @Override // X.InterfaceC950030aik
    public final LiveEndPageData LIZIZ(EndingPageGuideCardInfo info, DataCenter dataCenter, Context context, Long l) throws Throwable {
        String value;
        String value2;
        Object objCreateFailure;
        List<String> listArrayListOf;
        HashMap mapLJII;
        Map mapLIZ;
        String strLJ;
        String str;
        long jLongValue;
        long jLongValue2;
        MiddlewareRoomContext middlewareRoomContextLIZ;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epBl1;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epBl12;
        InterfaceC956410at2 value3;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epBl13;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(context, "context");
        SafeCardInfo safeCardInfo = info.getSafeCardInfo();
        if (safeCardInfo == null || (value = safeCardInfo.getTemplate()) == null) {
            value = LIVE_ENABLE_DSL_TEMPLATE_FORCE_MOCK.INSTANCE.getValue();
        }
        SafeCardInfo safeCardInfo2 = info.getSafeCardInfo();
        if (safeCardInfo2 == null || (value2 = safeCardInfo2.getData()) == null) {
            value2 = LIVE_ENABLE_DSL_TEMPLATE_DATA_FORCE_MOCK.INSTANCE.getValue();
        }
        Map mapLIZIZ = null;
        try {
            if (LIVE_SECURITY_CONTAINER_FORCE_NATIVE.INSTANCE.getValue().booleanValue()) {
                ALogger.e("SecurityDynamicGenerator", "ForceNative");
                Intrinsics.checkNotNull(value2);
                objCreateFailure = LIZJ(context, value2);
            } else {
                C04YF c04yf = MiddlewareRoomContext.y8;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                c04yf.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ2 = C04YF.LIZ(jLongValue, dataCenter);
                if (middlewareRoomContextLIZ2 == null || (interfaceC1702406epBl13 = middlewareRoomContextLIZ2.Bl1()) == null || interfaceC1702406epBl13.getValue() == null) {
                    if (dataCenter == null) {
                        if (l != null) {
                        }
                    } else {
                        if (l == null) {
                            jLongValue2 = 0;
                        }
                        middlewareRoomContextLIZ = C04YF.LIZ(jLongValue2, dataCenter);
                        if (middlewareRoomContextLIZ != null && (interfaceC1702406epBl1 = middlewareRoomContextLIZ.Bl1()) != null) {
                            interfaceC1702406epBl1.LIZJ(new ALambdaS296S0300000_22(context, dataCenter, l, 39));
                        }
                    }
                    jLongValue2 = l.longValue();
                    middlewareRoomContextLIZ = C04YF.LIZ(jLongValue2, dataCenter);
                    if (middlewareRoomContextLIZ != null) {
                        interfaceC1702406epBl1.LIZJ(new ALambdaS296S0300000_22(context, dataCenter, l, 39));
                    }
                }
                IDSLManagerService iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class);
                if (iDSLManagerService != null) {
                    iDSLManagerService.registerCustomViewManger("VideoPlayView", new VideoPlayViewProvider(), "");
                }
                c04yf.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ3 = C04YF.LIZ(0L, dataCenter);
                if (middlewareRoomContextLIZ3 != null && (interfaceC1702406epBl12 = middlewareRoomContextLIZ3.Bl1()) != null && (value3 = interfaceC1702406epBl12.getValue()) != null) {
                    Intrinsics.checkNotNull(value);
                    C956230ask c956230askLIZ = C956320ast.LIZ("end_page_dynamic_card", "", value);
                    Intrinsics.checkNotNull(value2);
                    objCreateFailure = value3.LIZ(c956230askLIZ, value2, context, null, null);
                } else {
                    objCreateFailure = null;
                }
                ALogger.i("SecurityDynamicGenerator", "SliceLoadSuccess");
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.end.dy.sec21", "gedycar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("SecurityDynamicGenerator", "SliceLoadError");
            SafetyGuard.ensureNotReachHere(thM1869exceptionOrNullimpl, "SliceLoadError");
            Intrinsics.checkNotNull(value2);
            objCreateFailure = LIZJ(context, value2);
        }
        InterfaceC956240asl interfaceC956240asl = (InterfaceC956240asl) objCreateFailure;
        if (interfaceC956240asl == null) {
            return null;
        }
        ALogger.i("SecurityDynamicGenerator", value2);
        if (value2 != null && (mapLJII = C950980akH.LJII(value2)) != null) {
            Object obj = mapLJII.get("track_data");
            if (obj != null && (mapLIZ = C950980akH.LIZ(obj)) != null && (strLJ = C950980akH.LJ(mapLIZ, "exposure_track_name")) != null && strLJ.length() > 0) {
                Map<String, String> mapLJFF = C950980akH.LJFF(mapLIZ, "exposure_track_params");
                if (LIVE_END_PAGE_SECURITY_LOG_FIX.INSTANCE.getValue().booleanValue()) {
                    if (mapLJFF == null || (str = mapLJFF.get("room_id")) == null) {
                        str = "room id is null";
                    }
                    ALogger.i("SecurityDynamicGenerator", str);
                    MiddlewareLiveLogger.inst().sendLog(strLJ, mapLJFF, new Object[0]);
                } else {
                    MiddlewareLiveLogger.inst().sendLog(strLJ, mapLJFF, Room.class, C274780Aj3.class);
                }
            }
            mapLIZIZ = C950980akH.LIZIZ(UGCMonitor.TYPE_VIDEO, mapLJII);
        }
        LiveEndPageData liveEndPageData = new LiveEndPageData();
        liveEndPageData.setContent(interfaceC956240asl.getView());
        liveEndPageData.setTopView("name");
        liveEndPageData.setMargins(CollectionsKt__CollectionsKt.arrayListOf(0, 14, 0, 0));
        String value4 = LIVE_END_PAGE_SECURITY_CARD_HIDE_VIEWS.INSTANCE.getValue();
        Intrinsics.checkNotNull(value4);
        if (value4.length() > 0) {
            listArrayListOf = StringsKt__StringsKt.split$default((CharSequence) value4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("live_tab", "replay", "prediction", "subscription", "rank", "reservation", "window", "appointment_v2", "open_push");
        }
        liveEndPageData.setHideViews(listArrayListOf);
        liveEndPageData.setExtraData(mapLIZIZ);
        liveEndPageData.setOnExit(new ALambdaS853S0100000_22(interfaceC956240asl, 357));
        return liveEndPageData;
    }
}
