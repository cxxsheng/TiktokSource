package X;

import android.content.Context;
import com.bytedance.locallife.poi.newdetail.component.BottomBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15MJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MJ {
    public final String LIZ;
    public final String LIZIZ;

    public C15MJ(BottomBar bottomBar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        bottomBar.getClass();
        String string = context.getString(R.string.__res_0x7f11688e);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…ermission_bar_guide_text)");
        this.LIZ = string;
        String string2 = context.getString(R.string.__res_0x7f11688d);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.stri…rmission_bar_button_text)");
        this.LIZIZ = string2;
    }
}
