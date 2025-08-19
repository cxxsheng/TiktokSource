package X;

import Y.AObjectS122S0000000_29;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.comment.InteractionDiggPreloadPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066860dlB implements InterfaceC1065500diz {
    public static final C1066860dlB LIZ = new C1066860dlB();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0mZ5] */
    @Override // X.InterfaceC1065500diz
    public final C1405320mZ5 LJFF() {
        return new C818380Vwn() { // from class: X.0mZ5
            @Override // X.C818380Vwn, X.C818150VwQ
            public final void observeVM(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.observeVM(fragment);
                C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(fragment, "mate_list_repo"), new AObjectS122S0000000_29(5));
            }
        };
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJIIIIZZ() {
        return C233200oR.LIZ();
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LIZJ() {
        return ABManager.getInstance().getBooleanValue(true, "story_comment_and_like_panel_show_relation_tag", 31744, false);
    }

    @Override // X.InterfaceC1065500diz
    public final C0W35 LJIIIZ() {
        ABManager aBManager = ABManager.getInstance();
        C0W35 c0w35 = C0W36.LIZ;
        C0W35 c0w352 = (C0W35) aBManager.getValueSafely(true, "un_mate_can_see_story_config", 31744, C0W35.class, c0w35);
        if (c0w352 != null) {
            return c0w352;
        }
        return c0w35;
    }

    @Override // X.InterfaceC1065500diz
    public final InteractionDiggPreloadPresenter LJIIJ() {
        if (SettingsManager.getInstance().getBooleanValue("interaction_digg_preload_downgrade", false)) {
            return null;
        }
        return new InteractionDiggPreloadPresenter();
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJIILIIL() {
        if (ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJIILJJIL() {
        if (ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LIZIZ(Aweme aweme) {
        if (ABManager.getInstance().getBooleanValue(true, "new_story_comment_interaction_force_show_keyboard", 31744, false) && C21621719cq.LJIILLIIL(aweme)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LIZLLL(Aweme aweme) {
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        if (aweme == null || (friendInteractionInfoStruct = aweme.interactiveInfo) == null || friendInteractionInfoStruct.interactionPanelType != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJII(Aweme aweme) {
        if (aweme != null) {
            FriendInteractionInfoStruct friendInteractionInfoStruct = aweme.interactiveInfo;
            if (friendInteractionInfoStruct != null && friendInteractionInfoStruct.interactionPanelType == 2) {
                return true;
            }
            FriendInteractionInfoStruct friendInteractionInfoStruct2 = aweme.interactiveInfo;
            if (friendInteractionInfoStruct2 != null && friendInteractionInfoStruct2.interactionPanelType == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJIILL(Aweme aweme) {
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        if (aweme == null || (friendInteractionInfoStruct = aweme.interactiveInfo) == null || friendInteractionInfoStruct.interactionPanelType != 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LIZ(Aweme aweme) {
        String uid;
        User author;
        if (LJII(aweme)) {
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!interfaceC19380410lDLIZ.LIZIZ("stranger_story", uid) && !C21629519e6.LJJJJLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJ(Aweme aweme) {
        boolean z;
        if (!C21621719cq.LJIILLIIL(aweme)) {
            return false;
        }
        if (ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((!z && ABManager.getInstance().getIntValue(true, "new_story_feed_interaction_style", 31744, -1) != 2) || aweme == null || aweme.friendInteraction != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJI(Aweme aweme) {
        String uid;
        if (aweme == null || !C21629519e6.LJJIIJ(aweme) || !C21629519e6.LJJJZ(aweme)) {
            return false;
        }
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (interfaceC19380410lDLIZ.LIZIZ("special_follow", uid) || aweme.isStrangerStory != 1 || C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1065500diz
    public final boolean LJIIL(Aweme aweme) {
        if (aweme == null || !C21629519e6.LJJIIJ(aweme) || !C21629519e6.LJJJZ(aweme) || !AnonymousClass1164.LIZIZ.LJIILJJIL() || !ABManager.getInstance().getBooleanValue(true, "un_mate_can_see_story_browse_record_footer_enable", 31744, false)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1065500diz
    public final void LJIIJJI(Aweme aweme, Map<String, String> eventMap) {
        String str;
        String str2;
        String uid;
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        if (aweme == null) {
            return;
        }
        C1DCZ c1dcz = C1DCZ.LIZIZ;
        boolean zLIZJ = c1dcz.LIZ().LIZJ(aweme.getAuthor(), "FamiliarSocialTrackExtension");
        String str3 = ProfileManager.VERSION;
        if (!zLIZJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMap.put("is_real_relation", str);
        if (!aweme.isRecentFriendItem) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMap.put("is_stranger_story", str2);
        InterfaceC19380410lD interfaceC19380410lDLIZ = c1dcz.LIZ();
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (!interfaceC19380410lDLIZ.LIZIZ("MateTrackExtension", uid)) {
            str3 = "0";
        }
        eventMap.put("is_friend", str3);
    }
}
