package X;

import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800350VLa {
    public final Activity LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C809360ViF LIZLLL;
    public final C809360ViF[] LJ;
    public final int LJFF;
    public int LJI;
    public int LJII;

    public C800350VLa(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LJ = new C809360ViF[6];
        this.LJFF = -1;
        this.LJI = R.style.__res_0x7f120ccc;
    }

    public final void LJ(int i) {
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZLLL = new C809360ViF(string, null, null, true, null, null);
    }

    public final void LIZ(int i, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(string, null, null, null, null, listener);
    }

    public final void LIZIZ(int i, Integer num, Boolean bool, View.OnClickListener onClickListener) {
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(string, num, null, bool, null, onClickListener);
    }

    public final void LIZJ(int i, String tag, int i2, AccountThirdPartyLoginDialog listener) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(string, null, Integer.valueOf(i2), null, tag, listener);
    }

    public final void LIZLLL(String text, Integer num, Integer num2, Boolean bool, String str, View.OnClickListener onClickListener) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.LJII < 6) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            C809360ViF c809360ViF = new C809360ViF(text, num, num2, zBooleanValue, str, onClickListener);
            C809360ViF[] c809360ViFArr = this.LJ;
            int i = this.LJII;
            this.LJII = i + 1;
            c809360ViFArr[i] = c809360ViF;
        }
    }
}
