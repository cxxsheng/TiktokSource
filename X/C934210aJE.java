package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934210aJE extends AbsGlobalNitaView {
    public final ArrayList<Integer> a;

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "dynamic_nita_view_tag";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return CollectionsKt___CollectionsKt.toIntArray(this.a);
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return C1BGI.LIZ(C934170aJA.LIZ);
    }

    public C934210aJE(ArrayList<Integer> layoutList) {
        Intrinsics.checkNotNullParameter(layoutList, "layoutList");
        this.a = layoutList;
    }
}
