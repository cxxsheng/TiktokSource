package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F2C, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F2C {
    public boolean LIZ = true;
    public final Class<? extends BaseBstModel> LIZIZ;
    public C1F2N LIZJ;
    public final Context LIZLLL;
    public final String LJ;
    public final String LJFF;
    public View LJI;
    public BaseBstModel LJII;
    public C1F2B LJIIIIZZ;
    public final C2304371F1s LJIIIZ;

    public final int hashCode() {
        return (this.LJ.hashCode() * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        Object objCreateFailure;
        StringBuilder sb = new StringBuilder("BSTNodeCreator(isAlive:");
        sb.append(this.LIZ);
        sb.append(",btm:");
        sb.append(this.LJFF);
        sb.append(",view:");
        try {
            objCreateFailure = this.LIZLLL.getResources().getResourceEntryName(this.LJI.getId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bst.im.boundview.BSTNodeCreator", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String simpleName = this.LJI.getClass().getSimpleName();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = simpleName;
        }
        sb.append((String) objCreateFailure);
        sb.append(",viewIns:");
        sb.append(this.LJI.hashCode());
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1F2C.class, cls)) {
            return false;
        }
        if (obj != null) {
            C1F2C c1f2c = (C1F2C) obj;
            if (!(!Intrinsics.areEqual(this.LJ, c1f2c.LJ)) && !(!Intrinsics.areEqual(this.LJFF, c1f2c.LJFF))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bst.impl.boundview.BSTNodeCreator");
    }

    public C1F2C(Context context, String str, String str2, View view, BaseBstModel baseBstModel, C1F2B c1f2b, C2304371F1s c2304371F1s) {
        this.LIZLLL = context;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = view;
        this.LJII = baseBstModel;
        this.LJIIIIZZ = c1f2b;
        this.LJIIIZ = c2304371F1s;
        this.LIZIZ = baseBstModel.getClass();
    }
}
