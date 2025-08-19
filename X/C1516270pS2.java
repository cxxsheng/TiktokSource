package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516270pS2 implements XReadableArray {
    public final ReadableArray LIZ;

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final int size() {
        return this.LIZ.size();
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final List<Object> toList() {
        ArrayList<Object> arrayList = this.LIZ.toArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayList, "origin.toArrayList()");
        return arrayList;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final boolean getBoolean(int i) {
        return this.LIZ.getBoolean(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final double getDouble(int i) {
        return this.LIZ.getDouble(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final int getInt(int i) {
        return this.LIZ.getInt(i);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final boolean isNull(int i) {
        return this.LIZ.isNull(i);
    }

    public C1516270pS2(ReadableArray origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableArray getArray(int i) {
        ReadableArray array = this.LIZ.getArray(i);
        if (array == null) {
            return null;
        }
        return new C1516270pS2(array);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableMap getMap(int i) {
        ReadableMap map = this.LIZ.getMap(i);
        if (map == null) {
            return null;
        }
        return new C1516250pS0(map);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final String getString(int i) {
        String string = this.LIZ.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "origin.getString(index)");
        return string;
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XDynamic get(int i) {
        Dynamic dynamic = this.LIZ.getDynamic(i);
        Intrinsics.checkNotNullExpressionValue(dynamic, "origin.getDynamic(index)");
        return new C1516260pS1(dynamic);
    }

    @Override // com.bytedance.ies.xbridge.XReadableArray
    public final XReadableType getType(int i) {
        ReadableType type = this.LIZ.getType(i);
        if (type != null) {
            switch (C1516220pRx.LIZ[type.ordinal()]) {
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
