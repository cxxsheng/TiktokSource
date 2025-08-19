package com.bytedance.android.bst.impl.ext;

import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ExtKt {
    public static final TransmitHandler LIZ;
    public static final Gson LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExtKt_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new Gson();
    }

    public static final void LIZ(Function0<Unit> function0) {
        if (BtmHostDependManager.INSTANCE.getDebug()) {
            function0.invoke();
        }
    }

    public static final void LJ(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            LIZ.post(new Runnable() { // from class: X.0lD5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public static final String LIZIZ(View view) {
        Object objCreateFailure;
        CharSequence contentDescription;
        try {
            objCreateFailure = view.getResources().getResourceEntryName(view.getId());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bst.im.ext2.ExtKt", "gi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "unknown";
        }
        String str = (String) objCreateFailure;
        if (view instanceof TextView) {
            contentDescription = ((TextView) view).getText();
        } else {
            contentDescription = view.getContentDescription();
        }
        return "View(id:" + str + ",content:" + contentDescription + ",class:" + view.getClass().getName() + ",hashcode:" + System.identityHashCode(view) + ')';
    }

    public static final ViewTreeObserver.OnWindowAttachListener LIZLLL(ViewTreeObserver viewTreeObserver, Function0<Unit> function0) {
        return (ViewTreeObserver.OnWindowAttachListener) new ALambdaS572S0200000_47(viewTreeObserver, function0, 0).invoke();
    }

    public static final void LJFF(long j, final Function0<Unit> function0) {
        if (j == 0) {
            LJ(new ALambdaS878S0100000_47((Function0) function0, 2));
        } else {
            LIZ.postDelayed(new Runnable() { // from class: X.0lD6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            }, j);
        }
    }

    public static final <T> boolean LIZJ(List<? extends T> list, List<? extends T> list2) {
        if (((ArrayList) list).size() != ((ArrayList) list2).size()) {
            return false;
        }
        final HashMap map = new HashMap();
        final Function1<T, Integer> function1 = new Function1<T, Integer>() { // from class: com.bytedance.android.bst.impl.ext.ExtKt$isSameIgnoreOrder$comparable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(Object obj) {
                HashMap map2 = map;
                Object objValueOf = map2.get(obj);
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(System.identityHashCode(obj));
                    map2.put(obj, objValueOf);
                }
                return Integer.valueOf(((Number) objValueOf).intValue());
            }
        };
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator<T>() { // from class: X.02DK
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t2), (Comparable) function1.invoke(t3));
            }
        });
        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(list2, new Comparator<T>() { // from class: X.02DL
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(t2), (Comparable) function1.invoke(t3));
            }
        });
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            if (true ^ Intrinsics.areEqual(listSortedWith.get(i), listSortedWith2.get(i))) {
                return false;
            }
        }
        return true;
    }
}
