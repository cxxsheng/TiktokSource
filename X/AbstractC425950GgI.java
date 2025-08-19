package X;

import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.RealEventTracker;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC425950GgI {
    public abstract Map<String, String> LIZ();

    public final RealEventTracker LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new RealEventTracker(eventName, LIZ());
    }
}
