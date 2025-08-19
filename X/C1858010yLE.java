package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.consult.fragment.IMConsultListFragment;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0yLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858010yLE {
    @JvmStatic
    public static IMConsultListFragment LIZ(HashMap map, String str, int i, String str2, boolean z) {
        IMConsultListFragment iMConsultListFragment = new IMConsultListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_role", i);
        bundle.putBoolean("key_half_mode", z);
        if (C1748690vUu.LIZ(str)) {
            bundle.putString("key_sp_uid", str);
        }
        if (C1748690vUu.LIZ(str2)) {
            bundle.putString("key_sp_sec_uid", str2);
        }
        if (map != null) {
            bundle.putSerializable("log_map", map);
        }
        iMConsultListFragment.setArguments(bundle);
        return iMConsultListFragment;
    }
}
