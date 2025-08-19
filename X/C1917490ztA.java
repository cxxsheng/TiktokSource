package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917490ztA extends BaseDitoView<DitoLoadMoreModel> {
    public TextView v;
    public TextView w;
    public View x;
    public DmtStatusView y;
    public boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917490ztA.LJJIL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019d A[PHI: r0
      0x019d: PHI (r0v32 int) = (r0v30 int), (r0v43 int), (r0v47 int) binds: [B:67:0x019a, B:61:0x0190, B:54:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917490ztA.onCreate():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.dit36", "com_bytedance_locallife_dito_common_view_DitoDefaultLoadMore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) {
        DitoLoadMoreModel model;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        super.LJJJIL(i);
        Dito dito = Dito.LIZ;
        InterfaceC1007180cCv interfaceC1007180cCvLJIIL = C1912680zlP.LJIIL();
        if (interfaceC1007180cCvLJIIL != null) {
            if (((C1917500ztB) interfaceC1007180cCvLJIIL).LJ(this.x) && (model = getModel()) != null && (mutableLiveData = model.LJIIIZ) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 0 && this.z) {
                InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                if (interfaceC1293750jf8LJII != null) {
                    ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("life_slogan_show", C1917460zt7.LIZLLL(getDitoViewModel()));
                }
                this.z = false;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1917490ztA(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = true;
    }
}
