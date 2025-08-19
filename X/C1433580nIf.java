package X;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0nIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433580nIf {
    public static final List<C1433600nIh> LJIIIIZZ;
    public static final List<String> LJIIIZ;
    public final List<C1433600nIh> LIZ;
    public final List<String> LIZIZ;
    public final InterfaceC1435770nMC LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;

    static {
        LinkedList linkedList = new LinkedList();
        LJIIIIZZ = linkedList;
        LinkedList linkedList2 = new LinkedList();
        LJIIIZ = linkedList2;
        linkedList.add(new C1433600nIh("livedigitavatar", Arrays.asList(4, 6)));
        linkedList.add(new C1433600nIh("guestfight", Arrays.asList(1, 2, 3, 4, 5)));
        linkedList.add(new C1433600nIh("teamfight", Arrays.asList(1, 2, 3, 4, 5)));
        linkedList.add(new C1433600nIh("theme_event", Arrays.asList(1, 2, 3, 4, 5)));
        linkedList.add(new C1433600nIh("multi_seat_widget", Arrays.asList(1, 2, 3, 4, 5)));
        linkedList.add(new C1433600nIh("livegame", Collections.singletonList(3)));
        linkedList.add(new C1433600nIh(C1431860nFt.LJI, Collections.singletonList(5)));
        linkedList.add(new C1433600nIh("beauty", Arrays.asList(1, 2, 3)));
        linkedList.add(new C1433600nIh("magicGestureActivity", Arrays.asList(1, 2, 3, 4, 5)));
        String str = C1431860nFt.LJIIIIZZ;
        linkedList.add(new C1433600nIh(str, Arrays.asList(1, 2, 3, 6)));
        String str2 = C1431860nFt.LJIIJ;
        linkedList.add(new C1433600nIh(str2, Arrays.asList(1, 2, 3, 6)));
        linkedList.add(new C1433600nIh("effect_gift", Arrays.asList(1, 3, 5, 6)));
        linkedList.add(new C1433600nIh("effect_gift_special", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("effect_gift_top_effect", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("effect_interact_gift", Arrays.asList(1, 3, 5, 6)));
        linkedList.add(new C1433600nIh("livetakepagegame", Collections.singletonList(3)));
        linkedList.add(new C1433600nIh("livemoneygame", Collections.singletonList(3)));
        linkedList.add(new C1433600nIh(C1431860nFt.LIZIZ, Arrays.asList(2, 4)));
        linkedList.add(new C1433600nIh(C1431860nFt.LIZJ, Collections.singletonList(2)));
        linkedList.add(new C1433600nIh(C1431860nFt.LJII, Collections.singletonList(2)));
        linkedList.add(new C1433600nIh("livebody", Arrays.asList(1, 2, 3)));
        String str3 = C1431860nFt.LIZ;
        linkedList.add(new C1433600nIh(str3, Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh(C1431860nFt.LIZLLL, Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("effect_interact_gift_special", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("effect_interact_gift_pk_env", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("effect_atmosphere", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("live_adjustment", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList.add(new C1433600nIh("live_camera_move", Collections.singletonList(2)));
        linkedList.add(new C1433600nIh("zongyiyouxi", Arrays.asList(1, 2, 3, 4, 5, 6)));
        linkedList2.add(str);
        linkedList2.add(str2);
        linkedList2.add("live_adjustment");
        linkedList2.add("live_camera_move");
        linkedList2.add(str3);
    }

    public C1433580nIf(C1433350nII c1433350nII) {
        this.LIZJ = c1433350nII.LIZJ;
        List<String> list = c1433350nII.LIZ;
        this.LIZIZ = list == null ? Collections.emptyList() : list;
        List<String> list2 = c1433350nII.LIZIZ;
        this.LIZLLL = list2 == null ? Collections.emptyList() : list2;
        this.LIZ = LJIIIIZZ;
        this.LJ = LJIIIZ;
        this.LJFF = c1433350nII.LIZLLL;
        this.LJI = c1433350nII.LJ;
        this.LJII = c1433350nII.LJFF;
    }
}
