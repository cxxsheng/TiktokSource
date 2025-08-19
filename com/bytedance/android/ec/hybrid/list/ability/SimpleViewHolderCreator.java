package com.bytedance.android.ec.hybrid.list.ability;

import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class SimpleViewHolderCreator implements ViewHolderCreator {
    public final Class<? extends Object> LIZ;

    public SimpleViewHolderCreator() {
        this(null);
    }

    public ModelTransformer createModelTransformer() {
        if (this.LIZ == null) {
            return null;
        }
        final Class<? extends Object> cls = this.LIZ;
        return new ModelTransformer(cls) { // from class: X.0MwQ
            public static final Gson LIZIZ = new Gson();
            public final Class<? extends Object> LIZ;

            {
                Intrinsics.checkNotNullParameter(cls, "modelClass");
                this.LIZ = cls;
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ModelTransformer
            public final Object modelTransform(String str) {
                Object objCreateFailure;
                try {
                    objCreateFailure = LIZIZ.fromJson(str, (Class) this.LIZ);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.abi.sim52", "modtra2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LIZIZ(C589380MxJ.LIZIZ, "modelTransform failed, target class is ".concat(this.LIZ.getName()));
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (objCreateFailure != null) {
                    return objCreateFailure;
                }
                return str;
            }
        };
    }

    public SimpleViewHolderCreator(Class<? extends Object> cls) {
        this.LIZ = cls;
    }
}
