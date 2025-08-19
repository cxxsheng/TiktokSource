package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2185281AXr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RedPacketSpringDetailUserViewHolder a;

    public RunnableC2185281AXr(RedPacketSpringDetailUserViewHolder redPacketSpringDetailUserViewHolder) {
        this.a = redPacketSpringDetailUserViewHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fMeasureText;
        RedPacketSpringDetailUserViewHolder redPacketSpringDetailUserViewHolder = this.a;
        if (redPacketSpringDetailUserViewHolder.p2().getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = redPacketSpringDetailUserViewHolder.p2().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            int i = ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
            ViewGroup.LayoutParams layoutParams2 = redPacketSpringDetailUserViewHolder.p2().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            int i2 = ((RelativeLayout.LayoutParams) layoutParams2).leftMargin;
            C2185261AXp c2185261AXp = redPacketSpringDetailUserViewHolder.l;
            if (c2185261AXp != null && c2185261AXp.LJI()) {
                fMeasureText = ((TextView) redPacketSpringDetailUserViewHolder.f.getValue()).getPaint().measureText(((AppCompatTextView) redPacketSpringDetailUserViewHolder.f.getValue()).getText().toString()) + ((View) redPacketSpringDetailUserViewHolder.g.getValue()).getWidth() + UIUtils.dip2Px(redPacketSpringDetailUserViewHolder.o2(), 2.0f);
            } else {
                fMeasureText = 0.0f;
            }
            redPacketSpringDetailUserViewHolder.p2().setMaxWidth((int) ((((((View) redPacketSpringDetailUserViewHolder.d.getValue()).getX() - redPacketSpringDetailUserViewHolder.p2().getX()) - i) - i2) - fMeasureText));
        }
    }
}
