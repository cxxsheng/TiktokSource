package com.bytedance.android.live.broadcast.live.widget;

import X.C0QJL;
import X.C0QJM;
import X.C0QJO;
import X.C0QK6;
import X.C280670AsY;
import X.C442650HHg;
import X.InterfaceC639050OvE;
import X.InterfaceC672630QJu;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SurfaceViewLayoutAdaptWidget extends C0QJM implements InterfaceC672630QJu {
    public final CompositeDisposable c = new CompositeDisposable();
    public SurfaceView d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42cc;
    }

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC672630QJu
    public final SurfaceView getSurfaceView() {
        return this.d;
    }

    @Override // X.InterfaceC672630QJu
    public final ViewGroup LJJIJIIJIL() {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ulu);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.c.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        SurfaceHolder holder;
        super.onStop();
        SurfaceView surfaceView = this.d;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.setFormat(-1);
        }
    }

    @Override // X.C0QJM
    public final void Ig() {
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath;
        C280670AsY c280670AsY;
        View viewFindViewById;
        LiveMode liveMode;
        C0QK6 c0qk6;
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath2;
        InterfaceC639050OvE interfaceC639050OvE;
        Disposable disposableLJI;
        C0QJO c0qjo;
        if (C0QJL.LIZ.getValue().booleanValue()) {
            C0QK6 c0qk62 = this.a;
            if (c0qk62 != null && (c0qjo = (C0QJO) c0qk62.LIZJ()) != null) {
                liveMode = c0qjo.LJ;
            } else {
                liveMode = null;
            }
            if (liveMode == LiveMode.VIDEO && (c0qk6 = this.a) != null && (broadcastRoomMediaCorePath2 = c0qk6.j) != null && (interfaceC639050OvE = broadcastRoomMediaCorePath2.j) != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS899S0100000_15(this, 18))) != null) {
                RxUtilKt.LIZIZ(disposableLJI, this.c);
            }
        }
        if (LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS.INSTANCE.getValue().booleanValue() && (viewFindViewById = findViewById(R.id.ulv)) != null) {
            viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0QJE
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (i > 0 && i5 == 0) {
                        Object systemService = C442650HHg.LIZ().getSystemService("display");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
                        Display display = ((DisplayManager) systemService).getDisplay(0);
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        display.getRealMetrics(displayMetrics);
                        if (displayMetrics.heightPixels >= displayMetrics.widthPixels) {
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            layoutParams.leftMargin = 0;
                            layoutParams.rightMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        }
                    }
                }
            });
        }
        SurfaceView surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ult);
        if (surfaceView != null) {
            this.d = surfaceView;
            C0QK6 c0qk63 = this.a;
            if (c0qk63 != null && (c280670AsY = c0qk63.e) != null) {
                c280670AsY.LIZ(InterfaceC672630QJu.class, this);
            }
            C0QK6 c0qk64 = this.a;
            if (c0qk64 != null && (broadcastRoomMediaCorePath = c0qk64.j) != null) {
                broadcastRoomMediaCorePath.LJIIIIZZ(surfaceView);
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (LIVE_ANCHOR_STREAM_FORCE_CHANGE_PREVIEW_LAYOUT_PARAMS.INSTANCE.getValue().booleanValue()) {
            Object systemService = C442650HHg.LIZ().getSystemService("display");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
            Display display = ((DisplayManager) systemService).getDisplay(0);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            if (displayMetrics.heightPixels >= displayMetrics.widthPixels) {
                GlobalHandler.LJFF(new Runnable() { // from class: X.0QJK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        View viewFindViewById = this.a.findViewById(R.id.ulv);
                        FrameLayout.LayoutParams layoutParams2 = null;
                        if (viewFindViewById != null) {
                            layoutParams = viewFindViewById.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof FrameLayout.LayoutParams) {
                            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        }
                        if (layoutParams2 != null && layoutParams2.leftMargin == 0 && layoutParams2.rightMargin == 0) {
                            return;
                        }
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams3.leftMargin = 0;
                        layoutParams3.rightMargin = 0;
                        View viewFindViewById2 = this.a.findViewById(R.id.ulv);
                        if (viewFindViewById2 == null) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById2, layoutParams3);
                    }
                });
            }
        }
    }
}
