package X;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;

/* renamed from: X.0367, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0367 implements HpSpecactDecoupleApi {
    public static final AnonymousClass0367 LIZIZ = new AnonymousClass0367();
    public final /* synthetic */ HpSpecactDecoupleApi LIZ;

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final BaseComponent<ViewModel> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final BaseComponent<ViewModel> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final void LJ(Fragment fragment) {
        this.LIZ.LJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleApi
    public final void LJFF(FrameLayout frameLayout, Fragment fragment) {
        this.LIZ.LJFF(frameLayout, fragment);
    }

    public AnonymousClass0367() {
        HpSpecactDecoupleApi hpSpecactDecoupleApiLJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(HpSpecactDecoupleApi.class, false);
        if (serviceFromMap != null) {
            hpSpecactDecoupleApiLJI = (HpSpecactDecoupleApi) serviceFromMap;
        } else {
            hpSpecactDecoupleApiLJI = HpSpecactDecoupleImpl.LJI();
        }
        this.LIZ = hpSpecactDecoupleApiLJI;
    }
}
