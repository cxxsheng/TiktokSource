package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PC8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PC8 {

    @SerializedName("call_scene")
    public final MultiLinkHybLinkCallScene LIZ;

    @SerializedName("act_type")
    public final C0PC6 LIZIZ;

    @SerializedName("act_extra")
    public final JsonObject LIZJ;

    public final MultiLinkHybLinkCallScene LIZ() {
        return this.LIZ;
    }

    public final C0PC6 LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZJ;
    }

    public C0PC8() {
        this(MultiLinkHybLinkCallScene.NotDefine, new C0PCC(), new JsonObject());
    }

    public C0PC8(MultiLinkHybLinkCallScene callScene, C0PC6 changeAction, JsonObject changeExtraJson) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(changeAction, "changeAction");
        Intrinsics.checkNotNullParameter(changeExtraJson, "changeExtraJson");
        this.LIZ = callScene;
        this.LIZIZ = changeAction;
        this.LIZJ = changeExtraJson;
    }
}
