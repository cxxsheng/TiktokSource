package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.DragEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.CreateEnableFixCrash;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C764090TrQ extends AppCompatEditText {
    public static volatile InterfaceC764050TrM a;

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) throws Exception {
        try {
            return super.onDragEvent(dragEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.saf17", "odra2e", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC764050TrM interfaceC764050TrM = a;
            if (interfaceC764050TrM != null) {
                interfaceC764050TrM.LIZ(e);
                Boolean bool = Boolean.FALSE;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            if (((Boolean) CreateEnableFixCrash.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
            throw e;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.saf17", "com_ss_android_ugc_aweme_editSticker_text_view_SafeDragEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C764090TrQ(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
