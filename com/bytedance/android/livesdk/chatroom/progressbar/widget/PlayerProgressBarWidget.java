package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.C06Z7;
import X.C06ZD;
import X.C1606980roL;
import X.C1621630sBy;
import X.C1715306gu;
import X.C1716306h4;
import X.C1716606h7;
import X.C1718006hL;
import X.C1827406yz;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1715406gv;
import X.InterfaceC1716006h1;
import X.InterfaceC1716106h2;
import X.InterfaceC1828106z6;
import X.InterfaceC1831706zg;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class PlayerProgressBarWidget extends LiveRecyclableWidget implements InterfaceC1828106z6 {
    public static final /* synthetic */ int B = 0;
    public Rect A;
    public Disposable a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 102));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 103));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 100));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 104));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 105));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 101));
    public CompositeDisposable h = new CompositeDisposable();
    public InterfaceC1591810rPs i;
    public IPlayerProgressService j;
    public C1718006hL k;
    public InterfaceC1716106h2 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1716006h1 f6284m;
    public InterfaceC1715406gv n;
    public IProgressCastService o;
    public boolean p;
    public View q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f6285t;
    public boolean u;
    public float v;
    public float w;
    public long x;
    public long y;
    public boolean z;

    public void Fh() {
    }

    public void Hh() {
    }

    public abstract boolean Jg();

    public abstract void Jh();

    public abstract IProgressCastService Kg();

    public abstract void Kh();

    @Override // X.InterfaceC1828106z6
    public final void LLLIIII() {
    }

    public abstract InterfaceC1716006h1 Lg(ConstraintLayout constraintLayout, View view, PlayerSeekBar playerSeekBar, DataCenter dataCenter);

    public abstract void Mh();

    public abstract boolean Qh();

    public abstract void Sh();

    public abstract boolean Uh();

    public void Wh() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4074;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract long th();

    public abstract InterfaceC1716106h2 uh(C1718006hL c1718006hL, DataCenter dataCenter, long j, LifecycleOwner lifecycleOwner);

    public abstract String vh();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onClear() {
        super.onClear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    public void Vh() {
        ToastUtil.centerToast(vh());
    }

    public static final class PlayerProgressListener implements InterfaceC1831706zg {
        public final C1718006hL LIZ;
        public final IPlayerProgressService LIZIZ;
        public final boolean LIZJ;

        @Override // X.InterfaceC1831706zg
        public final void LIZIZ() {
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onPlayerSeekStart$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void LIZLLL() {
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onPlayerBackToLatestStart$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void LJIJ() {
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onVideoEnd$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void onRenderStart() {
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onRenderStart$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void LIZJ() {
            InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl1;
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null && (interfaceC1616790s4AKl1 = c1718006hL.kl1()) != null) {
                interfaceC1616790s4AKl1.LIZ(Boolean.FALSE);
            }
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onPlayerBackToLatestComplete$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void LIZ() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue() && this.LIZJ) {
                this.LIZ.kl1().LIZ(Boolean.TRUE);
            }
            IPlayerProgressService iPlayerProgressService = this.LIZIZ;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.handleProgressListener(PlayerProgressBarWidget$PlayerProgressListener$onPlayerSeekComplete$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1831706zg
        public final void onProgressUpdate(long j, long j2) {
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null) {
                c1718006hL.pl1().setValue(Long.valueOf(j2));
                c1718006hL.bl1().setValue(Long.valueOf(j));
                c1718006hL.gl1().setValue(new C1716606h7(j, j2));
            }
        }

        public PlayerProgressListener(C1718006hL c1718006hL, IPlayerProgressService iPlayerProgressService, boolean z) {
            this.LIZ = c1718006hL;
            this.LIZIZ = iPlayerProgressService;
            this.LIZJ = z;
        }
    }

    public final boolean Bh() {
        IProgressCastService iProgressCastService = this.o;
        if (iProgressCastService == null || !iProgressCastService.isByteMatchCasting(this.dataCenter)) {
            return false;
        }
        return true;
    }

    public final TextView wh() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final PlayerSeekBar xh() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PlayerSeekBar) value;
    }

    public final View zh() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        InterfaceC1591810rPs interfaceC1591810rPs;
        InterfaceC1702406ep<C06ZD> interfaceC1702406epVb;
        super.onResume();
        if (!this.z && (interfaceC1591810rPs = this.i) != null && (interfaceC1702406epVb = interfaceC1591810rPs.vb()) != null) {
            interfaceC1702406epVb.LIZ(new ALambdaS887S0100000_3(this, 234));
        }
    }

    public final boolean Dh() {
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null && c1718006hL.el1().getValue().longValue() != 0 && c1718006hL.pl1().getValue().longValue() > c1718006hL.el1().getValue().longValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        this.h.dispose();
        Disposable disposable = this.a;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.h.clear();
        this.k = null;
        InterfaceC1716106h2 interfaceC1716106h2 = this.l;
        if (interfaceC1716106h2 != null) {
            interfaceC1716106h2.clear();
        }
        xh().LJIIIZ();
        this.f6285t = 0L;
        InterfaceC1716006h1 interfaceC1716006h1 = this.f6284m;
        if (interfaceC1716006h1 != null) {
            interfaceC1716006h1.release();
        }
        this.q = null;
    }

    public final void Nh() {
        float fFloatValue;
        long j;
        InterfaceC1162704Zy<C1716606h7> interfaceC1162704ZyGl1;
        C1716606h7 value;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtHl1;
        Th(true);
        if (this.p) {
            this.f6285t = System.currentTimeMillis();
            Rh();
        }
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null && (interfaceC1162204ZtHl1 = c1718006hL.hl1()) != null) {
            fFloatValue = interfaceC1162204ZtHl1.getValue().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this.w = fFloatValue;
        this.v = -1.0f;
        this.x = System.currentTimeMillis();
        C1718006hL c1718006hL2 = this.k;
        if (c1718006hL2 != null && (interfaceC1162704ZyGl1 = c1718006hL2.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null) {
            j = value.LIZ;
        } else {
            j = 0;
        }
        this.y = j;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("video_pre_seek_record", Long.valueOf(j));
        }
        xh().LJIILJJIL();
    }

    public final void Rh() {
        if (this.q != null) {
            Rect rect = new Rect();
            xh().getGlobalVisibleRect(rect);
            Rect rect2 = this.A;
            if (rect2 == null || !Intrinsics.areEqual(rect, rect2)) {
                this.A = rect;
                PlayerSeekBar playerSeekBarXh = xh();
                Rect rect3 = new Rect();
                View view = this.q;
                if (view != null) {
                    view.getGlobalVisibleRect(rect3);
                }
                float f = 14;
                float f2 = -((rect.left - rect3.left) - UtilityKotlinExtentionsKt.LJIIIZ(f));
                float width = playerSeekBarXh.getWidth() + ((rect3.right - rect.right) - UtilityKotlinExtentionsKt.LJIIIZ(f));
                playerSeekBarXh.setSlideLeft(f2);
                playerSeekBarXh.setSlideRight(width);
            }
        }
    }

    public final void Ah() {
        long jLongValue;
        Long value;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        IEpisodeExtraInfo episodeComponentData;
        List<? extends IVSCameraInfo> cameraInfos;
        InterfaceC1162204Zt<Long> cameraId;
        InterfaceC1162204Zt<Long> cameraId2;
        Long lLIZ;
        InterfaceC1716106h2 interfaceC1716106h2 = this.l;
        if (interfaceC1716106h2 != null) {
            interfaceC1716106h2.clear();
        }
        InterfaceC1591810rPs interfaceC1591810rPs = this.i;
        if (interfaceC1591810rPs != null && (lLIZ = interfaceC1591810rPs.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long jMax = jLongValue * 1000;
        if (Ig(this.i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initFirstShowBridge: start initTime from cameraId:");
            InterfaceC1591810rPs interfaceC1591810rPs2 = this.i;
            Object obj = null;
            if (interfaceC1591810rPs2 != null && (cameraId2 = interfaceC1591810rPs2.getCameraId()) != null) {
                value = cameraId2.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            ALogger.i("VSProgressBarWidget", StringBuilderCache.release(sb));
            InterfaceC1591810rPs interfaceC1591810rPs3 = this.i;
            if (interfaceC1591810rPs3 != null && (room = interfaceC1591810rPs3.getRoom()) != null && (value2 = room.getValue()) != null && (episodeComponentData = value2.getEpisodeComponentData()) != null && (cameraInfos = episodeComponentData.getCameraInfos()) != null) {
                Iterator<T> it = cameraInfos.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    IVSCameraInfo iVSCameraInfo = (IVSCameraInfo) next;
                    InterfaceC1591810rPs interfaceC1591810rPs4 = this.i;
                    if (interfaceC1591810rPs4 != null && (cameraId = interfaceC1591810rPs4.getCameraId()) != null && iVSCameraInfo.getCameraId() == cameraId.getValue().longValue()) {
                        obj = next;
                        break;
                    }
                }
                IVSCameraInfo iVSCameraInfo2 = (IVSCameraInfo) obj;
                if (iVSCameraInfo2 != null) {
                    jMax = Math.max(jMax, iVSCameraInfo2.getStartTim() * 1000);
                }
            }
        }
        C1718006hL c1718006hL = this.k;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.l = uh(c1718006hL, dataCenter, jMax, this);
        PlayerProgressListener playerProgressListener = new PlayerProgressListener(this.k, this.j, Jg());
        InterfaceC1716106h2 interfaceC1716106h22 = this.l;
        if (interfaceC1716106h22 != null) {
            interfaceC1716106h22.LIZIZ(playerProgressListener);
        }
        InterfaceC1716106h2 interfaceC1716106h23 = this.l;
        if (interfaceC1716106h23 != null) {
            interfaceC1716106h23.start();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initFirstShowBridge, startTime:");
        sb2.append(jMax);
        ALogger.i("VSProgressBarWidget", StringBuilderCache.release(sb2));
    }

    public void Xh() {
        float fLJIIIZ;
        float fLJIIIZ2;
        if (zh().getVisibility() == 8) {
            View view = (View) this.d.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        } else {
            View view2 = (View) this.d.getValue();
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
        }
        if (isScreenPortrait()) {
            View view3 = (View) this.d.getValue();
            if (view3 != null) {
                LayoutParamExtensionsKt.LJIILIIL(view3, 0);
            }
            if (zh().getVisibility() == 0) {
                LayoutParamExtensionsKt.LJIILIIL(zh(), 0);
                return;
            }
            return;
        }
        View view4 = (View) this.d.getValue();
        if (view4 != null) {
            if (PadConfigUtils.LIZJ()) {
                fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(24.0f);
            } else {
                fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(12.0f);
            }
            LayoutParamExtensionsKt.LJIILIIL(view4, (int) fLJIIIZ2);
        }
        if (zh().getVisibility() != 0) {
            return;
        }
        View viewZh = zh();
        if (PadConfigUtils.LIZJ()) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(24.0f);
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(12.0f);
        }
        LayoutParamExtensionsKt.LJIILIIL(viewZh, (int) fLJIIIZ);
    }

    public boolean Eh(float f) {
        if (MathKt__MathJVMKt.roundToInt(f) == 100) {
            return true;
        }
        return false;
    }

    public final boolean bind(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.h.add(disposable);
    }

    public final void Th(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        this.u = z;
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null && (interfaceC1162204ZtRl1 = c1718006hL.rl1()) != null) {
            interfaceC1162204ZtRl1.setValue(Boolean.valueOf(this.u));
        }
    }

    @Override // X.InterfaceC1828106z6
    public final void q7(PlayerSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (Bh()) {
            Th(true);
            if (this.p) {
                this.f6285t = System.currentTimeMillis();
                Rh();
            }
            xh().LJIILJJIL();
            return;
        }
        Nh();
        IPlayerProgressService iPlayerProgressService = this.j;
        if (iPlayerProgressService != null) {
            iPlayerProgressService.handleProgressListener2(PlayerProgressBarWidget$onStartTrackingTouch$1.INSTANCE, Boolean.FALSE);
        }
    }

    public static boolean Ig(InterfaceC1591810rPs interfaceC1591810rPs) {
        InterfaceC1162204Zt<Long> cameraId;
        Long value;
        IRoom value2;
        IEpisodeExtraInfo episodeComponentData;
        if (interfaceC1591810rPs == null || (cameraId = interfaceC1591810rPs.getCameraId()) == null || cameraId.getValue().longValue() <= 0) {
            return false;
        }
        InterfaceC1162204Zt<Long> cameraId2 = interfaceC1591810rPs.getCameraId();
        Long lValueOf = null;
        if (cameraId2 != null) {
            value = cameraId2.getValue();
        } else {
            value = null;
        }
        InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPs.getRoom();
        if (room != null && (value2 = room.getValue()) != null && (episodeComponentData = value2.getEpisodeComponentData()) != null) {
            lValueOf = Long.valueOf(episodeComponentData.getDefaultCameraId());
        }
        if (Intrinsics.areEqual(value, lValueOf)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1828106z6
    public final void E2(PlayerSeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        long jCurrentTimeMillis = System.currentTimeMillis();
        zh().setAlpha(0.0f);
        if (this.p && this.u && !this.r && jCurrentTimeMillis - this.f6285t > 50) {
            this.r = true;
            ALogger.i("VSProgressBarWidget", "start expand seek bar.");
            Jh();
            PlayerSeekBar playerSeekBarXh = xh();
            playerSeekBarXh.z = true;
            int i = playerSeekBarXh.e;
            playerSeekBarXh.H1 = i;
            playerSeekBarXh.LJIILL(playerSeekBarXh.P0, playerSeekBarXh.V0, playerSeekBarXh.q, playerSeekBarXh.o, playerSeekBarXh.r, playerSeekBarXh.p, playerSeekBarXh.d, i);
            View view = (View) this.d.getValue();
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view);
            }
            if (!isScreenPortrait() && Uh()) {
                UtilityKotlinExtentionsKt.LJIJJ(wh());
            }
        }
    }

    public final void Lh(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        if (!isScreenPortrait()) {
            return;
        }
        if (z) {
            if (zh().getVisibility() == 0) {
                UtilityKotlinExtentionsKt.LJIJI(zh());
                return;
            }
            return;
        }
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue() && zh().getVisibility() == 8) {
            UtilityKotlinExtentionsKt.LJIL(zh());
        }
    }

    public void Oh(C1827406yz c1827406yz) {
        Th(false);
        if (this.p && this.r) {
            this.r = false;
            ALogger.i("VSProgressBarWidget", "start shrink seek bar.");
            xh().LJIIJ();
            Mh();
            if (!isScreenPortrait() && Uh()) {
                UtilityKotlinExtentionsKt.LJIL(wh());
            }
        }
        Ch(c1827406yz);
        xh().LJI();
        IPlayerProgressService iPlayerProgressService = this.j;
        if (iPlayerProgressService != null) {
            iPlayerProgressService.hideThumbProcessView();
        }
    }

    public final void Ch(C1827406yz c1827406yz) {
        long jRoundToLong;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        String str;
        boolean zAreEqual;
        Map<String, String> mapMapOf;
        InterfaceC1591810rPs interfaceC1591810rPs;
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null) {
            float f = this.v;
            if (f != -1.0f) {
                if (Eh(f)) {
                    jRoundToLong = c1718006hL.pl1().getValue().longValue();
                } else if (!Dh()) {
                    jRoundToLong = MathKt__MathJVMKt.roundToLong((this.v / 100) * c1718006hL.pl1().getValue().floatValue());
                } else {
                    jRoundToLong = MathKt__MathJVMKt.roundToLong(c1718006hL.pl1().getValue().floatValue() - (c1718006hL.el1().getValue().floatValue() * (1 - (this.v / 100))));
                }
                IPlayerProgressService iPlayerProgressService = this.j;
                if (iPlayerProgressService != null) {
                    iPlayerProgressService.seekTo(jRoundToLong);
                }
                if (this.x > 0 || (interfaceC1591810rPs = this.i) == null || !Intrinsics.areEqual(interfaceC1591810rPs.LLFZ(), Boolean.TRUE)) {
                    if (!Dh()) {
                        interfaceC1162204ZtEl1 = c1718006hL.pl1();
                    } else {
                        interfaceC1162204ZtEl1 = c1718006hL.el1();
                    }
                    String strValueOf = String.valueOf((int) ((Math.abs(this.v - this.w) * interfaceC1162204ZtEl1.getValue().longValue()) / 100000));
                    if (this.v > this.w) {
                        str = "forward";
                    } else {
                        str = "back";
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.x;
                    this.x = 0L;
                    InterfaceC1591810rPs interfaceC1591810rPs2 = this.i;
                    if (interfaceC1591810rPs2 != null) {
                        zAreEqual = Intrinsics.areEqual(interfaceC1591810rPs2.LLFZ(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    String str2 = "0";
                    String str3 = ProfileManager.VERSION;
                    if (zAreEqual) {
                        Pair[] pairArr = new Pair[7];
                        if (!Intrinsics.areEqual(c1718006hL.b, Boolean.TRUE)) {
                            str2 = ProfileManager.VERSION;
                        }
                        pairArr[0] = TuplesKt.to("vs_is_pause", str2);
                        pairArr[1] = TuplesKt.to("vs_slide_duration", strValueOf);
                        pairArr[2] = TuplesKt.to("vs_slide_direction", str);
                        pairArr[3] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
                        pairArr[4] = TuplesKt.to("vs_start_watch_record", String.valueOf(this.y));
                        pairArr[5] = TuplesKt.to("vs_exit_watch_record", String.valueOf(jRoundToLong));
                        if (c1827406yz == null) {
                            str3 = null;
                        }
                        pairArr[6] = TuplesKt.to("is_bubble_info", str3);
                        mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    } else {
                        Pair[] pairArr2 = new Pair[6];
                        if (!Intrinsics.areEqual(c1718006hL.b, Boolean.TRUE)) {
                            str2 = ProfileManager.VERSION;
                        }
                        pairArr2[0] = TuplesKt.to("is_pause", str2);
                        pairArr2[1] = TuplesKt.to("slide_duration", strValueOf);
                        pairArr2[2] = TuplesKt.to("slide_direction", str);
                        pairArr2[3] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
                        pairArr2[4] = TuplesKt.to("start_watch_record", String.valueOf(this.y));
                        pairArr2[5] = TuplesKt.to("exit_watch_record", String.valueOf(jRoundToLong));
                        mapMapOf = MapsKt__MapsKt.mapOf(pairArr2);
                    }
                    MiddlewareLiveLogger.inst().sendLog("livesdk_progress_bar_slide", mapMapOf, new C274780Aj3(), IRoom.class);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(final Object[] objArr) {
        Integer numValueOf;
        C1718006hL c1718006hLProvideContext;
        InterfaceC1715406gv progressCastStreamShiftService;
        int iLIZJ;
        int i;
        InterfaceC1162204Zt<Long> currentTime;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode2;
        InterfaceC1162204Zt<C1715306gu> interfaceC1162204ZtLIZIZ;
        boolean z;
        InterfaceC1162204Zt<C1715306gu> interfaceC1162204ZtLIZIZ2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ2;
        InterfaceC1162204Zt<Long> cameraId;
        Observable<Long> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1702406ep<C06ZD> interfaceC1702406epVb;
        boolean z2;
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe5;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        Disposable disposableLIZIZ;
        InterfaceC1162204Zt<C1715306gu> interfaceC1162204ZtLIZIZ3;
        Observable<C1715306gu> observableOnValueChanged5;
        Disposable disposableSubscribe6;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AKl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe7;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged6;
        Disposable disposableSubscribe8;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        Disposable disposableLIZ2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZ;
        Disposable disposableLIZ3;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        Disposable disposableLIZ4;
        InterfaceC1591810rPs interfaceC1591810rPs;
        C1718006hL c1718006hL;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to Load, dataCenter:");
        DataCenter dataCenter = this.dataCenter;
        C1715306gu value = null;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.i("VSProgressBarWidget", StringBuilderCache.release(sb));
        IPlayerProgressService iPlayerProgressServiceLLILL = ((C06Z7) ServiceManager.LJIIJ(C06Z7.class)).LLILL(this.dataCenter);
        this.j = iPlayerProgressServiceLLILL;
        this.z = false;
        if (iPlayerProgressServiceLLILL != null) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            c1718006hLProvideContext = iPlayerProgressServiceLLILL.provideContext(dataCenter2);
        } else {
            c1718006hLProvideContext = null;
        }
        this.k = c1718006hLProvideContext;
        zh().setVisibility(8);
        this.h = new CompositeDisposable();
        this.i = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(this.dataCenter, 0L);
        IProgressCastService iProgressCastServiceKg = Kg();
        this.o = iProgressCastServiceKg;
        if (iProgressCastServiceKg != null) {
            progressCastStreamShiftService = iProgressCastServiceKg.getProgressCastStreamShiftService();
        } else {
            progressCastStreamShiftService = null;
        }
        this.n = progressCastStreamShiftService;
        xh().setMIsFullScreen(!isScreenPortrait());
        PlayerSeekBar playerSeekBarXh = xh();
        if (isScreenPortrait()) {
            iLIZJ = C1621630sBy.LIZJ(4.0f);
        } else {
            iLIZJ = C1621630sBy.LIZJ(5.0f);
        }
        playerSeekBarXh.LJIILIIL(iLIZJ, -1.0f);
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.i;
        if (interfaceC1591810rPs2 != null && interfaceC1591810rPs2.x2()) {
            TextView textView = (TextView) this.f.getValue();
            if (textView != null) {
                textView.setText("回直播");
            }
        } else {
            TextView textView2 = (TextView) this.f.getValue();
            if (textView2 != null) {
                textView2.setText("看最新");
            }
        }
        this.p = true;
        final PlayerSeekBar playerSeekBarXh2 = xh();
        float fLIZJ = C1621630sBy.LIZJ(8.0f);
        xh().LJIILIIL(fLIZJ, 2 * fLIZJ);
        final float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(5);
        if (isScreenPortrait()) {
            i = 20;
        } else {
            i = 24;
        }
        final float fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(i);
        TimonTransmit.android_view_View_post(playerSeekBarXh2, new Runnable() { // from class: X.06h0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                float fLJIIIZ3;
                playerSeekBarXh2.setSlideStyleDiff(true);
                PlayerSeekBar playerSeekBar = playerSeekBarXh2;
                playerSeekBar.b2 = true;
                playerSeekBar.V1 = true;
                playerSeekBar.g2 = false;
                float f2 = fLJIIIZ;
                float f3 = fLJIIIZ2;
                if (f2 > 0.0f) {
                    playerSeekBar.o = f2;
                }
                if (f3 > 0.0f) {
                    playerSeekBar.p = f3;
                }
                playerSeekBar.setProgressSlideHeight(C1621630sBy.LIZJ(16.0f));
                playerSeekBarXh2.setNeedDrawWave(false);
                playerSeekBarXh2.setCustomMarkNeedExpand(false);
                playerSeekBarXh2.setSlidingMarkRadius(C1621630sBy.LIZJ(2.5f));
                playerSeekBarXh2.setMMarkClickBufferInt(UtilityKotlinExtentionsKt.LJIIJ(12));
                PlayerSeekBar playerSeekBar2 = playerSeekBarXh2;
                if (PadConfigUtils.LIZJ()) {
                    fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(12);
                } else {
                    if (this.isScreenPortrait()) {
                        f = 8.0f;
                    } else {
                        f = 10.0f;
                    }
                    fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(f);
                }
                playerSeekBar2.setMImageMarkSizePx(fLJIIIZ3);
                playerSeekBarXh2.setMHideMarks(PlayerProgressBarWidget.Ig(this.i));
                playerSeekBarXh2.setMarkPassJudgeType(2);
                Object[] objArr2 = objArr;
                if (objArr2 != null) {
                    Object obj = objArr2[0];
                    if (obj instanceof View) {
                        PlayerProgressBarWidget playerProgressBarWidget = this;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
                        playerProgressBarWidget.q = (View) obj;
                        this.Rh();
                    }
                }
                this.Hh();
            }
        });
        if (!Uh()) {
            UtilityKotlinExtentionsKt.LJIJI(wh());
        }
        xh().setOnSSSeekBarChangeListener(this);
        if (this.k != null) {
            long jTh = th();
            if (jTh > 0 && (c1718006hL = this.k) != null && (interfaceC1162204ZtEl1 = c1718006hL.el1()) != null) {
                interfaceC1162204ZtEl1.setValue(Long.valueOf(jTh));
            }
            InterfaceC1591810rPs interfaceC1591810rPs3 = this.i;
            if (interfaceC1591810rPs3 != null && Intrinsics.areEqual(interfaceC1591810rPs3.LLFZ(), Boolean.TRUE)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) this.g.getValue();
                View viewZh = zh();
                PlayerSeekBar playerSeekBarXh3 = xh();
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                this.f6284m = Lg(constraintLayout, viewZh, playerSeekBarXh3, dataCenter3);
            }
            if (PadConfigUtils.LIZJ() || (((interfaceC1591810rPs = this.i) != null && Intrinsics.areEqual(interfaceC1591810rPs.LLJJIJIIJIL(), Boolean.TRUE)) || !isScreenPortrait())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (Uh()) {
                UtilityKotlinExtentionsKt.LJJIFFI(wh(), z2);
            }
            C1718006hL c1718006hL2 = this.k;
            if (c1718006hL2 != null && (interfaceC1162204ZtAl1 = c1718006hL2.al1()) != null && (disposableLIZ4 = DataContextExtensionKt.LIZ(interfaceC1162204ZtAl1, new ALambdaS887S0100000_3(this, ReportExperiment.MASK_REPORT))) != null) {
                bind(disposableLIZ4);
            }
            InterfaceC1715406gv interfaceC1715406gv = this.n;
            if (interfaceC1715406gv != null && (interfaceC1162204ZtLIZ = interfaceC1715406gv.LIZ()) != null && (disposableLIZ3 = DataContextExtensionKt.LIZ(interfaceC1162204ZtLIZ, new ALambdaS887S0100000_3(this, 241))) != null) {
                bind(disposableLIZ3);
            }
            C1718006hL c1718006hL3 = this.k;
            if (c1718006hL3 != null && (interfaceC1162204ZtBl1 = c1718006hL3.bl1()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204ZtBl1, new ALambdaS887S0100000_3(this, 242))) != null) {
                bind(disposableLIZ2);
            }
            C1718006hL c1718006hL4 = this.k;
            if (c1718006hL4 != null && (interfaceC1162204ZtPl1 = c1718006hL4.pl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtPl1, new ALambdaS887S0100000_3(this, 243))) != null) {
                bind(disposableLIZ);
            }
            C1718006hL c1718006hL5 = this.k;
            if (c1718006hL5 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1718006hL5.n.LIZ(c1718006hL5, C1718006hL.F[10])) != null && (observableOnValueChanged6 = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe8 = observableOnValueChanged6.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 244), 141))) != null) {
                bind(disposableSubscribe8);
            }
            C1718006hL c1718006hL6 = this.k;
            if (c1718006hL6 != null && (interfaceC1616790s4AKl1 = c1718006hL6.kl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4AKl1.onEvent()) != null && (disposableSubscribe7 = publishSubjectOnEvent2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 245), 141))) != null) {
                bind(disposableSubscribe7);
            }
            InterfaceC1715406gv interfaceC1715406gv2 = this.n;
            if (interfaceC1715406gv2 != null && (interfaceC1162204ZtLIZIZ3 = interfaceC1715406gv2.LIZIZ()) != null && (observableOnValueChanged5 = interfaceC1162204ZtLIZIZ3.onValueChanged()) != null && (disposableSubscribe6 = observableOnValueChanged5.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 246), 141))) != null) {
                bind(disposableSubscribe6);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(zh(), new ACListenerS41S0100000_3(this, 113));
            C1718006hL c1718006hL7 = this.k;
            if (c1718006hL7 != null && (vSSeekBarMarkRepelStack = c1718006hL7.z) != null && (disposableLIZIZ = vSSeekBarMarkRepelStack.LIZIZ(new ALambdaS940S0100000_3(this, 1))) != null) {
                bind(disposableLIZIZ);
            }
            C1718006hL c1718006hL8 = this.k;
            if (c1718006hL8 != null && (interfaceC1616790s4AIl1 = c1718006hL8.il1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AIl1.onEvent()) != null && (disposableSubscribe5 = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 235), 141))) != null) {
                bind(disposableSubscribe5);
            }
        }
        C1718006hL c1718006hL9 = this.k;
        if (c1718006hL9 != null && (interfaceC1162204ZtZk1 = c1718006hL9.Zk1()) != null && !interfaceC1162204ZtZk1.getValue().booleanValue()) {
            zh().setVisibility(0);
            Wh();
            InterfaceC1591810rPs interfaceC1591810rPs4 = this.i;
            if (interfaceC1591810rPs4 != null && (interfaceC1702406epVb = interfaceC1591810rPs4.vb()) != null) {
                interfaceC1702406epVb.LIZ(AFLambdaS355S0000000_3.get$arr$(170));
            }
        }
        Ah();
        InterfaceC1591810rPs interfaceC1591810rPs5 = this.i;
        if (interfaceC1591810rPs5 != null && (cameraId = interfaceC1591810rPs5.getCameraId()) != null && (observableOnValueChanged4 = cameraId.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 236), 141))) != null) {
            bind(disposableSubscribe4);
        }
        Xh();
        IProgressCastService iProgressCastService = this.o;
        if (iProgressCastService != null && (interfaceC1162204ZtCastScreenMode2 = iProgressCastService.castScreenMode(this.dataCenter)) != null && interfaceC1162204ZtCastScreenMode2.getValue().booleanValue()) {
            if (Bh()) {
                InterfaceC1715406gv interfaceC1715406gv3 = this.n;
                if (interfaceC1715406gv3 != null && (interfaceC1162204ZtLIZJ2 = interfaceC1715406gv3.LIZJ()) != null && interfaceC1162204ZtLIZJ2.getValue().booleanValue()) {
                    this.contentView.setVisibility(0);
                } else {
                    this.contentView.setVisibility(8);
                }
                InterfaceC1715406gv interfaceC1715406gv4 = this.n;
                if (interfaceC1715406gv4 != null && (interfaceC1162204ZtLIZIZ2 = interfaceC1715406gv4.LIZIZ()) != null) {
                    value = interfaceC1162204ZtLIZIZ2.getValue();
                }
                InterfaceC1715406gv interfaceC1715406gv5 = this.n;
                if (interfaceC1715406gv5 != null && (interfaceC1162204ZtLIZIZ = interfaceC1715406gv5.LIZIZ()) != null) {
                    if (value != null) {
                        z = value.LIZ;
                    } else {
                        z = true;
                    }
                    interfaceC1162204ZtLIZIZ.setValue(new C1715306gu(z, false));
                }
            } else {
                this.contentView.setVisibility(8);
            }
        } else {
            this.contentView.setVisibility(0);
        }
        IProgressCastService iProgressCastService2 = this.o;
        if (iProgressCastService2 != null && (interfaceC1162204ZtCastScreenMode = iProgressCastService2.castScreenMode(this.dataCenter)) != null && (observableOnValueChanged3 = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 237), 141))) != null) {
            bind(disposableSubscribe3);
        }
        InterfaceC1715406gv interfaceC1715406gv6 = this.n;
        if (interfaceC1715406gv6 != null && (interfaceC1162204ZtLIZJ = interfaceC1715406gv6.LIZJ()) != null && (observableOnValueChanged2 = interfaceC1162204ZtLIZJ.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 238), 141))) != null) {
            bind(disposableSubscribe2);
        }
        Sh();
        InterfaceC1715406gv interfaceC1715406gv7 = this.n;
        if (interfaceC1715406gv7 != null && (currentTime = interfaceC1715406gv7.getCurrentTime()) != null && (observableOnValueChanged = currentTime.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 239), 141))) != null) {
            bind(disposableSubscribe);
        }
        LiveAccessibilityHelper.LIZIZ(zh(), C1621630sBy.LJJIII(R.string.__res_0x7f11a5c6), true);
        TextView textViewWh = wh();
        ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 99);
        if (textViewWh != null) {
            C1606980roL c1606980roL = new C1606980roL(textViewWh);
            c1606980roL.c = aLambdaS834S0100000_3;
            c1606980roL.d = "播放进度";
            ViewCompat.setAccessibilityDelegate(textViewWh, c1606980roL);
        }
    }

    public static final void Ih(PlayerProgressBarWidget playerProgressBarWidget, EpisodeHighLight episodeHighLight) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtE;
        if (playerProgressBarWidget.Bh()) {
            InterfaceC1715406gv interfaceC1715406gv = playerProgressBarWidget.n;
            if (interfaceC1715406gv != null && (interfaceC1162204ZtE = interfaceC1715406gv.E()) != null) {
                jLongValue = interfaceC1162204ZtE.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            IProgressCastService iProgressCastService = playerProgressBarWidget.o;
            if (iProgressCastService != null) {
                iProgressCastService.seekTo(jLongValue - (episodeHighLight.location * 1000));
                return;
            }
            return;
        }
        IPlayerProgressService iPlayerProgressService = playerProgressBarWidget.j;
        if (iPlayerProgressService == null) {
            return;
        }
        iPlayerProgressService.seekTo(episodeHighLight.location * 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    @Override // X.InterfaceC1828106z6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i5(com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar r6, X.C1827406yz r7) {
        /*
            r5 = this;
            java.lang.String r0 = "seekBar"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "vsSeekBarMark"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            r5.Th(r0)
            X.06hL r0 = r5.k
            r4 = 0
            if (r0 == 0) goto L88
            X.04Zy r0 = r0.cl1()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L88
            java.util.Iterator r2 = r0.iterator()
        L25:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r3 = r2.next()
            r0 = r3
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight) r0
            java.lang.String r1 = r0.description
            java.lang.String r0 = r7.a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
        L3c:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight r3 = (com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight) r3
            if (r3 == 0) goto L88
            boolean r0 = r5.isScreenPortrait()
            r1 = 1
            if (r0 != r1) goto L62
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 != 0) goto L62
            Ih(r5, r3)
        L50:
            com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService r2 = r5.j
            if (r2 == 0) goto L61
            com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget$onCustomMarkClicked$1 r1 = com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget$onCustomMarkClicked$1.INSTANCE
            boolean r0 = r5.Qh()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.handleProgressListener3(r1, r3, r0)
        L61:
            return
        L62:
            X.06h1 r0 = r5.f6284m
            if (r0 == 0) goto L7e
            boolean r0 = r0.isShowing()
            if (r0 != r1) goto L7e
            X.06h1 r0 = r5.f6284m
            if (r0 == 0) goto L74
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight r4 = r0.LIZ()
        L74:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L7e
            Ih(r5, r3)
            goto L50
        L7e:
            X.06h1 r0 = r5.f6284m
            if (r0 == 0) goto L50
            r0.LIZJ(r7)
            goto L50
        L86:
            r3 = r4
            goto L3c
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showHighLightBubbleView: can not find highLightItem for "
            r1.append(r0)
            java.lang.String r0 = r7.a
            r1.append(r0)
            java.lang.String r0 = ", context:"
            r1.append(r0)
            X.06hL r0 = r5.k
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VSProgressBarWidget"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.widget.PlayerProgressBarWidget.i5(com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar, X.06yz):void");
    }

    @Override // X.InterfaceC1828106z6
    public final void t0(PlayerSeekBar seekBar, C1827406yz c1827406yz) {
        InterfaceC1162204Zt<C1715306gu> interfaceC1162204ZtLIZIZ;
        long jLongValue;
        long jRoundToLong;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<Long> currentTime;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtE;
        InterfaceC1591810rPs interfaceC1591810rPs;
        InterfaceC1162204Zt<C1715306gu> interfaceC1162204ZtLIZIZ2;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (Bh()) {
            int progress = seekBar.getProgress();
            Th(false);
            if (progress == 100) {
                InterfaceC1715406gv interfaceC1715406gv = this.n;
                if (interfaceC1715406gv != null && (interfaceC1162204ZtLIZIZ2 = interfaceC1715406gv.LIZIZ()) != null) {
                    interfaceC1162204ZtLIZIZ2.setValue(new C1715306gu(true, true));
                }
            } else {
                InterfaceC1715406gv interfaceC1715406gv2 = this.n;
                if (interfaceC1715406gv2 != null && (interfaceC1162204ZtLIZIZ = interfaceC1715406gv2.LIZIZ()) != null) {
                    interfaceC1162204ZtLIZIZ.setValue(new C1715306gu(false, false));
                }
            }
            if (this.p && this.r) {
                this.r = false;
                ALogger.i("VSProgressBarWidget", "start shrink seek bar.");
                xh().LJIIJ();
                if (!isScreenPortrait() && (interfaceC1591810rPs = this.i) != null && interfaceC1591810rPs.x2() && Uh()) {
                    UtilityKotlinExtentionsKt.LJIL(wh());
                }
                Mh();
            }
            zh().setAlpha(1.0f);
            InterfaceC1715406gv interfaceC1715406gv3 = this.n;
            long jLongValue2 = 0;
            if (interfaceC1715406gv3 != null && (interfaceC1162204ZtE = interfaceC1715406gv3.E()) != null) {
                jLongValue = interfaceC1162204ZtE.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            if (Eh(this.v)) {
                jRoundToLong = jLongValue;
            } else if (!Dh()) {
                jRoundToLong = MathKt__MathJVMKt.roundToLong((this.v / 100) * jLongValue);
            } else {
                float f = jLongValue;
                C1718006hL c1718006hL = this.k;
                if (c1718006hL != null && (interfaceC1162204ZtEl1 = c1718006hL.el1()) != null) {
                    jLongValue2 = interfaceC1162204ZtEl1.getValue().longValue();
                }
                jRoundToLong = MathKt__MathJVMKt.roundToLong(f - (jLongValue2 * (1 - (this.v / 100))));
            }
            InterfaceC1715406gv interfaceC1715406gv4 = this.n;
            if (interfaceC1715406gv4 != null && (currentTime = interfaceC1715406gv4.getCurrentTime()) != null) {
                currentTime.setValue(Long.valueOf(jRoundToLong));
            }
            IProgressCastService iProgressCastService = this.o;
            if (iProgressCastService != null) {
                iProgressCastService.seekTo(jLongValue - jRoundToLong);
            }
            xh().LJI();
            IPlayerProgressService iPlayerProgressService = this.j;
            if (iPlayerProgressService != null) {
                iPlayerProgressService.hideThumbProcessView();
                return;
            }
            return;
        }
        Oh(c1827406yz);
        IPlayerProgressService iPlayerProgressService2 = this.j;
        if (iPlayerProgressService2 != null) {
            iPlayerProgressService2.handleProgressListener2(PlayerProgressBarWidget$onStopTrackingTouch$1.INSTANCE, Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1828106z6
    public final void sc(PlayerSeekBar seekBar, boolean z, C1827406yz c1827406yz) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtOl1;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (z) {
            C1718006hL c1718006hL = this.k;
            if (c1718006hL != null && c1827406yz != null) {
                c1718006hL.ol1().setValue(c1827406yz.a);
                c1718006hL.ll1().setValue(Boolean.valueOf(c1827406yz.l));
                return;
            }
            return;
        }
        if (seekBar.F) {
            return;
        }
        C1718006hL c1718006hL2 = this.k;
        if (c1718006hL2 != null && (interfaceC1162204ZtOl1 = c1718006hL2.ol1()) != null) {
            interfaceC1162204ZtOl1.setValue("");
        }
        C1718006hL c1718006hL3 = this.k;
        if (c1718006hL3 != null && (interfaceC1162204ZtLl1 = c1718006hL3.ll1()) != null) {
            interfaceC1162204ZtLl1.setValue(Boolean.FALSE);
        }
        InterfaceC1716006h1 interfaceC1716006h1 = this.f6284m;
        if (interfaceC1716006h1 == null) {
            return;
        }
        interfaceC1716006h1.LIZLLL();
    }

    @Override // X.InterfaceC1828106z6
    public void P0(PlayerSeekBar seekBar, float f, boolean z, float f2) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZ;
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtE;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZ2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtE2;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        C1718006hL c1718006hL = this.k;
        if (c1718006hL != null && c1718006hL.isCleared()) {
            return;
        }
        if (Bh()) {
            if (z) {
                long jLongValue2 = 0;
                if (!Dh()) {
                    InterfaceC1715406gv interfaceC1715406gv = this.n;
                    if (interfaceC1715406gv != null && (interfaceC1162204ZtLIZ2 = interfaceC1715406gv.LIZ()) != null) {
                        InterfaceC1715406gv interfaceC1715406gv2 = this.n;
                        if (interfaceC1715406gv2 != null && (interfaceC1162204ZtE2 = interfaceC1715406gv2.E()) != null) {
                            jLongValue2 = interfaceC1162204ZtE2.getValue().longValue();
                        }
                        interfaceC1162204ZtLIZ2.setValue(Long.valueOf((long) ((jLongValue2 * f) / 100)));
                    }
                } else {
                    InterfaceC1715406gv interfaceC1715406gv3 = this.n;
                    if (interfaceC1715406gv3 != null && (interfaceC1162204ZtLIZ = interfaceC1715406gv3.LIZ()) != null) {
                        InterfaceC1715406gv interfaceC1715406gv4 = this.n;
                        if (interfaceC1715406gv4 != null && (interfaceC1162204ZtE = interfaceC1715406gv4.E()) != null) {
                            jLongValue = interfaceC1162204ZtE.getValue().longValue();
                        } else {
                            jLongValue = 0;
                        }
                        float f3 = jLongValue;
                        C1718006hL c1718006hL2 = this.k;
                        if (c1718006hL2 != null && (interfaceC1162204ZtEl1 = c1718006hL2.el1()) != null) {
                            jLongValue2 = interfaceC1162204ZtEl1.getValue().longValue();
                        }
                        interfaceC1162204ZtLIZ.setValue(Long.valueOf((long) (f3 - (jLongValue2 * (1 - (f / 100))))));
                    }
                }
                this.v = f;
                IPlayerProgressService iPlayerProgressService = this.j;
                if (iPlayerProgressService != null) {
                    iPlayerProgressService.showThumbProcessViewDelay(100L);
                    return;
                }
                return;
            }
            return;
        }
        C1718006hL c1718006hL3 = this.k;
        if (c1718006hL3 != null) {
            c1718006hL3.hl1().setValue(Float.valueOf(f));
            ((InterfaceC1162304Zu) c1718006hL3.o.LIZ(c1718006hL3, C1718006hL.F[11])).setValue(Float.valueOf(f2));
        }
        IPlayerProgressService iPlayerProgressService2 = this.j;
        if (iPlayerProgressService2 != null) {
            iPlayerProgressService2.handleProgressListener3(PlayerProgressBarWidget$onProgressChanged$2.INSTANCE, Float.valueOf(f), Boolean.valueOf(z));
        }
        if (z) {
            C1718006hL c1718006hL4 = this.k;
            if (c1718006hL4 != null) {
                if (!Dh()) {
                    c1718006hL4.al1().setValue(Long.valueOf((long) ((c1718006hL4.pl1().getValue().floatValue() * f) / 100)));
                } else {
                    c1718006hL4.al1().setValue(Long.valueOf((long) (c1718006hL4.pl1().getValue().floatValue() - (c1718006hL4.el1().getValue().floatValue() * (1 - (f / 100))))));
                }
            }
            this.v = f;
            IPlayerProgressService iPlayerProgressService3 = this.j;
            if (iPlayerProgressService3 != null) {
                iPlayerProgressService3.showThumbProcessViewDelay(100L);
            }
        }
    }
}
