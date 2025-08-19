package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.10pR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19406610pR extends AbsGlobalNitaView {
    public static final int[] a = {R.layout.__res_0x7f0d2ab6, R.layout.__res_0x7f0d2b8b, R.layout.__res_0x7f0d2b87, R.layout.__res_0x7f0d2b58, R.layout.__res_0x7f0d2b4e, R.layout.__res_0x7f0d2b8e, R.layout.__res_0x7f0d2b8d, R.layout.__res_0x7f0d2b8f, R.layout.__res_0x7f0d2b92, R.layout.__res_0x7f0d2b8c, R.layout.__res_0x7f0d2bd9, R.layout.__res_0x7f0d2b93, R.layout.__res_0x7f0d2b95, R.layout.__res_0x7f0d2a73, R.layout.__res_0x7f0d2b88, R.layout.__res_0x7f0d2b33, R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b30, R.layout.__res_0x7f0d2b54, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2b55, R.layout.__res_0x7f0d2a99};
    public static final int b = 27;
    public static final HashMap<Integer, String> c = MapsKt__MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2ab6), "profile_fragment_my_v2"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b8b), "profile_panda_header_layout_v2"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b87), "profile_panda_avatar"), TuplesKt.to(Integer.valueOf(R.layout.__res_0x7f0d2b8e), "profile_panda_link_tag"));

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "ProfileMyPageNitaView";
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
