package X;

import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.app.OneCardStartUpParam;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229581C8b extends AbsBdpAppInstance {
    public C19836412cZ LIZ;
    public ViewGroup LIZIZ;

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void addEventListener(String str, BdpAppInstanceEventListener bdpAppInstanceEventListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final Bundle executeCommand(String str, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void executeCommandAsync(String str, Bundle bundle, BdpResultListener<Bundle> bdpResultListener) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public final void finish() {
        LynxView lynxView;
        C19836412cZ c19836412cZ = this.LIZ;
        if (c19836412cZ != null && (lynxView = c19836412cZ.b) != null) {
            lynxView.destroy();
        }
        this.LIZ = null;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2229581C8b(String str, OneCardStartUpParam oneCardStartUpParam) {
        super(str, oneCardStartUpParam);
        if (oneCardStartUpParam == null) {
            Intrinsics.throwNpe();
        }
    }
}
