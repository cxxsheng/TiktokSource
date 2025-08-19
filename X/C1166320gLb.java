package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("ec_search_slice_sug_config")
/* renamed from: X.0gLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166320gLb {
    public static final C1166320gLb LIZ = new C1166320gLb();

    @Group(isDefault = true)
    public static final C1166340gLd LIZIZ = new C1166340gLd();

    public static C1166340gLd LIZIZ() {
        C1166340gLd c1166340gLd = (C1166340gLd) SettingsManager.getInstance().getValueSafely("ec_search_slice_sug_config", C1166340gLd.class, LIZIZ);
        if (c1166340gLd == null) {
            return new C1166340gLd();
        }
        return c1166340gLd;
    }

    public static ArrayList LIZ() {
        ArrayList<C1166330gLc> arrayListLIZLLL = LIZIZ().LIZLLL();
        if (arrayListLIZLLL.isEmpty()) {
            C1166330gLc c1166330gLc = new C1166330gLc();
            c1166330gLc.LJI();
            c1166330gLc.LJII();
            c1166330gLc.LJFF();
            c1166330gLc.LJIIIIZZ();
            arrayListLIZLLL.add(c1166330gLc);
        }
        return arrayListLIZLLL;
    }
}
