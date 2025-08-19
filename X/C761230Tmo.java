package X;

import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761230Tmo {
    public static final RenderChangeFrom LIZ = new RenderChangeFrom(RenderBuz.UNKNOWN, RenderOp.UNKNOWN);

    public static final RenderChangeFrom LIZ(RenderBuz renderBuz, RenderOp renderOp) {
        Intrinsics.checkNotNullParameter(renderBuz, "renderBuz");
        Intrinsics.checkNotNullParameter(renderOp, "renderOp");
        return new RenderChangeFrom(renderBuz, renderOp);
    }
}
