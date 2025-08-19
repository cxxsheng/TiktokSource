package X;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;

/* renamed from: X.0wg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class FragmentC1794040wg3 extends Fragment {
    public SparseArray<InterfaceC1794050wg4> a = new SparseArray<>();

    @Override // android.app.Fragment
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "fragment");
        super.onDestroy();
        SparseArray<InterfaceC1794050wg4> sparseArray = this.a;
        if (sparseArray != null) {
            sparseArray.clear();
            this.a = null;
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        setRetainInstance(true);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        InterfaceC1794050wg4 interfaceC1794050wg4;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(FragmentC1794040wg3.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        SparseArray<InterfaceC1794050wg4> sparseArray = this.a;
        if (sparseArray != null && (interfaceC1794050wg4 = sparseArray.get(i)) != null) {
            interfaceC1794050wg4.LIZ(i);
            this.a.remove(i);
        }
        SceneContextTracker.pop(zPush);
    }
}
