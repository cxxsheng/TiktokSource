package X;

import O.O;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662340tFd extends AbstractC1662360tFf implements InterfaceC20181013r3 {
    public final Lazy A;
    public final C1662030tF8 B;
    public final C1662670tGA C;
    public final RunnableC1662480tFr D;
    public final long E;
    public int w;
    public float x;
    public String y;
    public int z;

    public final InterfaceC1662150tFK LJJIJIL() {
        return (InterfaceC1662150tFK) this.A.getValue();
    }

    @Override // X.InterfaceC20181013r3
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPausePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPause(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayPrepare(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayRelease(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlaying(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreRenderReady(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onPreparePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onResumePlay(String str) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.InterfaceC20181013r3
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    public final boolean LJJIJL() {
        InterfaceC20091213cZ interfaceC20091213cZ;
        int iLJIIZILJ = LJJIJIL().LJIIZILJ();
        WeakReference<InterfaceC20091213cZ> weakReference = this.C.o;
        if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null && iLJIIZILJ == interfaceC20091213cZ.hashCode()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJIJI() {
        Integer numValueOf;
        InterfaceC20091213cZ interfaceC20091213cZ;
        if (!LJJIJL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not current host, attached: ");
            sb.append(LJJIJIL().LJIIZILJ());
            sb.append(", ");
            sb.append("current: ");
            WeakReference<InterfaceC20091213cZ> weakReference = this.C.o;
            if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
                numValueOf = Integer.valueOf(interfaceC20091213cZ.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            return new C1660930tDM(false, StringBuilderCache.release(sb));
        }
        LJJIJIL().pause();
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIFFI() {
        Integer numValueOf;
        InterfaceC20091213cZ interfaceC20091213cZ;
        if (!LJJIJL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not current host, attached: ");
            sb.append(LJJIJIL().LJIIZILJ());
            sb.append(", ");
            sb.append("current: ");
            WeakReference<InterfaceC20091213cZ> weakReference = this.C.o;
            if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
                numValueOf = Integer.valueOf(interfaceC20091213cZ.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            return new C1660930tDM(false, StringBuilderCache.release(sb));
        }
        LJJIJIL().resume();
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIII() {
        Integer numValueOf;
        InterfaceC20091213cZ interfaceC20091213cZ;
        TimonTransmit.android_view_View_removeCallbacks(this.o, this.D);
        if (!LJJIJL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop, event not current host, attached: ");
            sb.append(LJJIJIL().LJIIZILJ());
            sb.append(", ");
            sb.append("current: ");
            WeakReference<InterfaceC20091213cZ> weakReference = this.C.o;
            if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
                numValueOf = Integer.valueOf(interfaceC20091213cZ.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            return new C1660930tDM(true, StringBuilderCache.release(sb));
        }
        LJJIJIL().stop();
        return C1660930tDM.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1662360tFf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJJIIZ() {
        /*
            r5 = this;
            boolean r0 = r5.LJJIJL()
            r3 = 0
            if (r0 == 0) goto L26
            X.0tFK r1 = r5.LJJIJIL()
            java.lang.String r0 = r5.y
            boolean r0 = r1.LJIIJJI(r0)
            if (r0 == 0) goto L26
            X.0tFK r0 = r5.LJJIJIL()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.LJI()
            if (r0 == 0) goto L26
            long r1 = r0.getDuration()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L3c
        L26:
            Data r0 = r5.b
            com.bytedance.android.horizon.base.model.HorizonStruct r0 = (com.bytedance.android.horizon.base.model.HorizonStruct) r0
            if (r0 == 0) goto L40
            X.0tFL r0 = r0.getVideoModel()
            if (r0 == 0) goto L40
            X.13aD r0 = r0.LIZ()
            if (r0 == 0) goto L40
            long r1 = r0.getDuration()
        L3c:
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L48
        L40:
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.f3593m
            com.bytedance.android.horizon.base.model.HorizonConfig r0 = r0.LIZIZ()
            long r1 = r0.LJIIL
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1662340tFd.LJJIIZ():long");
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        TimonTransmit.android_view_View_removeCallbacks(this.o, this.D);
        super.LIZLLL(z);
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompletedFirstTime(String str) {
        if (Intrinsics.areEqual(str, this.y)) {
            C1662030tF8 c1662030tF8 = this.B;
            String value = this.y;
            c1662030tF8.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1662030tF8.f.LJI(value);
        }
    }

    @Override // X.AbstractC1662370tFg, X.InterfaceC1661290tDw
    public final C1660930tDM setSpeed(float f) {
        C1660930tDM speed = super.setSpeed(f);
        if (speed.LIZ && LJJIJL()) {
            LJJIJIL().setSpeed(f);
        }
        return speed;
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayCompleted(String str) {
        if (Intrinsics.areEqual(str, this.y)) {
            C1662030tF8 c1662030tF8 = this.B;
            String value = this.y;
            c1662030tF8.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1662030tF8.e.LJI(value);
            C1662670tGA c1662670tGA = this.C;
            Integer value2 = c1662670tGA.l.getValue();
            int iIntValue = 1;
            if (value2 != null) {
                iIntValue = 1 + value2.intValue();
            }
            C1662670tGA.Zk1(c1662670tGA, iIntValue);
            LJI();
        }
    }

    @Override // X.InterfaceC1660870tDG
    public final void seek(float f) {
        if (!this.c && !this.e) {
            this.w = (int) ((f * duration()) / 100);
            return;
        }
        if (LJJIJIL().LJIIJJI(this.y)) {
            LJJIJIL().seek(f);
        } else {
            this.x = f;
        }
        if (!this.e) {
            return;
        }
        LJIILIIL((long) (f * duration()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tFr] */
    public C1662340tFd(C1662890tGW vhContext) {
        Object objCreateFailure;
        super(vhContext, 1000L);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.E = 500L;
        this.y = "";
        this.A = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(vhContext, 29));
        IHorizonView iHorizonView = this.a;
        HorizonParams horizonParams = this.f3593m;
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, iHorizonView.getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = horizonParams.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = horizonParams.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pl.HorizonVideoCardPlayer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ViewModel viewModel = (ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        Intrinsics.checkNotNull(viewModel);
        this.B = (C1662030tF8) viewModel;
        ViewModel viewModel2 = new ViewModelProvider(this.q).get((Class<ViewModel>) C1662670tGA.class);
        Intrinsics.checkNotNullExpressionValue(viewModel2, "ViewModelProvider(innerOwner).get(VM::class.java)");
        this.C = (C1662670tGA) viewModel2;
        this.D = new Runnable() { // from class: X.0tFr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJJIJIL().LJIIJJI(this.a.y)) {
                    return;
                }
                this.a.LJFF(true);
            }
        };
        LJJIJIL().LJJIIJZLJL(new ALambdaS917S0100000_33(this, 14));
        LJJIJIL().addIPlayListener(this);
        InterfaceC1661310tDy horizonListPlayer = this.a.getHorizonListPlayer();
        Intrinsics.checkNotNull(horizonListPlayer);
        if (horizonListPlayer instanceof InterfaceC1660890tDI) {
            LJIL((InterfaceC1661360tE3) horizonListPlayer);
        }
        LJJIJIIJIL();
        LJJIJIIJI();
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJII(HorizonStruct horizonStruct) {
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        InterfaceC20091213cZ interfaceC20091213cZ;
        HorizonStruct data = horizonStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1662160tFL videoModel = data.getVideoModel();
        if (videoModel != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null) {
            WeakReference<InterfaceC20091213cZ> weakReference = this.C.o;
            if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
                C13ZW c13zwLJ = interfaceC20076613aDLIZ.LJ();
                if (c13zwLJ != null) {
                    c13zwLJ.LJIILL = this.w;
                    c13zwLJ.LIZJ = this.g;
                }
                this.w = 0;
                this.x = 0.0f;
                if (!LJJIJL()) {
                    LJJIJIL().LJJI(interfaceC20091213cZ);
                }
                String key = interfaceC20076613aDLIZ.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "request.key");
                this.y = key;
                LJJIJIL().LIZ(interfaceC20076613aDLIZ);
                this.z = 0;
                C1662670tGA.cl1(this.C, Unit.INSTANCE);
                C1662030tF8 c1662030tF8 = this.B;
                String value = this.y;
                c1662030tF8.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                c1662030tF8.a.LJI(value);
                TimonTransmit.android_view_View_removeCallbacks(this.o, this.D);
                long j = this.E;
                if (j > 0) {
                    TimonTransmit.android_view_View_postDelayed(this.o, this.D, j);
                }
                return C1660930tDM.LIZJ;
            }
            return new C1660930tDM(false, "host is null");
        }
        return new C1660930tDM(false, "playRequest is null");
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (HorizonStruct) obj);
    }

    @Override // X.AbstractC1662360tFf
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(i, data);
        this.w = this.f3593m.LIZIZ().LJIILLIIL;
    }

    @Override // X.InterfaceC20181013r3
    public final void onBuffering(String str, boolean z) {
        if (Intrinsics.areEqual(str, this.y) && LJJIJL() && LJJIJIL().LJIIJJI(str)) {
            LJFF(z);
        }
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayFailed(String str, MediaError mediaError) {
        if (Intrinsics.areEqual(str, this.y)) {
            C1662670tGA.al1(this.C, mediaError);
            LJII(new MediaErrorException(mediaError, false));
        }
    }

    @Override // X.InterfaceC20181013r3
    public final void onRetryOnError(String str, MediaError mediaError) {
        if (Intrinsics.areEqual(str, this.y)) {
            LJII(new MediaErrorException(mediaError, false));
        }
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayStop(String str, JSONObject jSONObject) {
        if (Intrinsics.areEqual(str, this.y)) {
            C1662030tF8.Zk1(this.B, TuplesKt.to(this.y, Boolean.FALSE));
            this.B.Yk1(false, false);
            C1662030tF8 c1662030tF8 = this.B;
            String value = this.y;
            c1662030tF8.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            c1662030tF8.h.LJI(value);
            LJIILL(false);
        }
    }

    @Override // X.InterfaceC20181013r3
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (Intrinsics.areEqual(str, this.y) && LJJIJL()) {
            LJFF(false);
            C1662030tF8.Zk1(this.B, TuplesKt.to(this.y, Boolean.TRUE));
            C1662670tGA.bl1(this.C, Unit.INSTANCE);
            TimonTransmit.android_view_View_removeCallbacks(this.o, this.D);
            if (this.x > 0.0f) {
                LJJIJIL().seek(this.x);
                this.x = 0.0f;
            }
            if (this.e) {
                LJJIJIL().pause();
            }
            if (this.f) {
                LJJIJIL().stop();
            }
            LJIILL(true);
        }
    }

    @Override // X.InterfaceC20181013r3
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // X.InterfaceC20181013r3
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (Intrinsics.areEqual(str, this.y) && LJJIJL()) {
            LJIILIIL(j);
        }
    }
}
