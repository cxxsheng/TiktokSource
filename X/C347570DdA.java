package X;

import com.google.gson.stream.JsonToken;

/* renamed from: X.0DdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final /* synthetic */ class C347570DdA {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[JsonToken.values().length];
        LIZ = iArr;
        JsonToken jsonToken = JsonToken.NULL;
        iArr[jsonToken.ordinal()] = 1;
        JsonToken jsonToken2 = JsonToken.BEGIN_OBJECT;
        iArr[jsonToken2.ordinal()] = 2;
        iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 3;
        iArr[JsonToken.STRING.ordinal()] = 4;
        int[] iArr2 = new int[JsonToken.values().length];
        LIZIZ = iArr2;
        iArr2[jsonToken2.ordinal()] = 1;
        iArr2[jsonToken.ordinal()] = 2;
    }
}
