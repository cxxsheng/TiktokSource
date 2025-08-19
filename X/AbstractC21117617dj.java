package X;

import O.O;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21117617dj<OWNER extends MVIState<?>, T> implements InterfaceC21117017dd<OWNER, T> {
    public String a = "unknown";
    public volatile T b;
    public volatile int c;
    public final Function1<AbstractC21117617dj<OWNER, ?>, Unit> d;
    public final Function1<AbstractC21117617dj<OWNER, ?>, Unit> e;

    @Override // X.InterfaceC21117017dd
    public final String getName() {
        return this.a;
    }

    public final T LIZJ() {
        T t2 = this.b;
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No value present in StateProperty: ");
        sb.append(this);
        sb.append(". Please check corresponding ViewModel is bound.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public String toString() {
        String strRelease;
        String str = this.a;
        T t2 = this.b;
        if (t2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\"');
            sb.append(t2);
            sb.append('\"');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        return O.C("{ \"name\": \"", str, "@p\", \"value\": ", strRelease, " }");
    }

    public boolean LIZIZ(T t2) {
        boolean z = !Intrinsics.areEqual(this.b, t2);
        this.b = t2;
        return z;
    }

    public final void LIZ(T t2) {
        if (LIZIZ(t2)) {
            this.d.invoke(this);
            this.c++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC21117617dj(Object obj, Function1 function1, Function1 function12) {
        int i;
        this.d = function1;
        this.e = function12;
        this.b = obj;
        if (obj == 0) {
            i = 0;
        } else {
            i = 1;
        }
        this.c = i;
    }
}
