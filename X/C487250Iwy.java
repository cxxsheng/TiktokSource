package X;

import com.bytedance.bdp.app.miniapp.se.business.phonenumber.PhoneNumberServiceImpl;
import com.tt.miniapp.lynx.BdpBulletService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487250Iwy {
    public static BdpBulletService LIZ() {
        BdpBulletService value = PhoneNumberServiceImpl.bulletService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-bulletService>(...)");
        return value;
    }
}
