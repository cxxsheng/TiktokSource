package X;

import com.bytedance.keva.Keva;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024920cfX {
    public static String[] LIZIZ(Keva keva, String key) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(key, "key");
        String[] strArr = new String[0];
        String[] stringArray = keva.getStringArray(key, strArr);
        if (stringArray != null) {
            return stringArray;
        }
        return strArr;
    }

    public static <T> void LIZ(InterfaceC1024860cfR interfaceC1024860cfR, String key, T t2, boolean z, Keva keva) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(keva, "keva");
        List mutableList = ArraysKt___ArraysKt.toMutableList(interfaceC1024860cfR.LJIIIZ(keva, key));
        if (z) {
            CollectionsKt__MutableCollectionsKt.removeFirstOrNull(mutableList);
        }
        mutableList.add(0, String.valueOf(t2));
        keva.storeStringArray(key, (String[]) CollectionsKt___CollectionsKt.take(mutableList, 100).toArray(new String[0]));
    }
}
