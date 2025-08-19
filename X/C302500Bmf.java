package X;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Bmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302500Bmf extends Fragment implements SceneInterface {
    public static final /* synthetic */ int d = 0;
    public final SparseArray<Function2<Integer, Intent, Unit>> c = new SparseArray<>();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/rips/RipsDispatchResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RipsDispatchResultFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Function2<Integer, Intent, Unit> function2 = this.c.get(i);
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i2), intent);
            this.c.remove(i);
        }
        SceneContextTracker.pop(zPush);
    }
}
