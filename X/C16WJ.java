package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.v2;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16WJ, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16WJ extends RecyclerView {
    public final Map<String, Method> a;
    public Function3<? super String, ? super Map<String, String>, ? super String, Unit> b;

    public void LJJI(int i) {
    }

    public final Function3<String, Map<String, String>, String, Unit> getTrackException() {
        return this.b;
    }

    public final OverScroller getFlingOverScroll() {
        return this.mViewFlinger.mOverScroller;
    }

    public final void LJJIFFI(int i) {
        setScrollStateSafely(i);
    }

    public final void setTrackException(Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3) {
        this.b = function3;
    }

    private final void setScrollStateSafely(int i) {
        try {
            setScrollState(i);
        } catch (Throwable unused) {
            LJJ("setScrollState", Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void absorbGlows(int i, int i2) {
        LJJI(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WJ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
    }

    public final void LJJ(String str, Object... objArr) {
        Object objCreateFailure;
        Method method;
        Boolean boolLJIIIIZZ;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi != null && (boolLJIIIIZZ = c16pi.LJIIIIZZ()) != null && boolLJIIIIZZ.booleanValue()) {
            return;
        }
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
            Object obj = linkedHashMap.get(str);
            Object obj2 = obj;
            if (obj == null) {
                Method[] declaredMethods = RecyclerView.class.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "RecyclerView::class.java.declaredMethods");
                int length = declaredMethods.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Method method2 = declaredMethods[i];
                        if (Intrinsics.areEqual(method2.getName(), str)) {
                            method2.setAccessible(true);
                            method = method2;
                            break;
                        }
                        i++;
                    } else {
                        method = null;
                        break;
                    }
                }
                linkedHashMap.put(str, method);
                obj2 = method;
            }
            objCreateFailure = (Method) obj2;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("methodName: ");
            sb.append(str);
            sb.append(", args: ");
            sb.append(objArr);
            interfaceC1912620zlJLJIIIIZZ.e("LifeNestedRecyclerView", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl);
            objCreateFailure = null;
        }
        Method method3 = (Method) objCreateFailure;
        if (method3 != null) {
            try {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method3, this, new Object[]{objArr});
            } catch (Throwable th2) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            }
        }
        Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        if (thM1869exceptionOrNullimpl2 != null) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("methodName: ");
            sb2.append(str);
            sb2.append(", args: ");
            sb2.append(objArr);
            interfaceC1912620zlJLJIIIIZZ2.e("LifeNestedRecyclerView", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl2);
        }
    }

    public final void LJIJJLI(int i, int[] consumed) {
        int itemCount;
        Integer numLJJLIIIIJ;
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        boolean z = true;
        try {
            consumed[0] = 0;
            consumed[1] = 1;
            C16PI c16pi = C16PK.LIZ;
            if (c16pi == null || (numLJJLIIIIJ = c16pi.LJJLIIIIJ()) == null || numLJJLIIIIJ.intValue() == 1) {
                try {
                    consumePendingUpdateOperations();
                } catch (Throwable unused) {
                    LJJ("consumePendingUpdateOperations", new Object[0]);
                }
                if (getAdapter() == null) {
                    return;
                }
            }
            try {
                scrollStep(0, i, consumed);
            } catch (Throwable unused2) {
                LJJ("scrollStep", 0, Integer.valueOf(i), consumed);
            }
            int i2 = consumed[0];
            int i3 = consumed[1];
            if (i2 != 0 || i3 != 0) {
                try {
                    dispatchOnScrolled(i2, i3);
                } catch (Throwable unused3) {
                    LJJ("dispatchOnScrolled", Integer.valueOf(i2), Integer.valueOf(i3));
                }
            }
        } catch (Exception e) {
            try {
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("dx", String.valueOf(0));
                pairArr[1] = TuplesKt.to("dy", String.valueOf(i));
                String string = Arrays.toString(consumed);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                pairArr[2] = TuplesKt.to("consumed", string);
                RecyclerView.Adapter adapter = getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                pairArr[3] = TuplesKt.to("adapter_size", String.valueOf(itemCount));
                pairArr[4] = TuplesKt.to("mLayoutWasDefered", String.valueOf(this.mLayoutWasDefered));
                pairArr[5] = TuplesKt.to("mFirstLayoutComplete", String.valueOf(this.mFirstLayoutComplete));
                pairArr[6] = TuplesKt.to("mDataSetHasChangedAfterLayout", String.valueOf(this.mDataSetHasChangedAfterLayout));
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                C2289191EcE c2289191EcE = this.mAdapterHelper;
                if (c2289191EcE != null) {
                    mapMutableMapOf.put("mAdapterHelper.hasPendingUpdates()", String.valueOf(c2289191EcE.LJII()));
                    if (!c2289191EcE.LJI(4) || c2289191EcE.LJI(11)) {
                        z = false;
                    }
                    mapMutableMapOf.put("mAdapterHelper.hasAnyUpdateTypes", String.valueOf(z));
                }
                Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = this.b;
                if (function3 != null) {
                    function3.invoke("dito_layout_manager_crash", mapMutableMapOf, Log.getStackTraceString(e));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doScrollConsumed, params: ");
                sb.append(mapMutableMapOf);
                StringBuilderCache.release(sb);
                Result.m1866constructorimpl(0);
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            HostServiceUtilsKt.LJIIIIZZ().e("LifeNestedRecyclerView", "doScrollConsumed", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WJ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
    }
}
