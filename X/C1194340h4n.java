package X;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194340h4n extends AbstractC621880OKp<C1194340h4n> {
    public C1194340h4n() {
        super("ecom_mall_guide_show");
    }

    public final void LJ(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZJ(MiPushCommandMessage.KEY_REASON, param);
    }
}
