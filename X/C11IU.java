package X;

import com.ss.android.ugc.aweme.arch.helper.CommentEventForceFillWhiteList;
import com.ss.android.ugc.aweme.experiment.CommentTrackForceFillSettings;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11IU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11IU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String eventName, String paramName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        if (!((Boolean) CommentTrackForceFillSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        C11IS c11is = CommentEventForceFillWhiteList.LIZ;
        if (CommentEventForceFillWhiteList.LIZIZ.contains(paramName)) {
            return true;
        }
        C11IS c11is2 = CommentEventForceFillWhiteList.LIZ;
        Intrinsics.checkNotNullParameter(c11is2, "<this>");
        if (((LinkedHashMap) c11is2.LIZ).get(eventName) == null) {
            return false;
        }
        throw null;
    }
}
