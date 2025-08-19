package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05KZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05KZ extends RecyclerView.Adapter<C05KY> {
    public List<ECUrlModel> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<ECUrlModel> list = this.a;
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0c94, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C05KY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ECUrlModel eCUrlModel;
        C05KY holder = (C05KY) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<ECUrlModel> list = this.a;
        if (list != null && (eCUrlModel = (ECUrlModel) ((ArrayList) list).get(i)) != null) {
            holder.a.setAspectRatio(eCUrlModel.getWidth() / eCUrlModel.getHeight());
            ECFrescoHelper.bindImage(holder.a, eCUrlModel);
        }
    }
}
