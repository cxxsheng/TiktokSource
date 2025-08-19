package X;

import android.app.Activity;
import android.widget.EditText;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0DzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361250DzE extends AbstractC361290DzI<Activity, Object> implements InterfaceC361280DzH {
    public final EditText LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public C361240DzD LIZJ;

    @Override // X.InterfaceC361280DzH
    public final void onKeyboardShow() {
    }

    @Override // X.InterfaceC361280DzH
    public final void onKeyboardHide() {
        int iIntValue;
        Function1<Integer, Unit> function1 = this.LIZIZ;
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.LIZ.getText().toString());
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 1;
        }
        function1.invoke(Integer.valueOf(iIntValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C361250DzE(EditText expandTextCounter, Function1<? super Integer, Unit> updateCb) {
        Intrinsics.checkNotNullParameter(expandTextCounter, "expandTextCounter");
        Intrinsics.checkNotNullParameter(updateCb, "updateCb");
        this.LIZ = expandTextCounter;
        this.LIZIZ = updateCb;
    }
}
