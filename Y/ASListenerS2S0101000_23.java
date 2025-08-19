package Y;

import X.AbstractC988070bi6;
import X.C2005607md;
import X.C984600bcV;
import android.graphics.Rect;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ASListenerS2S0101000_23 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS2S0101000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS2S0101000_23 aSListenerS2S0101000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        aSListenerS2S0101000_23.i1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrollStateChanged$0(Y.ASListenerS2S0101000_23 r9, androidx.recyclerview.widget.RecyclerView r10, int r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS2S0101000_23.onScrollStateChanged$0(Y.ASListenerS2S0101000_23, androidx.recyclerview.widget.RecyclerView, int):void");
    }

    public static final void onScrolled$0(ASListenerS2S0101000_23 aSListenerS2S0101000_23, RecyclerView recyclerView, int i, int i2) {
        OScrollStateHelper.ScrollDirection scrollDirection;
        int iIntValue;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            scrollDirection = OScrollStateHelper.ScrollDirection.BOTTOM;
        } else {
            scrollDirection = OScrollStateHelper.ScrollDirection.TOP;
        }
        CardContextState cardContextState = new CardContextState(aSListenerS2S0101000_23.i1, CardContextState.TriggerReason.SCROLL, 1, scrollDirection);
        Iterator<AbstractC988070bi6> it = ((NearbyC2Feed) aSListenerS2S0101000_23.l0).s.iterator();
        while (it.hasNext()) {
            AbstractC988070bi6 next = it.next();
            Rect rect = new Rect();
            next.itemView.getGlobalVisibleRect(rect);
            next.m2(cardContextState, rect.height() - i2);
        }
        C2005607md c2005607md = (C2005607md) ((NearbyC2Feed) aSListenerS2S0101000_23.l0).Z.getValue();
        if (c2005607md != null) {
            Integer value = c2005607md.b.getValue();
            MutableLiveData<Integer> mutableLiveData = c2005607md.b;
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            mutableLiveData.setValue(Integer.valueOf(iIntValue + i2));
        }
    }

    public static final void onScrolled$1(ASListenerS2S0101000_23 aSListenerS2S0101000_23, RecyclerView recyclerView, int i, int i2) {
        OScrollStateHelper.ScrollDirection scrollDirection;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            scrollDirection = OScrollStateHelper.ScrollDirection.BOTTOM;
        } else {
            scrollDirection = OScrollStateHelper.ScrollDirection.TOP;
        }
        CardContextState cardContextState = new CardContextState(aSListenerS2S0101000_23.i1, CardContextState.TriggerReason.SCROLL, 1, scrollDirection);
        ArrayList<AbstractC988070bi6> arrayListLJJLIIIJILLIZJL = ((C984600bcV) aSListenerS2S0101000_23.l0).LJJLIIIJILLIZJL();
        if (arrayListLJJLIIIJILLIZJL != null) {
            Iterator<AbstractC988070bi6> it = arrayListLJJLIIIJILLIZJL.iterator();
            while (it.hasNext()) {
                AbstractC988070bi6 next = it.next();
                Rect rect = new Rect();
                next.itemView.getGlobalVisibleRect(rect);
                next.m2(cardContextState, rect.height() - i2);
            }
        }
    }
}
