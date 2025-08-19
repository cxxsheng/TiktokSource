package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.storage.EmptyTableStorage;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376900EjN {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <V extends InterfaceC377530EkO> InterfaceC376920EjP<V> LIZ(Class<V> cls) {
        Object objCreateFailure;
        Object objPutIfAbsent;
        C376630Eiw c376630EiwPutIfAbsent;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        String uid = OutAbilityKt.LIZ().LIZ();
        Intrinsics.checkNotNullParameter(uid, "uid");
        ConcurrentHashMap<String, C376630Eiw> concurrentHashMap = C376620Eiv.LIZ;
        C376630Eiw c376630Eiw = concurrentHashMap.get(uid);
        if (c376630Eiw == null && (c376630EiwPutIfAbsent = concurrentHashMap.putIfAbsent(uid, (c376630Eiw = new C376630Eiw(uid)))) != null) {
            c376630Eiw = c376630EiwPutIfAbsent;
        }
        C376630Eiw c376630Eiw2 = c376630Eiw;
        Object obj = null;
        try {
            String strLIZ = C376910EjO.LIZ(cls);
            objCreateFailure = C376620Eiv.LIZ(strLIZ, OutAbilityKt.LIZ().LIZ());
            if (!(objCreateFailure instanceof InterfaceC376920EjP) || objCreateFailure == null) {
                ConcurrentHashMap<String, InterfaceC376920EjP<?>> concurrentHashMap2 = c376630Eiw2.LIZJ;
                Object emptyTableStorage = concurrentHashMap2.get(strLIZ);
                if (emptyTableStorage == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(strLIZ, (emptyTableStorage = new EmptyTableStorage(cls)))) != null) {
                    emptyTableStorage = objPutIfAbsent;
                }
                objCreateFailure = (InterfaceC376920EjP) emptyTableStorage;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sto1.TableStorageMap", "g", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            LocalizeUtils.LIZLLL(message);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        InterfaceC376920EjP<V> interfaceC376920EjP = (InterfaceC376920EjP) obj;
        if (interfaceC376920EjP == null) {
            return new EmptyTableStorage(cls);
        }
        return interfaceC376920EjP;
    }
}
