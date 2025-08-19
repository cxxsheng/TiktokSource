package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule;
import com.ss.android.ugc.aweme.detailpage.arch.container.BaseDetailPageActivity;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailRootModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0hs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1224890hs4 implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final QUIManager b;
    public final Lazy c;

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public abstract C1325230kTu LJIIJ();

    public abstract VideoCutDetailRootModule LJIIJJI();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        LJI(LIZIZ());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        LJII(LIZIZ());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        LJIIIIZZ(LIZIZ());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        LJIIIZ(LIZIZ());
    }

    public final BaseDetailModule LIZIZ() {
        return (BaseDetailModule) this.c.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        LIZJ();
        LIZLLL();
        LJ(LIZIZ());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() throws JSONException {
        LJFF(LIZIZ());
        this.b.unbind(LIZIZ().getClass());
        this.a.getLifecycle().removeObserver(this);
    }

    public AbstractC1224890hs4(BaseDetailPageActivity mActivity) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.a = mActivity;
        this.b = new QUIManager();
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 46));
    }

    public static void LJ(BaseDetailModule baseDetailModule) {
        baseDetailModule.LJIIZILJ();
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJ((BaseDetailModule) qUIModule);
            }
        }
    }

    public static void LJFF(BaseDetailModule baseDetailModule) {
        AbstractC2239808jJ abstractC2239808jJLJIIZILJ = baseDetailModule.LJIIZILJ();
        if (abstractC2239808jJLJIIZILJ != null) {
            abstractC2239808jJLJIIZILJ.onDestroy();
        }
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJFF((BaseDetailModule) qUIModule);
            }
        }
    }

    public static void LJI(BaseDetailModule baseDetailModule) {
        AbstractC2239808jJ abstractC2239808jJLJIIZILJ = baseDetailModule.LJIIZILJ();
        if (abstractC2239808jJLJIIZILJ != null) {
            abstractC2239808jJLJIIZILJ.onPause();
        }
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJI((BaseDetailModule) qUIModule);
            }
        }
    }

    public static void LJII(BaseDetailModule baseDetailModule) {
        baseDetailModule.LJIIZILJ();
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJII((BaseDetailModule) qUIModule);
            }
        }
    }

    public static void LJIIIIZZ(BaseDetailModule baseDetailModule) {
        baseDetailModule.LJIIZILJ();
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJIIIIZZ((BaseDetailModule) qUIModule);
            }
        }
    }

    public static void LJIIIZ(BaseDetailModule baseDetailModule) {
        baseDetailModule.LJIIZILJ();
        List<QUIModule> subModules = baseDetailModule.getSubModules();
        if (subModules != null) {
            for (QUIModule qUIModule : subModules) {
                Intrinsics.checkNotNull(qUIModule, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule");
                LJIIIZ((BaseDetailModule) qUIModule);
            }
        }
    }

    public final void LIZ(QUIModule qUIModule, Object obj) {
        Map mapLIZ;
        C1325230kTu c1325230kTuLJIIJ = LJIIJ();
        if (c1325230kTuLJIIJ != null && (mapLIZ = c1325230kTuLJIIJ.LIZ(this.a)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(qUIModule.getClass().getName());
            sb.append('_');
            sb.append(obj.getClass().getName());
            Function1 function1 = (Function1) mapLIZ.get(StringBuilderCache.release(sb));
            if (function1 != null) {
                function1.invoke(obj);
            }
        }
        List<QUIModule> subModules = qUIModule.getSubModules();
        if (subModules != null) {
            Iterator<T> it = subModules.iterator();
            while (it.hasNext()) {
                LIZ((QUIModule) it.next(), obj);
            }
        }
    }
}
