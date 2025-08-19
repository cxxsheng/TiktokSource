package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;

/* renamed from: X.052a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C13293052a extends Fragment implements SceneInterface {
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sandbox/fragment/BaseAuthFragment";
    }

    public String getSceneSimpleName() {
        return "BaseAuthFragment";
    }

    public final BaseScanAuthActivity uV() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseScanAuthActivity) {
            return (BaseScanAuthActivity) activity;
        }
        return null;
    }
}
