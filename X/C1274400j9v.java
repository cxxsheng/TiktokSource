package X;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0j9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274400j9v {
    public final ByteArrayOutputStream LIZ;
    public final C1274410j9w LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0j9w] */
    public C1274400j9v() {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.LIZ = byteArrayOutputStream;
        this.LIZIZ = new DataOutputStream(byteArrayOutputStream) { // from class: X.0j9w
        };
    }

    public final void LIZ(ArrayList<Object> arrayList) throws IOException {
        writeInt(2);
        if (arrayList == null) {
            writeInt(0);
            return;
        }
        writeInt(arrayList.size());
        Iterator<Object> it = arrayList.iterator();
        while (it.hasNext()) {
            LIZJ(it.next());
        }
    }

    public final void LIZIZ(HashMap<String, Object> map) throws IOException {
        writeInt(1);
        if (map == null) {
            writeInt(0);
            return;
        }
        writeInt(map.size());
        for (String str : map.keySet()) {
            C1274410j9w c1274410j9w = this.LIZIZ;
            c1274410j9w.getClass();
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            c1274410j9w.writeInt(bytes.length);
            c1274410j9w.write(bytes, 0, bytes.length);
            LIZJ(map.get(str));
        }
    }

    public final void LIZJ(Object obj) throws IOException {
        if (obj == null) {
            writeInt(0);
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            writeInt(3);
            writeByte(zBooleanValue ? 1 : 0);
            return;
        }
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            writeInt(4);
            writeInt(iIntValue);
            return;
        }
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            writeInt(5);
            writeLong(jLongValue);
            return;
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            writeInt(6);
            writeDouble(dDoubleValue);
            return;
        }
        if (obj instanceof String) {
            writeInt(7);
            C1274410j9w c1274410j9w = this.LIZIZ;
            c1274410j9w.getClass();
            byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
            c1274410j9w.writeInt(bytes.length);
            c1274410j9w.write(bytes, 0, bytes.length);
            return;
        }
        if (obj instanceof ArrayList) {
            LIZ((ArrayList) obj);
        } else if (obj instanceof HashMap) {
            LIZIZ((HashMap) obj);
        } else {
            writeInt(0);
        }
    }
}
