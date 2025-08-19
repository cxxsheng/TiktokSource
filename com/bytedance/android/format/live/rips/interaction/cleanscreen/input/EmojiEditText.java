package com.bytedance.android.format.live.rips.interaction.cleanscreen.input;

import X.C0W7F;
import X.C0XNL;
import X.C1585110rF4;
import X.C1621630sBy;
import android.content.ClipData;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EmojiEditText extends EditText {
    public final TokenCert a;
    public final float b;

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.inp.EmojiEditText", "com_bytedance_android_format_live_rips_interaction_cleanscreen_input_EmojiEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            try {
                ClipData clipDataLIZ = C0W7F.LIZ(this.a);
                if (clipDataLIZ != null && clipDataLIZ.getItemAt(0) != null && clipDataLIZ.getItemAt(0).getText() != null) {
                    getText().insert(getSelectionStart(), C1585110rF4.LIZ().LIZJ(clipDataLIZ.getItemAt(0).getText().toString(), C1621630sBy.LIZJ(this.b)));
                    return true;
                }
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.inp.EmojiEditText", "otecon5men1it", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                ALogger.i("EmojiEditView", "getClipData error");
            }
        }
        return super.onTextContextMenuItem(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = TokenCert.Companion.with("bpea-live_v_ai_format_clipboard_permission");
        this.b = 18.0f;
    }
}
