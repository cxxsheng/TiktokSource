package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1516405pv extends Fragment implements SceneInterface {
    public final Function4<Context, Integer, Integer, Intent, Unit> c;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/classroom_host_impl/platform/ClassroomHostFilePicker$ProxyRequestFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ClassroomHostFilePicker$ProxyRequestFragment";
    }

    public C1516405pv() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1516405pv(Function4<? super Context, ? super Integer, ? super Integer, ? super Intent, Unit> function4) {
        this.c = function4;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Function4<Context, Integer, Integer, Intent, Unit> function4 = this.c;
        if (function4 != null) {
            Context applicationContext = requireContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            function4.invoke(applicationContext, Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        SceneContextTracker.pop(zPush);
    }
}
