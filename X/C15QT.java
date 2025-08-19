package X;

import X.InterfaceC20556715Pe;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.commentv3.base.a;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.15QT, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15QT<State extends InterfaceC20556715Pe, Logic extends a<State>> extends C15QV {
    public Logic a;
    public final MediatorLiveData<State> b = new MediatorLiveData<>();

    public abstract State LJI();

    @Override // X.C15QV, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C15QV
    public void onDestroy() {
        super.onDestroy();
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onDestroy");
    }

    @Override // X.C15QV
    public final void onStart() {
        super.onStart();
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onStart");
    }

    @Override // X.C15QV
    public final void onStop() {
        super.onStop();
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onStop");
    }

    @Override // X.C15QV
    public void onCreate() {
        super.onCreate();
        Logic logic = this.a;
        if (logic != null) {
            logic.LIZ();
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onCreate");
    }

    @Override // X.C15QV
    public final void onPause() {
        super.onPause();
        Logic logic = this.a;
        if (logic != null) {
            logic.LIZIZ();
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onPause");
    }

    @Override // X.C15QV
    public final void onResume() {
        super.onResume();
        Logic logic = this.a;
        if (logic != null) {
            logic.LIZJ();
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        eCLogService.tag(simpleName).i("onResume");
    }

    public final MediatorLiveData LJ(MediatorLiveData mediatorLiveData, PropertyReference1Impl child) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        return C23623097i.LIZ(Transformations.map(mediatorLiveData, new ALambdaS897S0100000_13((KProperty1) child, (KProperty1<Object, Object>) 26)));
    }
}
