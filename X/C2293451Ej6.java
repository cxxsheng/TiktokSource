package X;

import android.graphics.Typeface;
import com.bytedance.ies.xelement.input.LynxBaseInputView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ej6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293451Ej6 implements TypefaceCache.TypefaceListener {
    public final WeakReference<LynxBaseInputView> a;
    public final int b;

    public C2293451Ej6(LynxBaseInputView inputView, int i) {
        Intrinsics.checkNotNullParameter(inputView, "inputView");
        this.a = new WeakReference<>(inputView);
        this.b = i;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
    public final void onTypefaceUpdate(Typeface typeface, int i) {
        LynxBaseInputView lynxBaseInputView = this.a.get();
        if (lynxBaseInputView == null) {
            return;
        }
        LLog.i("LynxBaseInputView", "font-face is loaded successfully");
        int i2 = this.b;
        if (i2 == 0) {
            lynxBaseInputView.getEditText().setTypeface(Typeface.create(typeface, i));
        } else {
            if (i2 != 1) {
                return;
            }
            lynxBaseInputView.setPlaceholderFont();
        }
    }
}
