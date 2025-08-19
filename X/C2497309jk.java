package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.HighlightDataAnswer")
/* renamed from: X.09jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2497309jk extends AbstractC1595250rVQ {

    @SerializedName(Scene.SCENE_SERVICE)
    public String a;

    @SerializedName("answer_id")
    public long b;

    @SerializedName("question")
    public String c;

    @SerializedName("answer")
    public String d;

    @SerializedName("audience_number")
    public long e;

    @SerializedName("audience_number_str")
    public String f;

    @SerializedName("nick_name")
    public String g;

    @SerializedName("anchor_id")
    public long h;

    @SerializedName("commenter_id")
    public String i;

    @SerializedName("question_msg_id")
    public long j;

    @SerializedName("answer_msg_id")
    public long k;

    @SerializedName("pin_common")
    public PinCommon l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("answer_open_id")
    public String f1326m;

    @SerializedName("commenter_open_id")
    public String n;

    @Override // X.InterfaceC1595370rVc
    public final String getCommentContent() {
        return this.d;
    }

    @Override // X.InterfaceC1595370rVc
    public final long getMessageId() {
        return this.k;
    }
}
