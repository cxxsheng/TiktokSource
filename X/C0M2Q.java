package X;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M2Q, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M2Q {
    public static final DetailUIConfig LIZ(Function1<? super DetailUIConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        block.invoke(detailUIConfig);
        return detailUIConfig;
    }
}
