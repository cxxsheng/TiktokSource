package X;

import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.commentv3.view.SheetPanelDialog;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826770WOq extends RecyclerView.Adapter<C826760WOp> {
    public final List<Map<String, Object>> a = new ArrayList();
    public final /* synthetic */ SheetPanelDialog b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C826770WOq(SheetPanelDialog sheetPanelDialog) {
        this.b = sheetPanelDialog;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C826760WOp(this.b, PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c7f, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Map map;
        C826760WOp holder = (C826760WOp) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size() && (map = (Map) CollectionsKt___CollectionsKt.getOrNull(this.a, i)) != null) {
            holder.getClass();
            Map map2 = null;
            String strLJ = C621002Np.LJ(map, MiPushMessage.KEY_TITLE, null);
            if (strLJ == null) {
                strLJ = "";
            }
            Object obj = map.get("click_action");
            if (obj instanceof Map) {
                map2 = (Map) obj;
            }
            TextView textView = holder.a;
            if (textView != null) {
                SheetPanelDialog sheetPanelDialog = holder.b;
                textView.setText(strLJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS33S0200000_20(sheetPanelDialog, map2, 11));
            }
        }
    }
}
