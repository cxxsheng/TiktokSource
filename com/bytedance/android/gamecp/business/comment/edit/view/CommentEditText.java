package com.bytedance.android.gamecp.business.comment.edit.view;

import X.C0XNL;
import X.C19715111y6;
import X.InterfaceC19714511y0;
import X.InterfaceC19715011y5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommentEditText extends EditText {
    public InterfaceC19714511y0 a;
    public final C19715111y6 b;

    public final void setOnSelectionChangeListener(InterfaceC19714511y0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        this.b.setTarget(super.onCreateInputConnection(editorInfo));
        return this.b;
    }

    public final void setOnBackKeyListener(InterfaceC19715011y5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C19715111y6 c19715111y6 = this.b;
        c19715111y6.getClass();
        c19715111y6.LIZ = listener;
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.v.CommentEditText", "com_bytedance_android_gamecp_business_comment_edit_view_CommentEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommentEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new C19715111y6();
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        InterfaceC19714511y0 interfaceC19714511y0 = this.a;
        if (interfaceC19714511y0 != null) {
            interfaceC19714511y0.LIZ(i, i2);
        }
    }
}
