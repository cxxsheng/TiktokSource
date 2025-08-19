package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0ieK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254810ieK {
    public static void LIZ(Activity activity, View view) {
        if (activity == null || view == null || !C1254720ieB.LIZIZ || view.getTag(R.id._0j__res_0x7f0aad05) != null) {
            return;
        }
        view.setTag(R.id._0j__res_0x7f0aad05, new SceneInfoNode(activity.getClass().getName(), "", SceneInfoType.activity));
    }
}
