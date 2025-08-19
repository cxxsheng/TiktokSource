package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.HighlightDataMicroApp")
/* renamed from: X.09ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2497109ji extends AbstractC1595250rVQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String a;

    @SerializedName("pin_id")
    public long b;

    @SerializedName("msg_id")
    public long c;

    @SerializedName("micro_app_avatar")
    public String d;

    @SerializedName("micro_app_name")
    public String e;

    @SerializedName("micro_app_introduction")
    public String f;

    @SerializedName("schema")
    public String g;

    @SerializedName("nick_name")
    public String h;

    @SerializedName("micro_app_id")
    public String i;

    @SerializedName("pin_common")
    public PinCommon j;

    @Override // X.InterfaceC1595370rVc
    public final String getCommentContent() {
        return this.f;
    }

    @Override // X.InterfaceC1595370rVc
    public final long getMessageId() {
        return this.c;
    }
}
