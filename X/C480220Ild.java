package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.AbsNetRequester;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ild, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480220Ild extends AbsNetRequester {
    public final BdpAppContext LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C480220Ild(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }
}
