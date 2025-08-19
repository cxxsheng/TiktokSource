package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503200Jhb {
    public static final String LIZ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
