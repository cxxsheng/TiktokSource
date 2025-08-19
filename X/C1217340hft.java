package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.0hft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217340hft {
    public static final String LIZ(InputStream input) {
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(input));
            try {
                Sequence<String> sequenceLineSequence = TextStreamsKt.lineSequence(bufferedReader);
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = sequenceLineSequence.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                }
                String string = sb.toString();
                CloseableKt.closeFinally(bufferedReader, null);
                return string;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.tra3.uti.tra60", "inpstr9str", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.uti.tra60", "inpstr9str", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("TranscodeUtils", "inputStream2String throw exception: ", e);
            return null;
        }
    }
}
