package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.desktopguide.guidestrategy.MediaRetainPopupGuideGuideDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110590eti {
    public static void LIZ(FragmentActivity activity, C1110560etf mediaRetainPopupGuideData, C1110280etD listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mediaRetainPopupGuideData, "mediaRetainPopupGuideData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MediaRetainPopupGuideGuideDialog mediaRetainPopupGuideGuideDialog = new MediaRetainPopupGuideGuideDialog();
        mediaRetainPopupGuideGuideDialog.mediaRetainPopupGuideData = mediaRetainPopupGuideData;
        mediaRetainPopupGuideGuideDialog.listener = listener;
        mediaRetainPopupGuideGuideDialog.show(activity.getSupportFragmentManager(), "");
    }
}
