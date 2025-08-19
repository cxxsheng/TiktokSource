package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoEditUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715840Rvn extends LogicComponent<InterfaceC709100Rkv> implements InterfaceC709100Rkv, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C715840Rvn b;
    public final Map<Object, List<AbstractC715900Rvt<? extends InterfaceC715850Rvo>>> c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C715840Rvn(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new LinkedHashMap();
    }

    @Override // X.InterfaceC709100Rkv
    public final boolean Yw0(InterfaceC715850Rvo editPageEvent) {
        Intrinsics.checkNotNullParameter(editPageEvent, "editPageEvent");
        List<AbstractC715900Rvt<? extends InterfaceC715850Rvo>> listLIZ = (List) ((LinkedHashMap) this.c).get(editPageEvent.getClass());
        if (listLIZ == null) {
            ObjectContainer diContainer = this.a;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            listLIZ = editPageEvent.LIZ(diContainer);
            this.c.put(editPageEvent.getClass(), listLIZ);
        }
        if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
            return false;
        }
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            AbstractC715900Rvt abstractC715900Rvt = (AbstractC715900Rvt) it.next();
            abstractC715900Rvt.getClass();
            FamiliarVideoEditUtil familiarVideoEditUtil = FamiliarVideoEditUtil.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC715900Rvt.getClass());
            sb.append("_consume_event");
            familiarVideoEditUtil.beginSection(StringBuilderCache.release(sb));
            boolean zLIZ = abstractC715900Rvt.LIZ(editPageEvent);
            familiarVideoEditUtil.endSection();
            if (zLIZ) {
                return true;
            }
        }
        return false;
    }
}
