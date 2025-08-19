package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266810AQy {
    public static final String LIZ(IRoom iRoom) {
        String nickName;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        IBaseUser owner = iRoom.getOwner();
        if (owner == null || (nickName = owner.getNickName()) == null) {
            nickName = "";
        }
        AnchorTabLabel anchorTabLabel = iRoom.getAnchorTabLabel();
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115352);
        if (anchorTabLabel != null && !TextUtils.isEmpty(anchorTabLabel.accessibleContent)) {
            strLJJIII = anchorTabLabel.accessibleContent;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nickName);
        sb.append(strLJJIII);
        return StringBuilderCache.release(sb);
    }
}
