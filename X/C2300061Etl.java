package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.ext.gfm.tables.TableCell;

/* renamed from: X.1Etl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300061Etl implements InterfaceC2328761Fyx, InterfaceC2328791Fz0 {
    @Override // X.InterfaceC2328761Fyx
    public final void LIZ(C2300031Eti c2300031Eti) {
        c2300031Eti.LIZ(new C2328881Fz9() { // from class: X.1Fz4
            @Override // X.C2328881Fz9, X.InterfaceC2329181Fzd
            public final AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
                CharSequence charSequence;
                CharSequence charSequence2 = ((C2328811Fz2) interfaceC2328661Fyn).LIZ;
                C2329091FzU c2329091FzU = (C2329091FzU) interfaceC2329231Fzi;
                CharSequence charSequenceLIZ = c2329091FzU.LIZ();
                if (charSequenceLIZ == null) {
                    return null;
                }
                if (!(charSequenceLIZ instanceof StringBuilder)) {
                    charSequence = null;
                } else {
                    charSequence = charSequenceLIZ;
                }
                StringBuilder sb = (StringBuilder) charSequence;
                if (sb != null) {
                    String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default(charSequenceLIZ, new String[]{"\n"}, false, 0, 6, (Object) null));
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "|", false, 2, (Object) null)) {
                        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
                        List<TableCell.Alignment> listLJIIIIZZ = C2328611Fyi.LJIIIIZZ(charSequence2.subSequence(c2328811Fz2.LIZIZ, charSequence2.length()));
                        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                            List<String> listLJIIIZ = C2328611Fyi.LJIIIZ(str);
                            Intrinsics.checkExpressionValueIsNotNull(listLJIIIZ, "TableBlockParser.split(paragraph)");
                            ArrayList arrayList = (ArrayList) listLJIIIIZZ;
                            if (arrayList.size() >= ((ArrayList) listLJIIIZ).size()) {
                                int length = sb.length();
                                int length2 = length - str.length();
                                if (length2 > 0 && ((StringBuilder) charSequenceLIZ).charAt(length2 - 1) == '\n') {
                                    length2--;
                                }
                                sb.delete(length2, length);
                                C2329111FzW c2329111FzW = new C2329111FzW(new C2328611Fyi(arrayList, listLJIIIZ, str));
                                c2329111FzW.LIZIZ = c2328811Fz2.LIZIZ;
                                return c2329111FzW;
                            }
                        }
                    }
                    return null;
                }
                return super.LIZ(interfaceC2328661Fyn, c2329091FzU);
            }
        });
    }
}
