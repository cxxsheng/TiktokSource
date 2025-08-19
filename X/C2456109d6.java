package X;

import com.bytedance.android.livesdk.chatroom.model.NotifyHighlightContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.NotifyMessage.ContentList")
/* renamed from: X.09d6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2456109d6 {

    @SerializedName("high_light_color")
    public String LIZ;

    @SerializedName("contents")
    public List<NotifyHighlightContent> LIZIZ;
}
