package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928730aAO {
    public static final Long LIZ(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fee4.uti.fee247", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
            return lValueOf;
        }
    }

    public static final void LIZIZ(VideoViewHolder videoViewHolder) {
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
