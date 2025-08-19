package X;

import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;

/* renamed from: X.1EhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292401EhP implements Dynamic {
    public final C2292391EhO LIZ;
    public final int LIZIZ;

    @Override // com.lynx.react.bridge.Dynamic
    public final void recycle() {
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final ReadableMap asMap() {
        this.LIZ.getClass();
        return null;
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final boolean isNull() {
        this.LIZ.getClass();
        return false;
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
        this.LIZ.getClass();
        return new byte[0];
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
    public final String asString() {
        return this.LIZ.getString(this.LIZIZ);
    }

    @Override // com.lynx.react.bridge.Dynamic
    public final ReadableType getType() {
        return this.LIZ.getType(this.LIZIZ);
    }

    public C2292401EhP(C2292391EhO c2292391EhO, int i) {
        this.LIZ = c2292391EhO;
        this.LIZIZ = i;
    }
}
