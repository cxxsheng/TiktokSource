package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PC9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PC9 {

    @SerializedName("is_sync_call")
    public final boolean LIZ;

    @SerializedName("call_scene")
    public final MultiLinkHybLinkCallScene LIZIZ;

    @SerializedName("act_type")
    public final C0PC6 LIZJ;

    @SerializedName("act_rsp_extra")
    public final JsonObject LIZLLL;

    public final MultiLinkHybLinkCallScene LIZ() {
        return this.LIZIZ;
    }

    public final C0PC6 LIZIZ() {
        return this.LIZJ;
    }

    public final JsonObject LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C0PC9(boolean z, MultiLinkHybLinkCallScene callScene, C0PC6 changeAction, JsonObject changeRspExtraJson) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(changeAction, "changeAction");
        Intrinsics.checkNotNullParameter(changeRspExtraJson, "changeRspExtraJson");
        this.LIZ = z;
        this.LIZIZ = callScene;
        this.LIZJ = changeAction;
        this.LIZLLL = changeRspExtraJson;
    }
}
