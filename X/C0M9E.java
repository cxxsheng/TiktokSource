package X;

import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9E, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9E {
    public static final InterfaceC568000M9j LIZ(IFolderItem iFolderItem) {
        List<InterfaceC568000M9j> listNw;
        Intrinsics.checkNotNullParameter(iFolderItem, "<this>");
        IGroupItem iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) iFolderItem.B4(null, null));
        if (iGroupItem == null || (listNw = iGroupItem.nw()) == null) {
            return null;
        }
        return (InterfaceC568000M9j) CollectionsKt___CollectionsKt.firstOrNull((List) listNw);
    }

    public static final boolean LIZJ(C0M99 c0m99) {
        Intrinsics.checkNotNullParameter(c0m99, "<this>");
        BuiltInMaterialType builtInMaterialTypeLIZ = c0m99.LIZ();
        Intrinsics.checkNotNullParameter(builtInMaterialTypeLIZ, "<this>");
        if (builtInMaterialTypeLIZ != BuiltInMaterialType.IMAGE && builtInMaterialTypeLIZ != BuiltInMaterialType.VIDEO && builtInMaterialTypeLIZ != BuiltInMaterialType.ALL) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(InterfaceC568000M9j interfaceC568000M9j) {
        Intrinsics.checkNotNullParameter(interfaceC568000M9j, "<this>");
        if (interfaceC568000M9j.getType() == MediaType.VIDEO) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.bytedance.creativex.mediaimport.repository.api.IMediaItem r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = r10.getFolderName()
            if (r0 != 0) goto L5d
            boolean r0 = X.C568020M9l.LIZLLL()
            r4 = 1
            r7 = 0
            java.lang.String r3 = "Unknown"
            if (r0 == 0) goto L47
            java.lang.String r5 = r10.getRelativePath()
            if (r5 == 0) goto L30
            java.lang.String r2 = java.io.File.separator
            java.lang.String r0 = "separator"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r2, r7, r1, r0)
            if (r0 == 0) goto L31
            java.lang.String r5 = kotlin.text.StringsKt.dropLast(r5, r4)
            if (r5 != 0) goto L31
        L30:
            r5 = r3
        L31:
            java.lang.String[] r6 = new java.lang.String[r4]
            java.lang.String r0 = java.io.File.separator
            r6[r7] = r0
            r9 = 6
            r10 = 0
            r8 = r7
            java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L5d
            return r3
        L47:
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r10.getPath()
            r1.<init>(r0)
            java.io.File r0 = r1.getParentFile()
            if (r0 == 0) goto L30
            java.lang.String r5 = r0.getPath()
            if (r5 != 0) goto L31
            goto L30
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M9E.LIZIZ(com.bytedance.creativex.mediaimport.repository.api.IMediaItem):java.lang.String");
    }
}
