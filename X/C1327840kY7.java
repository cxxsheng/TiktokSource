package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.sif.views.statusview.ButtonStyle;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kY7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327840kY7 {
    public final C1327830kY6 LIZ;
    public final Context LIZIZ;

    public final void LIZIZ() throws Resources.NotFoundException {
        this.LIZ.LIZ = R.drawable.__res_0x7f085bae;
        this.LIZIZ.getResources().getDrawable(R.drawable.__res_0x7f085bae);
        this.LIZ.LJI = true;
    }

    public C1327840kY7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new C1327830kY6();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.LIZIZ = applicationContext;
    }

    public final void LIZJ(int i) {
        this.LIZ.LIZIZ = this.LIZIZ.getString(i);
        if (!TextUtils.isEmpty(this.LIZ.LIZIZ)) {
            this.LIZ.LJII = true;
        } else {
            "title should not be empty string!".toString();
            throw new IllegalArgumentException("title should not be empty string!");
        }
    }

    public final void LIZ(ButtonStyle buttonStyle, int i, View.OnClickListener buttonClickListener) {
        Intrinsics.checkNotNullParameter(buttonClickListener, "buttonClickListener");
        C1327830kY6 c1327830kY6 = this.LIZ;
        c1327830kY6.LIZLLL = buttonStyle;
        c1327830kY6.LJ = this.LIZIZ.getString(i);
        C1327830kY6 c1327830kY62 = this.LIZ;
        c1327830kY62.LJFF = buttonClickListener;
        c1327830kY62.LJIIIZ = true;
    }
}
