package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.dialog.LikeReadDetailDialogV3;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateExp;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import java.util.List;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396290FYy extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final String b;
    public final List<IMMember> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == (this.c.size() + 1) - 1) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            int i2 = C396300FYz.a;
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d18ec, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C396300FYz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        int i3 = C396270FYw.c;
        Context context2 = this.a;
        String str = this.b;
        Intrinsics.checkNotNullParameter(context2, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d18eb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C396270FYw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C396270FYw) {
            if (this.c.size() > i) {
                C396270FYw c396270FYw = (C396270FYw) holder;
                IMMember item = this.c.get(i);
                c396270FYw.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                c396270FYw.b = item;
                if (item.getImUser() == null && c396270FYw.a != null) {
                    c396270FYw.h2(item);
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    String str = c396270FYw.a;
                    IMMember iMMember = c396270FYw.b;
                    IMMember iMMember2 = null;
                    if (iMMember == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentIMMember");
                        iMMember = null;
                    }
                    long uid = iMMember.getUid();
                    IMMember iMMember3 = c396270FYw.b;
                    if (iMMember3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentIMMember");
                    } else {
                        iMMember2 = iMMember3;
                    }
                    iMMember2.getSecUid();
                    GroupMemberManager.LJIIIIZZ(uid, new ALambdaS892S0100000_8(c396270FYw, BuildConfig.VERSION_CODE), str, "HasReadUserAdapter");
                    return;
                }
                c396270FYw.h2(item);
                return;
            }
            return;
        }
        if (!(holder instanceof C396300FYz)) {
            return;
        }
        boolean z = true;
        if (!IMSetReadStateExp.LIZ()) {
            z = false;
        }
        if (!z) {
            holder.itemView.setVisibility(8);
            return;
        }
        LikeReadDetailDialogV3.Companion.getClass();
        if (LikeReadDetailDialogV3.loadingReadData != null) {
            holder.itemView.setVisibility(8);
        } else {
            holder.itemView.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C396290FYy(Context context, String str, List<? extends IMMember> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = context;
        this.b = str;
        this.c = data;
    }
}
