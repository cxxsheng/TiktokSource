package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.FileContentViewHolder;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731790v3e extends BaseAdapter<Message> {
    public int A;
    public final Fragment x;
    public final int y;
    public final int z;

    public C1731790v3e(ChatContentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = fragment;
        this.y = 1;
        this.z = 2;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size() && ((Message) this.mItems.get(i)).getMsgType() == 150) {
            return this.y;
        }
        return this.z;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        DmtStatusView dmtStatusView;
        View view = null;
        if (viewHolder != null) {
            view = viewHolder.itemView;
        }
        if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null) {
            dmtStatusView.reset();
        }
        super.onBindFooterViewHolder(viewHolder);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.y) {
            FileContentViewHolder fileContentViewHolder = new FileContentViewHolder(parent, this.x);
            fileContentViewHolder.itemView.setTag("talk_back_root_flag");
            return fileContentViewHolder;
        }
        int i2 = C1731780v3d.k;
        Fragment fragment = this.x;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d16d0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1731780v3d c1731780v3d = new C1731780v3d(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c1731780v3d.itemView.setTag("talk_back_root_flag");
        return c1731780v3d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fe A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x031e  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731790v3e.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
