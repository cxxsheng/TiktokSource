package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1F46, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F46<T> implements C1F4J<T> {
    public final String LIZ;

    @Override // X.C1F4H
    public final C11IG<T> LIZ() {
        return new C1F47(this.LIZ);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConstantFormatStructure(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1F4H
    public final C1F42<T> parser() {
        final String strSubstring;
        List listBuild;
        if (this.LIZ.length() == 0) {
            listBuild = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            String strSubstring2 = "";
            if (C2304921F3v.LIZ(this.LIZ.charAt(0))) {
                final String strSubstring3 = this.LIZ;
                int length = strSubstring3.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (!C2304921F3v.LIZ(strSubstring3.charAt(i))) {
                        strSubstring3 = strSubstring3.substring(0, i);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        break;
                    }
                    i++;
                }
                listCreateListBuilder.add(new C2304941F3x(CollectionsKt__CollectionsJVMKt.listOf(new C1F40<Receiver>(strSubstring3) { // from class: X.1F41
                    public final String LIZJ;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(strSubstring3, "expected");
                        Integer numValueOf = Integer.valueOf(strSubstring3.length());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the predefined string ");
                        sb.append(strSubstring3);
                        super(numValueOf, StringBuilderCache.release(sb));
                        this.LIZJ = strSubstring3;
                    }

                    @Override // X.C1F40
                    public final InterfaceC1757080viR LIZ(CharSequence input, int i2, int i3, C1F45 c1f45) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        if (Intrinsics.areEqual(((String) input).subSequence(i2, i3).toString(), this.LIZJ)) {
                            return null;
                        }
                        return new InterfaceC1757080viR(this.LIZJ) { // from class: X.0viO
                            public final String LIZ;

                            @Override // X.InterfaceC1757080viR
                            public final String errorMessage() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("expected '");
                                sb.append(this.LIZ);
                                sb.append('\'');
                                return StringBuilderCache.release(sb);
                            }

                            {
                                Intrinsics.checkNotNullParameter(expected, "expected");
                                this.LIZ = expected;
                            }
                        };
                    }
                })));
                String str = this.LIZ;
                int length2 = str.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        strSubstring = "";
                        break;
                    }
                    if (!C2304921F3v.LIZ(str.charAt(i2))) {
                        strSubstring = str.substring(i2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        break;
                    }
                    i2++;
                }
            } else {
                strSubstring = this.LIZ;
            }
            if (strSubstring.length() > 0) {
                if (C2304921F3v.LIZ(strSubstring.charAt(strSubstring.length() - 1))) {
                    int lastIndex = StringsKt__StringsKt.getLastIndex(strSubstring);
                    while (true) {
                        if (-1 >= lastIndex) {
                            break;
                        }
                        if (!C2304921F3v.LIZ(strSubstring.charAt(lastIndex))) {
                            strSubstring2 = strSubstring.substring(0, lastIndex + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            break;
                        }
                        lastIndex--;
                    }
                    listCreateListBuilder.add(new C2304911F3u(strSubstring2));
                    int lastIndex2 = StringsKt__StringsKt.getLastIndex(strSubstring);
                    while (true) {
                        if (-1 >= lastIndex2) {
                            break;
                        }
                        if (!C2304921F3v.LIZ(strSubstring.charAt(lastIndex2))) {
                            strSubstring = strSubstring.substring(lastIndex2 + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            break;
                        }
                        lastIndex2--;
                    }
                    listCreateListBuilder.add(new C2304941F3x(CollectionsKt__CollectionsJVMKt.listOf(new C1F40<Receiver>(strSubstring) { // from class: X.1F41
                        public final String LIZJ;

                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            Intrinsics.checkNotNullParameter(strSubstring, "expected");
                            Integer numValueOf = Integer.valueOf(strSubstring.length());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("the predefined string ");
                            sb.append(strSubstring);
                            super(numValueOf, StringBuilderCache.release(sb));
                            this.LIZJ = strSubstring;
                        }

                        @Override // X.C1F40
                        public final InterfaceC1757080viR LIZ(CharSequence input, int i22, int i3, C1F45 c1f45) {
                            Intrinsics.checkNotNullParameter(input, "input");
                            if (Intrinsics.areEqual(((String) input).subSequence(i22, i3).toString(), this.LIZJ)) {
                                return null;
                            }
                            return new InterfaceC1757080viR(this.LIZJ) { // from class: X.0viO
                                public final String LIZ;

                                @Override // X.InterfaceC1757080viR
                                public final String errorMessage() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("expected '");
                                    sb.append(this.LIZ);
                                    sb.append('\'');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(expected, "expected");
                                    this.LIZ = expected;
                                }
                            };
                        }
                    })));
                } else {
                    listCreateListBuilder.add(new C2304911F3u(strSubstring));
                }
            }
            listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }
        return new C1F42<>(listBuild, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1F46(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.LIZ = string;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1F46) && Intrinsics.areEqual(this.LIZ, ((C1F46) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
