package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194921117s implements ICloseFriendsService {
    public static final C194921117s LIZIZ = new C194921117s();
    public final /* synthetic */ ICloseFriendsService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    @Deprecated(message = "use observeCloseFriendsCompact")
    public final LiveData<List<String>> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final String LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final InterfaceC19383210lf LIZLLL(Fragment fragment, int i, C113G config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LIZLLL(fragment, i, config);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final String LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJFF(String str, Function0 function0, boolean z) {
        this.LIZ.LJFF(str, function0, z);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJI(LifecycleOwner lifecycleOwner, Function1<? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJI(lifecycleOwner, callback);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final Observable LJII(int i, int i2, long j) {
        return this.LIZ.LJII(i, i2, j);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final DialogFragment LJIIIIZZ(FragmentManager fragmentManager, String enterFrom, String str, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIIIIZZ(fragmentManager, enterFrom, str, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIIZ(User user) {
        this.LIZ.LJIIIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIJJI() {
        this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIIL(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return this.LIZ.LJIIL(fragmentManager);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIILJJIL() {
        this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIILL(Context context, String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJIILL(context, str, str2, str3, str4, z);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final DialogFragment LJIILLIIL(FragmentManager fragmentManager, String enterFrom, CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIILLIIL(fragmentManager, enterFrom, closeFriendsInviteDialogConfig, function0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final void LJIIZILJ(FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.LIZ.LJIIZILJ(fm);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsService
    public final boolean isExperimentOn() {
        return this.LIZ.isExperimentOn();
    }

    public C194921117s() {
        ICloseFriendsService iCloseFriendsServiceLJIJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsService.class, false);
        if (serviceFromMap != null) {
            iCloseFriendsServiceLJIJI = (ICloseFriendsService) serviceFromMap;
        } else {
            iCloseFriendsServiceLJIJI = CloseFriendsService.LJIJI();
        }
        this.LIZ = iCloseFriendsServiceLJIJI;
    }
}
