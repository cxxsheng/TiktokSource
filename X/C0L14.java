package X;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0L14, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L14 extends Fragment {
    public static final /* synthetic */ int c = 0;
    public Intent a;
    public Function3<? super Integer, ? super Integer, ? super Intent, Unit> b;

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        Intent intent;
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (intent = this.a) != null) {
            startActivityForResult(intent, arguments.getInt("extra_request_code"));
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(C0L14.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        Function3<? super Integer, ? super Integer, ? super Intent, Unit> function3 = this.b;
        if (function3 != null) {
            function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), intent);
        }
        getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        SceneContextTracker.pop(zPush);
    }
}
