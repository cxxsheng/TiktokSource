package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.discover.mob.Tab;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171270gTa {
    public static final List<C1171280gTb> LIZ = new ArrayList();

    @JvmStatic
    public static final String LIZIZ() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (C1171280gTb c1171280gTb : LIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String strLIZ = c1171280gTb.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            arrayList.add(new Tab(i, strLIZ));
            i = i2;
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final String LIZ(int i) {
        String strLIZIZ;
        if (i >= 0) {
            List<C1171280gTb> list = LIZ;
            if (i < ((ArrayList) list).size() && (strLIZIZ = ((C1171280gTb) ((ArrayList) list).get(i)).LIZIZ()) != null) {
                return strLIZIZ;
            }
        }
        return "";
    }
}
