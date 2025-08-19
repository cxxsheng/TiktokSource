package X;

import android.R;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CTP, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CTP extends AppCompatEditText {
    public boolean a;
    public C1611850rwC b;
    public boolean c;
    public int d;
    public C1CTQ e;

    public final void setBackSpaceListener(InterfaceC1611860rwD interfaceC1611860rwD) {
    }

    public final void setCopyListener(InterfaceC1778490wGy copyListener) {
        Intrinsics.checkNotNullParameter(copyListener, "copyListener");
    }

    public final boolean getMPasting() {
        return this.a;
    }

    public final C1CTQ getOnAttachedToWindowListener() {
        return this.e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        C1CTQ c1ctq;
        super.onAttachedToWindow();
        setCursorVisible(true);
        int i = this.d;
        if (i != -1 && (c1ctq = this.e) != null) {
            c1ctq.LIZ(i);
        }
    }

    public final void setMPasting(boolean z) {
        this.a = z;
    }

    public final void setOnAttachedToWindowListener(C1CTQ c1ctq) {
        this.e = c1ctq;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rwC, java.lang.Object] */
    public C1CTP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.d = -1;
        ?? r0 = new InputConnectionWrapper() { // from class: X.0rwC
            public static final /* synthetic */ int LIZ = 0;

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean sendKeyEvent(KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getKeyCode() == 67) {
                    event.getAction();
                }
                return super.sendKeyEvent(event);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean commitText(CharSequence charSequence, int i) {
                return super.commitText(charSequence, i);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean deleteSurroundingText(int i, int i2) {
                return super.deleteSurroundingText(i, i2);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean setComposingRegion(int i, int i2) {
                return super.setComposingRegion(i, i2);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public final boolean setComposingText(CharSequence charSequence, int i) {
                return super.setComposingText(charSequence, i);
            }
        };
        this.b = r0;
        Intrinsics.checkNotNull(r0);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        try {
            C1611850rwC c1611850rwC = this.b;
            if (c1611850rwC != null) {
                c1611850rwC.setTarget(inputConnectionOnCreateInputConnection);
            }
            this.c = true;
            return this.b;
        } catch (SecurityException unused) {
            return null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        switch (i) {
            case R.id.paste:
                this.a = true;
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
}
