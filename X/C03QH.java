package X;

import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03QH, reason: invalid class name */
/* loaded from: classes12.dex */
public class C03QH implements InterfaceC885603Rj {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;

    @Override // X.InterfaceC885603Rj
    public final List<String> getScenes() {
        String str;
        String str2 = this.LIZIZ;
        if (str2 == null || (str = this.LIZJ) == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addLast(this.LIZ);
        linkedList.addLast(str2);
        linkedList.addLast(str);
        return linkedList;
    }

    public C03QH(String feed) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        this.LIZ = feed;
    }
}
