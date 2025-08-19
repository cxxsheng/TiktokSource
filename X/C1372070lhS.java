package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleRecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372070lhS extends RecyclerView.Adapter<C1372080lhT> {
    public ArrayList<UtteranceWithWords> a;
    public final RecyclerView b;
    public final Function2<Integer, Boolean, Unit> c;
    public int d;
    public final Context e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLJI(ArrayList<UtteranceWithWords> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
        notifyDataSetChanged();
    }

    public final void LLLLIL(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2;
        if (i < 0 || i >= this.a.size() || this.d == i || (viewHolderFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(i)) == null) {
            return;
        }
        C1372080lhT c1372080lhT = (C1372080lhT) viewHolderFindViewHolderForAdapterPosition;
        CharSequence text = c1372080lhT.a.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            return;
        }
        int i2 = this.d;
        this.d = i;
        if (i2 != -1 && (viewHolderFindViewHolderForAdapterPosition2 = this.b.findViewHolderForAdapterPosition(i2)) != null) {
            C1372080lhT c1372080lhT2 = (C1372080lhT) viewHolderFindViewHolderForAdapterPosition2;
            c1372080lhT2.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e.getResources(), R.color.__res_0x7f061bec));
            c1372080lhT2.b = false;
        }
        c1372080lhT.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e.getResources(), R.color.white));
        c1372080lhT.b = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.e), R.layout.__res_0x7f0d35b3, p0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1372080lhT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C1372080lhT holder = (C1372080lhT) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.d == i) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e.getResources(), R.color.white));
            holder.b = true;
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e.getResources(), R.color.__res_0x7f061bec));
            holder.b = false;
        }
        holder.a.setText(this.a.get(i).getText());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lhW
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                if (!TextUtils.isEmpty(holder.a.getText())) {
                    this.c.invoke(Integer.valueOf(holder.getAdapterPosition()), Boolean.FALSE);
                }
            }
        });
    }

    public C1372070lhS(ArrayList list, SubtitleRecyclerView mRecyclerView, Function2 clickItemView) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(clickItemView, "clickItemView");
        this.a = list;
        this.b = mRecyclerView;
        this.c = clickItemView;
        this.d = -1;
        this.e = mRecyclerView.getContext();
    }
}
