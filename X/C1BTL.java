package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService;
import com.ss.android.ugc.aweme.pad_impl.feed.autoplay.service.PadAutoplayIconServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BTL implements IPadAutoplayIconService {
    public static final C1BTL LIZIZ = new C1BTL();
    public final /* synthetic */ IPadAutoplayIconService LIZ;

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZ(FragmentActivity context, String tabName, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ.LIZ(context, tabName, view);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZIZ(Context context, String enterFrom, String page, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ.LIZIZ(context, enterFrom, page, view);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LIZJ(boolean z) {
        this.LIZ.LIZJ(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJI(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJI(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJII(Fragment fragment, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJII(fragment, view);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final Object LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIIJ(String str, String str2, String str3, boolean z) {
        this.LIZ.LJIIJ(str, str2, str3, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIIL(Context context, Aweme aweme, String enterFrom, String page) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ.LJIIL(context, aweme, enterFrom, page);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final View LJIILIIL(View view, ViewGroup viewGroup) {
        return this.LIZ.LJIILIIL(view, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final void LJIILJJIL(Aweme aweme) {
        this.LIZ.LJIILJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.autoplay.IPadAutoplayIconService
    public final boolean enable(String str) {
        return this.LIZ.enable(str);
    }

    public C1BTL() {
        IPadAutoplayIconService iPadAutoplayIconServiceLJIILL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadAutoplayIconService.class, false);
        if (serviceFromMap != null) {
            iPadAutoplayIconServiceLJIILL = (IPadAutoplayIconService) serviceFromMap;
        } else {
            iPadAutoplayIconServiceLJIILL = PadAutoplayIconServiceImpl.LJIILL();
        }
        this.LIZ = iPadAutoplayIconServiceLJIILL;
    }
}
