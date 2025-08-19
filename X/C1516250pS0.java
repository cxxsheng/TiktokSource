package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pS0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516250pS0 implements XReadableMap {
    public final ReadableMap LIZ;

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final Map<String, Object> toMap() {
        HashMap<String, Object> hashMap = this.LIZ.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "origin.toHashMap()");
        return hashMap;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XKeyIterator keyIterator() {
        final ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.LIZ.keySetIterator();
        Intrinsics.checkNotNullExpressionValue(readableMapKeySetIteratorKeySetIterator, "origin.keySetIterator()");
        return new XKeyIterator(readableMapKeySetIteratorKeySetIterator) { // from class: X.0pS3
            public final ReadableMapKeySetIterator LIZ;

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final boolean hasNextKey() {
                return this.LIZ.hasNextKey();
            }

            @Override // com.bytedance.ies.xbridge.XKeyIterator
            public final String nextKey() {
                String strNextKey = this.LIZ.nextKey();
                Intrinsics.checkNotNullExpressionValue(strNextKey, "origin.nextKey()");
                return strNextKey;
            }

            {
                Intrinsics.checkNotNullParameter(readableMapKeySetIteratorKeySetIterator, "origin");
                this.LIZ = readableMapKeySetIteratorKeySetIterator;
            }
        };
    }

    public C1516250pS0(ReadableMap origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean getBoolean(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.getBoolean(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final double getDouble(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.getDouble(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final int getInt(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.getInt(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean hasKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.hasKey(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final boolean isNull(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZ.isNull(name);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XDynamic get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Dynamic dynamic = this.LIZ.getDynamic(name);
        Intrinsics.checkNotNullExpressionValue(dynamic, "origin.getDynamic(name)");
        return new C1516260pS1(dynamic);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableArray getArray(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ReadableArray array = this.LIZ.getArray(name);
        if (array == null) {
            return null;
        }
        return new C1516270pS2(array);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableMap getMap(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ReadableMap map = this.LIZ.getMap(name);
        if (map == null) {
            return null;
        }
        return new C1516250pS0(map);
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final String getString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String string = this.LIZ.getString(name);
        Intrinsics.checkNotNullExpressionValue(string, "origin.getString(name)");
        return string;
    }

    @Override // com.bytedance.ies.xbridge.XReadableMap
    public final XReadableType getType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ReadableType type = this.LIZ.getType(name);
        if (type != null) {
            switch (C1516180pRt.LIZ[type.ordinal()]) {
                case 1:
                    return XReadableType.Null;
                case 2:
                    return XReadableType.Array;
                case 3:
                    return XReadableType.Boolean;
                case 4:
                    return XReadableType.Map;
                case 5:
                    return XReadableType.Number;
                case 6:
                    return XReadableType.String;
                case 7:
                    return XReadableType.Int;
            }
        }
        return XReadableType.Null;
    }
}
