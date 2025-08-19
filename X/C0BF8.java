package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.feed.FeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BF8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BF8 extends AbstractC290030BIg {
    @Override // X.AbstractC290030BIg
    public final String getTag() {
        return "DrawerOperationBannerViewHolder";
    }

    @Override // X.AbstractC290030BIg
    public final float j2() {
        return 1.5238096f;
    }

    @Override // X.AbstractC290030BIg
    public final String l2() {
        return "operation_banner";
    }

    @Override // X.AbstractC290030BIg
    public final ViewGroup p2() {
        return this.j;
    }

    @Override // X.AbstractC290030BIg
    public final Object getData() {
        FeedItem feedItem = this.i;
        if (feedItem != null) {
            return feedItem.operationBanner;
        }
        return null;
    }

    @Override // X.AbstractC290030BIg
    public final int k2() {
        return this.c.getMeasuredWidth() - 3;
    }

    @Override // X.AbstractC290030BIg
    public final String m2() {
        String strLIZ = C0BFA.LIZ.getValue().LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.AbstractC290030BIg
    public final String q2() {
        String strLIZIZ = C0BFA.LIZ.getValue().LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BF8(ViewGroup parent, View itemView) {
        super(parent, itemView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
