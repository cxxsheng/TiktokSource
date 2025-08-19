package X;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "PrivacyMonitorData.build()", imports = {""}))
/* renamed from: X.0W3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821320W3r {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public Map<String, String> LJI;

    public final C821330W3s LIZ() {
        return new C821330W3s(this);
    }

    public C821320W3r(String event, int i, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = -1;
    }
}
