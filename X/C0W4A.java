package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ui.NoticeSettingCommonConfirmDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W4A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W4A {
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Function1<? super Integer, Unit> LJFF;
    public View LJI;

    public final NoticeSettingCommonConfirmDialog LIZ() {
        return new NoticeSettingCommonConfirmDialog(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
    }

    public final void LIZIZ(String confirmText) {
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        this.LIZLLL = confirmText;
    }

    public C0W4A(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        String string = context.getString(R.string.__res_0x7f117ebd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZLLL = string;
        String string2 = context.getString(R.string.__res_0x7f117b6e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.LJ = string2;
    }
}
