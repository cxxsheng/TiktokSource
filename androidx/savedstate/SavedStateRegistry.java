package androidx.savedstate;

import X.C1899780zQb;
import X.C2181621AJp;
import X.InterfaceC1303250juS;
import X.InterfaceC2181611AJo;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SavedStateRegistry {
    public static final /* synthetic */ int LJI = 0;
    public boolean LIZIZ;
    public Bundle LIZJ;
    public boolean LIZLLL;
    public C2181621AJp LJ;
    public final C1899780zQb<String, InterfaceC1303250juS> LIZ = new C1899780zQb<>();
    public boolean LJFF = true;

    public final InterfaceC1303250juS LIZ() {
        Iterator<Map.Entry<String, InterfaceC1303250juS>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            Map.Entry<String, InterfaceC1303250juS> components = it.next();
            Intrinsics.checkNotNullExpressionValue(components, "components");
            String key = components.getKey();
            InterfaceC1303250juS value = components.getValue();
            if (Intrinsics.areEqual(key, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                return value;
            }
        }
        return null;
    }

    public final Bundle consumeRestoredStateForKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZLLL) {
            Bundle bundle = this.LIZJ;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(key);
            Bundle bundle3 = this.LIZJ;
            if (bundle3 != null) {
                bundle3.remove(key);
            }
            Bundle bundle4 = this.LIZJ;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.LIZJ = null;
            return bundle2;
        }
        "You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString();
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public final void LIZJ(Class<? extends InterfaceC2181611AJo> clazz) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.LJFF) {
            C2181621AJp c2181621AJp = this.LJ;
            if (c2181621AJp == null) {
                c2181621AJp = new C2181621AJp(this);
            }
            this.LJ = c2181621AJp;
            try {
                clazz.getDeclaredConstructor(new Class[0]);
                C2181621AJp c2181621AJp2 = this.LJ;
                if (c2181621AJp2 != null) {
                    String name = clazz.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
                    c2181621AJp2.a.add(name);
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Class ");
                sb.append(clazz.getSimpleName());
                sb.append(" must have default constructor in order to be automatically recreated");
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }
        "Can not perform this action after onSaveInstanceState".toString();
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public final void LIZIZ(String key, InterfaceC1303250juS provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.LIZ.LIZ(key, provider) == null) {
            return;
        }
        "SavedStateProvider with the given key is already registered".toString();
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }
}
