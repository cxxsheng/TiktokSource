package X;

import Y.ACListenerS0S0301200_2;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1373805Jd extends RecyclerView.Adapter<C1373705Jc> {
    public final List<C1373905Je> a;
    public Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1373805Jd(List<C1373905Je> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d0a20, null);
        Intrinsics.checkNotNull(viewInflate);
        C1373705Jc c1373705Jc = new C1373705Jc(viewInflate);
        c1373705Jc.a = this.b;
        return c1373705Jc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C1373705Jc holder = (C1373705Jc) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1373905Je item = this.a.get(i);
        int i2 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (holder.itemView.getContext() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.euq);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.eur);
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(z);
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f = 4;
            float fApplyDimension = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            float fApplyDimension2 = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable2.setCornerRadii(new float[]{fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2});
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable);
            long j = item.LIZIZ;
            long j2 = item.LIZJ;
            long j3 = j2 - 1;
            if (j != j3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append('-');
                sb.append(j3);
                textView.setText(StringBuilderCache.release(sb));
            } else {
                textView.setText(String.valueOf(j));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isSelected()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF");
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(stateListDrawable);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS0S0301200_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, holder, j, j2, item, i, 1));
        }
    }
}
