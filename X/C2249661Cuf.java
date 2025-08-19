package X;

import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import java.util.List;

/* renamed from: X.1Cuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249661Cuf {
    public static ImAdvancedNoticeStatusResponse LIZ(int i, Long l, int i2, List list, Integer num) {
        ImAdvancedNoticeStatusResponse imAdvancedNoticeStatusResponse = new ImAdvancedNoticeStatusResponse();
        imAdvancedNoticeStatusResponse.LJJLJLI(Integer.valueOf(i));
        imAdvancedNoticeStatusResponse.LJJLJ(l);
        SubscribeInfo subscribeInfo = new SubscribeInfo();
        subscribeInfo.setSubscribeCount(Integer.valueOf(i2));
        subscribeInfo.setLocalAvatarUrl(list);
        subscribeInfo.setSubscribeStatus(num);
        imAdvancedNoticeStatusResponse.LJJLL(subscribeInfo);
        return imAdvancedNoticeStatusResponse;
    }
}
