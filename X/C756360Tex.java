package X;

import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Tex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756360Tex implements INLEListenerCommon {
    public final /* synthetic */ Function0<Unit> a;

    public C756360Tex(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, float f, String str) {
        if (i == 4143) {
            this.a.invoke();
        }
    }
}
