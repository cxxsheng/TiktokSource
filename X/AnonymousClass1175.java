package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.1175, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1175 {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final C113X LIZLLL;
    public final Map<String, String> LJ;
    public final LifecycleOwner LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid: ");
        sb.append(this.LIZ);
        sb.append(", actionType:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1175(String str, int i, AnonymousClass1174 anonymousClass1174) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = anonymousClass1174.LIZIZ;
        int i2 = anonymousClass1174.LIZJ;
        String str2 = anonymousClass1174.LIZLLL;
        str2 = str2 == null ? "" : str2;
        String str3 = anonymousClass1174.LJ;
        this.LIZLLL = new C113X(i2, str2, str3 != null ? str3 : "", anonymousClass1174.LJI);
        this.LJ = anonymousClass1174.LJFF;
        this.LJFF = anonymousClass1174.LIZ;
    }
}
