package X;

import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.mapbuffer.MapBuffer;
import java.util.ArrayList;

/* renamed from: X.1EhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2292391EhO implements ReadableArray {
    public final MapBuffer a;

    @Override // com.lynx.react.bridge.ReadableArray
    public final ArrayList<Object> asArrayList() {
        return null;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final byte[] getByteArray(int i) {
        return new byte[0];
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final char getChar(int i) {
        return (char) 0;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final ReadableMap getMap(int i) {
        return null;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final PiperData getPiperData(int i) {
        return null;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final boolean isNull(int i) {
        return false;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final ArrayList<Object> toArrayList() {
        return null;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final int size() {
        return this.a.count();
    }

    public C2292391EhO(MapBuffer mapBuffer) {
        this.a = mapBuffer;
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final boolean getBoolean(int i) {
        return this.a.getBoolean(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final byte getByte(int i) {
        return (byte) getInt(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final double getDouble(int i) {
        return this.a.getDouble(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final Dynamic getDynamic(int i) {
        return new C2292401EhP(this, i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final int getInt(int i) {
        return this.a.getInt(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final long getLong(int i) {
        return this.a.getLong(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final short getShort(int i) {
        return (short) getInt(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final String getString(int i) {
        return this.a.getString(i);
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final ReadableArray getArray(int i) {
        return new C2292391EhO(this.a.LJIILL(i));
    }

    @Override // com.lynx.react.bridge.ReadableArray
    public final ReadableType getType(int i) {
        switch (C2295371EmC.LIZ[this.a.getType(i).ordinal()]) {
            case 1:
                return ReadableType.String;
            case 2:
                return ReadableType.Number;
            case 3:
                return ReadableType.Array;
            case 4:
                return ReadableType.Null;
            case 5:
                return ReadableType.Long;
            case 6:
                return ReadableType.Int;
            case 7:
                return ReadableType.Boolean;
            default:
                return ReadableType.Null;
        }
    }
}
