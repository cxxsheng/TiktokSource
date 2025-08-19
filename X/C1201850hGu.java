package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;

/* renamed from: X.0hGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201850hGu extends ViewModel {
    public static final C1201850hGu a = new C1201850hGu();
    public static final NextLiveData<Boolean> b = new NextLiveData<>(Boolean.valueOf(Zk1()));
    public static final NextLiveData<Integer> c = new NextLiveData<>(Integer.valueOf(Yk1()));

    public static int al1() {
        Integer value = c.getValue();
        if (value != null) {
            return value.intValue();
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        return SearchAiDeepThinkConfigSettings.LIZ().LJ();
    }

    public static boolean bl1() {
        Boolean value = b.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        return SearchAiDeepThinkConfigSettings.LIZ().LIZ();
    }

    public static int Yk1() {
        Integer numValueOf;
        int i = C1202130hHM.LIZIZ().getInt("deep_think_mode_type", -99);
        if (i != -99 && (numValueOf = Integer.valueOf(i)) != null) {
            return numValueOf.intValue();
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        return SearchAiDeepThinkConfigSettings.LIZ().LJ();
    }

    public static boolean Zk1() {
        Boolean boolValueOf;
        String string = C1202130hHM.LIZIZ().getString("is_deep_think_selected", null);
        if (string != null && (boolValueOf = Boolean.valueOf(Boolean.parseBoolean(string))) != null) {
            return boolValueOf.booleanValue();
        }
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        return SearchAiDeepThinkConfigSettings.LIZ().LIZ();
    }

    public static void cl1(Integer num, boolean z) {
        if (num != null) {
            num.intValue();
            c.setValue(num);
            if (z) {
                C1202130hHM.LIZIZ().storeInt("deep_think_mode_type", num.intValue());
            }
        }
    }

    public static void dl1(boolean z, boolean z2) {
        b.setValue(Boolean.valueOf(z));
        if (z2) {
            C1202130hHM.LIZIZ().storeString("is_deep_think_selected", String.valueOf(z));
        }
    }
}
