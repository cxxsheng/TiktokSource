package X;

import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.AlignType;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.view.DirectPlayCGCardPagerView;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;

/* renamed from: X.0tit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1680480tit implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DirectPlayCGCardPagerView a;

    public RunnableC1680480tit(DirectPlayCGCardPagerView directPlayCGCardPagerView) {
        this.a = directPlayCGCardPagerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iLIZIZ;
        int iLIZIZ2;
        int iIntValue;
        float f;
        int measuredWidth = this.a.getMeasuredWidth();
        Pair<Integer, Integer> pair = this.a.i;
        if (pair == null) {
            pair = new Pair<>(null, null);
        }
        Integer first = pair.getFirst();
        Integer second = pair.getSecond();
        DirectPlayCGCardPagerView directPlayCGCardPagerView = this.a;
        if (directPlayCGCardPagerView.g) {
            if (first != null) {
                iLIZIZ2 = first.intValue();
            } else {
                iLIZIZ2 = ScreenUtils.LIZIZ(directPlayCGCardPagerView.getContext());
            }
            if (second != null) {
                iIntValue = second.intValue();
            } else {
                Context context = this.a.getContext();
                if (context == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = ScreenUtils.LIZ(C1295704vQ.LIZ(context)).widthPixels;
                }
            }
            float f2 = iLIZIZ2 / iIntValue;
            float measuredWidth2 = this.a.e.getMeasuredWidth();
            float f3 = measuredWidth2 / f2;
            ViewGroup.LayoutParams layoutParams = this.a.a.getLayoutParams();
            if (C1680930tjc.LIZ.getValue().LJ()) {
                f3 = (measuredWidth2 * 3) / 4.0f;
                measuredWidth2 = f3 * f2;
                int i = this.a.h;
                if (i == AlignType.START.getValue()) {
                    f = 0.0f;
                } else if (i == AlignType.END.getValue()) {
                    f = measuredWidth2 - measuredWidth;
                } else {
                    f = (measuredWidth2 - measuredWidth) / 2.0f;
                }
                this.a.a.setTranslationX(-f);
            }
            if (layoutParams.width == measuredWidth2 && layoutParams.height == f3) {
                return;
            }
            layoutParams.width = (int) measuredWidth2;
            layoutParams.height = (int) f3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.a, layoutParams);
            return;
        }
        if (second != null) {
            iLIZIZ = second.intValue();
        } else {
            iLIZIZ = ScreenUtils.LIZIZ(directPlayCGCardPagerView.getContext());
        }
        ViewGroup.LayoutParams layoutParams2 = this.a.b.getLayoutParams();
        if (iLIZIZ == layoutParams2.height) {
            return;
        }
        layoutParams2.height = iLIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.b, layoutParams2);
    }
}
