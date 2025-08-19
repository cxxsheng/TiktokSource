package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375821Hsf {
    public static String LIZ(int i, String str) throws XMPException {
        if (i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('[');
            sb.append(i);
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
        if (i != -1) {
            throw new XMPException("Array index must be larger than zero", 104);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("[last()]");
        return StringBuilderCache.release(sb2);
    }

    public static String LIZIZ(String str, String str2) throws XMPException {
        if (str.length() != 0) {
            if (str2.length() != 0) {
                C2375851Hsi c2375851HsiLIZ = C2375941Hsr.LIZ(str, str2);
                if (c2375851HsiLIZ.LIZJ() == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('/');
                    sb.append(c2375851HsiLIZ.LIZIZ(1).LIZ);
                    return StringBuilderCache.release(sb);
                }
                throw new XMPException("The field name must be simple", 102);
            }
            throw new XMPException("Empty f name", 102);
        }
        throw new XMPException("Empty field namespace URI", 101);
    }
}
