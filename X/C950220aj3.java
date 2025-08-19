package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950220aj3 {
    public final ArrayList<C950200aj1> LIZ;
    public Object LIZIZ;
    public final int LIZJ;
    public long LIZLLL;

    public final ArrayList<String> LIZ() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < C948920agx.LJ(this.LIZ); i++) {
            C950200aj1 c950200aj1 = this.LIZ.get(i);
            Intrinsics.checkNotNullExpressionValue(c950200aj1, "get(...)");
            C950200aj1 c950200aj12 = c950200aj1;
            for (int i2 = 0; i2 < C948920agx.LJ(c950200aj12.LIZ()); i2++) {
                C950170aiy c950170aiy = c950200aj12.LIZ().get(i2);
                Intrinsics.checkNotNullExpressionValue(c950170aiy, "get(...)");
                C950170aiy c950170aiy2 = c950170aiy;
                if (!C948920agx.LJFF(arrayList, c950170aiy2.LIZ)) {
                    arrayList.add(c950170aiy2.LIZ);
                }
            }
        }
        return arrayList;
    }

    public C950220aj3(C950190aj0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = new ArrayList<>();
        this.LIZJ = item.LIZLLL * 1000;
    }
}
