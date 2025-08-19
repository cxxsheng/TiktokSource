package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.PadProfileSplitServiceImpl;

/* renamed from: X.1DWW, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWW implements IPadProfileSplitService {
    public static final C1DWW LIZIZ = new C1DWW();
    public final /* synthetic */ IPadProfileSplitService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final int LIZIZ(Fragment fragment) {
        return this.LIZ.LIZIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LIZLLL(Fragment fragment) {
        return this.LIZ.LIZLLL(fragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJI(Activity activity) {
        return this.LIZ.LJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.profile_split.IPadProfileSplitService
    public final boolean LJII(FragmentActivity fragmentActivity, Aweme aweme) {
        return this.LIZ.LJII(fragmentActivity, aweme);
    }

    public C1DWW() {
        IPadProfileSplitService iPadProfileSplitServiceLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadProfileSplitService.class, false);
        if (serviceFromMap != null) {
            iPadProfileSplitServiceLJIIIIZZ = (IPadProfileSplitService) serviceFromMap;
        } else {
            iPadProfileSplitServiceLJIIIIZZ = PadProfileSplitServiceImpl.LJIIIIZZ();
        }
        this.LIZ = iPadProfileSplitServiceLJIIIIZZ;
    }
}
