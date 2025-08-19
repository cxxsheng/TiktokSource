package X;

import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCH {

    @SerializedName("call_scene")
    public final MultiLinkHybLinkCallScene LIZ;

    @SerializedName("get_status_type")
    public final C0PCI LIZIZ;

    @SerializedName("get_status_extra")
    public final String LIZJ;

    public final MultiLinkHybLinkCallScene LIZ() {
        return this.LIZ;
    }

    public final C0PCI LIZIZ() {
        return this.LIZIZ;
    }

    public C0PCH() {
        this(MultiLinkHybLinkCallScene.NotDefine, new C0PCM(), "");
    }

    public C0PCH(MultiLinkHybLinkCallScene callScene, C0PCI getAction, String getExtraJsonStr) {
        Intrinsics.checkNotNullParameter(callScene, "callScene");
        Intrinsics.checkNotNullParameter(getAction, "getAction");
        Intrinsics.checkNotNullParameter(getExtraJsonStr, "getExtraJsonStr");
        this.LIZ = callScene;
        this.LIZIZ = getAction;
        this.LIZJ = getExtraJsonStr;
    }
}
