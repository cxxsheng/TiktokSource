package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190701Ahl {
    public static MediaResourceType LIZ(String str) {
        for (MediaResourceType mediaResourceType : MediaResourceType.values()) {
            if (Intrinsics.areEqual(mediaResourceType.getServerValue(), str)) {
                return mediaResourceType;
            }
        }
        return null;
    }
}
