package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691130Qx2 {
    public static final void LIZ(EventMapBuilder eventMapBuilder) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        C690830QwY.LIZ.getClass();
        if (C690830QwY.LIZ()) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilder.appendParam("beautify_status", str);
    }
}
