package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMX {

    @SerializedName("call_scene")
    public final MultiLinkHybLinkCallScene LIZ;

    @SerializedName("event_type")
    public final C0PMY LIZIZ;

    @SerializedName("event_extra")
    public final JsonObject LIZJ;

    public final MultiLinkHybLinkCallScene LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final C0PMY LIZJ() {
        return this.LIZIZ;
    }

    public C0PMX() {
        this(MultiLinkHybLinkCallScene.NotDefine, new C0PMY() { // from class: X.0PMa
        }, new JsonObject());
    }

    public C0PMX(MultiLinkHybLinkCallScene callScene, C0PMY eventType, JsonObject eventExtraJson) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventExtraJson, "eventExtraJson");
        this.LIZ = callScene;
        this.LIZIZ = eventType;
        this.LIZJ = eventExtraJson;
    }
}
