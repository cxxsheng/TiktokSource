package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC321670CcU {
    public final Context a;
    public View b;

    public abstract View LIZLLL(LayoutInflater layoutInflater);

    public void LJ() {
    }

    public void LJFF() {
    }

    public final View LIZJ() {
        ViewGroup viewGroup;
        View view = this.b;
        if (view == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            this.b = LIZLLL(layoutInflaterFrom);
        } else {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        View view2 = this.b;
        Intrinsics.checkNotNull(view2);
        return view2;
    }

    public AbstractC321670CcU(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
    }
}
