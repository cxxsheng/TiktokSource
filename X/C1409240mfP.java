package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409240mfP {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fake_notes_");
        sb.append(publishId);
        return StringBuilderCache.release(sb);
    }
}
