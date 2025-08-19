package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0BpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304240BpT extends Fragment implements SceneInterface {
    public final Map<Integer, InterfaceC304260BpV> c = new LinkedHashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/container/utils/launcher/LuckyCatEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LuckyCatEmptyFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC304260BpV interfaceC304260BpV = (InterfaceC304260BpV) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (interfaceC304260BpV != null) {
            interfaceC304260BpV.LIZ();
        }
        SceneContextTracker.pop(zPush);
    }
}
