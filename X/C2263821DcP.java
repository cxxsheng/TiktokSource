package X;

import android.app.Activity;
import android.content.Context;
import android.text.style.ReplacementSpan;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.RankingInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService;
import com.ss.android.ugc.aweme.profile.service.ProfileDependentComponentImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263821DcP implements IProfileDependentComponentService {
    public static final C2263821DcP LIZIZ = new C2263821DcP();
    public final /* synthetic */ IProfileDependentComponentService LIZ = ProfileDependentComponentImpl.LJIJ();

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function1<Boolean, Unit> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2264051Dcm LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZJ(boolean z) {
        this.LIZ.LIZJ(z);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC2261831DYc LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Object LJII(String url, Class cls, C1292900jdl headers, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return this.LIZ.LJII(url, cls, headers, z, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final RecyclerView LJIIIIZZ(RecyclerView recyclerView, InterfaceC1017920cUF onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        return this.LIZ.LJIIIIZZ(recyclerView, onHasMoreListener);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final String LJIIIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return this.LIZ.LJIIIZ(string);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIIJJI(String str) {
        return this.LIZ.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIIL(Context context, User user) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LJIIL(context, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final ReplacementSpan LJIILIIL(RankingInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return this.LIZ.LJIILIIL(info);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Function5<Activity, Fragment, Integer, String, String, Unit> LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final boolean LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final void LJIILLIIL(AwemeRawAd awemeRawAd) {
        this.LIZ.LJIILLIIL(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final Postprocessor LJIIZILJ(float f) {
        return this.LIZ.LJIIZILJ(f);
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileDependentComponentService
    public final InterfaceC540780L2r bridgeService() {
        return this.LIZ.bridgeService();
    }
}
