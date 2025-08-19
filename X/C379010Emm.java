package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Emm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379010Emm {
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public static final UCTable LIZ(ApiTable apiTable) {
        Intrinsics.checkNotNullParameter(apiTable, "<this>");
        for (UCTable uCTable : UCTable.values()) {
            if (uCTable.getApiTable() == apiTable) {
                return uCTable;
            }
        }
        return null;
    }
}
