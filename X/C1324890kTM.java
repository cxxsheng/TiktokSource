package X;

import android.app.Activity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324890kTM implements InterfaceC414700G7t {
    public final MaterialStruct a;
    public Function1<? super Long, Unit> b;
    public final long c;

    public final boolean LIZ() {
        Long lLJIIJ = this.a.LJIIJ();
        if (lLJIIJ != null && lLJIIJ.longValue() == 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC414700G7t
    public final void onSuccess() {
        int i;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!LIZ()) {
            i = R.string.__res_0x7f111c6a;
        } else {
            i = R.string.__res_0x7f111aa7;
        }
        DmtToast.makeNeutralToast(currentActivity, i).show();
        Function1<? super Long, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(Long.valueOf(this.c));
        }
    }

    public C1324890kTM(MaterialStruct template) {
        long j;
        Intrinsics.checkNotNullParameter(template, "template");
        this.a = template;
        if (LIZ()) {
            j = 3;
        } else {
            j = 1;
        }
        this.c = j;
    }

    @Override // X.InterfaceC414700G7t
    public final void onFail(int i, String str) {
        int i2;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!LIZ()) {
            i2 = R.string.__res_0x7f111c6c;
        } else {
            i2 = R.string.__res_0x7f111aa9;
        }
        DmtToast.makeNeutralToast(currentActivity, i2).show();
    }
}
