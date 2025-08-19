package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665950PxW extends C0CHR {
    public List<C665270PwQ> b = new ArrayList();
    public List<C665270PwQ> c = new ArrayList();
    public List<C665270PwQ> d = new ArrayList();

    @Override // X.C0CHV
    public final void LIZIZ() {
    }

    @Override // X.C0CHV
    public final void detach() {
    }

    public final void LJFF(C666850Pyy seatExtraObject) {
        Intrinsics.checkNotNullParameter(seatExtraObject, "seatExtraObject");
        int i = C666970PzA.LIZ[seatExtraObject.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (seatExtraObject.LIZJ.isEmpty()) {
                            this.b.clear();
                            this.c.clear();
                            this.d.clear();
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSeatExtraObjectUpdate: \n updateByUidList = ");
                            sb.append(this.b);
                            sb.append(", \n removeList = ");
                            sb.append(seatExtraObject.LIZJ);
                            C307660Buz.LIZ("DynamicHandler", StringBuilderCache.release(sb), false);
                            List<C665270PwQ> list = this.b;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                C665270PwQ c665270PwQ = (C665270PwQ) obj;
                                List<C665270PwQ> list2 = seatExtraObject.LIZJ;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator<T> it = list2.iterator();
                                    while (it.hasNext()) {
                                        if (c665270PwQ.LIZ() == ((C665270PwQ) it.next()).LIZ()) {
                                            break;
                                        }
                                    }
                                }
                                arrayList.add(obj);
                            }
                            this.b = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                            List<C665270PwQ> list3 = this.c;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list3) {
                                C665270PwQ c665270PwQ2 = (C665270PwQ) obj2;
                                List<C665270PwQ> list4 = seatExtraObject.LIZJ;
                                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                    Iterator<T> it2 = list4.iterator();
                                    while (it2.hasNext()) {
                                        if (c665270PwQ2.LIZ() == ((C665270PwQ) it2.next()).LIZ()) {
                                            break;
                                        }
                                    }
                                }
                                arrayList2.add(obj2);
                            }
                            this.c = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                            List<C665270PwQ> list5 = this.d;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : list5) {
                                C665270PwQ c665270PwQ3 = (C665270PwQ) obj3;
                                List<C665270PwQ> list6 = seatExtraObject.LIZJ;
                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                    Iterator<T> it3 = list6.iterator();
                                    while (it3.hasNext()) {
                                        if (c665270PwQ3.LIZ() == ((C665270PwQ) it3.next()).LIZ()) {
                                            break;
                                        }
                                    }
                                }
                                arrayList3.add(obj3);
                            }
                            this.d = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                        }
                    }
                } else {
                    for (C665270PwQ c665270PwQ4 : seatExtraObject.LIZJ) {
                        Iterator<T> it4 = this.d.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                Object next = it4.next();
                                if (((C665270PwQ) next).LIZ() == c665270PwQ4.LIZ()) {
                                    if (next != null) {
                                        this.d.remove(next);
                                    }
                                }
                            }
                        }
                        this.d.add(c665270PwQ4);
                    }
                }
            } else {
                for (C665270PwQ c665270PwQ5 : seatExtraObject.LIZJ) {
                    Iterator<T> it5 = this.c.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Object next2 = it5.next();
                            C665270PwQ c665270PwQ6 = (C665270PwQ) next2;
                            if (c665270PwQ6.LIZIZ() == c665270PwQ5.LIZIZ() && c665270PwQ6.LIZ() == c665270PwQ5.LIZ()) {
                                if (next2 != null) {
                                    this.c.remove(next2);
                                }
                            }
                        }
                    }
                    this.c.add(c665270PwQ5);
                }
            }
        } else {
            List<C665270PwQ> list7 = this.b;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list7) {
                C665270PwQ c665270PwQ7 = (C665270PwQ) obj4;
                List<C665270PwQ> list8 = seatExtraObject.LIZJ;
                if (!(list8 instanceof Collection) || !list8.isEmpty()) {
                    Iterator<T> it6 = list8.iterator();
                    while (it6.hasNext()) {
                        if (c665270PwQ7.LIZ() == ((C665270PwQ) it6.next()).LIZ()) {
                            break;
                        }
                    }
                }
                arrayList4.add(obj4);
            }
            List<C665270PwQ> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            this.b = mutableList;
            mutableList.addAll(seatExtraObject.LIZJ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSeatExtraObjectUpdate: \n updateByUidList = ");
        sb2.append(this.b);
        sb2.append(", \n updateByPosList = ");
        sb2.append(this.c);
        sb2.append(", \n updateAllList = ");
        sb2.append(this.d);
        C307660Buz.LIZ("DynamicHandler", StringBuilderCache.release(sb2), false);
        LIZ().LJIILJJIL(new C666160Pxr(seatExtraObject.LIZ, this.b, this.c, this.d));
    }
}
