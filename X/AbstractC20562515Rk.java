package X;

import X.C15SU;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20562515Rk<CommentActionParams extends C15SU> {
    public Context LIZ;
    public C20562315Ri LIZIZ;
    public C15RP LIZJ;
    public LifecycleOwner LIZLLL;
    public final Map<String, SlcCommonAction> LJ = new LinkedHashMap();

    public abstract String LIZIZ();

    public abstract void LJ(C20562215Rh c20562215Rh);

    public String LJFF() {
        return "BaseActionHandler";
    }

    public final C20562315Ri LIZ() {
        C20562315Ri c20562315Ri = this.LIZIZ;
        if (c20562315Ri != null) {
            return c20562315Ri;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionContext");
        return null;
    }

    public final Context LIZJ() {
        Context context = this.LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final C15RP LIZLLL() {
        C15RP c15rp = this.LIZJ;
        if (c15rp != null) {
            return c15rp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }
}
