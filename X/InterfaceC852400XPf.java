package X;

import android.view.View;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0XPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC852400XPf {
    void consumeCaption(int i);

    void dismissShowingBubble();

    int getBadgeCount();

    View getBubbleAnchorView();

    int getShowingBadgeType();

    View getShowingBadgeView();

    boolean hasAnyDotTipShowing();

    boolean hasCaptionShowing();

    boolean hasEntryAnimShowing();

    void hideCaption(String str, String str2);

    void hideDotTips(String str, int i);

    boolean isPendantShow(String str);

    boolean removePendantView(String str);

    void showBubble(String str, String str2, IHomePageBubbleListener iHomePageBubbleListener, C853280XSp c853280XSp);

    void showCaption(String str, C0XUZ c0xuz, C0XUX c0xux, C853280XSp c853280XSp);

    void showDotTips(String str, C853280XSp c853280XSp, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1);

    void showEntryAnim(C0XTA c0xta, InterfaceC852270XOs interfaceC852270XOs);

    boolean showPendantView(String str, View view, String str2, String str3);

    void updateNumberDotTips(String str, int i, Function1<? super Boolean, Unit> function1, C853280XSp c853280XSp, Integer num, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function12);
}
