package X;

import com.ss.android.ugc.aweme.poi.virgo.TaskStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336801GSl {
    public static final boolean LIZ(InterfaceC2336721GSd interfaceC2336721GSd) {
        Intrinsics.checkNotNullParameter(interfaceC2336721GSd, "<this>");
        if (interfaceC2336721GSd.status().getValue() != TaskStatus.FINISHED && interfaceC2336721GSd.status().getValue() != TaskStatus.PENDING && interfaceC2336721GSd.status().getValue() != TaskStatus.DISCARDED) {
            return true;
        }
        return false;
    }
}
