package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0U5A, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U5A {

    @SerializedName("cursor")
    public Integer LIZ;

    @SerializedName("template")
    public List<C0U52> LIZIZ;

    public final List<C0U52> LIZ() {
        return this.LIZIZ;
    }

    public C0U5A() {
        this(-1, CollectionsKt__CollectionsKt.emptyList());
    }

    public C0U5A(Integer num, List<C0U52> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
