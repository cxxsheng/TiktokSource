package X;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221541BqP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(OutputStream outputStream, long j, List list) throws IOException {
        CharIterator it = ArrayIteratorsKt.iterator(C2221561BqR.LIZ);
        while (it.hasNext()) {
            outputStream.write(((Character) it.next()).charValue());
        }
        outputStream.write(1);
        outputStream.write(new byte[]{(byte) (j >>> 56), (byte) (j >>> 48), (byte) (j >>> 40), (byte) (j >>> 32), (byte) (j >>> 24), (byte) (j >>> 16), (byte) (j >>> 8), (byte) j});
        int size = ((ArrayList) list).size();
        outputStream.write(new byte[]{(byte) (size >>> 8), (byte) size});
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C2221531BqO c2221531BqO = (C2221531BqO) it2.next();
            String str = c2221531BqO.LIZ.LIZ;
            if (str != null) {
                char[] charArray = str.toCharArray();
                Intrinsics.checkExpressionValueIsNotNull(charArray, "(this as java.lang.String).toCharArray()");
                for (char c : charArray) {
                    outputStream.write(c);
                }
                int i = (int) c2221531BqO.LIZIZ;
                outputStream.write(new byte[]{(byte) (i >>> 24), (byte) (i >>> 16), (byte) (i >>> 8), (byte) i});
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
    }
}
