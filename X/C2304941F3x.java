package X;

import Y.AObjectS527S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1F3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304941F3x<Output> implements InterfaceC2304871F3q<Output> {
    public final List<C1F40<Output>> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() {
        String strRelease;
        List<C1F40<Output>> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C1F40 c1f40 = (C1F40) it.next();
            StringBuilder sb = StringBuilderCache.get();
            Integer num = c1f40.LIZ;
            if (num == null) {
                strRelease = "at least one digit";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(num);
                sb2.append(" digits");
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            sb.append(" for ");
            sb.append(c1f40.LIZIZ);
            arrayList.add(StringBuilderCache.release(sb));
        }
        if (this.LIZJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("a number with at least ");
            sb3.append(this.LIZIZ);
            sb3.append(" digits: ");
            sb3.append(arrayList);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("a number with exactly ");
        sb4.append(this.LIZIZ);
        sb4.append(" digits: ");
        sb4.append(arrayList);
        return StringBuilderCache.release(sb4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2304941F3x(List<? extends C1F40<? super Output>> consumers) {
        boolean z;
        Intrinsics.checkNotNullParameter(consumers, "consumers");
        this.LIZ = consumers;
        Iterator it = consumers.iterator();
        int i = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer num = ((C1F40) it.next()).LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            }
            i += iIntValue;
        }
        this.LIZIZ = i;
        List<C1F40<Output>> list = this.LIZ;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (((C1F40) it2.next()).LIZ == null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        this.LIZJ = z;
        List<C1F40<Output>> list2 = this.LIZ;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                Integer num2 = ((C1F40) it3.next()).LIZ;
                if (num2 != null && num2.intValue() <= 0) {
                    "Failed requirement.".toString();
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        List<C1F40<Output>> list3 = this.LIZ;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return;
        }
        Iterator<T> it4 = list3.iterator();
        int i2 = 0;
        while (it4.hasNext()) {
            if (((C1F40) it4.next()).LIZ == null && (i2 = i2 + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
            }
        }
        if (i2 <= 1) {
            return;
        }
        List<C1F40<Output>> list4 = this.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list4) {
            if (((C1F40) obj).LIZ == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((C1F40) it5.next()).LIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("At most one variable-length numeric field in a row is allowed, but got several: ");
        sb.append(arrayList2);
        sb.append(". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    @Override // X.InterfaceC2304871F3q
    public final Object LIZ(CharSequence input, C1F45 c1f45, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(input, "input");
        String str = (String) input;
        if (this.LIZIZ + i > str.length()) {
            return C2304881F3r.LIZ(i, new AObjectS527S0100000_50(this, 1));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        while (intRef.element + i < str.length() && C2304921F3v.LIZ(str.charAt(intRef.element + i))) {
            intRef.element++;
        }
        if (intRef.element < this.LIZIZ) {
            return C2304881F3r.LIZ(i, new Function0() { // from class: X.1F3z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Ref.IntRef digitsInRow = intRef;
                    C2304941F3x this$0 = this;
                    Intrinsics.checkNotNullParameter(digitsInRow, "$digitsInRow");
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Only found ");
                    sb.append(digitsInRow.element);
                    sb.append(" digits in a row, but need to parse ");
                    sb.append(this$0.LIZIZ());
                    return StringBuilderCache.release(sb);
                }
            });
        }
        int size = this.LIZ.size();
        final int i2 = 0;
        while (i2 < size) {
            Integer num = this.LIZ.get(i2).LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = (intRef.element - this.LIZIZ) + 1;
            }
            int i3 = iIntValue + i;
            final InterfaceC1757080viR interfaceC1757080viRLIZ = this.LIZ.get(i2).LIZ(str, i, i3, c1f45);
            if (interfaceC1757080viRLIZ != null) {
                final String string = str.subSequence(i, i3).toString();
                return C2304881F3r.LIZ(i, new Function0() { // from class: X.1F3y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String numberString = string;
                        C2304941F3x this$0 = this;
                        int i4 = i2;
                        InterfaceC1757080viR interfaceC1757080viR = interfaceC1757080viRLIZ;
                        Intrinsics.checkNotNullParameter(numberString, "$numberString");
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Can not interpret the string '");
                        sb.append(numberString);
                        sb.append("' as ");
                        sb.append(((C1F40) this$0.LIZ.get(i4)).LIZIZ);
                        sb.append(": ");
                        sb.append(interfaceC1757080viR.errorMessage());
                        return StringBuilderCache.release(sb);
                    }
                });
            }
            i2++;
            i = i3;
        }
        return Integer.valueOf(i);
    }
}
