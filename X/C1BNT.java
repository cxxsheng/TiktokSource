package X;

import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomePageTabDefaultDataChangeExp;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNT implements C1BOV {
    public static final C1BNT LIZ = new C1BNT();

    @Override // X.C1BOV
    public final void LIZIZ() {
    }

    @Override // X.C1BOV
    public final void LJI() {
    }

    @Override // X.C1BOV
    public final List<C1BNJ> LJ() {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        String str3 = null;
        C1BNJ c1bnj = new C1BNJ(null, null);
        c1bnj.LJIIJJI("homepage_home");
        c1bnj.LJIIIZ(c1bnj.LJFF());
        c1bnj.LJIIJ("首页");
        if (HomePageTabDefaultDataChangeExp.LIZ()) {
            str = "homepage_hot";
        } else {
            str = null;
        }
        c1bnj.LJI(str);
        arrayList.add(c1bnj);
        C1BNJ c1bnj2 = new C1BNJ(null, null);
        String str4 = "homepage_familiar";
        c1bnj2.LJIIJJI("homepage_familiar");
        c1bnj2.LJIIIZ(c1bnj2.LJFF());
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        c1bnj2.LJIIJ(C2208361BOl.LIZLLL("homepage_familiar"));
        if (!HomePageTabDefaultDataChangeExp.LIZ()) {
            str4 = null;
        }
        c1bnj2.LJI(str4);
        arrayList.add(c1bnj2);
        C1BNJ c1bnj3 = new C1BNJ(null, null);
        String str5 = "homepage_publish";
        c1bnj3.LJIIJJI("homepage_publish");
        c1bnj3.LJIIIZ(c1bnj3.LJFF());
        c1bnj3.LJIIJ("相机");
        if (!HomePageTabDefaultDataChangeExp.LIZ()) {
            str5 = null;
        }
        c1bnj3.LJI(str5);
        arrayList.add(c1bnj3);
        C1BNJ c1bnj4 = new C1BNJ(null, null);
        c1bnj4.LJIIJJI("homepage_notification");
        c1bnj4.LJIIIZ(c1bnj4.LJFF());
        c1bnj4.LJIIJ("消息");
        if (HomePageTabDefaultDataChangeExp.LIZ()) {
            str2 = "message";
        } else {
            str2 = null;
        }
        c1bnj4.LJI(str2);
        arrayList.add(c1bnj4);
        C1BNJ c1bnj5 = new C1BNJ(null, null);
        c1bnj5.LJIIJJI("homepage_profile");
        c1bnj5.LJIIIZ(c1bnj5.LJFF());
        c1bnj5.LJIIJ("我");
        if (HomePageTabDefaultDataChangeExp.LIZ()) {
            str3 = "personal_homepage";
        }
        c1bnj5.LJI(str3);
        arrayList.add(c1bnj5);
        return arrayList;
    }

    @Override // X.C1BOV
    public final List<C2208231BNy> LJFF() {
        if (!LargeFontModeService.LIZ().isElderModeEnable()) {
            ArrayList arrayList = new ArrayList();
            C2208231BNy c2208231BNy = new C2208231BNy(false, null, true, null);
            c2208231BNy.LJIIJJI("hot_spot");
            c2208231BNy.LJIIIZ("homepage_pad_hot");
            List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
            c2208231BNy.LJIIJ(C2208361BOl.LIZLLL("homepage_pad_hot"));
            c2208231BNy.LJI("pad_hot");
            arrayList.add(c2208231BNy);
            C2208231BNy c2208231BNy2 = new C2208231BNy(false, null, true, null);
            c2208231BNy2.LJIIJJI("live");
            c2208231BNy2.LJIIIZ("homepage_tablive");
            c2208231BNy2.LJIIJ(C2208361BOl.LIZLLL("homepage_tablive"));
            c2208231BNy2.LJI(C2208361BOl.LIZJ("homepage_tablive"));
            arrayList.add(c2208231BNy2);
            C2208231BNy c2208231BNy3 = new C2208231BNy(false, null, true, null);
            c2208231BNy3.LJIIJJI("medium_video");
            c2208231BNy3.LJIIIZ("homepage_mediumvideo");
            IMLVideoChannelService.LIZ.getClass();
            c2208231BNy3.LJIIJ(C1268960j19.LIZ().LIZIZ());
            c2208231BNy3.LJI("homepage_mediumvideo");
            arrayList.add(c2208231BNy3);
            if (C2401111IsM.LIZIZ.LLLJIL()) {
                C2208231BNy c2208231BNy4 = new C2208231BNy(false, null, true, null);
                c2208231BNy4.LJIIJJI("groupon");
                c2208231BNy4.LJIIIZ("homepage_groupon");
                c2208231BNy4.LJIIJ("团购");
                c2208231BNy4.LJI("homepage_life");
                arrayList.add(c2208231BNy4);
            }
            C2208231BNy c2208231BNy5 = new C2208231BNy(false, null, true, null);
            c2208231BNy5.LJIIJJI("hangout");
            c2208231BNy5.LJIIIZ("homepage_hangout");
            c2208231BNy5.LJIIJ(C2208361BOl.LIZLLL("homepage_hangout"));
            c2208231BNy5.LJI(C2208361BOl.LIZJ("homepage_hangout"));
            arrayList.add(c2208231BNy5);
            C2208231BNy c2208231BNy6 = new C2208231BNy(false, null, true, null);
            c2208231BNy6.LJIIJJI("nearby");
            c2208231BNy6.LJIIIZ("homepage_nearby");
            c2208231BNy6.LJIIJ(C2208361BOl.LIZLLL("homepage_nearby"));
            c2208231BNy6.LJI(C2208361BOl.LIZJ("homepage_nearby"));
            arrayList.add(c2208231BNy6);
            C2208231BNy c2208231BNy7 = new C2208231BNy(false, null, true, null);
            c2208231BNy7.LJIIJJI("follow");
            c2208231BNy7.LJIIIZ("homepage_follow");
            c2208231BNy7.LJIIJ(C2208361BOl.LIZLLL("homepage_follow"));
            c2208231BNy7.LJI(C2208361BOl.LIZJ("homepage_follow"));
            arrayList.add(c2208231BNy7);
            C2208231BNy c2208231BNy8 = new C2208231BNy(false, null, true, null);
            c2208231BNy8.LJIIJJI("mall");
            c2208231BNy8.LJIIIZ("homepage_mall");
            c2208231BNy8.LJIIJ(C2208361BOl.LIZLLL("homepage_mall"));
            c2208231BNy8.LJI(C2208361BOl.LIZJ("homepage_mall"));
            arrayList.add(c2208231BNy8);
            if (HomePageTabDefaultDataChangeExp.LIZ()) {
                C2208231BNy c2208231BNy9 = new C2208231BNy(false, null, true, null);
                c2208231BNy9.LJIIJJI("xtab_container");
                c2208231BNy9.LJIIIZ("homepage_hot_container");
                c2208231BNy9.LJIIJ("推荐");
                c2208231BNy9.LJI("homepage_hot");
                ArrayList arrayList2 = new ArrayList();
                C2208231BNy c2208231BNy10 = new C2208231BNy(false, null, true, null);
                c2208231BNy10.LJIIJJI("recommend");
                c2208231BNy10.LJIIIZ("homepage_hot");
                c2208231BNy10.LJIIJ(C2208361BOl.LIZLLL("homepage_hot"));
                c2208231BNy10.LJI(C2208361BOl.LIZJ("homepage_hot"));
                arrayList2.add(c2208231BNy10);
                c2208231BNy9.LJIILLIIL(new C1BNU(new C1BNV(arrayList2), null, null));
                arrayList.add(c2208231BNy9);
                return arrayList;
            }
            C2208231BNy c2208231BNy11 = new C2208231BNy(false, null, true, null);
            c2208231BNy11.LJIIJJI("recommend");
            c2208231BNy11.LJIIIZ("homepage_hot");
            c2208231BNy11.LJIIJ(C2208361BOl.LIZLLL("homepage_hot"));
            c2208231BNy11.LJI(C2208361BOl.LIZJ("homepage_hot"));
            arrayList.add(c2208231BNy11);
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        C2208231BNy c2208231BNy12 = new C2208231BNy(false, null, true, null);
        c2208231BNy12.LJIIJJI("hot_spot");
        c2208231BNy12.LJIIIZ("homepage_pad_hot");
        List<MultiTabChangeEvent> list2 = C2208361BOl.LIZ;
        c2208231BNy12.LJIIJ(C2208361BOl.LIZLLL("homepage_pad_hot"));
        c2208231BNy12.LJI("pad_hot");
        arrayList3.add(c2208231BNy12);
        C2208231BNy c2208231BNy13 = new C2208231BNy(false, null, true, null);
        c2208231BNy13.LJIIJJI("live");
        c2208231BNy13.LJIIIZ("homepage_tablive");
        c2208231BNy13.LJIIJ(C2208361BOl.LIZLLL("homepage_tablive"));
        c2208231BNy13.LJI(C2208361BOl.LIZJ("homepage_tablive"));
        arrayList3.add(c2208231BNy13);
        C2208231BNy c2208231BNy14 = new C2208231BNy(false, null, true, null);
        c2208231BNy14.LJIIJJI("nearby");
        c2208231BNy14.LJIIIZ("homepage_nearby");
        c2208231BNy14.LJIIJ(C2208361BOl.LIZLLL("homepage_nearby"));
        c2208231BNy14.LJI(C2208361BOl.LIZJ("homepage_nearby"));
        arrayList3.add(c2208231BNy14);
        C2208231BNy c2208231BNy15 = new C2208231BNy(false, null, true, null);
        c2208231BNy15.LJIIJJI("follow");
        c2208231BNy15.LJIIIZ("homepage_follow");
        c2208231BNy15.LJIIJ(C2208361BOl.LIZLLL("homepage_follow"));
        c2208231BNy15.LJI(C2208361BOl.LIZJ("homepage_follow"));
        arrayList3.add(c2208231BNy15);
        C2208231BNy c2208231BNy16 = new C2208231BNy(false, null, true, null);
        c2208231BNy16.LJIIJJI("mall");
        c2208231BNy16.LJIIIZ("homepage_mall");
        c2208231BNy16.LJIIJ(C2208361BOl.LIZLLL("homepage_mall"));
        c2208231BNy16.LJI(C2208361BOl.LIZJ("homepage_mall"));
        arrayList3.add(c2208231BNy16);
        C2208231BNy c2208231BNy17 = new C2208231BNy(false, null, true, null);
        c2208231BNy17.LJIIJJI("recommend");
        c2208231BNy17.LJIIIZ("homepage_hot");
        c2208231BNy17.LJIIJ(C2208361BOl.LIZLLL("homepage_hot"));
        c2208231BNy17.LJI(C2208361BOl.LIZJ("homepage_hot"));
        arrayList3.add(c2208231BNy17);
        return arrayList3;
    }

    @Override // X.C1BOV
    public final String LIZ(String containerTab) {
        Intrinsics.checkNotNullParameter(containerTab, "containerTab");
        return LIZJ(containerTab);
    }

    @Override // X.C1BOV
    public final String LIZJ(String containerTab) {
        Intrinsics.checkNotNullParameter(containerTab, "containerTab");
        String str = "homepage_home";
        if (!Intrinsics.areEqual(containerTab, "root")) {
            str = null;
            if (Intrinsics.areEqual(containerTab, "homepage_home")) {
                for (C2208231BNy c2208231BNy : LJFF()) {
                    if (Intrinsics.areEqual(c2208231BNy.LIZLLL(), "homepage_hot_container")) {
                        if (c2208231BNy != null) {
                            return "homepage_hot_container";
                        }
                        return "homepage_hot";
                    }
                }
                return "homepage_hot";
            }
        }
        return str;
    }
}
