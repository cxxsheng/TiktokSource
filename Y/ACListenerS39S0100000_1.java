package Y;

import X.C10888047n;
import X.InterfaceC1104804Dr;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.revlink.impl.pk.ui.PKRivalsSearchHistoryView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchFlowLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ACListenerS39S0100000_1 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public ACListenerS39S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS39S0100000_1 aCListenerS39S0100000_1, View view) {
        ((C10888047n) aCListenerS39S0100000_1.l0).a.LLLLJI(view);
    }

    public static final void onClick$2(ACListenerS39S0100000_1 aCListenerS39S0100000_1, View view) {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) aCListenerS39S0100000_1.l0;
        ((ImageView) pKRivalsSearchHistoryView.LIZ(R.id.jg7)).setVisibility(8);
        pKRivalsSearchHistoryView.LIZ(R.id._3d0_res_0x7f0abef8).setVisibility(0);
    }

    public static final void onClick$3(ACListenerS39S0100000_1 aCListenerS39S0100000_1, View view) {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) aCListenerS39S0100000_1.l0;
        pKRivalsSearchHistoryView.setVisibility(8);
        InterfaceC1104804Dr interfaceC1104804Dr = pKRivalsSearchHistoryView.c;
        if (interfaceC1104804Dr != null) {
            interfaceC1104804Dr.y3();
        }
    }

    public static final void onClick$4(ACListenerS39S0100000_1 aCListenerS39S0100000_1, View view) {
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) aCListenerS39S0100000_1.l0;
        Object tag = view.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        String str = (String) tag;
        InterfaceC1104804Dr interfaceC1104804Dr = pKRivalsSearchHistoryView.c;
        if (interfaceC1104804Dr != null) {
            interfaceC1104804Dr.M0(str);
        }
    }

    public static final void onClick$1(ACListenerS39S0100000_1 aCListenerS39S0100000_1, View view) {
        int i;
        String str;
        InspireSearchFlowLayout inspireSearchFlowLayout = (InspireSearchFlowLayout) aCListenerS39S0100000_1.l0;
        boolean z = !inspireSearchFlowLayout.q;
        inspireSearchFlowLayout.q = z;
        if (z) {
            inspireSearchFlowLayout.h = 3;
        } else {
            inspireSearchFlowLayout.h = 2;
        }
        ImageView imageView = inspireSearchFlowLayout.s;
        if (imageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f0828a8;
            } else {
                i = R.drawable.__res_0x7f0828a7;
            }
            imageView.setImageResource(i);
            ImageView imageView2 = inspireSearchFlowLayout.s;
            if (inspireSearchFlowLayout.q) {
                str = "收起";
            } else {
                str = "展开";
            }
            imageView2.setContentDescription(str);
        }
        inspireSearchFlowLayout.requestLayout();
        inspireSearchFlowLayout.invalidate();
    }
}
