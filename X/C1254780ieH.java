package X;

import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0ieH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254780ieH {
    public static void LIZ(Fragment fragment) {
        Bundle bundle;
        if (fragment != null && C1254720ieB.LIZIZ) {
            if (fragment.getArguments() != null) {
                bundle = fragment.getArguments();
            } else {
                bundle = new Bundle();
            }
            SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
            if (sceneInfoNodeLIZ != null) {
                bundle.putSerializable("timon_producer_action", sceneInfoNodeLIZ);
                if (fragment.getArguments() == null && Build.VERSION.SDK_INT >= 26 && !fragment.isStateSaved()) {
                    fragment.setArguments(bundle);
                }
            }
        }
    }

    public static void LIZJ(androidx.fragment.app.Fragment fragment) {
        Bundle bundle;
        if (fragment != null && C1254720ieB.LIZIZ) {
            if (fragment.getArguments() != null) {
                bundle = fragment.getArguments();
            } else {
                bundle = new Bundle();
            }
            SceneInfoNode sceneInfoNodeLIZ = C1254720ieB.LIZ();
            if (sceneInfoNodeLIZ != null) {
                bundle.putSerializable("timon_producer_action", sceneInfoNodeLIZ);
                if (fragment.getArguments() == null && !fragment.isStateSaved()) {
                    fragment.setArguments(bundle);
                }
            }
        }
    }

    public static void LIZIZ(androidx.fragment.app.Fragment fragment, View view) {
        if (fragment != null && view != null && C1254720ieB.LIZIZ) {
            SceneInfoNode sceneInfoNode = new SceneInfoNode(fragment.getClass().getName(), "", SceneInfoType.fragment);
            Bundle arguments = fragment.getArguments();
            if (arguments != null && (arguments.getSerializable("timon_producer_action") instanceof SceneInfoNode)) {
                sceneInfoNode.setProducer((SceneInfoNode) arguments.getSerializable("timon_producer_action"));
            }
            view.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNode);
        }
    }
}
