package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359791HIw implements InterfaceC2359801HIx {
    public static final C2359791HIw LIZJ = new C2359791HIw();
    public final /* synthetic */ InterfaceC2359801HIx LIZIZ = C1IUN.LIZJ.j();

    @Override // X.InterfaceC2359801HIx
    public final void LIZ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LIZ(context, params);
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJM LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC2359801HIx
    public final void LIZJ(BottomBarConfig bottomBarConfig) {
        this.LIZIZ.LIZJ(bottomBarConfig);
    }

    @Override // X.InterfaceC2359801HIx
    public final PublishCallback LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC2359801HIx
    public final String LJ() {
        return this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJL LJFF(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZIZ.LJFF(activity);
    }

    @Override // X.InterfaceC2359801HIx
    public final InterfaceC2359831HJa LJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZIZ.LJI(activity);
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJW LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZIZ.LJII(fragment);
    }

    @Override // X.InterfaceC2359801HIx
    public final SearchTagConfig LJIIIIZZ(C1344930kzg params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZIZ.LJIIIIZZ(params);
    }

    @Override // X.InterfaceC2359801HIx
    public final InterfaceC2248008kd LJIIIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZIZ.LJIIIZ(activity);
    }

    @Override // X.InterfaceC2359801HIx
    public final void LJIIJ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.LJIIJ(context, params);
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIIJJI(FragmentActivity fragmentActivity) {
        return this.LIZIZ.LJIIJJI(fragmentActivity);
    }

    @Override // X.InterfaceC2359801HIx
    public final Object LJIIL(Aweme aweme, Integer num, Boolean bool, Integer num2, SearchCardUiInfo searchCardUiInfo, Data data) {
        return this.LIZIZ.LJIIL(aweme, num, bool, num2, searchCardUiInfo, data);
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIILIIL(FragmentActivity fragmentActivity) {
        return this.LIZIZ.LJIILIIL(fragmentActivity);
    }

    @Override // X.InterfaceC2359801HIx
    public final C1HJ6 LJIILJJIL() {
        return this.LIZIZ.LJIILJJIL();
    }

    @Override // X.InterfaceC2359801HIx
    public final boolean LJIILL(Context context) {
        return this.LIZIZ.LJIILL(context);
    }
}
