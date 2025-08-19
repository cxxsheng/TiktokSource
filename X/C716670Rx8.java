package X;

import com.bytedance.objectcontainer.ObjectContainer;
import java.util.LinkedHashMap;

/* renamed from: X.0Rx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C716670Rx8<CHILD> {
    public final Class<CHILD> LIZ;
    public final String LIZIZ;
    public final /* synthetic */ C716760RxH LIZJ;

    public final void LIZ(Class... clsArr) {
        for (Class cls : clsArr) {
            C716760RxH c716760RxH = this.LIZJ;
            final Class<CHILD> cls2 = this.LIZ;
            final String str = this.LIZIZ;
            c716760RxH.getClass();
            AbstractC716790RxK<Object> abstractC716790RxK = new AbstractC716790RxK<Object>() { // from class: X.0Rmw
                @Override // X.AbstractC716790RxK
                public final Object LIZIZ(ObjectContainer objectContainer) {
                    return objectContainer.LJII(str, cls2);
                }
            };
            Object obj = ((LinkedHashMap) c716760RxH.LIZJ).get(new C550301yU(str, cls2));
            if (obj != null) {
                if (obj instanceof C716770RxI) {
                    c716760RxH.LIZLLL(cls, str, abstractC716790RxK);
                } else {
                    c716760RxH.LIZIZ(cls, str, abstractC716790RxK);
                }
            } else {
                throw new IllegalStateException("isSrcSingleton can't find src provider");
            }
        }
    }

    public C716670Rx8(C716760RxH c716760RxH, Class<CHILD> cls, String str) {
        this.LIZJ = c716760RxH;
        this.LIZ = cls;
        this.LIZIZ = str;
    }
}
