package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0LLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545690LLo {

    @SerializedName("double_app_open")
    public final int LIZ;

    @SerializedName("double_app_config_list")
    public final List<C545710LLq> LIZIZ;

    public final List<C545710LLq> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C545690LLo() {
        this(1, CollectionsKt__CollectionsKt.mutableListOf(new C545710LLq("doubleapp_calling_package", "com.zte.cn.doubleapp")));
    }

    public C545690LLo(int i, List<C545710LLq> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
