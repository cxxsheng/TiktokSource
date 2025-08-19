package X;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0oPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class FragmentC1476210oPQ extends Fragment {
    public static final /* synthetic */ int c = 0;
    public Intent a;
    public Function3<? super Integer, ? super Integer, ? super Intent, Unit> b;

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments;
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        Intent intent = this.a;
        if (intent != null && (arguments = getArguments()) != null) {
            int i = arguments.getInt("extra_request_code");
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction.LIZ.getClass();
                LargeTransaction.LIZJ(intent, false);
                startActivityForResult(intent, i);
            } else {
                startActivityForResult(intent, i);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(FragmentC1476210oPQ.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJI(intent);
        }
        Function3<? super Integer, ? super Integer, ? super Intent, Unit> function3 = this.b;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
        getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        SceneContextTracker.pop(zPush);
    }
}
