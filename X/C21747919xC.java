package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.archivepatcher.applier.PatchFormatException;
import com.google.archivepatcher.shared.PatchConstants$DeltaFormat;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.19xC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21747919xC {
    public static C21748019xD LIZJ(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        long j = dataInputStream.readByte();
        LIZIZ(j, PatchConstants$DeltaFormat.BSDIFF.patchValue, PatchConstants$DeltaFormat.HDIFF.patchValue, "delta format");
        byte b = (byte) j;
        long j2 = dataInputStream.readLong();
        LIZ(j2, "delta-friendly old file work range offset");
        long j3 = dataInputStream.readLong();
        LIZ(j3, "delta-friendly old file work range length");
        long j4 = dataInputStream.readLong();
        LIZ(j4, "delta-friendly new file work range offset");
        long j5 = dataInputStream.readLong();
        LIZ(j5, "delta-friendly new file work range length");
        long j6 = dataInputStream.readLong();
        LIZ(j6, "delta length");
        return new C21748019xD(PatchConstants$DeltaFormat.fromPatchValue(b), new C21748819xL(j2, j3), new C21748819xL(j4, j5), j6);
    }

    public static void LIZ(long j, String str) throws PatchFormatException {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad value for ");
        sb.append(str);
        sb.append(": ");
        sb.append(j);
        throw new PatchFormatException(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(long j, long j2, long j3, String str) throws PatchFormatException {
        if (j >= j2 && j <= j3) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bad value for ");
        sb.append(str);
        sb.append(": ");
        sb.append(j);
        sb.append(" (valid range: [");
        sb.append(j2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(j3);
        sb.append("]");
        throw new PatchFormatException(StringBuilderCache.release(sb));
    }
}
