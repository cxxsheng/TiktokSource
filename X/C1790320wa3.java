package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.pizza_impl.data.DataVerifyResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790320wa3 {
    public static final List<InterfaceC1790400waB<C1790350wa6>> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new InterfaceC1790400waB<C1790350wa6>() { // from class: X.0wa4
            @Override // X.InterfaceC1790400waB
            public final DataVerifyResult LIZ(C1790350wa6 c1790350wa6) {
                C1790350wa6 domain = c1790350wa6;
                Intrinsics.checkNotNullParameter(domain, "domain");
                List<C1790490waK> listLIZIZ = domain.LIZIZ();
                List<C1790480waJ> listLJI = domain.LJI();
                if (listLIZIZ == null) {
                    return DataVerifyResult.COMPONENT_LIST_EMPTY;
                }
                for (C1790490waK c1790490waK : listLIZIZ) {
                    if (TextUtils.isEmpty(c1790490waK.LIZIZ())) {
                        return DataVerifyResult.COMPONENT_ID_EMPTY;
                    }
                    if (TextUtils.isEmpty(c1790490waK.LJFF())) {
                        return DataVerifyResult.COMPONENT_TYPE_EMPTY;
                    }
                }
                if (listLJI != null) {
                    for (C1790480waJ c1790480waJ : listLJI) {
                        if (TextUtils.isEmpty(c1790480waJ.LIZJ())) {
                            return DataVerifyResult.STRATEGY_ID_EMPTY;
                        }
                        if (TextUtils.isEmpty(c1790480waJ.LJ())) {
                            return DataVerifyResult.STRATEGY_TYPE_EMPTY;
                        }
                        List<C1790020wZZ> listLIZLLL = c1790480waJ.LIZLLL();
                        if (listLIZLLL == null || listLIZLLL.isEmpty()) {
                            return DataVerifyResult.SCOPES_EMPTY;
                        }
                    }
                }
                return DataVerifyResult.SUCCESS;
            }
        });
    }

    public static DataVerifyResult LIZ(C1790350wa6 c1790350wa6) {
        Object objCreateFailure;
        DataVerifyResult dataVerifyResultLIZ;
        if (c1790350wa6 == null) {
            return DataVerifyResult.ERROR;
        }
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            try {
                dataVerifyResultLIZ = ((InterfaceC1790400waB) it.next()).LIZ(c1790350wa6);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.piz.dat.glo13", MicroConstants.Key.VERSION, "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (dataVerifyResultLIZ == DataVerifyResult.SUCCESS) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    DataVerifyResult dataVerifyResult = DataVerifyResult.ERROR;
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    dataVerifyResult.setMessage(message);
                    return dataVerifyResult;
                }
            } else {
                return dataVerifyResultLIZ;
            }
        }
        return DataVerifyResult.SUCCESS;
    }
}
