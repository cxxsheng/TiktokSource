package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867720XuB {
    public static final void LIZ(VideoViewLocation videoViewLocation, Bundle bundle) {
        Intrinsics.checkNotNullParameter(videoViewLocation, "<this>");
        if (bundle != null) {
            bundle.putSerializable("video_view_location", videoViewLocation);
        }
    }
}
