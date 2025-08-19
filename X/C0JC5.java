package X;

import android.app.Application;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.subscribe.SubscriptionSettingsActivity;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.AppbrandSwitch;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0JC5, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JC5 extends RecyclerView.Adapter<C0JCC> {
    public final C492230JBy[] a;
    public final /* synthetic */ SubscriptionSettingsActivity b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.length;
    }

    public C0JC5(SubscriptionSettingsActivity subscriptionSettingsActivity, C492230JBy[] c492230JByArr) {
        this.b = subscriptionSettingsActivity;
        this.a = c492230JByArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0JCC(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d258a, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C492190JBu templateMsgInfo;
        C0JCC c0jcc = (C0JCC) viewHolder;
        final C492230JBy c492230JBy = this.a[c0jcc.getAdapterPosition()];
        final String str = c492230JBy.LIZ;
        final String str2 = c492230JBy.LIZIZ;
        if (TextUtils.isEmpty(str2) && (templateMsgInfo = this.b.g.getTemplateMsgInfo(str)) != null) {
            str2 = templateMsgInfo.LIZIZ;
        }
        c0jcc.a.setText(str2);
        c0jcc.b.setChecked(c492230JBy.LIZJ);
        if (i == this.a.length - 1) {
            c0jcc.c.setVisibility(8);
        }
        c0jcc.b.setToggleInterceptor(new AppbrandSwitch.ToggleInterceptor() { // from class: X.0JC9
            @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
            public final boolean intercept() {
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(hostApplication);
                if (!zIsNetworkAvailable) {
                    ToastManager.getGlobalInstance().showToast(hostApplication, this.LIZ.b.getString(R.string.__res_0x7f115af1), 1000L);
                }
                return !zIsNetworkAvailable;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(c0jcc.b, new CompoundButton.OnCheckedChangeListener() { // from class: X.0JC4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("templateId = ");
                sb.append(str);
                sb.append(" onCheckChanged: ");
                sb.append(z);
                int i2 = 0;
                AppBrandLogger.d("SubscriptionSettingsActivity", StringBuilderCache.release(sb));
                C0JC5 c0jc5 = this.d;
                List<C492230JBy> list = c0jc5.b.k;
                String str3 = str;
                c0jc5.getClass();
                while (true) {
                    LinkedList linkedList = (LinkedList) list;
                    if (i2 >= linkedList.size()) {
                        break;
                    }
                    if (TextUtils.equals(((C492230JBy) linkedList.get(i2)).LIZ, str3)) {
                        if (i2 >= 0) {
                            C492230JBy c492230JBy2 = (C492230JBy) ((LinkedList) this.d.b.k).get(i2);
                            boolean z2 = true ^ c492230JBy2.LIZJ;
                            c492230JBy2.LIZJ = z2;
                            if (z2 && c492230JBy.LIZJ) {
                                ((LinkedList) this.d.b.k).remove(i2);
                                return;
                            }
                            return;
                        }
                    } else {
                        i2++;
                    }
                }
                ((LinkedList) this.d.b.k).add(new C492230JBy(str, str2, z));
            }
        });
    }
}
