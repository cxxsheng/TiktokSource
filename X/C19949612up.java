package X;

import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19949612up {
    public static final List<Float> LIZ = new ArrayList();
    public static final List<Long> LIZIZ = new ArrayList();
    public static final List<Integer> LIZJ = new ArrayList();
    public static final List<String> LIZLLL = new ArrayList();
    public static long LJ = -1;
    public static int LJFF = -1;

    public static int LIZJ() {
        MLCommonService.Companion.getClass();
        InterfaceC19949812ur c2AwemeAdapter = C03W1.LIZ.getC2AwemeAdapter();
        if (c2AwemeAdapter != null) {
            return c2AwemeAdapter.LIZJ();
        }
        return -1;
    }

    public static int LIZ(String str) {
        MLCommonService.Companion.getClass();
        InterfaceC19949812ur c2AwemeAdapter = C03W1.LIZ.getC2AwemeAdapter();
        if (c2AwemeAdapter != null) {
            return c2AwemeAdapter.LJFF(str);
        }
        return -1;
    }

    public static ArrayList LIZIZ(int i) {
        Object obj;
        ArrayList arrayList = new ArrayList(i);
        int size = ((ArrayList) LIZLLL).size() - 1;
        if (size >= 0) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size >= 0) {
                    obj = ((ArrayList) LIZLLL).get(size);
                } else {
                    obj = null;
                }
                arrayList.add(obj);
                size--;
            }
        }
        return arrayList;
    }

    public static ArrayList LIZLLL(int i) {
        Object obj;
        ArrayList arrayList = new ArrayList(i);
        int size = ((ArrayList) LIZJ).size() - 1;
        if (size >= 0) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size >= 0) {
                    obj = ((ArrayList) LIZJ).get(size);
                } else {
                    obj = null;
                }
                arrayList.add(obj);
                size--;
            }
        }
        return arrayList;
    }

    public static ArrayList LJ(int i) {
        Object obj;
        ArrayList arrayList = new ArrayList(i);
        int size = ((ArrayList) LIZIZ).size() - 1;
        if (size >= 0) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size >= 0) {
                    obj = ((ArrayList) LIZIZ).get(size);
                } else {
                    obj = null;
                }
                arrayList.add(obj);
                size--;
            }
        }
        return arrayList;
    }

    public static ArrayList LJFF(int i) {
        Object obj;
        ArrayList arrayList = new ArrayList(i);
        int size = ((ArrayList) LIZ).size() - 1;
        if (size >= 0) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (size >= 0) {
                    obj = ((ArrayList) LIZ).get(size);
                } else {
                    obj = null;
                }
                arrayList.add(obj);
                size--;
            }
        }
        return arrayList;
    }
}
