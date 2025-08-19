package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903010ZNw extends LivePreviewCoverWidget {
    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget
    public final int ui() {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation != 1 && rotation != 3) {
                Lazy lazy = LiveScreenUtils.LIZ;
                return LiveScreenUtils.LIZIZ(this.context);
            }
            Lazy lazy2 = LiveScreenUtils.LIZ;
            return LiveScreenUtils.LIZLLL(this.context);
        }
        return super.ui();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget
    public final int vi() {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation != 1 && rotation != 3) {
                Lazy lazy = LiveScreenUtils.LIZ;
                return LiveScreenUtils.LIZLLL(this.context);
            }
            Lazy lazy2 = LiveScreenUtils.LIZ;
            return LiveScreenUtils.LIZIZ(this.context);
        }
        return super.vi();
    }
}
