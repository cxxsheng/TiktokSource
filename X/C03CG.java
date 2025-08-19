package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CG, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CG {
    public static View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d07dc);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
