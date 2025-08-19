package com.bytedance.android.ec.yata.common.biz;

import X.C0E7C;
import X.C0E7D;
import X.C0E7E;
import X.C0E7I;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class IYaTaInstance$submitStoreData$1 implements C0E7C {
    public final /* synthetic */ IYaTaInstance LIZ;
    public final /* synthetic */ YataStoreData LIZIZ;

    @Override // X.C0E7C
    public final void LIZJ(C0E7E c0e7e) {
    }

    @Override // X.C0E7C
    public final void LIZ(C0E7E c0e7e) {
        YaTaLog.INSTANCE.d("IYataInstance", new ALambdaS838S0100000_7(this, 60));
        if (this.LIZ.LJI) {
            return;
        }
        this.LIZIZ.LIZ();
        this.LIZ.LJ().LIZIZ().LJII(this.LIZIZ);
    }

    @Override // X.C0E7C
    public final void LIZIZ(C0E7E c0e7e) {
        String str;
        YaTaLog.INSTANCE.d("IYataInstance", new ALambdaS838S0100000_7(this, 61));
        IYaTaInstance iYaTaInstance = this.LIZ;
        if (iYaTaInstance.LJI) {
            return;
        }
        iYaTaInstance.LJIJJ().LIZ();
        Function0<Unit> function0 = this.LIZIZ.LJIIIZ;
        if (function0 != null) {
            function0.invoke();
        }
        Object objCreateFailure = null;
        if (c0e7e instanceof C0E7I) {
            Result.m1866constructorimpl(null);
        } else {
            if (!(c0e7e instanceof C0E7D)) {
                c0e7e = null;
            }
            C0E7D c0e7d = (C0E7D) c0e7e;
            if (c0e7d == null || (str = c0e7d.LIZ) == null) {
                str = "NotSuccess";
            }
            objCreateFailure = ResultKt.createFailure(new Exception(str));
            Result.m1866constructorimpl(objCreateFailure);
        }
        this.LIZ.LJ().LIZIZ().LJIIIZ(this.LIZIZ, objCreateFailure);
        this.LIZ.LJIIJJI().LIZJ(this.LIZIZ.LIZJ);
    }

    public IYaTaInstance$submitStoreData$1(IYaTaInstance iYaTaInstance, YataStoreData yataStoreData) {
        this.LIZ = iYaTaInstance;
        this.LIZIZ = yataStoreData;
    }
}
