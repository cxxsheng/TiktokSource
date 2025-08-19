package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.EnterFrom;
import com.ss.android.ugc.gamora.editor.NextStepType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709760Rlz extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C709760Rlz(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2df4, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        new C693780R3d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new InterfaceC1641506Oc() { // from class: X.0Rlr
            @Override // X.InterfaceC1641506Oc
            public final void LIZ() {
                View view;
                C709760Rlz c709760Rlz = this.LIZ;
                if (c709760Rlz.getParentScene() instanceof EditRootScene) {
                    Scene parentScene = c709760Rlz.getParentScene();
                    if (parentScene != null && (view = parentScene.getView()) != null) {
                        C1015860cQv.LIZ(view, "entrance_ecommerce_gift", "a1128.b0612.c60475", "3");
                    }
                    Scene parentScene2 = c709760Rlz.getParentScene();
                    Intrinsics.checkNotNull(parentScene2, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.EditRootScene");
                    EditRootScene editRootScene = (EditRootScene) parentScene2;
                    Context contextRequireSceneContext = c709760Rlz.requireSceneContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                    C709700Rlt c709700Rlt = new C709700Rlt(contextRequireSceneContext, EnterFrom.FROM_IM, NextStepType.IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH, false, 48);
                    editRootScene.getClass();
                    editRootScene.LLLLLZ(c709700Rlt);
                }
            }
        });
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
