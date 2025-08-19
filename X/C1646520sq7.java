package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0sq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646520sq7 {

    @SerializedName("list")
    public List<C1646820sqb> LIZ = new ArrayList();

    @SerializedName("default_level")
    public int LIZIZ = 2;

    @JvmStatic
    public static final C1646520sq7 LIZ() {
        C1646520sq7 c1646520sq7 = new C1646520sq7();
        c1646520sq7.LIZIZ = 2;
        c1646520sq7.LIZ = CollectionsKt__CollectionsKt.mutableListOf(new C1646820sqb(1, 500L, 1, 1, 3, 3, 4, 3), new C1646820sqb(2, 500L, 3, 2, 1, 1, 5, 3), new C1646820sqb(3, 500L, 4, 3, 1, 1, 2, 1));
        return c1646520sq7;
    }
}
