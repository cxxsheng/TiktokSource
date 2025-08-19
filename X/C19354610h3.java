package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.10h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19354610h3 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final InterfaceC19356110hI LIZ;
    public final Function1<Function1<? super Boolean, Unit>, Unit> LIZIZ;
    public final Activity LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsPermissionRequest:\n            activity=");
        sb.append(this.LIZJ);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C19354610h3(Activity activity, C19355010h7 c19355010h7) {
        this.LIZJ = activity;
        this.LIZ = c19355010h7.LIZ;
        this.LIZIZ = c19355010h7.LIZIZ;
    }
}
