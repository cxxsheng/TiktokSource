package X;

import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1279570jIG implements IDynamicPopViewHandler {
    public final String LIZ = "forceDynamicPopViewHandler";

    public abstract C2243331CkS LIZ();

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public abstract Map<String, String> LLIIZ();

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLILIL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final String getBusinessId() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> getExtraMobParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public void LLILII(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public void LLILLJJLI(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final boolean LLIL(DynamicPopViewDialogStyle dynamicPopViewDialogStyle, C2243481Ckh c2243481Ckh) {
        C1279580jIH.LIZ(this, dynamicPopViewDialogStyle, c2243481Ckh);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public void LLILLIZIL(C2243481Ckh param, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
    }
}
