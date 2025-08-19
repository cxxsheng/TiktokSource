package X;

import androidx.collection.RenamedArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0H10, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H10 {
    public final String LIZ;
    public C434850Gue LIZJ;
    public C434850Gue LIZLLL;
    public final ReentrantLock LJ = new ReentrantLock();
    public final List<String> LJFF = new ArrayList(10);
    public final RenamedArrayMap LJI = new RenamedArrayMap();
    public final List<String> LJII = new ArrayList();
    public String LJIIIIZZ = null;
    public final Random LIZIZ = new Random(System.currentTimeMillis());

    public final List<String> LIZIZ() {
        List<String> list;
        this.LJ.lock();
        ArrayList arrayList = new ArrayList();
        C434850Gue c434850Gue = this.LIZLLL;
        if (c434850Gue != null && (list = c434850Gue.LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            arrayList.addAll(this.LIZLLL.LIZIZ);
        }
        this.LJ.unlock();
        return arrayList;
    }

    public final List<String> LIZJ() {
        List<String> list;
        this.LJ.lock();
        ArrayList arrayList = new ArrayList();
        C434850Gue c434850Gue = this.LIZJ;
        if (c434850Gue != null && (list = c434850Gue.LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            arrayList.addAll(this.LIZJ.LIZIZ);
        }
        this.LJ.unlock();
        return arrayList;
    }

    public final boolean LIZ() {
        ((ArrayList) this.LJFF).clear();
        C434850Gue c434850Gue = this.LIZJ;
        if (c434850Gue == null || this.LIZLLL == null) {
            return false;
        }
        if (((ArrayList) c434850Gue.LIZIZ).size() > 5) {
            ((ArrayList) this.LJFF).addAll(((ArrayList) this.LIZJ.LIZIZ).subList(0, 5));
        } else {
            ((ArrayList) this.LJFF).addAll(this.LIZJ.LIZIZ);
        }
        ArrayList arrayList = new ArrayList(this.LIZLLL.LIZIZ);
        arrayList.removeAll(this.LIZJ.LIZIZ);
        int size = 10 - ((ArrayList) this.LJFF).size();
        if (arrayList.size() >= size) {
            ((ArrayList) this.LJFF).addAll(arrayList.subList(0, size));
            return true;
        }
        ((ArrayList) this.LJFF).addAll(arrayList);
        int size2 = 10 - ((ArrayList) this.LJFF).size();
        if (((ArrayList) this.LIZJ.LIZIZ).size() - 5 > size2) {
            List<String> list = this.LJFF;
            ArrayList arrayList2 = (ArrayList) list;
            arrayList2.addAll(((ArrayList) this.LIZJ.LIZIZ).subList(5, size2 + 5));
            return true;
        }
        if (((ArrayList) this.LIZJ.LIZIZ).size() - 5 <= 0) {
            return true;
        }
        List<String> list2 = this.LJFF;
        List<String> list3 = this.LIZJ.LIZIZ;
        ArrayList arrayList3 = (ArrayList) list2;
        arrayList3.addAll(((ArrayList) list3).subList(5, ((ArrayList) list3).size()));
        return true;
    }

    public final String LIZLLL() {
        List<String> list;
        List<String> list2;
        this.LJ.lock();
        List<String> list3 = this.LJII;
        if (list3 != null && !((ArrayList) list3).isEmpty()) {
            List<String> list4 = this.LJII;
            String str = (String) ((ArrayList) list4).get(this.LIZIZ.nextInt(((ArrayList) list4).size()));
            this.LJ.unlock();
            return str;
        }
        C434850Gue c434850Gue = this.LIZJ;
        if (c434850Gue != null && (list2 = c434850Gue.LIZIZ) != null && !((ArrayList) list2).isEmpty()) {
            String str2 = (String) ((ArrayList) this.LIZJ.LIZIZ).get(0);
            this.LJ.unlock();
            return str2;
        }
        C434850Gue c434850Gue2 = this.LIZLLL;
        if (c434850Gue2 != null && (list = c434850Gue2.LIZIZ) != null && !((ArrayList) list).isEmpty()) {
            List<String> list5 = this.LIZLLL.LIZIZ;
            String str3 = (String) ((ArrayList) list5).get(this.LIZIZ.nextInt(((ArrayList) list5).size()));
            this.LJ.unlock();
            return str3;
        }
        this.LJ.unlock();
        return null;
    }

    public C0H10(String str) {
        this.LIZ = str;
    }
}
