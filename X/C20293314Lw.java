package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293314Lw {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Bundle LIZ = new Bundle();

    public final String LIZ() {
        return LIZIZ("from_group_id", null);
    }

    public final String LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getString(key, str);
    }
}
