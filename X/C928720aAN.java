package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928720aAN {
    public static final void LIZ(VideoViewHolder videoViewHolder) {
        Intrinsics.checkNotNullParameter(videoViewHolder, "<this>");
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return;
        }
        Context context = videoViewHolder.I;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        boolean z = true;
        if (rotation != 1 && rotation != 3) {
            z = false;
        }
        videoViewHolder.openCleanMode(z);
    }
}
