package X;

import com.ss.bduploader.BDImageXE2EEncryptionInfo;
import com.ss.bduploader.BDImageXInfo;

/* renamed from: X.0KlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531010KlM {
    public final String LIZ;

    public C531010KlM(BDImageXInfo bDImageXInfo) {
        String str;
        BDImageXE2EEncryptionInfo bDImageXE2EEncryptionInfo;
        if (bDImageXInfo != null && (bDImageXE2EEncryptionInfo = bDImageXInfo.mEnd2EndEncryption) != null) {
            str = bDImageXE2EEncryptionInfo.mAESKey;
        } else {
            str = null;
        }
        this.LIZ = str;
    }
}
