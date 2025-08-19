package X;

import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.anchor.VirtualGameCreateActorResponse.Data")
/* renamed from: X.0A7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261790A7q {

    @SerializedName("status")
    public Integer LIZ;

    @SerializedName("actor_id")
    public Long LIZIZ;

    @SerializedName("display_text")
    public Text LIZJ;

    @SerializedName("fail_to_create")
    public Boolean LIZLLL;

    @SerializedName("fail_reason")
    public String LJ;
}
