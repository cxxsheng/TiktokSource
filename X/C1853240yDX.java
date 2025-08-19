package X;

import android.content.Context;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853240yDX {
    public static final int LIZ(int i, Context context) {
        if (IMMessageTabBigFontOpt.LIZ()) {
            AhaUtil.Companion.getClass();
            return C1865690yXc.LJFF(i, context);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        return ZoomUtils.LJ(context, i);
    }
}
