package X;

import com.bytedance.ies.ugc.aweme.photos.detail.common.card.AbsCardPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1071590dso extends AbsCardPresenter<C1072310dty, C1071610dsq> {
    public final Aweme LJJJI() {
        return LJJIZ().LIZ;
    }

    public final boolean LJJJIL() {
        if (StringExtKt.isNotNullOrEmpty(LJJJI().getAid()) && Intrinsics.areEqual(LJJJI().getAid(), LJJIJL().getAwemeId())) {
            return true;
        }
        return false;
    }
}
