package X;

import Y.AObjectS204S0200000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21249617z1 {
    public static final Object LIZJ(ProtoReader protoReader, C0A2X c0a2x) throws ProtocolException {
        if (Intrinsics.areEqual(c0a2x, C260360A2d.LIZJ)) {
            return Boolean.valueOf(C1438450nQW.LIZ(protoReader));
        }
        if (Intrinsics.areEqual(c0a2x, C260330A2a.LIZJ)) {
            return Integer.valueOf(protoReader.readVarint32());
        }
        if (Intrinsics.areEqual(c0a2x, C0A2Z.LIZJ)) {
            return Long.valueOf(protoReader.readVarint64());
        }
        if (Intrinsics.areEqual(c0a2x, C260390A2g.LIZJ)) {
            String string = protoReader.readString();
            Intrinsics.checkNotNullExpressionValue(string, "decodeString(...)");
            return string;
        }
        if (Intrinsics.areEqual(c0a2x, C260380A2f.LIZJ)) {
            return Float.valueOf(Float.intBitsToFloat(protoReader.readFixed32()));
        }
        if (Intrinsics.areEqual(c0a2x, C260370A2e.LIZJ)) {
            return Double.valueOf(Double.longBitsToDouble(protoReader.readFixed64()));
        }
        if (Intrinsics.areEqual(c0a2x, C0A2Y.LIZJ)) {
            byte[] byteArray = protoReader.readByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "decodeBytes(...)");
            return byteArray;
        }
        if (c0a2x instanceof C260340A2b) {
            Object obj = FlexModelInternalProcessor.LIZ;
            return FlexModelInternalProcessor.LJ((C260340A2b) c0a2x).LIZLLL(new AObjectS204S0200000_43(protoReader, c0a2x, 18));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final FlexDataNode LIZIZ(C21247617yh c21247617yh, InterfaceC21248017yl interfaceC21248017yl, ProtoReader protoReader) {
        if (interfaceC21248017yl instanceof C21247717yi) {
            return new FlexDataNode(protoReader, interfaceC21248017yl);
        }
        C21247317ye c21247317ye = C21247417yf.LIZ;
        String protoName = c21247617yh.LIZ;
        c21247317ye.getClass();
        Intrinsics.checkNotNullParameter(protoName, "protoName");
        boolean z = false;
        while (true) {
            C21247517yg c21247517yg = c21247317ye.LIZIZ.get(protoName);
            if (c21247517yg == null) {
                if (z) {
                    return null;
                }
                if (!C21248917yu.LIZIZ) {
                    C21248917yu.LJFF();
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c21247317ye.LIZLLL;
                if ((!concurrentHashMap.isEmpty()) && c21247317ye.LJFF.LIZLLL.contains(protoName)) {
                    Collection collectionValues = concurrentHashMap.values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : collectionValues) {
                        if (((AbstractC21246917ya) obj).LIZIZ().contains(protoName)) {
                            arrayList.add(obj);
                        }
                    }
                    c21247317ye.LIZIZ(arrayList);
                }
                z = true;
            } else {
                return new FlexDataNode(protoReader, c21247517yg);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        if (r2.LIZIZ.containsKey(r1) == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.InterfaceC263170ACy r10, X.InterfaceC21248017yl r11, com.bytedance.android.tools.pbadapter.runtime.ProtoReader r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21249617z1.LIZ(X.0ACy, X.17yl, com.bytedance.android.tools.pbadapter.runtime.ProtoReader):java.lang.Object");
    }
}
