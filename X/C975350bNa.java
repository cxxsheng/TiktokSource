package X;

import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0bNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975350bNa {
    public InterfaceC975370bNc LIZ;
    public final Map<String, List<String>> LIZIZ = new LinkedHashMap();

    public static Map LIZ(GuessLikeNode guessLikeNode, Map map) {
        if (guessLikeNode.LJIIIIZZ == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = guessLikeNode.LJIIIIZZ;
        if (str == null) {
            str = "root";
        }
        linkedHashMap.put(str, guessLikeNode);
        List<String> listLIZLLL = guessLikeNode.LIZLLL();
        if (listLIZLLL == null || listLIZLLL.isEmpty()) {
            return linkedHashMap;
        }
        while (!listLIZLLL.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                GuessLikeNode guessLikeNode2 = (GuessLikeNode) map.get(obj);
                if (guessLikeNode2 != null) {
                    linkedHashMap.put(obj, guessLikeNode2);
                    List<String> listLIZLLL2 = guessLikeNode2.LIZLLL();
                    if (listLIZLLL2 != null) {
                        arrayList.addAll(listLIZLLL2);
                    }
                }
            }
            listLIZLLL = arrayList;
        }
        return linkedHashMap;
    }

    public static void LIZIZ(GuessLikeNode guessLikeNode, Map map) {
        List<String> listLIZLLL;
        String strLJFF;
        List<String> mutableList;
        List<String> listLIZLLL2;
        String str = guessLikeNode.LJIIIIZZ;
        if (str == null) {
            return;
        }
        GuessLikeNode guessLikeNode2 = (GuessLikeNode) map.get(str);
        if (guessLikeNode2 != null && (strLJFF = guessLikeNode2.LJFF()) != null) {
            GuessLikeNode guessLikeNode3 = (GuessLikeNode) map.get(strLJFF);
            if (guessLikeNode3 != null && (listLIZLLL2 = guessLikeNode3.LIZLLL()) != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL2);
                if (mutableList != null) {
                    mutableList.remove(str);
                }
            } else {
                mutableList = null;
            }
            GuessLikeNode guessLikeNode4 = (GuessLikeNode) map.get(strLJFF);
            if (guessLikeNode4 != null) {
                guessLikeNode4.LJIILJJIL(mutableList);
            }
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(str);
        while (!listMutableListOf.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMutableListOf) {
                GuessLikeNode guessLikeNode5 = (GuessLikeNode) map.get(obj);
                if (guessLikeNode5 != null && (listLIZLLL = guessLikeNode5.LIZLLL()) != null) {
                    arrayList.addAll(listLIZLLL);
                }
                map.remove(obj);
            }
            listMutableListOf = arrayList;
        }
    }
}
