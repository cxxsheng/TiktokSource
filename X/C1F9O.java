package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1F9O, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F9O {
    public static final Map<String, AbstractC725402ld> LIZ;
    public static final Map<String, AbstractC725402ld> LIZIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        HashMap map2 = new HashMap();
        LIZIZ = map2;
        map.put("in", new AbstractC725402ld() { // from class: X.1GIH
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                ArrayList arrayList = new ArrayList();
                if (listLIZIZ2.get(0) instanceof C1GIC) {
                    C1GIA c1gia = new C1GIA(((C1GIC) listLIZIZ2.get(0)).LIZJ) { // from class: X.1GI5
                        public final String LIZJ;

                        {
                            this.LIZJ = str;
                        }

                        @Override // X.C1GIA
                        public final Object LIZLLL(C1GI8 c1gi8) {
                            return c1gi8.LIZ.get(this.LIZJ);
                        }

                        @Override // X.C1GIA
                        public final boolean LIZIZ(C1GI8 c1gi8) {
                            C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
                            if (super.LIZIZ(c1gi8) && c1gi6LIZ.LIZIZ) {
                                return true;
                            }
                            return false;
                        }

                        @Override // X.C1GIA
                        public final void LJ(C1GI8 c1gi8, C1GIA c1gia2) {
                            c1gi8.LIZ(this).LIZ = true;
                            C1GI6 c1gi6LIZ = c1gi8.LIZ(this);
                            try {
                                String str = (String) c1gia2.LIZLLL(c1gi8);
                                Object obj = c1gi8.LIZ.get(this.LIZJ);
                                if (obj instanceof Collection) {
                                    if (((Collection) obj).contains(str)) {
                                        c1gi6LIZ.LIZIZ = true;
                                    }
                                } else if (obj instanceof Object[]) {
                                    for (Object obj2 : (Object[]) obj) {
                                        if (obj2.equals(str)) {
                                            c1gi6LIZ.LIZIZ = true;
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.rul3.fff.nod.InGraphNode", "onVisit", "java/lang/Exception", ProfileManager.VERSION);
                                c1gi6LIZ.LIZIZ = false;
                            }
                        }
                    };
                    c1gic.LIZ(c1gia);
                    arrayList.add(c1gia);
                } else {
                    Object obj = ((C725602lf) listLIZIZ2.get(0)).LIZJ;
                    if (obj instanceof Iterable) {
                        for (Object obj2 : (Iterable) obj) {
                            C1GIA c1giaLIZ = c725102la.LIZ(obj2);
                            c1gic.LJI(obj2, c1giaLIZ);
                            arrayList.add(c1giaLIZ);
                        }
                    } else if (obj instanceof Object[]) {
                        for (Object obj3 : (Object[]) obj) {
                            C1GIA c1giaLIZ2 = c725102la.LIZ(obj3);
                            c1gic.LJI(obj3, c1giaLIZ2);
                            arrayList.add(c1giaLIZ2);
                        }
                    }
                }
                return arrayList;
            }
        });
        map.put("isIntersect", new AbstractC725402ld() { // from class: X.1GIJ
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                c1gic.LJ = true;
                Object obj = ((C725602lf) listLIZIZ2.get(0)).LIZJ;
                ArrayList arrayList = new ArrayList();
                if (obj instanceof Iterable) {
                    for (Object obj2 : (Iterable) obj) {
                        C1GIA c1giaLIZ = c725102la.LIZ(obj2);
                        c1gic.LJI(obj2, c1giaLIZ);
                        arrayList.add(c1giaLIZ);
                    }
                } else if (obj instanceof Object[]) {
                    for (Object obj3 : (Object[]) obj) {
                        C1GIA c1giaLIZ2 = c725102la.LIZ(obj3);
                        c1gic.LJI(obj3, c1giaLIZ2);
                        arrayList.add(c1giaLIZ2);
                    }
                }
                return arrayList;
            }
        });
        map.put("out", new AbstractC725402ld() { // from class: X.1GII
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                Object obj = ((C725602lf) listLIZIZ2.get(0)).LIZJ;
                C1GI9 c1gi9 = new C1GI9();
                c725102la.LIZLLL.add(c1gi9);
                if (obj instanceof Iterable) {
                    for (Object obj2 : (Iterable) obj) {
                        C1GIA c1giaLIZ = c725102la.LIZ(obj2);
                        c1gic.LJI(obj2, c1giaLIZ);
                        c1giaLIZ.LIZ(c1gi9);
                    }
                } else if (obj instanceof Object[]) {
                    for (Object obj3 : (Object[]) obj) {
                        C1GIA c1giaLIZ2 = c725102la.LIZ(obj3);
                        c1gic.LJI(obj3, c1giaLIZ2);
                        c1giaLIZ2.LIZ(c1gi9);
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(c1gi9);
                return arrayList;
            }
        });
        map.put("==", new AbstractC725402ld() { // from class: X.1GIM
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                C725602lf c725602lf = (C725602lf) listLIZIZ2.get(0);
                c1gic.LJI(c725602lf.LIZJ, c725602lf);
                ArrayList arrayList = new ArrayList();
                arrayList.add(c725602lf);
                return arrayList;
            }
        });
        map.put("!=", new AbstractC725402ld() { // from class: X.1GIL
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                C1GIC c1gic = (C1GIC) listLIZIZ.get(0);
                C725602lf c725602lf = (C725602lf) listLIZIZ2.get(0);
                Object obj = c725602lf.LIZJ;
                C1GI9 c1gi9 = new C1GI9();
                c725102la.LIZLLL.add(c1gi9);
                c1gic.LJI(obj, c725602lf);
                c725602lf.LIZ(c1gi9);
                ArrayList arrayList = new ArrayList();
                arrayList.add(c1gi9);
                return arrayList;
            }
        });
        map.put("&&", new AbstractC725402ld() { // from class: X.1GIK
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                C1GID c1gid = new C1GID();
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                Iterator<C1GIA> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1gid.LIZJ);
                }
                Iterator<C1GIA> it2 = listLIZIZ2.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(c1gid.LIZLLL);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(c1gid);
                return arrayList;
            }
        });
        map.put("||", new AbstractC725402ld() { // from class: X.1GIN
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listLIZIZ);
                arrayList.addAll(listLIZIZ2);
                return arrayList;
            }
        });
        map.put("matches", new C1GIG() { // from class: X.1F9S
            @Override // X.C1GIG
            public final C1GIA LIZJ(Collection<String> collection) {
                return new C1GI3(collection);
            }
        });
        map.put("endwith", new C1GIG() { // from class: X.1F9R
            @Override // X.C1GIG
            public final C1GIA LIZJ(final Collection<String> collection) {
                return new C1GI4(collection) { // from class: X.1F9V
                    @Override // X.C1GI4
                    public final boolean LJI(String str, String str2) {
                        if (str != null && str2 != null) {
                            return str.endsWith(str2);
                        }
                        return false;
                    }
                };
            }
        });
        map.put("startwith", new C1GIG() { // from class: X.1F9T
            @Override // X.C1GIG
            public final C1GIA LIZJ(final Collection<String> collection) {
                return new C1GI4(collection) { // from class: X.1F9W
                    @Override // X.C1GI4
                    public final boolean LJI(String str, String str2) {
                        if (str != null && str2 != null) {
                            return str.startsWith(str2);
                        }
                        return false;
                    }
                };
            }
        });
        map.put("contains", new C1GIG() { // from class: X.1F9Q
            @Override // X.C1GIG
            public final C1GIA LIZJ(final Collection<String> collection) {
                return new C1GI4(collection) { // from class: X.1F9U
                    @Override // X.C1GI4
                    public final boolean LJI(String str, String str2) {
                        if (str != null && str2 != null) {
                            return str.contains(str2);
                        }
                        return false;
                    }
                };
            }
        });
        map.put("!", new AbstractC725402ld() { // from class: X.02lc
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
                C1GI9 c1gi9 = new C1GI9();
                c725102la.LIZLLL.add(c1gi9);
                Iterator<C1GIA> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1gi9);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(c1gi9);
                return arrayList;
            }
        });
        map2.put("array", new AbstractC725402ld() { // from class: X.02lb
            @Override // X.AbstractC725402ld
            public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
                ArrayList arrayList = new ArrayList();
                ArrayList<C724902lY> arrayList2 = c724902lY.LIZIZ;
                if (arrayList2 != null) {
                    Iterator<C724902lY> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C719802kj) it.next().LIZ).LIZ);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new C725602lf(arrayList));
                return arrayList3;
            }
        });
    }
}
