package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16M7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16M7 extends GoodsDetailDialogFragment implements InterfaceC1618660s7B, IVideoFloatManager.AutoFloatEnable {
    @Override // com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment, X.DialogInterfaceOnCancelListenerC1334380kif, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/page/pdp/LifePdpDialogFragment";
    }

    @Override // com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment, X.DialogInterfaceOnCancelListenerC1334380kif, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LifePdpDialogFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // X.InterfaceC1618660s7B
    public final void dismissPage() {
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        CustomBottomBehavior<View> customBottomBehavior = this.F;
        if (customBottomBehavior != null) {
            customBottomBehavior.setState(5);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        String name = C16M7.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment, X.DialogInterfaceOnCancelListenerC1334380kif, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C16M9 c16m9 = this.w;
        if (c16m9 != null) {
            c16m9.LJ(this.y);
        }
    }

    @Override // X.InterfaceC1618660s7B
    public final void show(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            show(supportFragmentManager, str);
        }
    }
}
