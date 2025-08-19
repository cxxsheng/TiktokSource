package X;

import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589510rMA implements InterfaceC1596470rXO {
    public final /* synthetic */ InterfaceC1589520rMB LIZ;

    public C1589510rMA(InterfaceC1589520rMB interfaceC1589520rMB) {
        this.LIZ = interfaceC1589520rMB;
    }

    @Override // X.InterfaceC1596470rXO
    public final void LIZ(IImageModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.LIZ(model);
    }

    @Override // X.InterfaceC1596470rXO
    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ.LIZJ(spannable, info);
    }
}
