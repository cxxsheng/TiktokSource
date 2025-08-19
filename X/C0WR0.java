package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WR0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WR0 extends SeqViewHolder {
    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder
    public final String h2() {
        return "player_anim/long_video_plus_playing_white.json";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder
    public final void k2(boolean z) {
        if (z) {
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f08440c);
            View view = (View) this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-strokeBg>(...)");
            ViewExtensionsKt.LJIIIIZZ(view);
            return;
        }
        this.itemView.setBackgroundResource(R.drawable.__res_0x7f08440f);
        View view2 = (View) this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-strokeBg>(...)");
        ViewExtensionsKt.makeGone(view2);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.SeqViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iRoundToInt = ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 3)) / 4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d22e3, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(iRoundToInt, (int) (iRoundToInt / 1.2135416f)));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
