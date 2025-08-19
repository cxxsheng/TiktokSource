package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536080KtX extends LogicComponent<C0S5C> implements C0S5C, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Set<String> b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0S5C
    public final void qJ(String... tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        CollectionsKt__MutableCollectionsKt.addAll(this.b, tags);
    }

    public C536080KtX(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new LinkedHashSet();
    }

    @Override // X.C0S5C
    public final boolean nI0(Effect sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> tags = sticker.getTags();
        if (tags != null) {
            if ((tags instanceof Collection) && tags.isEmpty()) {
                return false;
            }
            Iterator<T> it = tags.iterator();
            while (it.hasNext()) {
                if (this.b.contains(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
