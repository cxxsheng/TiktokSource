package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideViewManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854580XXp implements InterfaceC854400XWx {
    public final /* synthetic */ MPFHomeControllerGuideComponent LIZ;
    public final /* synthetic */ String LIZIZ = "click";

    public C854580XXp(MPFHomeControllerGuideComponent mPFHomeControllerGuideComponent) {
        this.LIZ = mPFHomeControllerGuideComponent;
    }

    @Override // X.InterfaceC854400XWx
    public final void onResult(boolean z) {
        View tabView;
        boolean z2;
        List<C854560XXn> listLIZLLL;
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        C854590XXq c854590XXqLIZ;
        C854590XXq c854590XXqLIZ2;
        C1AS3 c1as3 = C1AS3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkHasController ");
        sb.append(z);
        c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
        if (z) {
            TabPopGuideViewManager tabPopGuideViewManager = this.LIZ.b;
            boolean z3 = true;
            if (tabPopGuideViewManager != null && tabPopGuideViewManager.LJFF()) {
                return;
            }
            if (this.LIZ.b == null) {
                HomePageControllerSetting.LIZ.getClass();
                C854550XXm c854550XXmLIZ = HomePageControllerSetting.LIZ().LIZ();
                if (c854550XXmLIZ != null && c854550XXmLIZ.LJ()) {
                    Intrinsics.checkNotNull(c854550XXmLIZ);
                    C854540XXl c854540XXlLIZJ = c854550XXmLIZ.LIZJ();
                    if (c854540XXlLIZJ == null) {
                        c1as3.LIZ("MPFHomeControllerGuide", "guideTips config null.");
                        return;
                    }
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView("homepage_home")) != null) {
                        this.LIZ.b = new TabPopGuideViewManager(this.LIZ.getActivity(), tabView, this.LIZ.d);
                        TabPopGuideViewManager tabPopGuideViewManager2 = this.LIZ.b;
                        Intrinsics.checkNotNull(tabPopGuideViewManager2);
                        long jLIZ = c854540XXlLIZJ.LIZ();
                        if (c854540XXlLIZJ.LIZJ() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C405040Fnf c405040Fnf = new C405040Fnf(jLIZ, z2);
                        MPFHomeControllerGuideComponent mPFHomeControllerGuideComponent = this.LIZ;
                        C854550XXm c854550XXmLIZ2 = HomePageControllerSetting.LIZ().LIZ();
                        if (c854550XXmLIZ2 != null) {
                            listLIZLLL = c854550XXmLIZ2.LIZLLL();
                        } else {
                            listLIZLLL = null;
                        }
                        mPFHomeControllerGuideComponent.getClass();
                        ArrayList arrayList = new ArrayList();
                        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                            for (C854560XXn c854560XXn : listLIZLLL) {
                                if (Intrinsics.areEqual(c854560XXn.LIZ(), "channel_switch_button")) {
                                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                                    FragmentActivity activity = mPFHomeControllerGuideComponent.getActivity();
                                    c788130Up6.getClass();
                                    InterfaceC854610XXs interfaceC854610XXs = (InterfaceC854610XXs) C788130Up6.LJFF(InterfaceC854610XXs.class, activity);
                                    if (interfaceC854610XXs == null || interfaceC854610XXs.qW() != z3) {
                                        C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "no square tab.");
                                    }
                                }
                                C854600XXr c854600XXr = new C854600XXr();
                                c854600XXr.LIZ = c854560XXn.LIZ();
                                C854570XXo c854570XXoLIZIZ = c854560XXn.LIZIZ();
                                if (c854570XXoLIZIZ != null) {
                                    strLIZIZ = c854570XXoLIZIZ.LIZIZ();
                                } else {
                                    strLIZIZ = null;
                                }
                                c854600XXr.LIZIZ = strLIZIZ;
                                C854570XXo c854570XXoLIZIZ2 = c854560XXn.LIZIZ();
                                if (c854570XXoLIZIZ2 != null && (c854590XXqLIZ2 = c854570XXoLIZIZ2.LIZ()) != null) {
                                    strLIZ = c854590XXqLIZ2.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                c854600XXr.LIZJ = strLIZ;
                                C854570XXo c854570XXoLIZIZ3 = c854560XXn.LIZIZ();
                                if (c854570XXoLIZIZ3 != null && (c854590XXqLIZ = c854570XXoLIZIZ3.LIZ()) != null) {
                                    strLIZIZ2 = c854590XXqLIZ.LIZIZ();
                                } else {
                                    strLIZIZ2 = null;
                                }
                                c854600XXr.LIZLLL = strLIZIZ2;
                                String str = c854600XXr.LIZ;
                                if (Intrinsics.areEqual(str, "convenient_settings")) {
                                    c854600XXr.LJ = R.drawable.__res_0x7f08249a;
                                    c854600XXr.LJFF = R.drawable.__res_0x7f08249b;
                                } else if (Intrinsics.areEqual(str, "channel_switch_button")) {
                                    c854600XXr.LJ = R.drawable.__res_0x7f082498;
                                    c854600XXr.LJFF = R.drawable.__res_0x7f082499;
                                }
                                arrayList.add(new C0XY0(c854600XXr.LIZ, c854600XXr.LIZIZ, c854600XXr.LIZJ, c854600XXr.LIZLLL, c854600XXr.LJ, c854600XXr.LJFF));
                                z3 = true;
                            }
                        }
                        tabPopGuideViewManager2.LJI(c405040Fnf, arrayList);
                    } else {
                        c1as3.LIZ("MPFHomeControllerGuide", "get anchor view null.");
                        return;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("guideTips data invalid. ");
                    sb2.append(c854550XXmLIZ);
                    c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb2));
                    return;
                }
            }
            TabPopGuideViewManager tabPopGuideViewManager3 = this.LIZ.b;
            Intrinsics.checkNotNull(tabPopGuideViewManager3);
            tabPopGuideViewManager3.LJII(this.LIZIZ);
        }
    }
}
