package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0sch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638200sch {
    public static final void LIZIZ(List<Map<String, Object>> list, NormalGiftMessage normalGiftMessage) {
        String str;
        String nickName;
        IImageModel avatarThumb;
        List<String> urls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sender_user_id", normalGiftMessage.getFromUserId());
        linkedHashMap.put("send_time", Long.valueOf(normalGiftMessage.G));
        IBaseUser iBaseUser = normalGiftMessage.e;
        String str2 = "";
        if (iBaseUser == null || (avatarThumb = iBaseUser.getAvatarThumb()) == null || (urls = avatarThumb.getUrls()) == null || urls.size() <= 0 || (str = urls.get(0)) == null) {
            str = "";
        }
        linkedHashMap.put("sender_avatar", str);
        IBaseUser iBaseUser2 = normalGiftMessage.e;
        if (iBaseUser2 != null && (nickName = iBaseUser2.getNickName()) != null) {
            str2 = nickName;
        }
        linkedHashMap.put("sender_name", str2);
        ((ArrayList) list).add(linkedHashMap);
    }

    public static final void LIZ(int i, long j, long j2, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", Long.valueOf(j));
        linkedHashMap.put("money", Integer.valueOf(i));
        map.put(String.valueOf(j2), linkedHashMap);
    }
}
