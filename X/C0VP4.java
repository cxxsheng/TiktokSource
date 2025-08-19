package X;

import android.view.View;
import com.bytedance.sdk.account.dialog.AccountButtonStyle;

/* renamed from: X.0VP4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VP4 {
    public final String LIZ;
    public final View.OnClickListener LIZIZ;
    public final AccountButtonStyle LIZJ;

    public /* synthetic */ C0VP4(String str, View.OnClickListener onClickListener, int i) {
        this(str, (i & 2) != 0 ? null : onClickListener, (i & 4) != 0 ? AccountButtonStyle.NORMAL : null);
    }

    public C0VP4(String str, View.OnClickListener onClickListener, AccountButtonStyle accountButtonStyle) {
        this.LIZ = str;
        this.LIZIZ = onClickListener;
        this.LIZJ = accountButtonStyle;
    }
}
