package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0JjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504180JjB {
    public final List<C972240bIZ> LIZ;
    public final String LIZIZ;
    public final byte[] LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C504180JjB) {
            return CheckNpe.checkEqual(((C504180JjB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxSSRData:%s,%s", LIZ());
    }

    public C504180JjB(List<C972240bIZ> chunks, String hydrateUrl) {
        Object obj;
        C972240bIZ next;
        byte[] bArr;
        byte[] bArr2;
        String strDecodeToString;
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        Intrinsics.checkNotNullParameter(hydrateUrl, "hydrateUrl");
        this.LIZ = chunks;
        this.LIZIZ = hydrateUrl;
        Iterator<C972240bIZ> it = chunks.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C972240bIZ c972240bIZ = next;
        if (c972240bIZ != null && (bArr = c972240bIZ.LIZIZ) != null) {
            this.LIZJ = bArr;
            Iterator<T> it2 = this.LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C972240bIZ) next2).LIZ == 2) {
                    obj = next2;
                    break;
                }
            }
            C972240bIZ c972240bIZ2 = (C972240bIZ) obj;
            if (c972240bIZ2 != null && (bArr2 = c972240bIZ2.LIZIZ) != null && (strDecodeToString = StringsKt__StringsJVMKt.decodeToString(bArr2)) != null) {
                this.LIZLLL = strDecodeToString;
                return;
            }
            StringBuilder sb = new StringBuilder("can not find chunk type 2, all types:");
            List<C972240bIZ> list = this.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList.add(Integer.valueOf(((C972240bIZ) it3.next()).LIZ));
            }
            sb.append(arrayList);
            throw new IllegalStateException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder("can not find chunk type 1, all types:");
        List<C972240bIZ> list2 = this.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList2.add(Integer.valueOf(((C972240bIZ) it4.next()).LIZ));
        }
        sb2.append(arrayList2);
        throw new IllegalStateException(sb2.toString());
    }
}
