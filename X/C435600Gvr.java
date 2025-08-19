package X;

import com.ss.android.messagebus.Subscriber;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Gvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435600Gvr {
    public final Map<C435570Gvo, CopyOnWriteArrayList<C435590Gvq>> LIZ;

    public C435600Gvr(Map<C435570Gvo, CopyOnWriteArrayList<C435590Gvq>> map) {
        this.LIZ = map;
    }

    public final void LIZIZ(Object obj) {
        Iterator<CopyOnWriteArrayList<C435590Gvq>> it = this.LIZ.values().iterator();
        LinkedList linkedList = new LinkedList();
        while (it.hasNext()) {
            CopyOnWriteArrayList<C435590Gvq> next = it.next();
            if (next != null) {
                Iterator<C435590Gvq> it2 = next.iterator();
                while (it2.hasNext()) {
                    C435590Gvq next2 = it2.next();
                    Object obj2 = next2.LIZ.get();
                    if (obj2 != null && obj2.equals(obj)) {
                        linkedList.add(next2);
                    }
                }
                next.removeAll(linkedList);
                linkedList.clear();
                if (next.size() == 0) {
                }
            }
            it.remove();
        }
    }

    public final void LIZ(Object obj) throws SecurityException {
        Class<?>[] parameterTypes;
        if (this.LIZ == null) {
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            if (!name.startsWith("java.") && !name.startsWith("javax.") && !name.startsWith("android.")) {
                for (Method method : superclass.getDeclaredMethods()) {
                    Subscriber subscriber = (Subscriber) method.getAnnotation(Subscriber.class);
                    if (subscriber != null && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == 1) {
                        Class<?> cls = parameterTypes[0];
                        if (cls.equals(Boolean.TYPE)) {
                            cls = Boolean.class;
                        } else if (cls.equals(Integer.TYPE)) {
                            cls = Integer.class;
                        } else if (cls.equals(Float.TYPE)) {
                            cls = Float.class;
                        } else if (cls.equals(Double.TYPE)) {
                            cls = Double.class;
                        }
                        C435570Gvo c435570Gvo = new C435570Gvo(cls, subscriber.tag());
                        C435580Gvp c435580Gvp = new C435580Gvp(method, c435570Gvo, subscriber.mode());
                        CopyOnWriteArrayList<C435590Gvq> copyOnWriteArrayList = this.LIZ.get(c435570Gvo);
                        if (copyOnWriteArrayList == null) {
                            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                        }
                        C435590Gvq c435590Gvq = new C435590Gvq(obj, c435580Gvp);
                        if (!copyOnWriteArrayList.contains(c435590Gvq)) {
                            copyOnWriteArrayList.add(c435590Gvq);
                            this.LIZ.put(c435570Gvo, copyOnWriteArrayList);
                        }
                    }
                }
            } else {
                return;
            }
        }
    }
}
