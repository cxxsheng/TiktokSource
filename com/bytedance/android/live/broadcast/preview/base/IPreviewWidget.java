package com.bytedance.android.live.broadcast.preview.base;

import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C183P;
import X.InterfaceC1441500nVR;
import X.InterfaceC1443190nYA;
import X.InterfaceC1443210nYC;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public interface IPreviewWidget extends InterfaceC1443190nYA, InterfaceC1441500nVR {
    String LLIZ();

    void LLJ();

    void LLJI();

    Context LLLLIIL();

    int cc();

    void dc();

    void ec(C1441490nVQ c1441490nVQ);

    void fc(View view);

    void gc(RoomCreateInfo roomCreateInfo);

    CompositeDisposable getCompositeDisposable();

    C1441490nVQ getItem();

    Fragment getLifecycleFragment();

    void hc(Function0<Unit> function0);

    void ic(Fragment fragment);

    Function0<Unit> jc();

    Function0<Unit> kc();

    void lc(String str);

    void nc(PreviewWidgetContext previewWidgetContext);

    void oc(InterfaceC1443210nYC interfaceC1443210nYC);

    Map<String, String> pc();

    Map<String, String> qc();

    void vg(C1441490nVQ c1441490nVQ);

    public static final class DefaultImpls {
        public static boolean LIZ(IPreviewWidget iPreviewWidget, Disposable receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return iPreviewWidget.getCompositeDisposable().add(receiver);
        }

        public static <T extends PreviewDataContext> Lazy<T> LIZIZ(IPreviewWidget iPreviewWidget, Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return LazyKt__LazyJVMKt.lazy(new ALambdaS555S0200000_30(iPreviewWidget, (IPreviewWidget) clazz, 2));
        }

        public static void LJ(IPreviewWidget iPreviewWidget, Function0<Unit> updateFunc) {
            Function0<Unit> function0Kc;
            Intrinsics.checkNotNullParameter(updateFunc, "updateFunc");
            if (!C1441540nVV.LIZIZ()) {
                return;
            }
            iPreviewWidget.hc(updateFunc);
            if (iPreviewWidget.getItem() != null && (function0Kc = iPreviewWidget.kc()) != null) {
                function0Kc.invoke();
            }
        }

        public static <T extends PreviewDataContext> T LIZJ(IPreviewWidget iPreviewWidget, Class<T> cls) {
            String strLLIZ = iPreviewWidget.LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get default context for ");
            sb.append(cls.getName());
            ALogger.e(strLLIZ, StringBuilderCache.release(sb));
            Pair pairLIZ = C183P.LIZ(new ALambdaS861S0100000_30((Class) cls, 157));
            T t2 = (T) pairLIZ.getFirst();
            pairLIZ.getSecond();
            Intrinsics.checkNotNull(t2);
            return t2;
        }

        public static void LJFF(IPreviewWidget iPreviewWidget, C1441490nVQ previewOldToolbarItem) {
            Widget widget;
            Intrinsics.checkNotNullParameter(previewOldToolbarItem, "previewOldToolbarItem");
            if (!C1441540nVV.LIZIZ()) {
                return;
            }
            iPreviewWidget.vg(previewOldToolbarItem);
            if (C1441520nVT.LJIIIZ(false, false)) {
                C1441490nVQ item = iPreviewWidget.getItem();
                Object obj = null;
                if (item != null) {
                    obj = item.L;
                }
                if ((obj instanceof Widget) && (widget = (Widget) obj) != null && widget.isDestroyed) {
                    return;
                }
            }
            Function0<Unit> function0Kc = iPreviewWidget.kc();
            if (function0Kc != null) {
                function0Kc.invoke();
            }
        }

        public static PreviewDataContext LIZLLL(Lazy receiver, IPreviewWidget thisRef, KProperty property) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            Intrinsics.checkNotNullParameter(property, "property");
            if (!receiver.isInitialized()) {
                String simpleName = receiver.getValue().getClass().getSimpleName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Widget: [");
                sb.append(thisRef.LLIZ());
                sb.append("] ,getDataContext: [");
                sb.append(simpleName);
                sb.append("] by delegate");
                ALogger.d("DataContextDelegate", StringBuilderCache.release(sb));
            }
            return (PreviewDataContext) receiver.getValue();
        }
    }
}
