package X;

import android.app.Dialog;
import android.widget.PopupWindow;
import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004707mU extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public C2004607mT a;

    public final boolean Yk1(int i, Function0<? extends Object> realShow) {
        Object obj;
        WeakReference<Object> weakReference;
        Intrinsics.checkNotNullParameter(realShow, "realShow");
        C2004607mT c2004607mT = this.a;
        if (c2004607mT != null && (weakReference = c2004607mT.LIZ) != null) {
            obj = weakReference.get();
        } else {
            obj = null;
        }
        if (obj instanceof PopupWindow) {
            if (((PopupWindow) obj).isShowing()) {
                return false;
            }
        } else if ((obj instanceof Dialog) && ((Dialog) obj).isShowing()) {
            return false;
        }
        this.a = new C2004607mT(new WeakReference(realShow.invoke()), i);
        return true;
    }
}
