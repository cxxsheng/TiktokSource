package X;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSM implements InterfaceC1392220mDx {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(148));

    @Override // X.InterfaceC1392220mDx
    public final int LIZ() {
        return LIZLLL().getInt("key_female_detect_count", 0);
    }

    public final Keva LIZLLL() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC1392220mDx
    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL().storeBoolean(key, true);
    }

    @Override // X.InterfaceC1392220mDx
    public final void LIZJ(int i) {
        LIZLLL().storeInt("key_female_detect_count", i);
    }

    @Override // X.InterfaceC1392220mDx
    public final boolean getBoolean(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getBoolean(key, false);
    }

    @Override // X.InterfaceC1392220mDx
    public final float getFloat(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL().getFloat(key, -1.0f);
    }

    @Override // X.InterfaceC1392220mDx
    public final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LIZLLL().getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1392220mDx
    public final void setFloat(String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL().storeFloat(key, f);
    }

    @Override // X.InterfaceC1392220mDx
    public final void setString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZLLL().storeString(key, value);
    }
}
