package X;

import Y.ACListenerS7S0301000_21;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YEC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YEC extends RecyclerView.Adapter<C0YED> {
    public final Context a;
    public final C0YEE b;
    public List<NewFaceSticker> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return R.layout.__res_0x7f0d307a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C0YEC(Context context, C0YEE effectListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectListener, "effectListener");
        this.a = context;
        this.b = effectListener;
        List<NewFaceSticker> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.c = listEmptyList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C0YED(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d307a, p0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0YED p0 = (C0YED) viewHolder;
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewFaceSticker newFaceSticker = this.c.get(i);
        FrescoHelper.LJIIJJI(newFaceSticker.getIconUrl(), p0.b);
        p0.c.setText(newFaceSticker.getName());
        TextView textView = p0.d;
        String string = this.a.getString(R.string.__res_0x7f1160d8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{C865630Xqo.LIZ(newFaceSticker.getUserCount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p0.a, new ACListenerS7S0301000_21(newFaceSticker, this, p0, i, 1));
        this.b.LJ(i, p0.itemView, newFaceSticker);
    }
}
