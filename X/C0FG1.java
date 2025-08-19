package X;

import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS184S1100000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FG1, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FG1<T> {
    public final String LIZ;
    public volatile T LIZIZ;

    public abstract T LIZ();

    public abstract T LIZIZ();

    public abstract String LIZJ();

    public abstract Class<T> LIZLLL();

    public final T LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hangout_widget_");
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(LIZJ());
        String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = HangoutWidgetUtils.LIZ;
        HangoutWidgetUtils.LJ(this, new ALambdaS839S0100000_8(this, (C0FG1<Object>) 75), new ALambdaS184S1100000_8((C0FG1) this, (C0FG1<Object>) strRelease, (String) 0));
        T t2 = this.LIZIZ;
        if (t2 == null) {
            return LIZ();
        }
        return t2;
    }

    public C0FG1(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = category;
    }
}
