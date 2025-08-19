package X;

import com.minigame.merge.miniapp.entity.Folder;
import java.util.ArrayList;

/* renamed from: X.0wNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782340wNB {
    public static int LIZ(ArrayList arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (((Folder) arrayList.get(i)).a.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
