package X;

import com.bytedance.android.live.core.gl.primitive.PositionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895300zJN implements PositionAdapter {
    public final C1895310zJO LIZ;

    public C1895300zJN(C1895310zJO converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LIZ = converter;
    }

    @Override // com.bytedance.android.live.core.gl.primitive.PositionAdapter
    public final float convertWidth(float f) {
        C1895310zJO c1895310zJO = this.LIZ;
        return (c1895310zJO.LJ / c1895310zJO.LIZ) * f;
    }

    @Override // com.bytedance.android.live.core.gl.primitive.PositionAdapter
    public final float[] convertPoint(float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return this.LIZ.LIZ(position[0], position[1]);
    }
}
