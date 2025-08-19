package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0F5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C388510F5a extends ViewModel {
    public final Map<KClass<?>, C383601Uh<?>> a = new LinkedHashMap();

    public void Yk1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KlayViewModel:#");
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getQualifiedName());
        sb.append(" onCreated");
        C0F5W.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KlayViewModel:#");
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getQualifiedName());
        sb.append(" onCleared");
        C0F5W.LIZ(StringBuilderCache.release(sb));
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            ((Map.Entry) it.next()).getValue().getClass();
        }
        ((LinkedHashMap) this.a).clear();
    }
}
