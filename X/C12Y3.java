package X;

import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Y3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Y3 {
    public static final boolean LIZ(ILunaDownloadButton.DownloadState downloadState) {
        Intrinsics.checkNotNullParameter(downloadState, "<this>");
        int i = C19814912Xw.LIZIZ[downloadState.ordinal()];
        if (i != 3 && i != 5 && i != 6 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }
}
