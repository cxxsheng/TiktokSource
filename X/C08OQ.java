package X;

import Y.ACListenerS0S1301000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.longvideo.panel.LongVideoResolutionDialogPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08OQ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OQ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<String> a = new ArrayList();
    public int b = -1;
    public final /* synthetic */ LongVideoResolutionDialogPanel c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C08OQ(LongVideoResolutionDialogPanel longVideoResolutionDialogPanel) {
        this.c = longVideoResolutionDialogPanel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) ((ArrayList) this.a).get(i);
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
        DuxTextView duxTextView = (DuxTextView) view;
        duxTextView.setText(str);
        if (i == this.b) {
            duxTextView.setTextColor(LongVideoResolutionDialogPanel.COLOR_SELECTED);
        } else {
            duxTextView.setTextColor(LongVideoResolutionDialogPanel.COLOR_UNSELECTED);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS0S1301000_4(duxTextView, this, i, this.c, str, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setTextSpec(DuxTextView.TextSpec.H4S);
        float f = 5;
        duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-1, -2));
        duxTextView.setGravity(17);
        return new RecyclerView.ViewHolder(duxTextView) { // from class: X.08OR
        };
    }
}
