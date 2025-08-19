package X;

import android.app.Activity;
import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.activity.ReplayActivityStack;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNJ extends C0XNU {
    public static final C0XNJ LIZJ = new C0XNJ();

    @Override // X.C0XNU
    public final void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final String LJFF() {
        return "Activity";
    }

    @Override // X.C0XNU
    public final boolean LJII() {
        return false;
    }

    @Override // X.C0XNU
    public final void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final boolean LIZIZ() {
        Application application = ReplayContext.LIZ;
        return ReplayContext.LJFF.LIZLLL;
    }

    static {
        Object objCreateFailure;
        Application application = ReplayContext.LIZ;
        try {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.rep2.collector.ActivityLifeCycleCollector", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Application application2 = ReplayContext.LIZ;
            ReplayContext.LIZLLL.invoke(6, "ReplayAndroid", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
        }
        Result.m1873isSuccessimpl(objCreateFailure);
    }

    @Override // X.C0XNU
    public final List<CustomLogDetailInfo> LJI() {
        ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
        List<String> listLIZJ = replayActivityStack.getActivityRecord().LIZJ();
        List<String> listLIZJ2 = replayActivityStack.getFragmentRecord().LIZJ();
        if (((ArrayList) listLIZJ).isEmpty() && ((ArrayList) listLIZJ2).isEmpty()) {
            return null;
        }
        replayActivityStack.getActivityRecord().LIZIZ();
        replayActivityStack.getFragmentRecord().LIZIZ();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new CustomLogDetailInfo[]{new CustomLogDetailInfo("Activity_LifeCycle", listLIZJ), new CustomLogDetailInfo("Fragment_LifeCycle", listLIZJ2)});
    }

    @Override // X.C0XNU
    public final List<CustomStateDetailInfo> LJIIIIZZ() {
        boolean z;
        String str = "";
        try {
            List<Activity> list = ArraysKt___ArraysKt.toList(ReplayActivityStack.INSTANCE.getActivityStack());
            StringBuilder sb = StringBuilderCache.get();
            LIZJ.getClass();
            sb.append(System.currentTimeMillis());
            sb.append(',');
            StringBuffer stringBuffer = new StringBuffer(StringBuilderCache.release(sb));
            for (Activity activity : list) {
                if (activity instanceof AppCompatActivity) {
                    Lifecycle lifecycle = ((AppCompatActivity) activity).getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "ac.lifecycle");
                    String strName = lifecycle.getCurrentState().name();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('{');
                    sb2.append(activity);
                    sb2.append(',');
                    sb2.append(strName);
                    sb2.append(',');
                    stringBuffer.append(StringBuilderCache.release(sb2));
                    FragmentManager supportFragmentManager = ((AppCompatActivity) activity).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "ac.supportFragmentManager");
                    List<Fragment> fragments = supportFragmentManager.getFragments();
                    Intrinsics.checkNotNullExpressionValue(fragments, "ac.supportFragmentManager.fragments");
                    Iterator<T> it = fragments.iterator();
                    while (it.hasNext()) {
                        LIZJ.LJIILIIL((Fragment) it.next(), stringBuffer);
                    }
                    stringBuffer.append("}");
                }
            }
            String string = stringBuffer.toString();
            if (string != null) {
                str = string;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.rep2.collector.ActivityLifeCycleCollector", "getCurrentActivityAndFragmentState", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new CustomStateDetailInfo[]{new CustomStateDetailInfo("current_activity_and_fragment_state", str), new CustomStateDetailInfo("current_time", String.valueOf(System.currentTimeMillis()))});
    }

    @Override // X.C0XNU
    public final boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Application application = ReplayContext.LIZ;
        return ReplayContext.LJFF.LIZLLL;
    }

    @Override // X.C0XNU
    public final boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return !this.LIZ.LIZJ().isEmpty();
    }

    public final void LJIILIIL(Fragment fragment, StringBuffer stringBuffer) {
        if (fragment != null) {
            Lifecycle lifecycle = fragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "f.lifecycle");
            String strName = lifecycle.getCurrentState().name();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("@");
            sb2.append(Integer.toHexString(hashCode()));
            sb.append(StringBuilderCache.release(sb2));
            sb.append('/');
            sb.append(strName);
            stringBuffer.append(StringBuilderCache.release(sb));
            if (fragment.isAdded()) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "f.childFragmentManager");
                List<Fragment> it = childFragmentManager.getFragments();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (!it.isEmpty()) {
                    stringBuffer.append("/");
                    Iterator<T> it2 = it.iterator();
                    while (it2.hasNext()) {
                        LIZJ.LJIILIIL((Fragment) it2.next(), stringBuffer);
                    }
                }
            }
            stringBuffer.append("]");
        }
    }
}
