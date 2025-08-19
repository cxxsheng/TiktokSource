package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pS1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516260pS1 implements XDynamic {
    public final Dynamic LIZ;

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final boolean asBoolean() {
        return this.LIZ.asBoolean();
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final double asDouble() {
        return this.LIZ.asDouble();
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final int asInt() {
        return this.LIZ.asInt();
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final boolean isNull() {
        return this.LIZ.isNull();
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final void recycle() {
        this.LIZ.recycle();
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableArray asArray() {
        ReadableArray readableArrayAsArray = this.LIZ.asArray();
        if (readableArrayAsArray == null) {
            return null;
        }
        return new C1516270pS2(readableArrayAsArray);
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableMap asMap() {
        ReadableMap readableMapAsMap = this.LIZ.asMap();
        if (readableMapAsMap == null) {
            return null;
        }
        return new C1516250pS0(readableMapAsMap);
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final String asString() {
        String strAsString = this.LIZ.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "origin.asString()");
        return strAsString;
    }

    @Override // com.bytedance.ies.xbridge.XDynamic
    public final XReadableType getType() {
        ReadableType type = this.LIZ.getType();
        if (type != null) {
            switch (C1516210pRw.LIZ[type.ordinal()]) {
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

    public C1516260pS1(Dynamic origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }
}
