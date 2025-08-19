package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.10pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19406510pQ extends AbsGlobalNitaView {
    public static final int[] a = {R.layout.__res_0x7f0d2ace, R.layout.__res_0x7f0d2b8b, R.layout.__res_0x7f0d2b87, R.layout.__res_0x7f0d2b58, R.layout.__res_0x7f0d2b4e, R.layout.__res_0x7f0d2b8e, R.layout.__res_0x7f0d2b8d, R.layout.__res_0x7f0d2b90, R.layout.__res_0x7f0d2be7, R.layout.__res_0x7f0d2b92, R.layout.__res_0x7f0d2b8c, R.layout.__res_0x7f0d2bd9, R.layout.__res_0x7f0d2b93, R.layout.__res_0x7f0d2b94, R.layout.__res_0x7f0d2b88, C10ZQ.LIZ(), R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2a99};
    public static final int b = 23;
    public static final HashMap<Integer, String> c = MapsKt__MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2ace), "profile_fragment_user_v2"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b8b), "profile_panda_header_layout_v2"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b87), "profile_panda_avatar"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b8e), "profile_panda_link_tag"));

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "ProfileUserPageNitaView";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return a;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return C934170aJA.LIZ;
    }
}
