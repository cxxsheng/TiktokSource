package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ui.PrivacySettingCommonConfirmDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2K, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W2K {
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public Function1<? super Integer, Unit> LJFF;
    public int LJI;
    public final boolean LJII;

    public final PrivacySettingCommonConfirmDialog LIZ() {
        return new PrivacySettingCommonConfirmDialog(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
    }

    public final void LIZIZ(String titleText) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.LIZIZ = titleText;
    }

    public C0W2K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        String string = context.getString(R.string.__res_0x7f117baf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZLLL = string;
        String string2 = context.getString(R.string.__res_0x7f117b6e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.LJ = string2;
        this.LJI = R.drawable.__res_0x7f085854;
        this.LJII = true;
    }
}
