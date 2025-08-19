package X;

import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0cAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1005800cAh extends IAbility {
    void callSuperOnActivityResult(int i, int i2, Intent intent);

    void callSuperOnCreate(Bundle bundle);

    Aweme getRecommendTabCurrentAweme();

    boolean isUnderRecommendFeed();

    boolean isUnderRecommendFeed(boolean z);
}
