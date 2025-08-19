package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.control.speed.module.FeedLongPressFastSpeedModule;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedLockOrientation;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedModeSource;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedTipsStyle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669410tR2 implements InterfaceC1669460tR7 {
    public static final C1669410tR2 LIZIZ = new C1669410tR2();
    public final /* synthetic */ C1669420tR3 LIZ = C1669420tR3.LIZ;

    @Override // X.InterfaceC1669460tR7
    public final void LIZIZ(FragmentActivity fragmentActivity, String str, LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LIZIZ(fragmentActivity, str, lifecycleOwner, observer);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZJ(Aweme aweme, String str) {
        return this.LIZ.LIZJ(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZLLL(Aweme aweme, String str) {
        return this.LIZ.LIZLLL(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final C1656370t60 LJ(FragmentActivity fragmentActivity, String str) {
        return this.LIZ.LJ(fragmentActivity, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJFF() {
        this.LIZ.getClass();
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJI(FragmentActivity fragmentActivity, String str, C781220Udx c781220Udx, C781220Udx c781220Udx2) {
        this.LIZ.LJI(fragmentActivity, str, c781220Udx, c781220Udx2);
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJII() {
        this.LIZ.getClass();
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIIIIZZ(Context context, String str) {
        return this.LIZ.LJIIIIZZ(context, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final String LJIIIZ(Aweme aweme, String str) {
        return this.LIZ.LJIIIZ(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final String LJIIJ(Aweme aweme, String str) {
        return this.LIZ.LJIIJ(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIIJJI(Aweme aweme, Aweme aweme2, String str) {
        return this.LIZ.LJIIJJI(aweme, aweme2, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final LongPressFastSpeedLockOrientation LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIILIIL(Aweme aweme, String str) {
        return this.LIZ.LJIILIIL(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIILJJIL(VideoItemParams videoItemParams) {
        return this.LIZ.LJIILJJIL(videoItemParams);
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIILL() {
        this.LIZ.getClass();
    }

    @Override // X.InterfaceC1669460tR7
    public final CharSequence LJIIZILJ(Context context, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIZILJ(context, aweme, z);
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIJI(LongPressFastSpeedModeSource source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJIJI(source, z);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIJJ(Aweme aweme, Context context, float f, float f2, String str, String str2, boolean z) {
        return this.LIZ.LJIJJ(aweme, context, f, f2, str, str2, z);
    }

    @Override // X.InterfaceC1669460tR7
    public final LongPressFastSpeedTipsStyle LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZ() {
        this.LIZ.getClass();
        return C1669350tQw.LIZ;
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIILLIIL(String str) {
        this.LIZ.getClass();
        C1658240t91.LIZ = str;
    }

    @Override // X.InterfaceC1669460tR7
    public final FeedLongPressFastSpeedModule LJIJ(View view) {
        this.LIZ.getClass();
        return new FeedLongPressFastSpeedModule(view);
    }
}
