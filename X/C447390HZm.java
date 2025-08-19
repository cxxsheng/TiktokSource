package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0HZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447390HZm {

    @SerializedName("allow_push_sdk_downgrade")
    public boolean LIZIZ;

    @SerializedName("enable_monitor_push_permission_request")
    public boolean LIZ = true;

    @SerializedName("black_push_permission_request_code")
    public List<Integer> LIZJ = CollectionsKt__CollectionsJVMKt.listOf(1000);

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }
}
