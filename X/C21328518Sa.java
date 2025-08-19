package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.IOException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21328518Sa {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZ(BufferedInputStream input, int i, Pair fileInfo) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(fileInfo, "fileInfo");
        try {
            long jLongValue = i + ((Number) fileInfo.getFirst()).longValue();
            byte[] bArr = new byte[(int) ((Number) fileInfo.getSecond()).longValue()];
            input.reset();
            input.skip(jLongValue);
            input.read(bArr, 0, (int) ((Number) fileInfo.getSecond()).longValue());
            return bArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.BlobZipFileHelper", "extractFileContent", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
