package X;

import Y.ACListenerS6S0300000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08PE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08PE extends RecyclerView.Adapter<C08PF> {
    public boolean a = true;
    public List<NoticeBusinessTabStruct> b;
    public Function1<? super NoticeBusinessTabStruct, Unit> c;
    public boolean d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<NoticeBusinessTabStruct> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d04fe, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08PF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        NoticeBusinessTabStruct noticeBusinessTabStruct;
        String strLIZIZ;
        C08PF holder = (C08PF) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i == 0 && this.a) {
            z = true;
        } else {
            z = false;
        }
        if (this.e != i && !z) {
            DmtTextView dmtTextView = holder.b;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060198));
            }
        } else {
            DmtTextView dmtTextView2 = holder.b;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f06028b));
            }
        }
        List<NoticeBusinessTabStruct> list = this.b;
        String strLIZIZ2 = null;
        if (list != null) {
            noticeBusinessTabStruct = list.get(i);
        } else {
            noticeBusinessTabStruct = null;
        }
        DmtTextView dmtTextView3 = holder.b;
        if (dmtTextView3 != null) {
            if (noticeBusinessTabStruct != null) {
                strLIZIZ = noticeBusinessTabStruct.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            dmtTextView3.setText(strLIZIZ);
        }
        View view = holder.a;
        if (noticeBusinessTabStruct != null) {
            strLIZIZ2 = noticeBusinessTabStruct.LIZIZ();
        }
        view.setContentDescription(strLIZIZ2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS6S0300000_4(this, noticeBusinessTabStruct, holder, 71));
    }
}
