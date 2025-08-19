package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.v2;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16WK, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16WK extends RecyclerView {
    public Function3<? super String, ? super Map<String, String>, ? super String, Unit> a;

    public void LJJ(int i) {
    }

    public final Function3<String, Map<String, String>, String, Unit> getTrackException() {
        return this.a;
    }

    public final OverScroller getFlingOverScroll() {
        return this.mViewFlinger.mOverScroller;
    }

    public final void LJJI(int i) {
        setScrollState(i);
    }

    public final void setTrackException(Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3) {
        this.a = function3;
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
        LJJ(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WK(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJLI(int i, int[] consumed) {
        int itemCount;
        Integer numLJJLIIIIJ;
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        boolean z = false;
        try {
            consumed[0] = 0;
            consumed[1] = 1;
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi == null || (numLJJLIIIIJ = c16pi.LJJLIIIIJ()) == null || numLJJLIIIIJ.intValue() == 1) {
                consumePendingUpdateOperations();
                if (this.mAdapter == null) {
                    return;
                }
            }
            scrollStep(0, i, consumed);
            int i2 = consumed[0];
            int i3 = consumed[1];
            if (i2 != 0 || i3 != 0) {
                dispatchOnScrolled(i2, i3);
            }
        } catch (Exception e) {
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
                if (c2289191EcE.LJI(4) && !c2289191EcE.LJI(11)) {
                    z = true;
                }
                mapMutableMapOf.put("mAdapterHelper.hasAnyUpdateTypes", String.valueOf(z));
            }
            Function3<? super String, ? super Map<String, String>, ? super String, Unit> function3 = this.a;
            if (function3 != null) {
                function3.invoke("dito_layout_manager_crash", mapMutableMapOf, Log.getStackTraceString(e));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doScrollConsumed, params: ");
            sb.append(mapMutableMapOf);
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16WK(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
