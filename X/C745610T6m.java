package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745610T6m extends AbstractC745620T6n {

    @SerializedName("params")
    public final Map<String, String> LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C745610T6m(String creationId, C0TQN c0tqn, Map<String, String> params) {
        super(creationId, "create_aweme_params", c0tqn);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJ = params;
    }
}
