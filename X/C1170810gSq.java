package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("jato_search_config")
/* renamed from: X.0gSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170810gSq {
    public static final List<String> LIZ;
    public static final boolean LIZIZ;
    public static final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List<String> listEmptyList;
        Object obj = new Object() { // from class: X.0gSr

            @SerializedName("opt_boost_on_scroll")
            public final boolean LIZIZ;

            @SerializedName("trigger")
            public final String LIZ = "ALL";

            @SerializedName("max_gc_block_time")
            public final long LIZJ = -1;

            public final long LIZ() {
                return this.LIZJ;
            }

            public final boolean LIZIZ() {
                return this.LIZIZ;
            }

            public final String LIZJ() {
                return this.LIZ;
            }
        };
        C1170820gSr c1170820gSr = (C1170820gSr) ABManager.getInstance().getValueSafely(true, "jato_search_config", 31744, C1170820gSr.class, obj);
        C1170820gSr c1170820gSr2 = obj;
        if (c1170820gSr != null) {
            c1170820gSr2 = c1170820gSr;
        }
        String strLIZJ = c1170820gSr2.LIZJ();
        if (strLIZJ == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZ = listEmptyList;
        LIZIZ = c1170820gSr2.LIZIZ();
        LIZJ = c1170820gSr2.LIZ();
    }
}
