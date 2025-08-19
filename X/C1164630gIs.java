package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164630gIs extends ViewModel implements InterfaceC1198180hAz {
    public static final Map<Integer, SearchEnterParam> f = new LinkedHashMap();
    public static String g;
    public SearchEnterParam a;
    public final boolean b = ComplianceServiceProvider.businessService().isGuestMode();
    public Boolean c;
    public boolean d;
    public C1181340gjp e;

    @JvmStatic
    public static final C1164630gIs al1(FragmentActivity fragmentActivity) {
        return C1168140gOX.LJIJI(fragmentActivity);
    }

    @JvmStatic
    public static final SearchEnterParam bl1(FragmentActivity fragmentActivity) {
        return C1168140gOX.LJIJJLI(fragmentActivity);
    }

    @Override // X.InterfaceC1198180hAz
    public final SearchEnterParam na0() {
        return this.a;
    }

    public final boolean Yk1() {
        return C1168140gOX.LJII(this.a);
    }

    public final boolean Zk1() {
        return C1168140gOX.LJIIJJI(this.a);
    }

    public final void dl1() {
        if (g != null) {
            g = "";
        }
    }

    public final void cl1(FragmentActivity fragmentActivity, SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null || fragmentActivity == null) {
            return;
        }
        this.a = searchEnterParam;
        f.put(Integer.valueOf(fragmentActivity.hashCode()), searchEnterParam);
    }
}
