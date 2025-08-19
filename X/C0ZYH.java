package X;

import com.bytedance.android.live.player.api.IPlayerFeature;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYH, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYH<T> extends IPlayerFeature<T> {
    public final String LIZIZ;
    public final int LIZJ;
    public final T LIZLLL;

    @Override // com.bytedance.android.live.player.api.IPlayerFeature
    public final int LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.player.api.IPlayerFeature
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.player.api.IPlayerFeature
    public final T LIZJ() {
        return this.LIZLLL;
    }

    public C0ZYH(String _feature, int i, T _value) {
        Intrinsics.checkNotNullParameter(_feature, "_feature");
        Intrinsics.checkNotNullParameter(_value, "_value");
        this.LIZIZ = _feature;
        this.LIZJ = i;
        this.LIZLLL = _value;
    }
}
