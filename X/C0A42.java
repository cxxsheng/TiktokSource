package X;

import com.bytedance.android.ec.model.response.ActionType;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0A42, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A42 {

    @SerializedName("action_type")
    public final ActionType LIZ;

    @SerializedName("biz_action")
    public final C262040A8p LIZIZ;

    @SerializedName("jump_action")
    public final C0A3G LIZJ;

    public final ActionType LIZ() {
        return this.LIZ;
    }

    public final C262040A8p LIZIZ() {
        return this.LIZIZ;
    }

    public final C0A3G LIZJ() {
        return this.LIZJ;
    }

    public C0A42() {
        this(null, null, null);
    }

    public C0A42(ActionType actionType, C262040A8p c262040A8p, C0A3G c0a3g) {
        this.LIZ = actionType;
        this.LIZIZ = c262040A8p;
        this.LIZJ = c0a3g;
    }
}
