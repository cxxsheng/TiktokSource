package X;

import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.04vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1296504vY extends C04YA {
    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/end/LiveEndFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveEndFragment";
    }

    public final <T extends View> T findViewById(int i) {
        if (getView() == null) {
            return null;
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), i);
    }
}
