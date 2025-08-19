package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.vision.result.v1.ext.ECSearchListExtAutoPlay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0YzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896510YzW {
    public final List<InterfaceC896520YzX> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new ECSearchListExtAutoPlay());

    public final void LIZ(Fragment fragment, ECSearchRecyclerView eCSearchRecyclerView, C891160Yqt c891160Yqt) {
        List<InterfaceC896520YzX> list = this.LIZ;
        if (list != null) {
            for (InterfaceC896520YzX interfaceC896520YzX : list) {
                if (interfaceC896520YzX.enable()) {
                    interfaceC896520YzX.LIZ(fragment, eCSearchRecyclerView, c891160Yqt);
                }
            }
        }
    }
}
