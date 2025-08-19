package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206890hP2 implements InterfaceC1206880hP1 {
    public final Map<StateType, Object> LIZ = new LinkedHashMap();
    public final Map<StateType, List<InterfaceC1207070hPK>> LIZIZ = new LinkedHashMap();

    @Override // X.InterfaceC1206880hP1
    public final <T extends InterfaceC1195490h6e<?>> T LIZ(StateType stateType) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        Object obj = ((LinkedHashMap) this.LIZ).get(stateType);
        if (obj instanceof InterfaceC1195490h6e) {
            return (T) obj;
        }
        return null;
    }

    @Override // X.InterfaceC1206880hP1
    public final void LIZIZ(List<? extends StateType> stateTypeList, InterfaceC1207070hPK receiver) {
        Intrinsics.checkNotNullParameter(stateTypeList, "stateTypeList");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Iterator<T> it = stateTypeList.iterator();
        while (it.hasNext()) {
            List list = (List) ((LinkedHashMap) this.LIZIZ).get(it.next());
            if (list != null) {
                list.remove(receiver);
            }
        }
    }

    public final void LIZJ(final StateType stateType, AbstractC1206910hP4 state) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        Intrinsics.checkNotNullParameter(state, "state");
        if (((LinkedHashMap) this.LIZ).get(stateType) != null) {
            return;
        }
        this.LIZ.put(stateType, state);
        state.LIZ(new InterfaceC1206940hP7<Object>() { // from class: X.0hP3
            @Override // X.InterfaceC1206940hP7
            public final void LLIZ(Object obj, Object obj2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateChanged stateType=");
                sb.append(stateType);
                sb.append(", oldState=");
                sb.append(obj);
                sb.append(", newState=");
                sb.append(obj2);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                List list = (List) ((LinkedHashMap) this.LIZIZ).get(stateType);
                if (list != null) {
                    StateType stateType2 = stateType;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1207070hPK) it.next()).LJLIIIL(stateType2, obj2);
                    }
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1206880hP1
    public final void LJIJJLI(List<? extends StateType> stateTypeList, InterfaceC1207070hPK receiver) {
        Intrinsics.checkNotNullParameter(stateTypeList, "stateTypeList");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        for (Object obj : stateTypeList) {
            Map<StateType, List<InterfaceC1207070hPK>> map = this.LIZIZ;
            List arrayList = (List) ((LinkedHashMap) map).get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(receiver);
            map.put(obj, arrayList);
        }
    }
}
