package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1079680e5r implements InterfaceC1079670e5q {
    @Override // X.InterfaceC1079670e5q
    public final UIParams LJIIIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UrlModel avatarThumb = user.getAvatarThumb();
        String remarkName = user.getRemarkName();
        if (remarkName == null && (remarkName = user.getNickname()) == null) {
            remarkName = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(remarkName);
        sb.append(' ');
        UIParams uIParams = new UIParams(avatarThumb, "私信回复", StringBuilderCache.release(sb), null);
        uIParams.setCoverAvatar(true);
        uIParams.setEditHintStr("回复...");
        return uIParams;
    }

    @Override // X.InterfaceC1079670e5q
    public final UIParams LJIJ(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UIParams(PlatformAbility.LIZIZ.getShare().getAwemeCover(context, aweme), "私信回复", str, "的视频");
    }
}
