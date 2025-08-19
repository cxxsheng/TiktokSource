package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.toast.PopupToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249551CuU {
    public final Context LIZ;
    public final boolean LIZIZ;
    public volatile TransmitHandler LIZJ;
    public PopupToast LIZLLL;

    public final void LIZ() {
        Activity activity;
        if (this.LIZIZ) {
            return;
        }
        Context context = this.LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0c5d, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            PopupToast popupToast = new PopupToast(activity, viewInflate);
            popupToast.showToast();
            this.LIZLLL = popupToast;
        }
    }

    public C2249551CuU(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
    }
}
