package X;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0N3M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3M {
    public static SoftReference<Handler> LIZ;

    public static final Handler LIZIZ() {
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null) {
            Intrinsics.checkNotNull(softReference);
            Handler handler = softReference.get();
            if (handler != null) {
                return handler;
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECMallUIExtensionsKt_mainThreadHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static final void LIZLLL(AppCompatTextView appCompatTextView) {
        if (Build.VERSION.SDK_INT >= 28) {
            appCompatTextView.setTypeface(Typeface.create(appCompatTextView.getTypeface(), LivePhotoEditExperiments.DEFAULT, false));
        }
    }

    public static final void LIZJ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            LIZIZ().post(new Runnable(block) { // from class: X.0N3N
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public static final View LIZ(View view, Function1<? super View, Boolean> condition) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (condition.invoke(view).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (condition.invoke(childAt).booleanValue() && childAt != null) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewLIZ = LIZ(childAt, condition)) != null) {
                return viewLIZ;
            }
        }
        return null;
    }

    public static final List LJ(int i, int i2, List list) throws Exception {
        boolean z;
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return list;
        }
        try {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, list.size());
            if (i >= 0 && i <= iCoerceAtMost) {
                return list.subList(i, iCoerceAtMost);
            }
            return CollectionsKt__CollectionsKt.emptyList();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ut.ecm49", "subliornu", "java/lang/Exception", ProfileManager.VERSION);
            if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            throw e;
        }
    }
}
