package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0bNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975310bNW {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(X.C975320bNX r7) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C975310bNW.LIZIZ(X.0bNX):java.util.List");
    }

    public static List LIZ(C975320bNX c975320bNX, String str) {
        Map<String, GuessLikeNode> mapLIZIZ;
        GuessLikeNode guessLikeNode;
        Map<String, List<String>> mapLIZ;
        List<String> list;
        if (c975320bNX != null && (mapLIZIZ = c975320bNX.LIZIZ()) != null && (guessLikeNode = mapLIZIZ.get(str)) != null) {
            ArrayList arrayList = new ArrayList();
            if (guessLikeNode.LJIIIZ()) {
                arrayList.add(guessLikeNode);
            } else if ((guessLikeNode.LJIIJJI() || guessLikeNode.LJIIJ()) && (mapLIZ = c975320bNX.LIZ()) != null && (list = mapLIZ.get(str)) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List listLIZ = LIZ(c975320bNX, (String) it.next());
                    if (listLIZ != null) {
                        arrayList.addAll(listLIZ);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
