package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;

/* renamed from: X.1GYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2338481GYx implements Comparable<C2338481GYx> {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final String a;
    public Regex b;
    public final C2338491GYy c;

    public Regex LIZLLL() {
        Regex regex = this.b;
        if (regex == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_regex");
            return null;
        }
        return regex;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2338481GYx.class, "regex", "getRegex()Lkotlin/text/Regex;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        d = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final Regex LIZJ() {
        C2338491GYy c2338491GYy = this.c;
        KProperty<Object> property = d[0];
        c2338491GYy.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return c2338491GYy.LIZ.LIZLLL();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(": [");
        sb.append(LIZJ());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2338481GYx other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.LIZJ().getPattern().length() - LIZJ().getPattern().length();
    }

    public C2338481GYx(String bid, Regex regex) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.a = bid;
        this.c = new C2338491GYy(this);
        if (regex != null) {
            this.b = regex;
        }
    }
}
