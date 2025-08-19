package X;

import com.bytedance.ies.nle.editor_jni.NLECommit;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayDeque;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725370SQq {
    public static final void LIZ(NLEEditor nLEEditor) {
        Intrinsics.checkNotNullParameter(nLEEditor, "<this>");
        ArrayDeque<NLECommit> arrayDequeLIZJ = nLEEditor.LJII().LIZJ();
        int size = arrayDequeLIZJ.size();
        if (size < 1) {
            C0SR2 c0sr2 = new AbstractC725420SQv() { // from class: X.0SR2
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nle-diff | size: ");
            sb.append(size);
            C725390SQs.LIZ(c0sr2, StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            NLECommit nLECommitPop = arrayDequeLIZJ.pop();
            if (nLECommitPop != null) {
                arrayList.add(nLECommitPop.getUUID());
            }
            i++;
        } while (i < size);
        C0SR2 c0sr22 = new AbstractC725420SQv() { // from class: X.0SR2
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("nle-diff | ");
        sb2.append(arrayList);
        C725390SQs.LIZ(c0sr22, StringBuilderCache.release(sb2));
    }
}
