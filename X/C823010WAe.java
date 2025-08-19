package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.business.gamedetail.asyncinflate.GameAsyncInflate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823010WAe {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GameAsyncInflate.LIZ(context).getView(i, null, false);
    }
}
