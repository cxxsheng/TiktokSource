package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageXE2EEncryptionInfo;
import com.ss.bduploader.BDImageXInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531000KlL {
    public static final String LIZ(BDImageXInfo bDImageXInfo) {
        String strRelease;
        Intrinsics.checkNotNullParameter(bDImageXInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mImageTosKey: ");
        sb.append(bDImageXInfo.mImageTosKey);
        sb.append(", mFileIndex: ");
        sb.append(bDImageXInfo.mFileIndex);
        sb.append(", mProgress: ");
        sb.append(bDImageXInfo.mProgress);
        sb.append(", mErrorCode: ");
        sb.append(bDImageXInfo.mErrorCode);
        sb.append(", mErrorMsg: ");
        sb.append(bDImageXInfo.mErrorMsg);
        sb.append(", mMetaInfo: ");
        sb.append(bDImageXInfo.mMetaInfo);
        sb.append(", mEncryptionMeta: ");
        sb.append(bDImageXInfo.mEncryptionMeta);
        sb.append(", mEnd2EndEncryption: ");
        BDImageXE2EEncryptionInfo bDImageXE2EEncryptionInfo = bDImageXInfo.mEnd2EndEncryption;
        if (bDImageXE2EEncryptionInfo != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mAESKey: ");
            sb2.append(bDImageXE2EEncryptionInfo.mAESKey);
            sb2.append(", mRSAKey: ");
            sb2.append(bDImageXE2EEncryptionInfo.mRSAKey);
            sb2.append(", mAESIV: ");
            sb2.append(bDImageXE2EEncryptionInfo.mAESIV);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }
}
