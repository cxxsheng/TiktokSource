package X;

import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;

/* renamed from: X.0pSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516750pSo implements Dynamic {
    public final ReadableArray LIZ;
    public final int LIZIZ;

    @Override // com.lynx.react.bridge.Dynamic
    public final void recycle() {
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final ReadableArray asArray() {
        return this.LIZ.getArray(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final boolean asBoolean() {
        return this.LIZ.getBoolean(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final byte[] asByteArray() {
        return this.LIZ.getByteArray(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final double asDouble() {
        return this.LIZ.getDouble(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final int asInt() {
        return this.LIZ.getInt(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final long asLong() {
        return this.LIZ.getLong(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final ReadableMap asMap() {
        return this.LIZ.getMap(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final String asString() {
        return this.LIZ.getString(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final ReadableType getType() {
        return this.LIZ.getType(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final boolean isNull() {
        return this.LIZ.isNull(this.LIZIZ);
    }

    public C1516750pSo(ReadableArray readableArray, int i) {
        this.LIZ = readableArray;
        this.LIZIZ = i;
    }
}
