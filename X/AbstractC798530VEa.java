package X;

import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0VEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC798530VEa<T, V> extends Fragment implements SceneInterface {
    public Aweme d;
    public Observer<C0V3D> e;
    public float c = 15.0f;
    public final NextLiveData<Integer> f = new NextLiveData<>();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/visual_speech/ui/VisualSpeechPanelBaseFragment";
    }

    public String getSceneSimpleName() {
        return "VisualSpeechPanelBaseFragment";
    }
}
