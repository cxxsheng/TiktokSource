package com.bytedance.android.livesdk.chatroom.dsl.view;

import X.AbstractC951020akL;
import X.C0DZ4;
import X.C1239004mH;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C945080aal;
import X.C950980akH;
import X.InterfaceC1896740zLh;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS2S2300000_2;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class VideoPlayViewProvider implements InterfaceC1896740zLh<C1239004mH> {
    @Override // X.InterfaceC1896740zLh
    public final int getType() {
        return 1;
    }

    @Override // X.InterfaceC1896740zLh
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LiveVideoPreviewView liveVideoPreviewView = new LiveVideoPreviewView(context) { // from class: X.04mH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dsl.v.VideoPlayView", "com_bytedance_android_livesdk_chatroom_dsl_view_VideoPlayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        liveVideoPreviewView.setTag("VideoPlayView");
        return liveVideoPreviewView;
    }

    @Override // X.InterfaceC1896740zLh
    public final <T> void LIZ(AbstractC951020akL<T, C1239004mH> viewDelegate, Map<String, ? extends Object> props) {
        boolean zLIZ;
        String strLJIILL;
        boolean zLIZ2;
        String strLJIILL2;
        Object map;
        String strLJIILL3;
        Intrinsics.checkNotNullParameter(viewDelegate, "viewDelegate");
        Intrinsics.checkNotNullParameter(props, "props");
        Object obj = props.get("auto_play");
        if (obj != null) {
            zLIZ = C0DZ4.LIZ(obj);
        } else {
            zLIZ = false;
        }
        Object obj2 = props.get("play_url");
        String str = "";
        if (obj2 == null || (strLJIILL = C0DZ4.LJIILL(obj2)) == null) {
            strLJIILL = "";
        }
        Object obj3 = props.get("is_mute");
        if (obj3 != null) {
            zLIZ2 = C0DZ4.LIZ(obj3);
        } else {
            zLIZ2 = false;
        }
        Object obj4 = props.get("first_frame_img");
        if (obj4 == null || (strLJIILL2 = C0DZ4.LJIILL(obj4)) == null) {
            strLJIILL2 = "";
        }
        Object obj5 = props.get("track_event_name");
        if (obj5 != null && (strLJIILL3 = C0DZ4.LJIILL(obj5)) != null) {
            str = strLJIILL3;
        }
        Map mapLJFF = C950980akH.LJFF(props, "track_params");
        if (mapLJFF == null || (map = MapsKt__MapsKt.toMutableMap(mapLJFF)) == null) {
            map = new HashMap();
        }
        Object obj6 = props.get("hw_ratio");
        final float fLIZJ = 0.0f;
        if (obj6 != null) {
            fLIZJ = C0DZ4.LIZJ(0.0f, obj6);
        }
        final C1239004mH c1239004mH = (C1239004mH) viewDelegate.LIZIZ;
        if (c1239004mH == null) {
            return;
        }
        c1239004mH.setDataSource(strLJIILL);
        TimonTransmit.android_view_View_post(c1239004mH, new Runnable() { // from class: X.05oA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLJIIJ;
                C1239004mH c1239004mH2 = c1239004mH;
                if (c1239004mH2 != null) {
                    if (c1239004mH2.getMeasuredWidth() > 0 && fLIZJ > 0.0f) {
                        iLJIIJ = (int) (getMeasuredWidth() * fLIZJ);
                    } else {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(192);
                    }
                    c1239004mH2.setViewSize(-1, iLJIIJ);
                }
            }
        });
        if (strLJIILL2.length() > 0) {
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(ImageModel.genBy(strLJIILL2));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c1239004mH, 144), 48));
        }
        c1239004mH.enableReSet = false;
        c1239004mH.setRadius(UtilityKotlinExtentionsKt.LJIIJ(2));
        c1239004mH.setViewBg(null);
        c1239004mH.setTimeVisible(4);
        c1239004mH.setMute(zLIZ2);
        c1239004mH.isAutoPlay = zLIZ;
        c1239004mH.proxyOnClickToPause = new ACListenerS0S1200000_2(this, map, str, 5);
        c1239004mH.enableFullPlay(true, new ACListenerS2S2300000_2(this, str, strLJIILL, map, c1239004mH, 1));
    }

    public static void LIZJ(String str, String str2, Map map) {
        if (map != null) {
            map.put("click_position", str2);
        }
        if (str != null && str.length() > 0) {
            MiddlewareLiveLogger.inst().sendLog(str, map, Room.class, C274780Aj3.class);
        }
    }

    @Override // X.InterfaceC1896740zLh
    public final void LIZIZ(SlcFlexElementViewManager viewManger, ISlcViewManager childViewManager, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewManger, "viewManger");
        Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
    }
}
