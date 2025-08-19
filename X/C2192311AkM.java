package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192311AkM {
    public static Object LIZ(Track track, Function0 function0) {
        Intrinsics.checkNotNullParameter(track, "<this>");
        if (track.getOnlyVipPlayable() && function0 != null) {
            return function0.invoke();
        }
        return null;
    }
}
