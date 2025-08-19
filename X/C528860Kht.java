package X;

import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.InnerUploadErr;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528860Kht {
    public static final void LIZ(AlbumFlag albumFlag) {
        Intrinsics.checkNotNullParameter(albumFlag, "<this>");
    }

    public static final UploadErr LIZIZ(InnerUploadErr innerUploadErr) {
        Intrinsics.checkNotNullParameter(innerUploadErr, "<this>");
        switch (C1AAK.LIZ[innerUploadErr.ordinal()]) {
            case 1:
                return new UploadErr(0, null);
            case 2:
                return new UploadErr(1, null);
            case 3:
                return new UploadErr(2, null);
            case 4:
                return new UploadErr(3, null);
            case 5:
                return new UploadErr(4, null);
            case 6:
                return new UploadErr(4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
