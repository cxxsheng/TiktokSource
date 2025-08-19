package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0BpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304270BpW extends Fragment implements SceneInterface {
    public final Map<Integer, InterfaceC304280BpX> c = new LinkedHashMap();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/launcher/LuckyCatEmptyFragment";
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
        InterfaceC304280BpX interfaceC304280BpX = (InterfaceC304280BpX) ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (interfaceC304280BpX != null) {
            interfaceC304280BpX.LIZ(i2);
        }
        SceneContextTracker.pop(zPush);
    }
}
