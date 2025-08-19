package X;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.VideoUtil;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.shopping.anchorv4.dto.business.BottomRightControl;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329570CpE implements PlayListener, InterfaceC329520Cp9, ByteXGenericLifecycleObserver {

    /* renamed from: t, reason: collision with root package name */
    public static final C326900Ckv f1469t = new C326900Ckv();
    public final FrameLayout a;
    public final PlayInfo b;
    public final Lifecycle c;
    public final String d;
    public final C329450Cp2 e;
    public final BottomRightControl f;
    public final InterfaceC323380CfF g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f1470m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public boolean q;
    public C329580CpF r;
    public Float s;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // X.InterfaceC329520Cp9
    public final boolean LIZJ() {
        return this.p;
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJ();
    }

    @Override // X.InterfaceC329520Cp9
    public final void LIZIZ() {
        LJFF().pause();
    }

    public final C15WM LJFF() {
        return (C15WM) this.k.getValue();
    }

    public final RelativeLayout LJI() {
        return (RelativeLayout) this.i.getValue();
    }

    @Override // X.InterfaceC329520Cp9
    public final boolean isPlaying() {
        return LJFF().isPlaying();
    }

    @Override // X.InterfaceC329520Cp9
    public final void LIZ() {
        LJFF().toggleAudio(true);
        this.p = true;
        ((ImageView) this.n.getValue()).setImageResource(R.drawable.__res_0x7f080420);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C329580CpF c329580CpF;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        if (isPlaying() && (c329580CpF = this.r) != null && (interfaceC329490Cp6 = c329580CpF.LIZIZ) != null) {
            interfaceC329490Cp6.LJ(c329580CpF);
        }
        LJFF().pause();
    }

    public final void LJ() {
        if (!this.q) {
            LJFF().LIZLLL(true);
            LJFF().release();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            this.c.removeObserver(this);
            InterfaceC323380CfF interfaceC323380CfF = this.g;
            if (interfaceC323380CfF != null) {
                interfaceC323380CfF.LIZJ();
            }
            this.q = true;
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        PlayListener.DefaultImpls.onPlayCompleted(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        PlayListener.DefaultImpls.onRenderFirstFrame(this, str);
        LJI().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
        ((TextView) this.o.getValue()).setText(VideoUtil.INSTANCE.formatTimeSpan((long) (this.b.getDuration() * (1 - (f / 100.0f)))));
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onResumePlay(this, str);
        ((ImageView) this.f1470m.getValue()).setImageResource(R.drawable.__res_0x7f08041e);
        C329580CpF c329580CpF = this.r;
        if (c329580CpF != null && (interfaceC329490Cp6 = c329580CpF.LIZIZ) != null) {
            interfaceC329490Cp6.LIZ(c329580CpF, true, false);
        }
        Float f = this.s;
        if (f != null) {
            LJFF().seek(f.floatValue());
            this.s = null;
        }
    }

    public final void LIZLLL(boolean z) {
        int i;
        InterfaceC323380CfF interfaceC323380CfF;
        String str;
        this.p = !this.p;
        if (z && (interfaceC323380CfF = this.g) != null) {
            String videoId = this.b.getVideoId();
            if (this.p) {
                str = "mute";
            } else {
                str = "unmute";
            }
            interfaceC323380CfF.LIZIZ(videoId, str);
        }
        C329580CpF c329580CpF = this.r;
        if (c329580CpF != null) {
            c329580CpF.LJIIJ(this.p, z);
        }
        LJFF().toggleAudio(this.p);
        ImageView imageView = (ImageView) this.n.getValue();
        if (this.p) {
            i = R.drawable.__res_0x7f080420;
        } else {
            i = R.drawable.__res_0x7f080421;
        }
        imageView.setImageResource(i);
        LJII(this, false, 3);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        InterfaceC329490Cp6 interfaceC329490Cp6;
        PlayListener.DefaultImpls.onPausePlay(this, str, z);
        ((ImageView) this.f1470m.getValue()).setImageResource(R.drawable.__res_0x7f08041f);
        C329580CpF c329580CpF = this.r;
        if (c329580CpF != null && (interfaceC329490Cp6 = c329580CpF.LIZIZ) != null) {
            interfaceC329490Cp6.LJFF(c329580CpF, true, false);
        }
    }

    public static void LJII(C329570CpE c329570CpE, boolean z, int i) {
        C329450Cp2 c329450Cp2;
        if ((i & 1) != 0) {
            z = false;
        }
        if (!c329570CpE.p) {
            if ((!z && !c329570CpE.LJFF().isPlaying()) || (c329450Cp2 = c329570CpE.e) == null) {
                return;
            }
            c329450Cp2.LIZIZ(c329570CpE);
        }
    }

    public C329570CpE(FrameLayout worldBox, Lifecycle lifecycle, PlayInfo playInfo, C329450Cp2 c329450Cp2, C326490CkG c326490CkG, BottomRightControl bottomRightControl, String str) {
        Intrinsics.checkNotNullParameter(worldBox, "worldBox");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = worldBox;
        this.b = playInfo;
        this.c = lifecycle;
        this.d = str;
        this.e = c329450Cp2;
        this.f = bottomRightControl;
        this.g = c326490CkG;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 202));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 208));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 207));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 205));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 201));
        this.f1470m = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 204));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 203));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 206));
    }
}
