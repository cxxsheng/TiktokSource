package X;

import Y.ACListenerS11S0201000_19;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ux1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793040Ux1 extends RecyclerView.Adapter<C783710Uhy> {
    public final Context a;
    public final Aweme b;
    public final List<C793050Ux2> c;
    public final Map<String, String> d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C793040Ux1(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = aweme;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d096e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C783710Uhy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int dp;
        C783710Uhy holder = (C783710Uhy) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C793050Ux2 data = (C793050Ux2) ((ArrayList) this.c).get(i);
        int itemCount = getItemCount();
        ACListenerS11S0201000_19 aCListenerS11S0201000_19 = new ACListenerS11S0201000_19(this, i, data, 0);
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LJ) {
            holder.b.setImageResource(data.LIZ);
        } else {
            holder.b.setImageResource(data.LIZIZ);
        }
        holder.c.setText(data.LIZJ);
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i == itemCount - 1) {
                dp = DimensUtilKt.getDp(0);
            } else {
                dp = DimensUtilKt.getDp(14);
            }
            marginLayoutParams.setMarginEnd(dp);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, aCListenerS11S0201000_19);
    }
}
