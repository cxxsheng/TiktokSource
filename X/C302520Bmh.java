package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Bmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302520Bmh extends Fragment implements SceneInterface {
    public Function2<? super Integer, ? super Intent, Unit> c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcastgame/opengame/control/report/ReqResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReqResultFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Function2<? super Integer, ? super Intent, Unit> function2 = this.c;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i2), intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
