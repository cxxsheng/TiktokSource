package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.debugtool.VisitDetailFragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0B4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286470B4o {
    public static void LIZ(FragmentManager fragmentManager, JSONObject json) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(json, "json");
        VisitDetailFragment visitDetailFragment = new VisitDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("record_detail_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
        visitDetailFragment.setArguments(bundle);
        visitDetailFragment.show(fragmentManager, VisitDetailFragment.class.getName());
    }
}
