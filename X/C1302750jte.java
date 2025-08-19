package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* renamed from: X.0jte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1302750jte extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/LiveShareBaseFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveShareBaseFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ALogger.d("match_live_share", "LiveShareBaseFragment on resume");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ALogger.d("match_live_share", "LiveShareBaseFragment on stop");
    }
}
