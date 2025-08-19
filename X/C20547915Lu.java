package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.permission.BottomBar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20547915Lu {
    public final String LIZ;
    public final String LIZIZ;

    public C20547915Lu(BottomBar bottomBar, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = bottomBar.LIZJ;
        if (string == null) {
            string = context.getString(R.string.__res_0x7f11688e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        this.LIZ = string;
        String string2 = bottomBar.LIZLLL;
        if (string2 == null) {
            string2 = context.getString(R.string.__res_0x7f11688d);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        this.LIZIZ = string2;
    }
}
