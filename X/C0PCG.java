package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCG {

    @SerializedName("call_scene")
    public final MultiLinkHybLinkCallScene LIZ;

    @SerializedName("get_status_type")
    public final C0PCI LIZIZ;

    @SerializedName("get_status_rsp_extra")
    public final JsonObject LIZJ;

    public final MultiLinkHybLinkCallScene LIZ() {
        return this.LIZ;
    }

    public final C0PCI LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZJ;
    }

    public C0PCG() {
        this(MultiLinkHybLinkCallScene.NotDefine, new C0PCM(), new JsonObject());
    }

    public C0PCG(MultiLinkHybLinkCallScene callScene, C0PCI getAction, JsonObject getRspExtraJson) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(getAction, "getAction");
        Intrinsics.checkNotNullParameter(getRspExtraJson, "getRspExtraJson");
        this.LIZ = callScene;
        this.LIZIZ = getAction;
        this.LIZJ = getRspExtraJson;
    }
}
