package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721850unc implements InterfaceC1721950unm {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Float LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final List<Map<String, String>> LJIJJLI;
    public final Map<String, String> LJIL;
    public final Map<String, String> LJJ;
    public final ActionbarButtonConf LJJI;

    public C1721850unc() {
        throw null;
    }

    public final List<Map<String, String>> LIZ(int i) {
        String str;
        List<Map<String, String>> list = this.LJIJJLI;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Map map = (Map) obj;
            if (map != null) {
                str = (String) map.get("display_scene");
            } else {
                str = null;
            }
            if (i == C522410KUa.LIZIZ(0, str)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }

    public C1721850unc(Integer num, String str, String str2, Float f, String str3, Integer num2, Integer num3, String str4, String str5, String str6, String str7, String str8, Integer num4, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, List list, Map map, Map map2, ActionbarButtonConf originButtonConfig, int i) {
        String str17 = str2;
        String str18 = str9;
        Integer num5 = num4;
        String str19 = str8;
        String str20 = str7;
        String str21 = str6;
        String str22 = str5;
        String str23 = str4;
        Integer num6 = num3;
        Integer num7 = num2;
        String str24 = str3;
        Float f2 = f;
        Map map3 = map2;
        Map map4 = map;
        List list2 = list;
        String str25 = str16;
        String str26 = str15;
        String str27 = str14;
        String str28 = str13;
        String str29 = str12;
        String str30 = str11;
        String str31 = str10;
        String str32 = (i & 2) != 0 ? null : str;
        str17 = (i & 4) != 0 ? null : str17;
        f2 = (i & 8) != 0 ? null : f2;
        str24 = (i & 16) != 0 ? null : str24;
        num7 = (i & 32) != 0 ? null : num7;
        num6 = (i & 64) != 0 ? null : num6;
        str23 = (i & 256) != 0 ? null : str23;
        str22 = (i & 512) != 0 ? null : str22;
        str21 = (i & 1024) != 0 ? null : str21;
        str20 = (i & 2048) != 0 ? null : str20;
        str19 = (i & 4096) != 0 ? null : str19;
        num5 = (i & 8192) != 0 ? null : num5;
        str18 = (i & 16384) != 0 ? null : str18;
        str31 = (32768 & i) != 0 ? null : str31;
        str30 = (65536 & i) != 0 ? null : str30;
        str29 = (131072 & i) != 0 ? null : str29;
        str28 = (262144 & i) != 0 ? null : str28;
        str27 = (524288 & i) != 0 ? null : str27;
        str26 = (1048576 & i) != 0 ? null : str26;
        str25 = (2097152 & i) != 0 ? null : str25;
        list2 = (4194304 & i) != 0 ? null : list2;
        map4 = (8388608 & i) != 0 ? null : map4;
        map3 = (i & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0 ? null : map3;
        Intrinsics.checkNotNullParameter(originButtonConfig, "originButtonConfig");
        this.LIZ = num;
        this.LIZIZ = str32;
        this.LIZJ = str17;
        this.LIZLLL = f2;
        this.LJ = str24;
        this.LJFF = num7;
        this.LJI = num6;
        this.LJII = str23;
        this.LJIIIIZZ = str22;
        this.LJIIIZ = str21;
        this.LJIIJ = str20;
        this.LJIIJJI = str19;
        this.LJIIL = num5;
        this.LJIILIIL = str18;
        this.LJIILJJIL = str31;
        this.LJIILL = str30;
        this.LJIILLIIL = str29;
        this.LJIIZILJ = str28;
        this.LJIJ = str27;
        this.LJIJI = str26;
        this.LJIJJ = str25;
        this.LJIJJLI = list2;
        this.LJIL = map4;
        this.LJJ = map3;
        this.LJJI = originButtonConfig;
    }
}
