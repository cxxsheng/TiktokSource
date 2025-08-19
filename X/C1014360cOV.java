package X;

import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014360cOV {
    public String LIZIZ;
    public boolean LIZLLL;
    public boolean LIZ = true;
    public long LIZJ = -1;

    public final String toString() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
