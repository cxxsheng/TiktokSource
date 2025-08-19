package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService;
import com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851220XKr implements ISideBarNoticeService {
    public static final C851220XKr LIZIZ = new C851220XKr();
    public final /* synthetic */ ISideBarNoticeService LIZ;

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final List<Integer> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJII() {
        this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIIIIZZ(int[] currentFormArray) {
        Intrinsics.checkNotNullParameter(currentFormArray, "currentFormArray");
        this.LIZ.LJIIIIZZ(currentFormArray);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIIJ(int i) {
        this.LIZ.LJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIIJJI(Context context, int i, String title, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ.LJIIJJI(context, i, title, str);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final Pair<Integer, Integer> LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIILIIL() {
        this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final View LJIILL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return this.LIZ.LJIILL(container);
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final Pair<Integer, Integer> LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final int LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJIJJ() {
        this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.notice.api.ISideBarNoticeService
    public final void LJJ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.LJJ(map);
    }

    public C851220XKr() {
        ISideBarNoticeService iSideBarNoticeServiceLJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISideBarNoticeService.class, false);
        if (serviceFromMap != null) {
            iSideBarNoticeServiceLJJI = (ISideBarNoticeService) serviceFromMap;
        } else {
            iSideBarNoticeServiceLJJI = SideBarNoticeServiceImpl.LJJI();
        }
        this.LIZ = iSideBarNoticeServiceLJJI;
    }
}
