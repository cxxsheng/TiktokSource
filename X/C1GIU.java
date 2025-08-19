package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GIU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIU {
    public final C1GIV LIZ;
    public final Map<String, Object> LIZIZ;
    public final InterfaceC1878290yrw LIZJ;
    public int LIZLLL;
    public final C21287118Cc<Object> LJ;

    public final int LJIIJ() {
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C1GIW c1giw2 = this.LIZ.LIZ;
        int i2 = this.LIZLLL;
        this.LIZLLL = i2 + 1;
        return (bLIZIZ << 8) | (c1giw2.LIZIZ(i2) & 255);
    }

    public final void LIZIZ() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        boolean zIsEmpty = listSubList.isEmpty();
        Double dValueOf = Double.valueOf(Double.NaN);
        if (!zIsEmpty) {
            try {
                dValueOf = Double.valueOf(Math.abs(C1GIS.LJIJ(listSubList.get(0))));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinFunctions", "absFunc$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(dValueOf);
    }

    public final void LIZLLL() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        boolean zIsEmpty = listSubList.isEmpty();
        Double dValueOf = Double.valueOf(Double.NaN);
        if (!zIsEmpty) {
            try {
                dValueOf = Double.valueOf(Math.ceil(C1GIS.LJIJ(listSubList.get(0))));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinFunctions", "ceilFunc$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(dValueOf);
    }

    public final void LJ() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        listSubList.clear();
        this.LJ.LIZ.add(Long.valueOf(System.currentTimeMillis()));
    }

    public final void LJFF() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        boolean zIsEmpty = listSubList.isEmpty();
        Object objValueOf = Double.valueOf(Double.NaN);
        if (!zIsEmpty) {
            try {
                objValueOf = Long.valueOf(Math.round(C1GIS.LJIJ(listSubList.get(0))));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinFunctions", "roundFunc$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(objValueOf);
    }

    public final void LJII() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        boolean zIsEmpty = listSubList.isEmpty();
        Object objValueOf = Double.valueOf(Double.NaN);
        if (!zIsEmpty) {
            try {
                double dLJIJ = C1GIS.LJIJ(listSubList.get(0));
                long j = (long) dLJIJ;
                if (j == dLJIJ) {
                    objValueOf = Long.valueOf(j);
                } else {
                    objValueOf = Double.valueOf(dLJIJ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinFunctions", "stripZeroFunc$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(objValueOf);
    }

    public final void LJIIIIZZ() {
        List<Object> listSubList;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        boolean zIsEmpty = listSubList.isEmpty();
        Object objValueOf = Double.valueOf(Double.NaN);
        if (!zIsEmpty) {
            try {
                objValueOf = Long.valueOf((long) C1GIS.LJIJ(listSubList.get(0)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinFunctions", "truncFunc$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(objValueOf);
    }

    public final void LIZJ() {
        List<Object> listSubList;
        Object objRelease;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        if (listSubList.isEmpty()) {
            objRelease = null;
        } else {
            objRelease = listSubList.get(0);
            if (objRelease instanceof String) {
                String strTrim = ((String) objRelease).trim();
                Intrinsics.checkNotNullExpressionValue(strTrim, "this as java.lang.String).trim()");
                if (strTrim.length() == 9 && strTrim.charAt(0) == '#') {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strTrim.substring(3, 9);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('#');
                    sb2.append(strSubstring);
                    sb.append(StringBuilderCache.release(sb2));
                    String strSubstring2 = strTrim.substring(1, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb.append(strSubstring2);
                    objRelease = StringBuilderCache.release(sb);
                }
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(objRelease);
    }

    public final void LJI() {
        List<Object> listSubList;
        Object objLJI;
        IllegalArgumentException illegalArgumentException;
        C1GIW c1giw = this.LIZ.LIZ;
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        byte bLIZIZ = c1giw.LIZIZ(i);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        if (listSubList.isEmpty()) {
            objLJI = null;
        } else {
            objLJI = listSubList.get(0);
            if (objLJI instanceof String) {
                try {
                    objLJI = C02HQ.LIZ.LJII(new JSONObject((String) objLJI));
                } finally {
                    try {
                    } catch (Throwable th) {
                    }
                }
            }
        }
        listSubList.clear();
        this.LJ.LIZ.add(objLJI);
    }

    public final void LIZ(boolean z) {
        Object obj;
        List<Object> listSubList;
        if (z) {
            obj = this.LIZ.LIZIZ.get(LJIIJ());
        } else {
            C1GIV c1giv = this.LIZ;
            List<Object> list = c1giv.LIZIZ;
            C1GIW c1giw = c1giv.LIZ;
            int i = this.LIZLLL;
            this.LIZLLL = i + 1;
            obj = list.get(c1giw.LIZIZ(i));
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.tempo2.expr.api.ITempoExprFunc");
        InterfaceC1878470ysE interfaceC1878470ysE = (InterfaceC1878470ysE) obj;
        C1GIW c1giw2 = this.LIZ.LIZ;
        int i2 = this.LIZLLL;
        this.LIZLLL = i2 + 1;
        byte bLIZIZ = c1giw2.LIZIZ(i2);
        C21287118Cc<Object> c21287118Cc = this.LJ;
        int size = c21287118Cc.LIZ.size();
        if (bLIZIZ < 0) {
            listSubList = new ArrayList<>();
        } else if (size < bLIZIZ) {
            listSubList = c21287118Cc.LIZ.subList(0, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(0, stackSize)");
        } else {
            listSubList = c21287118Cc.LIZ.subList(size - bLIZIZ, size);
            Intrinsics.checkNotNullExpressionValue(listSubList, "_list.subList(stackSize - n, stackSize)");
        }
        Object objLIZ = interfaceC1878470ysE.LIZ(this.LIZJ, listSubList);
        listSubList.clear();
        this.LJ.LIZ.add(objLIZ);
    }

    public final void LJIIIZ(boolean z) {
        int i;
        Map map;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        ArrayList<Object> arrayList = this.LJ.LIZ;
        Object obj = arrayList.get(arrayList.size() - 1);
        if (obj != null) {
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                C1GIV c1giv = this.LIZ;
                List<Object> list = c1giv.LIZIZ;
                C1GIW c1giw = c1giv.LIZ;
                int i2 = this.LIZLLL;
                this.LIZLLL = i2 + 1;
                Object obj2 = map.get(list.get(c1giw.LIZIZ(i2)));
                ArrayList<Object> arrayList2 = this.LJ.LIZ;
                arrayList2.set(arrayList2.size() - 1, obj2);
                return;
            }
            this.LIZLLL += i;
            ArrayList<Object> arrayList3 = this.LJ.LIZ;
            arrayList3.set(arrayList3.size() - 1, null);
            return;
        }
        this.LIZLLL += i;
    }

    public C1GIU(C1GIV program, Map dataSource, C1895990zKU c1895990zKU) {
        Intrinsics.checkNotNullParameter(program, "program");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = program;
        this.LIZIZ = dataSource;
        this.LIZJ = c1895990zKU;
        this.LJ = new C21287118Cc<>();
    }
}
