package X;

import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import org.json.JSONObject;

/* renamed from: X.0kcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1330810kcu extends AmeBaseFragment implements InterfaceC1330980kdB {
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/challenge/ui/AbsDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsDetailAwemeListFragment";
    }

    @Override // X.InterfaceC1330980kdB
    public JSONObject getRequestId() {
        return new JSONObject();
    }
}
