package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.comment.mutual.MutualCommentServiceImpl$getMutualDiggLayout$1;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065490diy implements InterfaceC1053450dPY {
    public static final C1065490diy LIZ = new C1065490diy();
    public static final HashMap<String, Boolean> LIZIZ = new HashMap<>();

    @Override // X.InterfaceC1053450dPY
    public final boolean LIZIZ() {
        return ABManager.getInstance().getBooleanValue(true, "story_24_first_comment_opt", 31744, true);
    }

    @Override // X.InterfaceC1053450dPY
    public final String LJ() {
        String stringValue = SettingsManager.getInstance().getStringValue("story_24_comment_unfold_title", "展开更多回复");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // X.InterfaceC1053450dPY
    public final String LJI() {
        String stringValue = SettingsManager.getInstance().getStringValue("story_24_comment_input_hint", "评论");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // X.InterfaceC1053450dPY
    public final MutualCommentServiceImpl$getMutualDiggLayout$1 LIZLLL(C1065510dj0 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!LIZJ(new C1973707hU(param.LIZIZ))) {
            return null;
        }
        return new MutualCommentServiceImpl$getMutualDiggLayout$1(param);
    }

    @Override // X.InterfaceC1053450dPY
    public final boolean LJFF(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Boolean bool = LIZIZ.get(aid);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1053450dPY
    public final boolean LIZ(C1973707hU param) {
        Aweme aweme;
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        Intrinsics.checkNotNullParameter(param, "param");
        if (LIZJ(param) || ((FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && C21629519e6.LJIJI(param.LIZ)) || (C233200oR.LIZ() && (aweme = param.LIZ) != null && (friendInteractionInfoStruct = aweme.interactiveInfo) != null && friendInteractionInfoStruct.viewPanelType == 2))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1053450dPY
    public final boolean LIZJ(C1973707hU param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C233200oR.LIZ()) {
            return false;
        }
        Aweme aweme = param.LIZ;
        if (!C21629519e6.LJJIIJ(aweme) && !C19452010wl.LIZIZ.LJFF().LJII(aweme)) {
            return false;
        }
        return true;
    }
}
