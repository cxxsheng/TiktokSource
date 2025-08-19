package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867270XtS {
    public static final void LIZ(String sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        EventBusWrapper.post(new C867260XtR(sourceType));
    }
}
