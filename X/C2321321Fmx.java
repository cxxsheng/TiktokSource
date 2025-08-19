package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Fmx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321321Fmx {
    public static final int LIZJ(int i) {
        return (int) LIZIZ(i);
    }

    public static final int LJFF(int i) {
        return (int) LJ(i);
    }

    public static final void LIZ(View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public static final float LIZIZ(float f) {
        return (LiveLifeSaaSUtil.LIZ().getResources().getDisplayMetrics().density * f) + 0.5f;
    }

    public static final String LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsJVMKt.replace$default(str, (char) 65509, (char) 165, false, 4, (Object) null);
    }

    public static final float LJ(float f) {
        return (f / LiveLifeSaaSUtil.LIZ().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final void LJII(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            action.invoke();
        } else {
            C952350amU.LIZLLL(new Runnable(action) { // from class: X.0ysI
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(action, "function");
                    this.a = action;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static final boolean LJI(long j, String str) {
        String str2;
        if (C2340471Gck.LIZJ(str)) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str2);
            if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
                return true;
            }
        }
        if (str == null) {
            str = "";
        }
        Room roomLIZJ = C2340481Gcl.LIZJ(str);
        if (roomLIZJ != null && j == roomLIZJ.getId()) {
            return true;
        }
        return false;
    }
}
