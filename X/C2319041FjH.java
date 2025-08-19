package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.FamiliarCloseFriendsServiceImpl;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319041FjH implements IFamiliarCloseFriendsService {
    public static final C2319041FjH LIZIZ = new C2319041FjH();
    public final /* synthetic */ IFamiliarCloseFriendsService LIZ = FamiliarCloseFriendsServiceImpl.LJIJ();

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final String LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LIZ(context, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LIZJ(Context context, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LIZJ(context, bundle, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Map<String, Long> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final LegoTask LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJFF(Context context, MomentPageEnterParamsBuilder enterParams, Integer num, Bundle bundle) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.LIZ.LJFF(context, enterParams, num, bundle);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final String LJI(Aweme aweme) {
        return this.LIZ.LJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJII(Aweme aweme) {
        return this.LIZ.LJII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIIIIZZ(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Aweme LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final Aweme LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.LJIIL(fragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIILIIL(Fragment fragment, Function3 onChangeAction) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onChangeAction, "onChangeAction");
        this.LIZ.LJIILIIL(fragment, onChangeAction);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIILL(Bundle bundle, Aweme aweme) {
        return this.LIZ.LJIILL(bundle, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final void LJIILLIIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJIILLIIL(context);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService
    public final boolean LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }
}
