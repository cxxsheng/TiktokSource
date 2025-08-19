package X;

import com.bytedance.android.livesdk.config.LyricIntervalFixConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656830Pio extends AbstractC656840Pip {
    public final LyricIntervalFixConfig LJFF = (LyricIntervalFixConfig) C668970Q5s.LLIILII.getValue(null, C668970Q5s.LIZ[116]);

    @Override // X.AbstractC656840Pip
    public final C656850Piq LIZ(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, AbstractC656840Pip.LIZ));
        TreeMap treeMap = new TreeMap();
        int i = 0;
        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
            C652880PcR c652880PcRLIZIZ = LIZIZ(line);
            if (c652880PcRLIZIZ != null) {
                c652880PcRLIZIZ.LJ = line;
                treeMap.put(Integer.valueOf(i), c652880PcRLIZIZ);
                i++;
            }
        }
        inputStream.close();
        return new C656850Piq(treeMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae A[Catch: Exception -> 0x0186, TryCatch #0 {Exception -> 0x0186, blocks: (B:6:0x001d, B:8:0x0041, B:9:0x0049, B:11:0x004f, B:13:0x005b, B:14:0x0065, B:16:0x009e, B:21:0x00a9, B:23:0x00b0, B:22:0x00ae, B:19:0x00a2), top: B:61:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf A[Catch: Exception -> 0x0181, TryCatch #2 {Exception -> 0x0181, blocks: (B:24:0x00b5, B:26:0x00bf, B:27:0x00c1, B:28:0x00c7, B:31:0x00cf, B:33:0x0106, B:34:0x010e, B:36:0x0114, B:38:0x0120, B:39:0x012a, B:44:0x013c, B:45:0x0148, B:42:0x0135, B:46:0x0161, B:49:0x0167, B:50:0x016e), top: B:65:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106 A[Catch: Exception -> 0x0181, TryCatch #2 {Exception -> 0x0181, blocks: (B:24:0x00b5, B:26:0x00bf, B:27:0x00c1, B:28:0x00c7, B:31:0x00cf, B:33:0x0106, B:34:0x010e, B:36:0x0114, B:38:0x0120, B:39:0x012a, B:44:0x013c, B:45:0x0148, B:42:0x0135, B:46:0x0161, B:49:0x0167, B:50:0x016e), top: B:65:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135 A[Catch: Exception -> 0x0181, TryCatch #2 {Exception -> 0x0181, blocks: (B:24:0x00b5, B:26:0x00bf, B:27:0x00c1, B:28:0x00c7, B:31:0x00cf, B:33:0x0106, B:34:0x010e, B:36:0x0114, B:38:0x0120, B:39:0x012a, B:44:0x013c, B:45:0x0148, B:42:0x0135, B:46:0x0161, B:49:0x0167, B:50:0x016e), top: B:65:0x00b5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C652880PcR LIZIZ(java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C656830Pio.LIZIZ(java.lang.String):X.0PcR");
    }
}
