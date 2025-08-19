package X;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893060zFl {
    public static final int LIZJ(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                return 1;
            case 6:
            case 9:
            case 10:
            case 11:
                return 3;
            default:
                return 0;
        }
    }

    public static final int LIZIZ(String path) {
        boolean z;
        Intrinsics.checkNotNullParameter(path, "path");
        InterfaceC1876480yp1 interfaceC1876480yp1 = C1876470yp0.LIZ;
        if (interfaceC1876480yp1 != null && !interfaceC1876480yp1.LJIIJJI(path)) {
            z = true;
        } else {
            z = false;
        }
        String strJoinToString$default = "";
        if (!z) {
            FileInputStream fileInputStreamLJFF = null;
            try {
                InterfaceC1876480yp1 interfaceC1876480yp12 = C1876470yp0.LIZ;
                if (interfaceC1876480yp12 != null) {
                    fileInputStreamLJFF = interfaceC1876480yp12.LJFF(path);
                }
                byte[] bArr = new byte[10];
                if (fileInputStreamLJFF != null) {
                    fileInputStreamLJFF.read(bArr, 0, 10);
                }
                strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS381S0000000_23.get$arr$(0), 30, (Object) null);
            } catch (Exception unused) {
                if (fileInputStreamLJFF != null) {
                }
            } catch (Throwable th) {
                if (fileInputStreamLJFF != null) {
                    try {
                        fileInputStreamLJFF.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
            if (fileInputStreamLJFF != null) {
                try {
                    fileInputStreamLJFF.close();
                } catch (IOException unused3) {
                }
            }
        }
        switch (strJoinToString$default.hashCode()) {
            case -2016565578:
                if (!strJoinToString$default.equals("89504e470d0a1a0a0000")) {
                    return 0;
                }
                return 3;
            case -1728396012:
                if (strJoinToString$default.equals("ffd8ffe000104a464946")) {
                    return 1;
                }
                return 0;
            case 243223669:
                if (!strJoinToString$default.equals("00000020667479706973")) {
                    return 0;
                }
                return 6;
            case 325102701:
                if (!strJoinToString$default.equals("424d8240090000000000")) {
                    return 0;
                }
                return 5;
            case 778130778:
                if (!strJoinToString$default.equals("424d228c010000000000")) {
                    return 0;
                }
                return 5;
            case 1824034607:
                if (!strJoinToString$default.equals("424d8e1b030000000000")) {
                    return 0;
                }
                return 5;
            case 1894145543:
                if (!strJoinToString$default.equals("47494638396126026f01")) {
                    return 0;
                }
                return 2;
            default:
                return 0;
        }
    }

    public static final int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1664118616:
                if (!str.equals("video/3gpp")) {
                    return 0;
                }
                return 10;
            case -1487464693:
                if (!str.equals("image/heic")) {
                    return 0;
                }
                return 8;
            case -1487464690:
                if (!str.equals("image/heif")) {
                    return 0;
                }
                return 7;
            case -1487394660:
                if (!str.equals("image/jpeg")) {
                    return 0;
                }
                return 1;
            case -1487018032:
                if (!str.equals("image/webp")) {
                    return 0;
                }
                return 4;
            case -879272239:
                if (!str.equals("image/bmp")) {
                    return 0;
                }
                return 5;
            case -879267568:
                if (!str.equals("image/gif")) {
                    return 0;
                }
                return 2;
            case -879264467:
                if (!str.equals("image/jpg")) {
                    return 0;
                }
                return 1;
            case -879258763:
                if (!str.equals("image/png")) {
                    return 0;
                }
                return 3;
            case -107252314:
                if (!str.equals("video/quicktime")) {
                    return 0;
                }
                return 9;
            case 97669:
                if (!str.equals("bmp")) {
                    return 0;
                }
                return 5;
            case 102340:
                if (!str.equals("gif")) {
                    return 0;
                }
                return 2;
            case 105441:
                if (!str.equals("jpg")) {
                    return 0;
                }
                return 1;
            case 108273:
                if (!str.equals("mp4")) {
                    return 0;
                }
                return 6;
            case 108308:
                if (!str.equals("mov")) {
                    return 0;
                }
                return 11;
            case 111145:
                if (!str.equals("png")) {
                    return 0;
                }
                return 3;
            case 1621908:
                if (!str.equals("3gpp")) {
                    return 0;
                }
                return 10;
            case 3198679:
                if (!str.equals(LiveAudienceAvatarConfig.V1)) {
                    return 0;
                }
                return 8;
            case 3198682:
                if (!str.equals("heif")) {
                    return 0;
                }
                return 7;
            case 3268712:
                if (!str.equals("jpeg")) {
                    return 0;
                }
                return 1;
            case 3645340:
                if (!str.equals(LiveAudienceAvatarConfig.V2)) {
                    return 0;
                }
                return 4;
            case 1301723706:
                if (!str.equals("quicktime")) {
                    return 0;
                }
                return 9;
            case 1331848029:
                if (!str.equals("video/mp4")) {
                    return 0;
                }
                return 6;
            case 1544502791:
                if (!str.equals("image/x-ms-bmp")) {
                    return 0;
                }
                return 5;
            default:
                return 0;
        }
    }
}
