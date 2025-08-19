package X;

import Y.ACListenerS18S0200000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08P8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08P8 extends AbstractC1359205Dn<C1739080vFP> {
    public final InterfaceC2155408Pt a;
    public final C1739140vFV b;
    public final List<C1739080vFP> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // X.AbstractC1359205Dn
    public final void setData(List<? extends C1739080vFP> list) {
        if (list == null) {
            return;
        }
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
        notifyDataSetChanged();
    }

    public C08P8(InterfaceC2155408Pt interfaceC2155408Pt, C1739140vFV keyWordCounter) {
        Intrinsics.checkNotNullParameter(keyWordCounter, "keyWordCounter");
        this.a = interfaceC2155408Pt;
        this.b = keyWordCounter;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c0a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08P7(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C08P7 c08p7;
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1739080vFP keyWordItem = (C1739080vFP) ((ArrayList) this.c).get(i);
        C1739140vFV c1739140vFV = this.b;
        c1739140vFV.getClass();
        Intrinsics.checkNotNullParameter(keyWordItem, "keyWordItem");
        if (!c1739140vFV.LIZ.contains(keyWordItem)) {
            c1739140vFV.LIZ.add(keyWordItem);
        }
        if ((holder instanceof C08P7) && (c08p7 = (C08P7) holder) != null) {
            c08p7.b.setText(keyWordItem.LIZ);
            InterfaceC2155408Pt interfaceC2155408Pt = c08p7.a;
            if (interfaceC2155408Pt != null) {
                interfaceC2155408Pt.LIZ(keyWordItem, c08p7.getAdapterPosition() + 1);
            }
            ImageView imageView = c08p7.c;
            if (keyWordItem.LIZIZ == 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08p7.itemView, new ACListenerS18S0200000_4(c08p7, keyWordItem, 182));
        }
    }
}
