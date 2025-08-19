package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.az;
import com.amap.api.maps2d.MapsInitializer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class bv extends f<bs, bs> implements cc {
    public an c;
    public am d;

    @Override // com.amap.api.mapcore2d.f
    public int f() {
        return 4;
    }

    @Override // com.amap.api.mapcore2d.f
    public int g() {
        return 1;
    }

    @Override // com.amap.api.mapcore2d.aw
    public void i() {
        a(false, false);
    }

    private boolean j() {
        az.a aVar;
        bn<an> bnVar;
        az azVar = this.b;
        if (azVar == null || (aVar = azVar.e) == null || (bnVar = aVar.a) == null || bnVar.size() <= 0) {
            return false;
        }
        return this.c.a();
    }

    @Override // com.amap.api.mapcore2d.f, com.amap.api.mapcore2d.aw
    public void b() {
        az.c cVar;
        super.b();
        this.d.clear();
        az azVar = this.b;
        if (azVar != null && (cVar = azVar.c) != null) {
            cVar.b(this);
        }
        this.b = null;
    }

    private boolean a(bs bsVar) {
        if (bsVar != null && bsVar.h >= 0) {
            return false;
        }
        return true;
    }

    private void c(ArrayList<bs> arrayList) {
        int size;
        if (arrayList == null || this.d == null || (size = arrayList.size()) == 0) {
            return;
        }
        for (int i = 0; i < size; i++) {
            this.d.a(arrayList.get(i));
        }
    }

    public void a(List<bs> list) {
        int size;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        int i = 0;
        while (i < size) {
            if (!this.d.b(list.get(i))) {
                list.remove(i);
                i--;
                size--;
            }
            i++;
        }
    }

    @Override // com.amap.api.mapcore2d.f
    public ArrayList<bs> a(ArrayList<bs> arrayList) {
        az azVar;
        az.a aVar;
        az.a aVar2;
        ArrayList<bs> arrayList2 = null;
        if (arrayList != null && arrayList.size() != 0 && (azVar = this.b) != null && (aVar = azVar.e) != null && aVar.a != null) {
            a((List<bs>) arrayList);
            if (arrayList.size() == 0) {
                return null;
            }
            an anVar = this.c;
            if (anVar.j != null || anVar.k != null) {
                bw bwVar = new bw(arrayList, anVar.k);
                bwVar.a(this.c);
                ArrayList<bs> arrayListA = bwVar.a();
                bwVar.a((an) null);
                arrayList2 = arrayListA;
            }
            c(arrayList);
            az azVar2 = this.b;
            if (azVar2 != null && (aVar2 = azVar2.e) != null) {
                aVar2.b();
            }
        }
        return arrayList2;
    }

    @Override // com.amap.api.mapcore2d.f
    public ArrayList<bs> b(ArrayList<bs> arrayList) {
        int size;
        az.a aVar;
        bn<an> bnVar;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return null;
        }
        int i = 0;
        ArrayList<bs> arrayList2 = null;
        int iA = -1;
        while (i < size) {
            try {
                bs bsVar = arrayList.get(i);
                if (bsVar != null) {
                    az azVar = this.b;
                    if (azVar == null || (aVar = azVar.e) == null || (bnVar = aVar.a) == null) {
                        return null;
                    }
                    bnVar.size();
                    if (this.c.f) {
                        try {
                            if (!MapsInitializer.getUpdateDataActiveEnable() || !q.b()) {
                                iA = this.c.o.a(bsVar);
                            } else {
                                iA = -1;
                            }
                        } catch (Throwable th) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        if (iA >= 0) {
                            arrayList.remove(i);
                            size--;
                            i--;
                            bn<bs> bnVar2 = this.c.p;
                            if (bnVar2 != null) {
                                synchronized (bnVar2) {
                                    Iterator<bs> it = bnVar2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        bs next = it.next();
                                        if (next != null && next.equals(bsVar)) {
                                            next.h = iA;
                                            this.b.e.b();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList<>();
                            }
                            bs bsVar2 = new bs(bsVar);
                            bsVar2.a = -1;
                            arrayList2.add(bsVar2);
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            } catch (Throwable unused) {
            }
        }
        return arrayList2;
    }

    public bv(az azVar, an anVar) {
        super(azVar);
        this.d = new am();
        this.c = anVar;
        this.a = new br();
        this.b.c.a(this);
        a();
    }

    private void a(ArrayList<bs> arrayList, boolean z) {
        if (this.a != null && arrayList != null && arrayList.size() != 0) {
            this.a.a(arrayList, z);
        }
    }

    @Override // com.amap.api.mapcore2d.cc
    public void a(boolean z, boolean z2) {
        try {
            if (!j()) {
                return;
            }
            av avVar = this.b.h;
            ArrayList<bs> arrayListA = avVar.a(avVar.l, avVar.b(), this.b.c.c(), this.b.c.d());
            if (arrayListA == null || arrayListA.size() <= 0) {
                return;
            }
            ArrayList<bs> arrayListA2 = a(arrayListA, this.c, this.b.c.e(), z2);
            if (arrayListA2 != null) {
                a(arrayListA2, true);
                arrayListA2.clear();
            }
            arrayListA.clear();
            this.b.c.g().invalidate();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private ArrayList<bs> a(ArrayList<bs> arrayList, an anVar, float f, boolean z) {
        bn<bs> bnVar;
        int size;
        ArrayList<bs> arrayList2 = new ArrayList<>();
        if (arrayList == null || anVar == null || !anVar.a() || (bnVar = anVar.p) == null) {
            return null;
        }
        bnVar.clear();
        if (f > anVar.c || f < anVar.d || (size = arrayList.size()) <= 0) {
            return null;
        }
        for (int i = 0; i < size; i++) {
            try {
                bs bsVar = arrayList.get(i);
                if (bsVar != null) {
                    int iA = anVar.n.a(bsVar.c());
                    bs bsVar2 = new bs(bsVar.b, bsVar.c, bsVar.d, anVar.l);
                    bsVar2.h = iA;
                    bsVar2.g = bsVar.g;
                    anVar.p.add(bsVar2);
                    if (a(bsVar2) && !z && !this.d.contains(bsVar2)) {
                        if (!anVar.f) {
                            bsVar2.a = -1;
                        }
                        arrayList2.add(bsVar2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList2;
    }
}
