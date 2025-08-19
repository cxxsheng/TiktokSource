package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.IDAVDBManager;
import com.ss.ugc.android.davinciresource.jni.PairStringString;
import com.ss.ugc.android.davinciresource.jni.VecPairStringString;
import com.ss.ugc.android.davinciresource.jni.VecString;
import com.ss.ugc.android.davinciresource.jni.VecVecString;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318721Fil extends IDAVDBManager {
    public Function0<Unit> LIZ;
    public final Context LIZIZ;
    public String LIZJ;
    public C2318711Fik LIZLLL;

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean Open() {
        return true;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean Close() {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            c2318711Fik.close();
        }
        Function0<Unit> function0 = this.LIZ;
        if (function0 != null) {
            function0.invoke();
            return true;
        }
        return true;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final void InitConfig(String str) {
        if (str != null) {
            this.LIZJ = str;
        }
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecVecString GetAllData(String str) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetAllData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return new VecVecString();
    }

    public C2318721Fil(Context context, String str) {
        super(str);
        this.LIZIZ = context;
        this.LIZJ = str;
        this.LIZLLL = null;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecString GetDatas(String str, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LJI(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetDatas", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return new VecString();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean CreateTable(VecString vecString, String str) {
        if (vecString == null || vecString.isEmpty() || str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = vecString.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            this.LIZLLL = new C2318711Fik(this.LIZIZ, this.LIZJ, str, arrayList);
        }
        return true;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean RemoveData(String str, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                c2318711Fik.getWritableDatabase().delete(c2318711Fik.a, "id=?", new String[]{str});
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "RemoveData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final String GetData(String str, String str2, String str3) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LJFF(str, str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return "";
            }
        }
        return "";
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean InsertData(String str, VecString vecString, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                c2318711Fik.LJIIJ(vecString, str);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "InsertData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean UpdateData(String str, VecString vecString, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                c2318711Fik.LJIILIIL(vecString, str);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "UpdateData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecString GetData(PairStringString pairStringString, String str, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LIZJ(pairStringString, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return new VecString();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean InsertData(String str, VecPairStringString vecPairStringString, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                c2318711Fik.LJIIL(str, vecPairStringString);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "InsertData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final boolean UpdateData(String str, VecPairStringString vecPairStringString, String str2) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                c2318711Fik.LJIILJJIL(str, vecPairStringString);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "UpdateData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecVecString GetData(PairStringString pairStringString, boolean z, String str) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LIZLLL(pairStringString, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return new VecVecString();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecVecString GetData(VecPairStringString vecPairStringString, boolean z, String str) {
        C2318711Fik c2318711Fik = this.LIZLLL;
        if (c2318711Fik != null) {
            try {
                return c2318711Fik.LJ(vecPairStringString, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ckr3.dat1.DAVDBManager", "GetData", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        return new VecVecString();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.IDAVDBManager
    public final VecVecString GetDataByRange(String str, String str2, String str3, VecPairStringString vecPairStringString, boolean z, String str4) {
        return new VecVecString();
    }
}
