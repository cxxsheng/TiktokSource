package X;

import com.ss.android.ugc.aweme.dpf.scenario.SearchBlockOtherPageNitaViewTag;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276770jDk extends AbstractC1268480j0N implements InterfaceC1170510gSM {
    public final String a = "SearchScenario";

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJI() {
        LJJJI(new ArrayList());
        LJJJIL().LJ("on_search_result_create", null);
        onEvent(this.a, 0, "onSearchResultCreate", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJIL() {
        onEvent(this.a, 0, "onSearchIntermediateCreate", null);
        LJJJIL().LJ("on_search_intermediate_create", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        if (SearchBlockOtherPageNitaViewTag.LIZ()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LJ = true;
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        LJJJI(arrayList);
        LJJJIL().LJ("on_search_activity_destroyed", null);
        onEvent(this.a, 0, "onSearchActivityDestroyed", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJJIJIL() {
        ArrayList arrayList = new ArrayList();
        if (SearchBlockOtherPageNitaViewTag.LIZ()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LIZIZ.add("biz_live");
            c1276790jDm.LIZIZ.add("biz_comment");
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        LJJJI(arrayList);
        onEvent(this.a, 0, "onSearchActivityStopped", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJJIJIIJIL() {
        ArrayList arrayList = new ArrayList();
        if (SearchBlockOtherPageNitaViewTag.LIZ()) {
            C1276790jDm c1276790jDm = new C1276790jDm();
            c1276790jDm.LIZ("biz_im");
            c1276790jDm.LIZ("biz_live");
            c1276790jDm.LIZ("biz_comment");
            c1276790jDm.LIZ("biz_nearby");
            arrayList.add(new C1276780jDl(c1276790jDm));
        }
        LJJJI(arrayList);
        onEvent(this.a, 0, "onSearchLaunch", null);
        LJJJIL().LJ("on_search_launch", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJIILLIIL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        onEvent(this.a, 0, "onSearchFluencyMonitorStop", null);
        LJJJIL().LJ("on_search_slide_stop", null);
    }

    @Override // X.InterfaceC1170510gSM
    public final void LJJIIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        onEvent(this.a, 0, "onSearchFluencyMonitorStart", null);
        LJJJIL().LJ("on_search_slide_start", null);
    }
}
