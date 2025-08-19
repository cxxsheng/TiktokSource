package X;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265731DfU {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static NextLiveData LIZ(LifecycleOwner lifecycleOwner) {
        FragmentActivity activity;
        Application application;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (lifecycleOwner instanceof FragmentActivity) {
            Application application2 = ((Activity) lifecycleOwner).getApplication();
            if (application2 != null) {
                return ((C2265721DfT) new ViewModelProvider((ViewModelStoreOwner) lifecycleOwner, C0XDA.LIZ(application2)).get(C2265721DfT.class)).a;
            }
            return null;
        }
        if ((lifecycleOwner instanceof Fragment) && (activity = ((Fragment) lifecycleOwner).getActivity()) != null && (application = activity.getApplication()) != null) {
            return ((C2265721DfT) new ViewModelProvider((ViewModelStoreOwner) lifecycleOwner, C0XDA.LIZ(application)).get(C2265721DfT.class)).a;
        }
        return null;
    }

    public static C807250Veq LIZIZ(FragmentActivity context, BreakPointUpdate windowSizeWithPageSize) {
        int height;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
        int height2 = 0;
        if (C2265721DfT.c <= 0) {
            try {
                View viewFindViewById = context.findViewById(R.id.syb);
                if (viewFindViewById != null) {
                    height = viewFindViewById.getHeight();
                } else {
                    height = 0;
                }
                C2265721DfT.c = C689430QuI.LIZIZ(height);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.f.rig.pad14", "grea1riaresafva", "java/lang/Exception", ProfileManager.VERSION);
                C109X.LIZIZ("PadRightMenuAdjustViewModel", O.C("find top error:", e.getMessage()));
            }
        }
        if (C2265721DfT.d <= 0) {
            try {
                View viewFindViewById2 = context.findViewById(R.id.b_b_res_0x7f0a12fa);
                if (viewFindViewById2 != null) {
                    height2 = viewFindViewById2.getHeight();
                }
                C2265721DfT.d = C689430QuI.LIZIZ(height2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.f.rig.pad14", "grea1riaresafva", "java/lang/Exception", ProfileManager.VERSION);
                C109X.LIZIZ("PadRightMenuAdjustViewModel", O.C("find bottom error:", e2.getMessage()));
            }
        }
        float height3 = ((windowSizeWithPageSize.getPageSize().getHeight() - C2265721DfT.c) - C2265721DfT.d) - 40;
        PadRightSafeAreaClazz padRightSafeAreaClazz = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE_527;
        if (height3 >= padRightSafeAreaClazz.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz2 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE_499;
        if (height3 >= padRightSafeAreaClazz2.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz2, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz3 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_LARGE;
        if (height3 >= padRightSafeAreaClazz3.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz3, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz4 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_MEDIUM;
        if (height3 >= padRightSafeAreaClazz4.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz4, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz5 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL;
        if (height3 >= padRightSafeAreaClazz5.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz5, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz6 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_394;
        if (height3 >= padRightSafeAreaClazz6.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz6, height3);
        }
        PadRightSafeAreaClazz padRightSafeAreaClazz7 = PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_334;
        if (height3 >= padRightSafeAreaClazz7.getSizeValue()) {
            return new C807250Veq(padRightSafeAreaClazz7, height3);
        }
        return new C807250Veq(PadRightSafeAreaClazz.RIGHT_SAFE_AREA_SMALL_333, height3);
    }
}
