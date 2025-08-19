package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* renamed from: X.1Ds8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2273571Ds8 extends Fragment implements InterfaceC2273601DsB, SceneInterface {
    public final C2273611DsC c = C2273611DsC.LJI.OU();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/scene/ui/ScopeHolderCompatFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScopeHolderCompatFragment";
    }

    @Override // X.InterfaceC2273601DsB
    public final C2273611DsC OU() {
        return this.c;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }
}
