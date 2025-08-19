package com.bytedance.android.livesdk.chatroom.tetris.landscape;

import X.C1528505rs;
import X.C1534105sm;
import X.C1614890s16;
import X.C1619206Fn;
import X.C1620906Ge;
import X.C1623706Hg;
import X.C1623806Hh;
import X.C1634230sWI;
import X.C1699506eM;
import X.InterfaceC1631406Kf;
import X.InterfaceC918970Zue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.tetris.landscape.LandscapeTopRightActivityBannerTetris;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LandscapeTopRightActivityBannerTetris extends LiveTetris implements InterfaceC1631406Kf {
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;
    public ViewGroup r;
    public WidgetElement s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6330t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 196));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 195));
    public boolean v;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C1534105sm.class, C1623806Hh.class, C1623706Hg.class, C1620906Ge.class});
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01bd  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.tetris.landscape.LandscapeTopRightActivityBannerTetris.LJJIJLIJ():void");
    }

    public final void LJJJJI(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ViewGroup viewGroup = this.q;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortTermContainer");
            viewGroup = null;
        }
        viewGroup.setVisibility(i);
        ViewGroup viewGroup3 = this.r;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerContainer");
            viewGroup3 = null;
        }
        viewGroup3.setVisibility(i);
        ViewGroup viewGroup4 = this.p;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topLeftTaskBanner");
            viewGroup4 = null;
        }
        viewGroup4.setVisibility(i);
        ViewGroup viewGroup5 = this.o;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
        } else {
            viewGroup2 = viewGroup5;
        }
        viewGroup2.setVisibility(i);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e58);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.n9b);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.o = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.n9c);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        this.p = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.x_3_res_0x7f0a9e9f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.q = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.ark);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        return viewLIZJ;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewGroup viewGroup = null;
        if (event instanceof C1534105sm) {
            ViewGroup viewGroup2 = this.o;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
            } else {
                viewGroup = viewGroup2;
            }
            if (((C1534105sm) event).LIZ) {
                i = 0;
            } else {
                i = 4;
            }
            viewGroup.setVisibility(i);
            return;
        }
        if (event instanceof C1623806Hh) {
            ViewGroup viewGroup3 = this.o;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
                viewGroup3 = null;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.w9) == null) {
                return;
            }
            ViewGroup viewGroup4 = this.o;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
            } else {
                viewGroup = viewGroup4;
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1623306Hc c1623306Hc = (C1623306Hc) this.a.u.getValue();
                    C06HS c06hs = (C06HS) this.a.f6330t.getValue();
                    boolean z = this.a.v;
                    c06hs.b2(8);
                    RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
                    roomTopRightBannerEvent.setStatus(1);
                    roomTopRightBannerEvent.setAnimationTime(250L);
                    C1623206Hb.LJ(roomTopRightBannerEvent, c1623306Hc, c06hs, z);
                }
            });
            return;
        }
        if (event instanceof C1623706Hg) {
            ViewGroup viewGroup5 = this.o;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
                viewGroup5 = null;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.w9) == null) {
                return;
            }
            ViewGroup viewGroup6 = this.o;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
            } else {
                viewGroup = viewGroup6;
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LandscapeTopRightActivityBannerTetris landscapeTopRightActivityBannerTetris = this.a;
                    C1623206Hb.LIZIZ((C1623306Hc) landscapeTopRightActivityBannerTetris.u.getValue(), (C06HS) landscapeTopRightActivityBannerTetris.f6330t.getValue(), landscapeTopRightActivityBannerTetris.v);
                }
            });
            return;
        }
        if (!(event instanceof C1620906Ge)) {
            return;
        }
        ViewGroup viewGroup7 = this.o;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
        } else {
            viewGroup = viewGroup7;
        }
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.06HO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LandscapeTopRightActivityBannerTetris landscapeTopRightActivityBannerTetris = this.a;
                landscapeTopRightActivityBannerTetris.LJJJIL((MiddlewareBaseLayerContext) landscapeTopRightActivityBannerTetris.LJJIJIIJI(), true);
            }
        });
    }

    public final <T> void LJJJJ(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void LJJJIL(MiddlewareBaseLayerContext middlewareBaseLayerContext, boolean z) {
        final Room roomLJIIJ = C1619206Fn.LJIIJ(middlewareBaseLayerContext);
        ViewGroup viewGroup = this.o;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
            viewGroup = null;
        }
        this.s = LJJIL(viewGroup, C1614890s16.class, true, false, new Object[]{Boolean.valueOf(z)});
        ViewGroup viewGroup3 = this.o;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityIndicator");
        } else {
            viewGroup2 = viewGroup3;
        }
        TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.06HN
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r4 = this;
                    com.bytedance.android.livesdk.chatroom.tetris.landscape.LandscapeTopRightActivityBannerTetris r0 = r4.a
                    android.view.ViewGroup r3 = r0.o
                    r1 = 0
                    if (r3 != 0) goto Ld
                    java.lang.String r0 = "activityIndicator"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r3 = r1
                Ld:
                    com.bytedance.android.livesdk.chatroom.tetris.landscape.LandscapeTopRightActivityBannerTetris r0 = r4.a
                    com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r2
                    r0.getClass()
                    if (r2 == 0) goto L27
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r2.mRoomAuthStatus
                    r1 = 0
                    if (r0 == 0) goto L27
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r2.mRoomAuthStatus
                    boolean r0 = r0.enableBanner()
                    if (r0 == 0) goto L27
                L23:
                    r3.setVisibility(r1)
                    return
                L27:
                    r1 = 8
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06HN.run():void");
            }
        });
    }
}
