package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19631611kd extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final String e;

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZIZ() {
        IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
        if (iXPlayApiForLiveLJJIII != null) {
            if (!iXPlayApiForLiveLJJIII.isPluginInstalled()) {
                iXPlayApiForLiveLJJIII.installPlugin(true, null);
                GameCPLogger.LIZJ(this.e, "install cloud plugin silent");
            } else {
                GameCPLogger.LIZJ(this.e, "cloud plugin already install");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19631611kd(Context ctx, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = "MiniGamePlayLaunchButtonEffect";
    }
}
