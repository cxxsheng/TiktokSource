package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.tools.view.style.StyleRecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0S6C, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S6C extends RecyclerView.Adapter<C0S6I> {
    public ArrayList<UtteranceWithWords> a;
    public final Function2<Integer, Boolean, Unit> b;
    public int c;
    public final Context d;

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
        int i2 = this.c;
        if (i2 == i) {
            return;
        }
        this.c = i;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        notifyItemChanged(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d35b3, p0, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0S6I(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C0S6I holder = (C0S6I) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i == 0) {
            holder.itemView.getLayoutParams().height = 0;
        } else {
            holder.itemView.getLayoutParams().height = -2;
        }
        if (this.c == i) {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.white));
        } else {
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f061bec));
        }
        holder.a.setSingleLine(false);
        holder.a.setLineSpacing(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2.0f, holder.a.getLineSpacingMultiplier());
        ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
        layoutParams.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, layoutParams);
        holder.a.setVisibility(0);
        holder.a.setText(this.a.get(i).getText());
        if (!TextUtils.isEmpty(holder.a.getText())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0S6F
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    this.d.b.invoke(Integer.valueOf(holder.getAdapterPosition()), Boolean.FALSE);
                }
            });
        }
    }

    public C0S6C(ArrayList list, StyleRecyclerView mRecyclerView, Function2 clickItemView) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(clickItemView, "clickItemView");
        this.a = list;
        this.b = clickItemView;
        this.c = -1;
        this.d = mRecyclerView.getContext();
    }
}
