package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HPC, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HPC {
    public final Map<Lifecycle.Event, List<C0HPB>> LIZ = new HashMap();
    public final Map<C0HPB, Lifecycle.Event> LIZIZ;

    public C0HPC(Map<C0HPB, Lifecycle.Event> map) {
        this.LIZIZ = map;
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            Object value = entry.getValue();
            List arrayList = (List) ((HashMap) this.LIZ).get(value);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.LIZ).put(value, arrayList);
            }
            arrayList.add(entry.getKey());
        }
    }

    public static void LIZ(List<C0HPB> list, LifecycleOwner lifecycleOwner, Lifecycle.Event event, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0HPB c0hpb = list.get(size);
                c0hpb.getClass();
                try {
                    int i = c0hpb.LIZ;
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2) {
                                c0hpb.LIZIZ.invoke(obj, lifecycleOwner, event);
                            }
                        } else {
                            c0hpb.LIZIZ.invoke(obj, lifecycleOwner);
                        }
                    } else {
                        c0hpb.LIZIZ.invoke(obj, new Object[0]);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
