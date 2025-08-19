package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565660M0j {
    public final LifecycleOwner LIZ;
    public final ConcurrentHashMap<Class<? extends InterfaceC565670M0k>, Set<String>> LIZIZ;

    public C565660M0j(LifecycleOwner rootLifecycleOwner) {
        Intrinsics.checkNotNullParameter(rootLifecycleOwner, "rootLifecycleOwner");
        this.LIZ = rootLifecycleOwner;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final <T extends InterfaceC565670M0k> T LIZIZ(Class<T> clazz) {
        String str;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Set<String> set = this.LIZIZ.get(clazz);
        if (set != null && (str = (String) CollectionsKt___CollectionsKt.first(set)) != null) {
            C788130Up6.LIZ.getClass();
            return (T) C788130Up6.LJI(clazz, str);
        }
        return null;
    }

    public final <T extends InterfaceC565670M0k> void LIZ(Class<T> clazz, T ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(clazz.getName());
        sb.append('_');
        sb.append(lifecycleOwner.hashCode());
        sb.append('_');
        ability.eC();
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        Set<String> set = this.LIZIZ.get(clazz);
        if (set != null) {
            set.add(strRelease);
        } else {
            this.LIZIZ.put(clazz, SetsKt__SetsKt.mutableSetOf(strRelease));
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZJ(clazz, ability, strRelease, lifecycleOwner);
    }
}
