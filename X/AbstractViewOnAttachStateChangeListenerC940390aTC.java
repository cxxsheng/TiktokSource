package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractViewOnAttachStateChangeListenerC940390aTC extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public final View a;
    public final String b;
    public final String c;

    public abstract void h2(FeedItem feedItem);

    public void i2() {
    }

    public void j2() {
    }

    public void k2() {
    }

    public void l2() {
    }

    public void m2() {
    }

    public void onViewRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractViewOnAttachStateChangeListenerC940390aTC(View mItemView, String mEnterFromMerge, String mEnterMethod) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(mEnterFromMerge, "mEnterFromMerge");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        this.a = mItemView;
        this.b = mEnterFromMerge;
        this.c = mEnterMethod;
        mItemView.addOnAttachStateChangeListener(this);
    }
}
