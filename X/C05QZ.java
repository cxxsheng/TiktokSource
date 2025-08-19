package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.response.Action;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentMoreActionDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QZ extends RecyclerView.Adapter<C1391705Qa> {
    public final List<Action> a = new ArrayList();
    public final /* synthetic */ CommentMoreActionDialog b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C05QZ(CommentMoreActionDialog commentMoreActionDialog) {
        this.b = commentMoreActionDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1391705Qa(this.b, PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c7f, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Action action;
        C1391705Qa holder = (C1391705Qa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size() && (action = (Action) CollectionsKt___CollectionsKt.getOrNull(this.a, i)) != null) {
            holder.getClass();
            TextView textView = holder.a;
            if (textView != null) {
                CommentMoreActionDialog commentMoreActionDialog = holder.b;
                textView.setText(action.getTitle());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(commentMoreActionDialog, action, 152));
            }
        }
    }
}
