package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeOptimizeConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FUB extends RecyclerView.Adapter<C0FUC> {
    public final List<Subcategory> a;
    public final C0FUP b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C0FUB(List<Subcategory> data, C0FUP panelPresenter) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(panelPresenter, "panelPresenter");
        this.a = data;
        this.b = panelPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1545, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C0FUC c0fuc = new C0FUC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (!this.b.LIZIZ.LIZLLL) {
            View view = c0fuc.a;
            if (view != null) {
                view.setBackgroundResource(R.color.LineReverse2);
            }
            DuxTextView duxTextView = c0fuc.b;
            if (duxTextView != null) {
                C395020FUb.LIZ.getClass();
                C395020FUb.LIZ(duxTextView);
            }
        }
        return c0fuc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DuxSwitch duxSwitch;
        List<SubscribeChannel> channelList;
        C0FUC holder = (C0FUC) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Subcategory subcategory = this.a.get(i);
        DuxTextView duxTextView = holder.b;
        if (duxTextView != null) {
            duxTextView.setText(subcategory.getName());
        }
        if (this.b.LIZIZ.LIZLLL) {
            duxSwitch = holder.c;
        } else {
            duxSwitch = holder.d;
        }
        if (duxSwitch != null) {
            boolean zLIZJ = C394760FTb.LIZJ(subcategory);
            ViewExtensionsKt.LJIIIIZZ(duxSwitch);
            duxSwitch.setEnabled(true);
            duxSwitch.setClickable(true);
            duxSwitch.setChecked(zLIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0FUA
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SubscribeStatus subscribeStatus;
                    if (z) {
                        subscribeStatus = SubscribeStatus.SUB;
                    } else {
                        subscribeStatus = SubscribeStatus.UN_SUB;
                    }
                    List<SubscribeChannel> channelList2 = subcategory.getChannelList();
                    if (channelList2 != null) {
                        Iterator<T> it = channelList2.iterator();
                        while (it.hasNext()) {
                            ((SubscribeChannel) it.next()).setSubStatus(subscribeStatus.getValue());
                        }
                    }
                    ((LiveData) this.b.LIZ.LIZJ().a.getValue()).setValue(Boolean.TRUE);
                }
            });
            if (((C0ERO) CommonSubscribeOptimizeConfig.LIZIZ.getValue()).LIZ() && !zLIZJ && (channelList = subcategory.getChannelList()) != null) {
                if ((channelList instanceof Collection) && channelList.isEmpty()) {
                    return;
                }
                Iterator<T> it = channelList.iterator();
                while (it.hasNext()) {
                    if (C394760FTb.LJ(Integer.valueOf(((SubscribeChannel) it.next()).getDefaultShowStatus()))) {
                        duxSwitch.setChecked(true);
                        return;
                    }
                }
            }
        }
    }
}
