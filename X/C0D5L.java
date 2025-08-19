package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D5L extends C0DJW implements InterfaceC339800DDr {
    public Map<Integer, View> e;
    public final ArrayList<String> f;

    @Override // X.C0DJW
    public final void LIZIZ(UICountDown uiCountDown) {
        Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
    }

    @Override // X.C0DJW
    public int getLayout() {
        return R.layout.__res_0x7f0d0d5d;
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    @Override // X.C0DJW, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D5L(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new LinkedHashMap();
        this.f = new ArrayList<>();
    }

    public final View LJFF(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0DJW, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.pre149", "com_bytedance_android_shopping_inflow_view_PresaleActivityBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = LJFF(R.id.u_c_res_0x7f0a8b3a).getMeasuredWidth();
        int measuredWidth2 = LJFF(R.id.u_d_res_0x7f0a8b3b).getMeasuredWidth();
        int measuredWidth3 = LJFF(R.id.pgy).getMeasuredWidth();
        if (((((getMeasuredWidth() - measuredWidth) - measuredWidth2) - measuredWidth3) - LJFF(R.id._1s6_res_0x7f0ab4c3).getMeasuredWidth()) - C357840Dtj.LIZIZ(27) > C357840Dtj.LIZIZ(8)) {
            LJFF(R.id._1s6_res_0x7f0ab4c3).setVisibility(0);
        } else {
            LJFF(R.id._1s6_res_0x7f0ab4c3).setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x021a A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:99:0x0214, B:101:0x021a), top: B:110:0x0214 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e2 A[PHI: r1
      0x01e2: PHI (r1v4 java.lang.Long) = (r1v3 java.lang.Long), (r1v18 java.lang.Long) binds: [B:90:0x01de, B:29:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0DJW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO r19, java.lang.Long r20, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r21) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D5L.LIZLLL(com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO, java.lang.Long, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct):void");
    }
}
