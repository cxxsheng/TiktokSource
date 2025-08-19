package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165710gKc extends AbstractC1018040cUR<List<? extends Object>> {
    public final LifecycleOwner LIZ;
    public InterfaceC1163780gHV LIZIZ;

    public C1165710gKc(SearchIntermediateFragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
    }

    @Override // X.AbstractC1018040cUR
    public final RecyclerView.ViewHolder LIZJ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        List<Word> list = C1186260grl.g;
        InterfaceC1163780gHV interfaceC1163780gHV = this.LIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3048, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1186260grl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1163780gHV);
    }

    @Override // X.AbstractC1018040cUR
    public final boolean LIZ(int i, Object obj) {
        List list;
        List items = (List) obj;
        Intrinsics.checkNotNullParameter(items, "items");
        Object obj2 = items.get(i);
        if (obj2 instanceof List) {
            list = (List) obj2;
        } else {
            list = null;
        }
        if (list == null || CollectionUtils.isEmpty(list) || !(list.get(0) instanceof Word)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1018040cUR
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder, Object items, List payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }
}
