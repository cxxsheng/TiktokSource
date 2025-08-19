package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.19du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21628319du extends IAbility {
    void dismissAllBottomBubble(String str);

    AbstractC21647719h2 getScrollStateManager();

    Aweme getSelectedAwemeInCurTab();

    void hideSomeMainPageViewAbility();

    void saveInstanceState(Bundle bundle);

    void showBubbleGuide(boolean z);
}
