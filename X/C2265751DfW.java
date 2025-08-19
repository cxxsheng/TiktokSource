package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService;
import com.ss.android.ugc.aweme.pad_impl.feed.right_menu.PadBusinessRightMenuServiceImpl;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265751DfW implements IPadBusinessRightMenuOptService {
    public static final C2265751DfW LIZIZ = new C2265751DfW();
    public final /* synthetic */ IPadBusinessRightMenuOptService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final ArrayList<Integer> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final C807250Veq LIZLLL(FragmentActivity fragmentActivity) {
        return this.LIZ.LIZLLL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final float LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final float LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.IPadBusinessRightMenuOptService
    public final void LJI(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, Function1<? super C807250Veq, Unit> adjustUIAction) {
        Intrinsics.checkNotNullParameter(adjustUIAction, "adjustUIAction");
        this.LIZ.LJI(fragmentActivity, lifecycleOwner, adjustUIAction);
    }

    public C2265751DfW() {
        IPadBusinessRightMenuOptService iPadBusinessRightMenuOptServiceLJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadBusinessRightMenuOptService.class, false);
        if (serviceFromMap != null) {
            iPadBusinessRightMenuOptServiceLJII = (IPadBusinessRightMenuOptService) serviceFromMap;
        } else {
            iPadBusinessRightMenuOptServiceLJII = PadBusinessRightMenuServiceImpl.LJII();
        }
        this.LIZ = iPadBusinessRightMenuOptServiceLJII;
    }
}
