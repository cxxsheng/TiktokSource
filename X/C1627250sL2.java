package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponIconModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627250sL2 implements C1EQX, IWidget {
    public final /* synthetic */ C1627260sL3 a;
    public final /* synthetic */ LiveCouponIconModel b;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    @Deprecated(message = "Deprecated in Java")
    public final <T> C1631560sRz<T> getAutoUnbindTransformer() {
        return this.a.getAutoUnbindTransformer();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.C1EQX
    public final void UU() {
        this.b.LJII(C1627280sL5.LIZ);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final Context getContext() {
        return this.a.a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final DataCenter getDataCenter() {
        return this.a.b;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a.getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.a.c;
    }

    @Override // X.C1EQX
    public final void ok(C19852012f5 c19852012f5) {
        this.b.LJII(C1627270sL4.LIZ);
    }

    @Override // X.C1EQX
    public final void Pw(boolean z) {
        if (!z) {
            this.b.LJII(C1627280sL5.LIZ);
        }
    }

    public C1627250sL2(LiveCouponIconModel liveCouponIconModel) {
        this.b = liveCouponIconModel;
        DataCenter dataCenter = liveCouponIconModel.j;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1627260sL3 c1627260sL3 = new C1627260sL3(liveCouponIconModel.getContext(), dataCenter);
        liveCouponIconModel.LJIJI(c1627260sL3);
        this.a = c1627260sL3;
    }
}
