package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666870Pz0 extends C0Q89 {
    public final boolean b;

    @Override // X.C0Q8Q
    public final void LIZIZ() {
    }

    @Override // X.C0Q8Q
    public final void detach() {
    }

    public C666870Pz0() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Ol2
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.b = value.booleanValue();
    }
}
