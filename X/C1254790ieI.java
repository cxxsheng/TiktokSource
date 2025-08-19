package X;

import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0ieI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254790ieI {
    public static void LIZ(Dialog dialog) {
        if (dialog != null && C1254720ieB.LIZIZ && dialog.getWindow() != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(dialog.getWindow());
            SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
            if (sceneInfoNodeLIZ != null && sceneInfoNodeLIZ.getType() == SceneInfoType.fragment && "performStart".equals(sceneInfoNodeLIZ.getAction())) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNodeLIZ);
                return;
            }
            SceneInfoNode sceneInfoNode = new SceneInfoNode(dialog.getClass().getName(), "show", SceneInfoType.dialog);
            sceneInfoNode.setProducer(sceneInfoNodeLIZ);
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNode);
            C1254730ieC.LIZ(sceneInfoNode);
        }
    }
}
