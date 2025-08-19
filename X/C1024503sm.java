package X;

import android.view.View;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03sm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1024503sm {
    public static final View LIZ(View view) {
        View view2;
        if (view != null && view.getId() != R.id.d4b) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            return LIZ(view2);
        }
        return view;
    }

    public static final View LIZIZ(View view) {
        View view2;
        if (view != null && view.getId() != R.id.d4d) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view2 = (View) parent;
            } else {
                view2 = null;
            }
            return LIZIZ(view2);
        }
        return view;
    }

    public static final View LIZJ(View view) {
        ViewParent parent;
        View view2 = null;
        if (view != null) {
            if (view.getId() == R.id.gp_) {
                parent = view.getParent();
            } else {
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    view2 = (View) parent2;
                }
                return LIZJ(view2);
            }
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    public static final C1132900fTh LIZLLL(CoinPendantConfText coinPendantConfText) {
        C1126820fJt c1126820fJt;
        float fIntValue;
        String textColor = coinPendantConfText.getTextColor();
        if (textColor == null) {
            textColor = "#FFFFFF";
        }
        if (Intrinsics.areEqual(coinPendantConfText.getHasArrow(), Boolean.TRUE)) {
            c1126820fJt = new C1126820fJt(null, Integer.valueOf(R.drawable.__res_0x7f082aec), textColor, 12, 12, 9);
        } else {
            c1126820fJt = null;
        }
        String content = coinPendantConfText.getContent();
        Integer textSize = coinPendantConfText.getTextSize();
        if (textSize != null) {
            fIntValue = textSize.intValue();
        } else {
            fIntValue = 14.0f;
        }
        return new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(content, textColor, false, null, fIntValue, null)), null, 0, c1126820fJt, 0, false, null, null, 224);
    }
}
