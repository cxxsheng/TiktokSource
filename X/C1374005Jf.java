package X;

import Y.ACListenerS0S0301200_2;
import android.content.Context;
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
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1374005Jf extends RecyclerView.Adapter<C1374205Jh> {
    public final List<C1374105Jg> a;
    public Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> b;
    public int c;
    public AlbumQModel d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1374005Jf(List<C1374105Jg> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d22ec, null);
        Intrinsics.checkNotNull(viewInflate);
        C1374205Jh c1374205Jh = new C1374205Jh(viewInflate);
        c1374205Jh.a = this.b;
        c1374205Jh.b = this.d;
        return c1374205Jh;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
        C1374205Jh holder = (C1374205Jh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1374105Jg item = this.a.get(i);
        int i2 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = holder.itemView.getContext();
        if (context != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.p5r);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.p5s);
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
            AlbumQModel albumQModel = holder.b;
            if (albumQModel != null && albumQModel.d) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040);
            }
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            float fApplyDimension2 = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable2.setCornerRadii(new float[]{fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2});
            AlbumQModel albumQModel2 = holder.b;
            if (albumQModel2 != null && albumQModel2.d) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput);
            }
            gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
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
                AlbumQModel albumQModel3 = holder.b;
                if (albumQModel3 != null && albumQModel3.d) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0FFFFFF");
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextSecondary);
                }
            } else {
                AlbumQModel albumQModel4 = holder.b;
                if (albumQModel4 != null && albumQModel4.d) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF");
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
                }
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(stateListDrawable);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS0S0301200_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, holder, j, j2, item, i, 0));
        }
    }
}
