package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683380QkX extends LogicComponent<InterfaceC683400QkZ> implements InterfaceC683400QkZ, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C683380QkX b;
    public final Map<Object, List<AbstractC683410Qka<? extends InterfaceC683390QkY>>> c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C683380QkX(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new LinkedHashMap();
    }

    public final boolean s0(InterfaceC683390QkY recordPageEvent) {
        Intrinsics.checkNotNullParameter(recordPageEvent, "recordPageEvent");
        List<AbstractC683410Qka<? extends InterfaceC683390QkY>> listLIZ = (List) ((LinkedHashMap) this.c).get(recordPageEvent.getClass());
        if (listLIZ == null) {
            ObjectContainer diContainer = this.a;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            listLIZ = recordPageEvent.LIZ(diContainer);
            this.c.put(recordPageEvent.getClass(), listLIZ);
        }
        if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
            return false;
        }
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            AbstractC683410Qka abstractC683410Qka = (AbstractC683410Qka) it.next();
            abstractC683410Qka.getClass();
            FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC683410Qka.getClass());
            sb.append("_consume_event");
            familiarRecordPageUtil.beginSection(StringBuilderCache.release(sb));
            boolean zLIZ = abstractC683410Qka.LIZ(recordPageEvent);
            familiarRecordPageUtil.endSection();
            if (zLIZ) {
                return true;
            }
        }
        return false;
    }
}
