package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221071Bpe {
    public static double LIZIZ(String str) {
        long jLIZ;
        String simpleName;
        String absolutePath;
        String path;
        File fileLIZIZ;
        File fileLIZIZ2;
        String module;
        List<InterfaceC2221041Bpb> storageList = DiskManagerActivity.v2.getStorageList();
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual(str, module)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it.next();
                if (interfaceC2221041Bpb2 != null) {
                    jLIZ = interfaceC2221041Bpb2.LIZ();
                } else {
                    jLIZ = 0;
                }
                double d = jLIZ / 1048576.0d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("module: ");
                sb.append(str);
                sb.append(", name = ");
                if (interfaceC2221041Bpb2 != null) {
                    simpleName = interfaceC2221041Bpb2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                sb.append(", size = ");
                sb.append(d);
                sb.append("M, workspace1: ");
                if (interfaceC2221041Bpb2 != null && (fileLIZIZ2 = interfaceC2221041Bpb2.LIZIZ()) != null) {
                    absolutePath = fileLIZIZ2.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                sb.append(absolutePath);
                sb.append(",path: ");
                if (interfaceC2221041Bpb2 != null && (fileLIZIZ = interfaceC2221041Bpb2.LIZIZ()) != null) {
                    path = fileLIZIZ.getPath();
                } else {
                    path = null;
                }
                sb.append(path);
                StringBuilderCache.release(sb);
                arrayList2.add(Double.valueOf(d));
            }
            Double dValueOf = Double.valueOf(CollectionsKt___CollectionsKt.sumOfDouble(arrayList2));
            if (dValueOf != null) {
                return new BigDecimal(dValueOf.doubleValue()).setScale(1, 4).doubleValue();
            }
            return 0.0d;
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0062 A[SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double LIZ(java.lang.String r11, X.C0IJ1 r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2221071Bpe.LIZ(java.lang.String, X.0IJ1, boolean):double");
    }
}
