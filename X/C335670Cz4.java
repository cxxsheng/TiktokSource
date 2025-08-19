package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335670Cz4 extends AbstractC335680Cz5 {
    public Boolean c;

    public C335670Cz4() {
        super("show_cart_entrance");
    }

    @Override // X.AbstractC335680Cz5, com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str;
        super.buildParams();
        if (Intrinsics.areEqual(this.c, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("is_marked", str, C330200CqF.LIZIZ);
    }
}
