package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342370DNo extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public ECUrlModel b;
    public View.OnClickListener c;
    public C1886380z4z d;
    public final List<ECUrlModel> a = new ArrayList();
    public final ACListenerS40S0100000_2 e = new ACListenerS40S0100000_2(this, 4653);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < ((ArrayList) this.a).size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            int i2 = C342380DNp.d;
            C1886380z4z c1886380z4z = this.d;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d34df, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C342380DNp(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1886380z4z);
        }
        int i3 = C342390DNq.b;
        return C342400DNr.LIZ(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        ECUrlModel eCUrlModel;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C342380DNp) {
            C342380DNp c342380DNp = (C342380DNp) holder;
            ECUrlModel eCUrlModel2 = (ECUrlModel) ((ArrayList) this.a).get(i);
            if (i == 0) {
                eCUrlModel = this.b;
            } else {
                eCUrlModel = null;
            }
            ImageHelper.LIZIZ(c342380DNp.b, eCUrlModel2, c342380DNp.a, null, null, null, null);
            if (eCUrlModel != null && (urlList = eCUrlModel.getUrlList()) != null && (!urlList.isEmpty())) {
                c342380DNp.c.setVisibility(0);
                ImageHelper.LIZIZ(c342380DNp.c, eCUrlModel, c342380DNp.a, null, null, null, null);
            } else {
                c342380DNp.c.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, this.e);
        }
    }
}
