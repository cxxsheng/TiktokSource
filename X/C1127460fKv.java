package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127460fKv {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final WeakReference<Activity> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        String str = this.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('_');
        String str3 = this.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1127460fKv(String str, String str2, String str3, int i) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (WeakReference<Activity>) null);
    }

    public C1127460fKv(String mFirstPage, String str, String str2, WeakReference<Activity> weakReference) {
        Intrinsics.checkNotNullParameter(mFirstPage, "mFirstPage");
        this.LIZ = mFirstPage;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = weakReference;
    }
}
