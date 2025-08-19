package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.msgwindow.GameMsgRecyclerView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487910oiI extends RecyclerView.ViewHolder {
    public final C1457440nv9 a;
    public final boolean b;
    public final GameMsgRecyclerView c;
    public final LiveTextView d;
    public final ArrayList<AbstractC1587520rIx<?>> e;
    public C1458230nwQ f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1487910oiI(C1457440nv9 msgCtx, boolean z, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(msgCtx, "msgCtx");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = msgCtx;
        this.b = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (GameMsgRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fuf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LiveTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = new ArrayList<>();
    }

    public static void h2(C1487910oiI c1487910oiI, boolean z, int i, int i2, int i3) {
        RelativeLayout.LayoutParams layoutParams;
        int iLJIIJ;
        if ((i3 & 2) != 0) {
            z = c1487910oiI.a.bl1().getValue().booleanValue();
        }
        if ((i3 & 4) != 0) {
            i = c1487910oiI.a.getState().getValue().intValue();
        }
        if ((i3 & 8) != 0) {
            i2 = c1487910oiI.e.size();
        }
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(c1487910oiI.c);
            if (z) {
                UtilityKotlinExtentionsKt.LJIJI(c1487910oiI.d);
                return;
            } else {
                UtilityKotlinExtentionsKt.LJIL(c1487910oiI.d);
                return;
            }
        }
        if (i2 > 0) {
            ViewGroup.LayoutParams layoutParams2 = c1487910oiI.c.getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                if (z) {
                    iLJIIJ = 0;
                } else if (!c1487910oiI.b) {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
                } else {
                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(4);
                }
                layoutParams.topMargin = iLJIIJ;
            }
            UtilityKotlinExtentionsKt.LJIL(c1487910oiI.c);
            UtilityKotlinExtentionsKt.LJIJI(c1487910oiI.d);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(c1487910oiI.c);
        UtilityKotlinExtentionsKt.LJIL(c1487910oiI.d);
    }
}
