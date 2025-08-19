package X;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21366418cl extends RelativeLayout implements InterfaceC21346718Za {
    public final AbstractC21360818br a;
    public final C18ZN b;
    public C21365918cg c;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C18ZR
    public final void LIZJ() {
    }

    @Override // X.C18ZR
    public final void LJII() {
    }

    @Override // X.InterfaceC21346718Za
    public View getCustomView() {
        return null;
    }

    public final AbstractC21360818br getMEventCallBack() {
        return this.a;
    }

    public final C18ZN getMStyleConfig() {
        return this.b;
    }

    @Override // X.C18ZR
    public final void LJ() {
        C21365918cg c21365918cg = this.c;
        if (c21365918cg != null) {
            c21365918cg.LJ();
        }
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
        C21365918cg c21365918cg = this.c;
        if (c21365918cg != null) {
            c21365918cg.LJFF(i);
        }
    }

    public final boolean LJIIIZ(C21371218dX easterEggData) {
        Intrinsics.checkNotNullParameter(easterEggData, "easterEggData");
        final AbstractC21360818br abstractC21360818br = this.a;
        if (abstractC21360818br != null) {
            C21365918cg c21365918cg = new C21365918cg(12, this, this.a);
            this.c = c21365918cg;
            return c21365918cg.LIZ(easterEggData, new InterfaceC21372818dn() { // from class: X.18dd
                @Override // X.InterfaceC21372818dn
                public final void LIZ() {
                    abstractC21360818br.LIZIZ();
                }

                @Override // X.InterfaceC21372818dn
                public final void LIZIZ() {
                    abstractC21360818br.LIZJ();
                }
            });
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC21360818br abstractC21360818br;
        if (motionEvent != null && motionEvent.getAction() == 1 && (abstractC21360818br = this.a) != null) {
            abstractC21360818br.LJFF(new PointF(motionEvent.getX(), motionEvent.getY()), null, null);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.api.co.lay.ComplianceStyleRelativeLayout", "com_ss_android_ad_splash_api_core_layout_ComplianceStyleRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21366418cl(Context context, C21359518be complianceStyleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProvider, "complianceStyleProvider");
        new LinkedHashMap();
        super(context);
        this.a = complianceStyleProvider.LIZLLL;
        this.b = complianceStyleProvider.LIZIZ;
    }
}
