package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.feed.FeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BF7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BF7 extends AbstractC290030BIg {
    @Override // X.AbstractC290030BIg
    public final String getTag() {
        return "DrawerOperationCardViewHolder";
    }

    @Override // X.AbstractC290030BIg
    public final float j2() {
        return 0.7619048f;
    }

    @Override // X.AbstractC290030BIg
    public final String l2() {
        return "operation_card";
    }

    @Override // X.AbstractC290030BIg
    public final ViewGroup p2() {
        return this.g;
    }

    @Override // X.AbstractC290030BIg
    public final Object getData() {
        FeedItem feedItem = this.i;
        if (feedItem != null) {
            return feedItem.operationCard;
        }
        return null;
    }

    @Override // X.AbstractC290030BIg
    public final int k2() {
        return ((this.c.getMeasuredWidth() - 3) / 2) - 5;
    }

    @Override // X.AbstractC290030BIg
    public final String m2() {
        String strLIZ = C0BFB.LIZ.getValue().LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.AbstractC290030BIg
    public final String q2() {
        String strLIZIZ = C0BFB.LIZ.getValue().LIZIZ();
        if (strLIZIZ == null) {
            return "";
        }
        return strLIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BF7(ViewGroup parent, View itemView) {
        super(parent, itemView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
