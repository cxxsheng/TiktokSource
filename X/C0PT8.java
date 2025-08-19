package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.MediaEngineFactory;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0PT8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PT8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function2 function2) {
        try {
            MediaEngineFactory.loadLibrary();
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ktv.ktv5.uti.med27", "trlolib", "java/lang/Throwable", ProfileManager.VERSION);
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", "MediaEngineFactory.loadLibrary tryLoadLibrary fail");
        }
    }
}
