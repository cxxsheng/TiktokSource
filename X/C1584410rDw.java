package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.api.FrequentChatApi;

/* renamed from: X.0rDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584410rDw {
    public static final /* synthetic */ C1584410rDw LIZ = new C1584410rDw();

    public static FrequentChatApi LIZ() {
        return (FrequentChatApi) LiveClient.get().getService(FrequentChatApi.class);
    }
}
