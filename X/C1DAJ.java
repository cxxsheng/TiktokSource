package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAJ, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DAJ {
    public final PermissionPanelParams LIZ;
    public final C1DAR LIZIZ;
    public View LIZJ;
    public Context LIZLLL;
    public String LJ;
    public final Lazy LJFF;

    public void LIZLLL(boolean z) {
        throw null;
    }

    public void LJ() {
        throw null;
    }

    public final boolean LIZIZ() {
        MutableLiveData<Integer> mutableLiveData;
        C1300700jqL c1300700jqL = (C1300700jqL) this.LJFF.getValue();
        if (c1300700jqL == null || (mutableLiveData = c1300700jqL.a) == null) {
            return false;
        }
        Integer value = mutableLiveData.getValue();
        int value2 = this.LIZIZ.LIZIZ.getValue();
        if (value == null || value.intValue() != value2) {
            return false;
        }
        return true;
    }

    public final String LIZJ(int i) {
        Context context = this.LIZLLL;
        if (context != null) {
            return context.getString(i);
        }
        return null;
    }

    public void LIZ(C1DAL view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZLLL = view.getItemView().getContext();
        this.LIZJ = view.getItemView();
        LJ();
    }

    public C1DAJ(C1DAR permissionItemParams, PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        this.LIZ = params;
        this.LIZIZ = permissionItemParams;
        this.LJ = "";
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 434));
    }
}
