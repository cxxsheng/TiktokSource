package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2246208kL extends RecyclerView.Adapter<C2246308kM> {
    public final List<C2246508kO> a = new ArrayList();
    public Function1<? super String, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d0efd, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return new C2246308kM(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        C2246308kM holder = (C2246308kM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (((ArrayList) this.a).size() != 0) {
            C2246508kO vo = (C2246508kO) ((ArrayList) this.a).get(i);
            Function1<? super String, Unit> function1 = this.b;
            holder.getClass();
            Intrinsics.checkNotNullParameter(vo, "vo");
            String str = vo.LIZ;
            if (str != null) {
                holder.b.setText(str);
                holder.c.setText(vo.LIZIZ);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getResources(), R.color.__res_0x7f061962);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getResources(), R.color.__res_0x7f061935);
                holder.b.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                holder.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.hbz)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.hb0)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(function1, vo, 1274));
            }
        }
    }
}
