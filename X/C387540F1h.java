package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387540F1h implements Comparable<C387540F1h> {
    public static final C387540F1h b;
    public static final C387540F1h c;
    public static final C387540F1h d;
    public static final C387540F1h e;
    public static final C387540F1h f;
    public static final C387540F1h g;
    public static final C387540F1h h;
    public static final C387540F1h i;
    public static final C387540F1h j;
    public static final C387540F1h k;
    public static final C387540F1h l;

    /* renamed from: m, reason: collision with root package name */
    public static final C387540F1h f1533m;
    public static final List<C387540F1h> n;
    public final int a;

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontWeight(weight=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C387540F1h c387540F1h = new C387540F1h(100);
        C387540F1h c387540F1h2 = new C387540F1h(CameraPositionSearchWaitTime.DEFAULT);
        C387540F1h c387540F1h3 = new C387540F1h(300);
        C387540F1h c387540F1h4 = new C387540F1h(400);
        b = c387540F1h4;
        C387540F1h c387540F1h5 = new C387540F1h(LivePhotoEditExperiments.DEFAULT);
        c = c387540F1h5;
        C387540F1h c387540F1h6 = new C387540F1h(600);
        d = c387540F1h6;
        C387540F1h c387540F1h7 = new C387540F1h(700);
        e = c387540F1h7;
        C387540F1h c387540F1h8 = new C387540F1h(800);
        C387540F1h c387540F1h9 = new C387540F1h(900);
        f = c387540F1h2;
        g = c387540F1h3;
        h = c387540F1h4;
        i = c387540F1h5;
        j = c387540F1h6;
        k = c387540F1h7;
        l = c387540F1h8;
        f1533m = c387540F1h9;
        n = CollectionsKt__CollectionsKt.listOf((Object[]) new C387540F1h[]{c387540F1h, c387540F1h2, c387540F1h3, c387540F1h4, c387540F1h5, c387540F1h6, c387540F1h7, c387540F1h8, c387540F1h9});
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C387540F1h c387540F1h) {
        return Intrinsics.compare(this.a, c387540F1h.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C387540F1h) && this.a == ((C387540F1h) obj).a) {
            return true;
        }
        return false;
    }

    public C387540F1h(int i2) {
        this.a = i2;
        if (1 <= i2 && i2 < 1001) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Font weight can be in range [1, 1000]. Current value: ");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
