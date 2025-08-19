package X;

import android.graphics.Matrix;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.text.input.InputMethodManagerImpl;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* renamed from: X.0FM8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FM8 implements InterfaceC393270FNi {
    public final View LIZ;
    public final Function1<? super List<Object>, Unit> LIZIZ;
    public final Function1<? super C2366101Hcz, Unit> LIZJ;
    public final List<WeakReference<Object>> LIZLLL;
    public final Lazy LJ;

    public C0FM8(View view, final InterfaceC373550Edy interfaceC373550Edy) {
        final InputMethodManagerImpl inputMethodManagerImpl = new InputMethodManagerImpl(view);
        Choreographer.getInstance();
        this.LIZ = view;
        this.LIZIZ = AFLambdaS360S0000000_8.get$arr$(117);
        this.LIZJ = AFLambdaS360S0000000_8.get$arr$(118);
        new TextFieldValue(new C391850FHw(""), C0FJU.LIZIZ, null);
        this.LIZLLL = new ArrayList();
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS839S0100000_8(this, 60));
        new Object(interfaceC373550Edy, inputMethodManagerImpl) { // from class: X.0FMW
            public final Object LIZ = new Object();
            public final Function1<? super C0EUY, Unit> LIZIZ = AFLambdaS360S0000000_8.get$arr$(115);

            {
                new CursorAnchorInfo.Builder();
                C0EUY.LIZ();
                new Matrix();
            }
        };
    }
}
