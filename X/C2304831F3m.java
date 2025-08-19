package X;

import X.C2301221Evd;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1F3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304831F3m<Output> implements InterfaceC2304871F3q<Output> {
    public final C11I8<Output, String> LIZ;
    public final String LIZIZ;
    public final C2301221Evd LIZJ;

    public static final void LIZIZ(C2301221Evd c2301221Evd) {
        Iterator<Pair<String, C2301221Evd>> it = c2301221Evd.LIZ.iterator();
        while (it.hasNext()) {
            LIZIZ(it.next().getSecond());
        }
        ArrayList arrayList = new ArrayList();
        for (Pair<String, C2301221Evd> pair : c2301221Evd.LIZ) {
            String first = pair.getFirst();
            C2301221Evd second = pair.getSecond();
            if (!second.LIZIZ && second.LIZ.size() == 1) {
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.single((List) second.LIZ);
                String str = (String) pair2.getFirst();
                Object second2 = pair2.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(first);
                sb.append(str);
                arrayList.add(TuplesKt.to(StringBuilderCache.release(sb), second2));
            } else {
                arrayList.add(TuplesKt.to(first, second));
            }
        }
        c2301221Evd.LIZ.clear();
        c2301221Evd.LIZ.addAll(CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02CY
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((String) ((Pair) t2).getFirst(), (String) ((Pair) t3).getFirst());
            }
        }));
    }

    public C2304831F3m(Collection strings, C1F4R setter, String whatThisExpects) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.LIZ = setter;
        this.LIZIZ = whatThisExpects;
        this.LIZJ = new C2301221Evd(null);
        Iterator it = strings.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() > 0) {
                C2301221Evd second = this.LIZJ;
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    List<Pair<String, C2301221Evd>> list = second.LIZ;
                    final String strValueOf = String.valueOf(cCharAt);
                    int iBinarySearch = CollectionsKt__CollectionsKt.binarySearch(list, 0, list.size(), new Function1<Pair<? extends String, ? extends C2301221Evd>, Integer>() { // from class: kotlinx.datetime.internal.format.parser.StringSetParserOperation$special$$inlined$binarySearchBy$default$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Integer invoke(Pair<? extends String, ? extends C2301221Evd> pair) {
                            return Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues(pair.getFirst(), strValueOf));
                        }
                    });
                    if (iBinarySearch < 0) {
                        C2301221Evd c2301221Evd = new C2301221Evd(null);
                        second.LIZ.add((-iBinarySearch) - 1, TuplesKt.to(String.valueOf(cCharAt), c2301221Evd));
                        second = c2301221Evd;
                    } else {
                        second = second.LIZ.get(iBinarySearch).getSecond();
                    }
                }
                if (!second.LIZIZ) {
                    second.LIZIZ = true;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The string '");
                    sb.append(str);
                    sb.append("' was passed several times");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Found an empty string in ");
                sb2.append(this.LIZIZ);
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }
        }
        LIZIZ(this.LIZJ);
    }

    @Override // X.InterfaceC2304871F3q
    public final Object LIZ(CharSequence input, C1F45 c1f45, final int i) {
        final String str;
        String first;
        Intrinsics.checkNotNullParameter(input, "input");
        C2301221Evd second = this.LIZJ;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        Integer numValueOf = null;
        loop0: while (true) {
            str = (String) input;
            if (intRef.element <= str.length()) {
                if (second.LIZIZ) {
                    numValueOf = Integer.valueOf(intRef.element);
                }
                for (Pair<String, C2301221Evd> pair : second.LIZ) {
                    first = pair.getFirst();
                    second = pair.getSecond();
                    if (StringsKt__StringsKt.startsWith$default((CharSequence) str, (CharSequence) first, intRef.element, false, 4, (Object) null)) {
                        break;
                    }
                }
                break loop0;
            }
            break;
            intRef.element += first.length();
        }
        if (numValueOf != null) {
            final C11I8<Output, String> c11i8 = this.LIZ;
            final String string = str.subSequence(i, numValueOf.intValue()).toString();
            int iIntValue = numValueOf.intValue();
            final String strLIZJ = c11i8.LIZJ(c1f45, string);
            if (strLIZJ == null) {
                return Integer.valueOf(iIntValue);
            }
            return C2304881F3r.LIZ(i, new Function0() { // from class: X.11HG
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Object obj = strLIZJ;
                    Object obj2 = string;
                    C11I8 this_setWithoutReassigning = c11i8;
                    Intrinsics.checkNotNullParameter(this_setWithoutReassigning, "$this_setWithoutReassigning");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Attempting to assign conflicting values '");
                    sb.append(obj);
                    sb.append("' and '");
                    sb.append(obj2);
                    sb.append("' to field '");
                    sb.append(this_setWithoutReassigning.getName());
                    sb.append('\'');
                    return StringBuilderCache.release(sb);
                }
            });
        }
        return C2304881F3r.LIZ(i, new Function0() { // from class: X.1F3n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C2304831F3m this$0 = this.a;
                CharSequence input2 = str;
                int i2 = i;
                Ref.IntRef index = intRef;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(input2, "$input");
                Intrinsics.checkNotNullParameter(index, "$index");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected ");
                sb.append(this$0.LIZIZ);
                sb.append(" but got ");
                sb.append(input2.subSequence(i2, index.element).toString());
                return StringBuilderCache.release(sb);
            }
        });
    }
}
