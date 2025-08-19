package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611990Nsg extends AppCompatTextView implements InterfaceC611630Ns6 {
    public static final /* synthetic */ int b = 0;
    public int a;

    @Override // X.InterfaceC611630Ns6
    public final View view() {
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611990Nsg(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ECDensityUtil.INSTANCE.getDp(2);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.rittag.viewimpl.RitTagTextView", "com_bytedance_android_shopping_widget_rittag_viewimpl_RitTagTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    @Override // X.InterfaceC611630Ns6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.android.ec.model.response.RitTagUI.RitTagUIItem r12, com.bytedance.android.shopping.widget.rittag.RitTagPart r13) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C611990Nsg.LJIIIIZZ(com.bytedance.android.ec.model.response.RitTagUI$RitTagUIItem, com.bytedance.android.shopping.widget.rittag.RitTagPart):void");
    }
}
