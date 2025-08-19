package X;

import android.content.Context;
import com.adobe.xmp.XMPException;
import com.oplus.gallery.olive_decoder.reader.a;
import com.oplus.gallery.olive_decoder.source.c;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1HVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363091HVo {
    public final String LIZ;
    public final a LIZIZ;
    public List<C2363081HVn> LIZJ;

    public static int LIZ(List list, int i) {
        int size = list.size();
        int i2 = -1;
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            if (((C2363081HVn) list.get(i3)).LIZ == i) {
                i2 = i3;
            }
            i3 = i4;
        }
        return i2;
    }

    public C2363091HVo(Context context, String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        a aVar = new a(new c(path));
        this.LIZIZ = aVar;
        this.LIZJ = (List) aVar.LIZJ.getValue();
        try {
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2375931Hsq.LIZLLL("http://ns.oplus.com/photos/1.0/camera/", "OpCamera");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/", "Container");
            c2375931Hsq.LIZLLL("http://ns.google.com/photos/1.0/container/item/", "Item");
            c2375931Hsq.LIZLLL("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
        } catch (XMPException unused) {
        }
    }

    public final void LIZLLL(OutputStream os, List<C2363081HVn> sections) {
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(sections, "sections");
        try {
            os.write(255);
            os.write(216);
            for (C2363081HVn c2363081HVn : sections) {
                os.write(255);
                os.write(c2363081HVn.LIZ);
                int i = c2363081HVn.LIZIZ;
                if (i > 0) {
                    os.write(i >> 8);
                    os.write(i & 255);
                }
                os.write(c2363081HVn.LIZ());
            }
            CloseableKt.closeFinally(os, null);
            FileInputStream fileInputStream = new FileInputStream(this.LIZ);
            try {
                this.LIZJ = C2363071HVm.LIZ(fileInputStream, false);
                CloseableKt.closeFinally(fileInputStream, null);
            } finally {
            }
        } finally {
        }
    }

    public static List LIZIZ(List list, C2363141HVt c2363141HVt) throws IOException {
        if (list.size() <= 1) {
            return null;
        }
        byte[] bArrLIZ = c2363141HVt.LIZ();
        C2363081HVn c2363081HVn = new C2363081HVn();
        c2363081HVn.LIZ = 226;
        c2363081HVn.LIZIZ = bArrLIZ.length + 2;
        c2363081HVn.LIZLLL = bArrLIZ;
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (((C2363081HVn) list.get(i)).LIZ == 226) {
                byte[] data = ((C2363081HVn) list.get(i)).LIZ();
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.length >= 4) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(data, 0, bArr, 0, 4);
                    if (Arrays.equals(bArr, C1HW1.LIZ)) {
                        list.set(i, c2363081HVn);
                        return list;
                    }
                } else {
                    continue;
                }
            }
            i = i2;
        }
        ArrayList arrayList = new ArrayList();
        int iLIZ = LIZ(list, 226);
        if (iLIZ == -1) {
            iLIZ = LIZ(list, 225);
        }
        if (iLIZ == -1) {
            iLIZ = LIZ(list, 224);
        }
        if (iLIZ == -1) {
            iLIZ = 0;
        }
        int size2 = iLIZ + 1;
        if (size2 > list.size()) {
            size2 = list.size();
        }
        arrayList.addAll(list.subList(0, size2));
        arrayList.add(c2363081HVn);
        arrayList.addAll(list.subList(size2, list.size()));
        return arrayList;
    }

    public static List LIZJ(List list, C1A32 c1a32) {
        if (list.size() <= 1) {
            return null;
        }
        try {
            C2376001Hsx c2376001Hsx = new C2376001Hsx();
            c2376001Hsx.LJI(64, true);
            c2376001Hsx.LJI(16, true);
            byte[] bArrLIZ = C21742819wN.LIZ(c1a32, c2376001Hsx);
            Intrinsics.checkNotNullExpressionValue(bArrLIZ, "serializeToBuffer(xmpMeta, options)");
            if (bArrLIZ.length > 65502) {
                return null;
            }
            int length = bArrLIZ.length + 29;
            byte[] bArr = new byte[length];
            byte[] bytes = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            System.arraycopy(bytes, 0, bArr, 0, 29);
            System.arraycopy(bArrLIZ, 0, bArr, 29, bArrLIZ.length);
            C2363081HVn c2363081HVn = new C2363081HVn();
            c2363081HVn.LIZ = 225;
            c2363081HVn.LIZIZ = length + 2;
            c2363081HVn.LIZLLL = bArr;
            int size = list.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if (((C2363081HVn) list.get(i)).LIZ == 225) {
                    Logger logger = C2363131HVs.LIZ;
                    if (C2363131HVs.LIZJ(((C2363081HVn) list.get(i)).LIZ())) {
                        list.set(i, c2363081HVn);
                        return list;
                    }
                }
                i = i2;
            }
            ArrayList arrayList = new ArrayList();
            int iLIZ = LIZ(list, 225);
            if (iLIZ == -1) {
                iLIZ = LIZ(list, 224);
            }
            if (iLIZ == -1) {
                iLIZ = 0;
            }
            arrayList.addAll(list.subList(0, iLIZ));
            arrayList.add(c2363081HVn);
            arrayList.addAll(list.subList(iLIZ, list.size()));
            return arrayList;
        } catch (XMPException unused) {
            return null;
        }
    }
}
