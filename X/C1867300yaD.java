package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.CommunicationScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867300yaD {
    public final transient CommunicationScene LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZIZ;

    @SerializedName("rec_hello_request")
    public C1867310yaE LIZJ;

    @SerializedName("ai_chat_agreement_status_request")
    public C1867320yaF LIZLLL;

    @SerializedName("read_once_switch_request")
    public int LJ;
    public transient boolean LJFF;

    public final void LIZJ() {
        this.LJ = 1;
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final void LIZIZ(C1867320yaF c1867320yaF) {
        this.LIZLLL = c1867320yaF;
    }

    public final void LIZLLL(C1867310yaE c1867310yaE) {
        this.LIZJ = c1867310yaE;
    }

    public C1867300yaD(CommunicationScene communicationScene) {
        Intrinsics.checkNotNullParameter(communicationScene, "communicationScene");
        this.LIZ = communicationScene;
        this.LIZIZ = communicationScene.getSceneName();
    }
}
