package X;

import android.R;
import android.content.Context;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293351Eiw extends AppCompatEditText {
    public boolean a;
    public C2293431Ej4 b;
    public InterfaceC2293341Eiv c;
    public boolean d;
    public int e;
    public InterfaceC2293231Eik f;

    public final boolean getMPasting() {
        return this.a;
    }

    public final InterfaceC2293231Eik getOnAttachedToWindowListener() {
        return this.f;
    }

    public final C2293431Ej4 LIZ() {
        if (!this.d) {
            LLog.w("LynxEditText", "InputConnection has not been initialized yet ");
            return null;
        }
        return this.b;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC2293231Eik interfaceC2293231Eik;
        super.onAttachedToWindow();
        setCursorVisible(true);
        int i = this.e;
        if (i != -1 && (interfaceC2293231Eik = this.f) != null) {
            interfaceC2293231Eik.LIZ(i);
        }
    }

    public final void setMPasting(boolean z) {
        this.a = z;
    }

    public final void setOnAttachedToWindowListener(InterfaceC2293231Eik interfaceC2293231Eik) {
        this.f = interfaceC2293231Eik;
    }

    public final void setBackSpaceListener(InterfaceC2293641EjP interfaceC2293641EjP) {
        C2293431Ej4 c2293431Ej4 = this.b;
        if (c2293431Ej4 != null) {
            c2293431Ej4.LIZ = interfaceC2293641EjP;
        }
    }

    public final void setCopyListener(InterfaceC2293341Eiv copyListener) {
        Intrinsics.checkNotNullParameter(copyListener, "copyListener");
        this.c = copyListener;
    }

    public C2293351Eiw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.e = -1;
        C2293431Ej4 c2293431Ej4 = new C2293431Ej4();
        this.b = c2293431Ej4;
        Intrinsics.checkNotNull(c2293431Ej4);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        try {
            C2293431Ej4 c2293431Ej4 = this.b;
            if (c2293431Ej4 != null) {
                c2293431Ej4.setTarget(inputConnectionOnCreateInputConnection);
            }
            this.d = true;
            return this.b;
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.inp.LynxEditText", "ocinpcon12", "java/lang/SecurityException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        switch (i) {
            case R.id.copy:
                InterfaceC2293341Eiv interfaceC2293341Eiv = this.c;
                if (interfaceC2293341Eiv == null) {
                    break;
                } else {
                    Intrinsics.checkNotNull(interfaceC2293341Eiv);
                    interfaceC2293341Eiv.LIZ();
                    break;
                }
            case R.id.paste:
                this.a = true;
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.inp.LynxEditText", "com_bytedance_ies_xelement_input_LynxEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
