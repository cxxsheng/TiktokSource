package X;

import androidx.room.migration.Migration;
import java.util.HashMap;
import java.util.TreeMap;

/* renamed from: X.0wVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1787590wVe {
    public final HashMap<Integer, TreeMap<Integer, Migration>> LIZ = new HashMap<>();

    public final void LIZ(Migration... migrationArr) {
        for (Migration migration : migrationArr) {
            int i = migration.LIZ;
            int i2 = migration.LIZIZ;
            TreeMap<Integer, Migration> treeMap = this.LIZ.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                this.LIZ.put(Integer.valueOf(i), treeMap);
            }
            treeMap.get(Integer.valueOf(i2));
            treeMap.put(Integer.valueOf(i2), migration);
        }
    }
}
