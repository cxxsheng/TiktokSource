package X;

import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.0LHJ, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C0LHJ extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/service/share/system/IIMSystemShareFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "IIMSystemShareFragment";
    }

    public abstract boolean uV(long j, long j2);

    public abstract void vV(List<Pair<String, Boolean>> list);

    public abstract void wV(InterfaceC1843430xxi interfaceC1843430xxi);
}
