package X;

import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0ieJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254800ieJ {
    public static void LIZ(PopupWindow popupWindow) {
        View contentView;
        if (popupWindow != null && C1254720ieB.LIZIZ && (contentView = popupWindow.getContentView()) != null) {
            SceneInfoNode sceneInfoNode = new SceneInfoNode(popupWindow.getClass().getName(), "show", SceneInfoType.popupWindow);
            sceneInfoNode.setProducer(C1254720ieB.LIZ());
            contentView.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNode);
            C1254730ieC.LIZ(sceneInfoNode);
        }
    }
}
