package X;

import com.bytedance.event.tag.core.IEventBuilder;
import com.bytedance.event.tag.core.SendAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.168t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207688168t {
    public final C207686168r LIZ = C207685168q.LIZ;
    public final ArrayList<InterfaceC207680168l> LIZIZ;
    public final LinkedList<AnonymousClass1690> LIZJ;
    public InterfaceC207693168y LIZLLL;

    public final void LIZJ() {
        SendAction defaultSender = this.LIZ.LIZ.getDefaultSender();
        if (defaultSender == null) {
            return;
        }
        Iterator it = ((ArrayList) LIZIZ()).iterator();
        while (it.hasNext()) {
            defaultSender.send((InterfaceC207680168l) it.next());
        }
    }

    public final void LIZLLL() {
        Iterator<InterfaceC207680168l> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().getName().equals("anchor_entrance_click")) {
                return;
            }
        }
        this.LIZIZ.add(new C207684168p("anchor_entrance_click"));
    }

    public final List<InterfaceC207680168l> LIZIZ() {
        Iterator<InterfaceC207680168l> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC207680168l next = it.next();
            List<IEventBuilder> list = this.LIZ.LIZ.get(next.getName());
            if (!list.isEmpty()) {
                Iterator<IEventBuilder> it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next().build(next, this.LIZJ);
                }
                InterfaceC207693168y interfaceC207693168y = this.LIZLLL;
                if (interfaceC207693168y != null) {
                    interfaceC207693168y.LIZ(next);
                }
            }
        }
        return this.LIZIZ;
    }

    public final void LJII(final boolean z) {
        LIZ(new AbstractC207692168x(z) { // from class: X.168v
            public final boolean LIZIZ;

            @Override // X.AnonymousClass1690
            public final Object value() {
                return Boolean.valueOf(this.LIZIZ);
            }

            {
                super("is_from_image_slide");
                this.LIZIZ = z;
            }

            @Override // X.AbstractC207692168x, X.AnonymousClass1690
            public final boolean LIZ(Class cls, String str) {
                if ((!cls.isAssignableFrom(Boolean.TYPE) && !cls.isAssignableFrom(Boolean.class)) || !super.LIZ(cls, str)) {
                    return false;
                }
                return true;
            }
        });
    }

    public C207688168t(InterfaceC207680168l interfaceC207680168l) {
        ArrayList<InterfaceC207680168l> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        this.LIZJ = new LinkedList<>();
        this.LIZLLL = null;
        arrayList.add(interfaceC207680168l);
    }

    public final void LIZ(AnonymousClass1690 anonymousClass1690) {
        if (anonymousClass1690 instanceof AbstractC207692168x) {
            this.LIZJ.add(0, anonymousClass1690);
        } else {
            this.LIZJ.add(anonymousClass1690);
        }
    }

    public C207688168t(String str) {
        ArrayList<InterfaceC207680168l> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        this.LIZJ = new LinkedList<>();
        this.LIZLLL = null;
        arrayList.add(new C207684168p(str));
    }

    public final void LJFF(final Object obj) {
        if (obj.getClass().isPrimitive()) {
            return;
        }
        Iterator<AnonymousClass1690> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(obj.getClass(), "")) {
                return;
            }
        }
        LIZ(new AnonymousClass1690(obj) { // from class: X.168z
            public final Object LIZ;

            @Override // X.AnonymousClass1690
            public final Object value() {
                return this.LIZ;
            }

            {
                this.LIZ = obj;
            }

            @Override // X.AnonymousClass1690
            public final boolean LIZ(Class cls, String str) {
                if (cls == this.LIZ.getClass()) {
                    return true;
                }
                return false;
            }
        });
    }

    public final void LJ(final int i, final String str) {
        LIZ(new AbstractC207692168x(str, i) { // from class: X.168u
            public final int LIZIZ;

            @Override // X.AnonymousClass1690
            public final Object value() {
                return Integer.valueOf(this.LIZIZ);
            }

            {
                this.LIZIZ = i;
            }

            @Override // X.AbstractC207692168x, X.AnonymousClass1690
            public final boolean LIZ(Class cls, String str2) {
                if ((!cls.isAssignableFrom(Integer.TYPE) && !cls.isAssignableFrom(Integer.class)) || !super.LIZ(cls, str2)) {
                    return false;
                }
                return true;
            }
        });
    }

    public final void LJI(final Object obj, final String str) {
        LIZ(new AbstractC207692168x(str, obj) { // from class: X.168w
            public final Object LIZIZ;

            @Override // X.AnonymousClass1690
            public final Object value() {
                return this.LIZIZ;
            }

            {
                this.LIZIZ = obj;
            }

            @Override // X.AbstractC207692168x, X.AnonymousClass1690
            public final boolean LIZ(Class cls, String str2) {
                Object obj2 = this.LIZIZ;
                if ((obj2 == null || cls.isAssignableFrom(obj2.getClass())) && super.LIZ(cls, str2)) {
                    return true;
                }
                return false;
            }
        });
    }
}
