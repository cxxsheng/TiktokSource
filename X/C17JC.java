package X;

import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserContent;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.17JC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17JC {
    public AnchorLinkUserCenter LIZIZ;
    public C21049817Iv LIZJ;
    public C17JN LIZLLL;
    public final ConcurrentHashMap<Integer, InterfaceC21052417Jv> LIZ = new ConcurrentHashMap<>();
    public final C21049017In LJ = new C21051717Jo() { // from class: X.17In
        @Override // X.C21051717Jo, X.C17JX
        public final void LJ(int i, List<? extends AnchorLinkUser> list) {
            C21049817Iv c21049817Iv;
            long j;
            String gameName;
            ListUserLinkmicContent linkMicContent;
            String idString;
            String str;
            C21049817Iv c21049817Iv2 = this.a.LIZJ;
            if (c21049817Iv2 != null && c21049817Iv2.LIZ == i && list != null && (!list.isEmpty())) {
                C17JC c17jc = this.a;
                AnchorLinkUser anchorLinkUser = null;
                for (AnchorLinkUser anchorLinkUser2 : list) {
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    User user = anchorLinkUser2.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    C21049817Iv c21049817Iv3 = c17jc.LIZJ;
                    if (c21049817Iv3 != null) {
                        str = c21049817Iv3.LJI;
                    } else {
                        str = null;
                    }
                    if (companion.compareEqual(idString, str)) {
                        anchorLinkUser = anchorLinkUser2;
                    }
                }
                if (anchorLinkUser == null) {
                    return;
                }
                C17JC c17jc2 = this.a;
                c17jc2.getClass();
                User user2 = anchorLinkUser.getUser();
                if (user2 != null && (c21049817Iv = c17jc2.LIZJ) != null) {
                    String nickName = user2.getNickName();
                    ImageModel avatarThumb = user2.getAvatarThumb();
                    Integer numValueOf = Integer.valueOf(user2.getGender());
                    FollowInfo followInfo = user2.getFollowInfo();
                    long followerCount = 0;
                    if (followInfo != null) {
                        j = followInfo.followStatus;
                    } else {
                        j = 0;
                    }
                    FollowInfo followInfo2 = user2.getFollowInfo();
                    if (followInfo2 != null) {
                        followerCount = followInfo2.getFollowerCount();
                    }
                    ListUserContent content = anchorLinkUser.getContent();
                    if (content != null && (linkMicContent = content.getLinkMicContent()) != null) {
                        gameName = linkMicContent.getGameName();
                    } else {
                        gameName = null;
                    }
                    C21049917Iw c21049917Iw = new C21049917Iw(nickName, avatarThumb, numValueOf, j, followerCount, gameName, c21049817Iv.LJIIIIZZ, c21049817Iv.LJIIIZ);
                    Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc2.LIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LIZLLL(c21049817Iv.LIZIZ, c21049817Iv.LIZJ, c21049817Iv.LIZLLL, c21049817Iv.LJ, c21049817Iv.LJFF, c21049817Iv.LJI, c21049817Iv.LJII, c21049917Iw);
                    }
                    c17jc2.LIZJ = null;
                }
            }
        }
    };
    public final C21049017In LJFF = new C21051717Jo() { // from class: X.17In
        @Override // X.C21051717Jo, X.C17JX
        public final void LJ(int i, List<? extends AnchorLinkUser> list) {
            C21049817Iv c21049817Iv;
            long j;
            String gameName;
            ListUserLinkmicContent linkMicContent;
            String idString;
            String str;
            C21049817Iv c21049817Iv2 = this.a.LIZJ;
            if (c21049817Iv2 != null && c21049817Iv2.LIZ == i && list != null && (!list.isEmpty())) {
                C17JC c17jc = this.a;
                AnchorLinkUser anchorLinkUser = null;
                for (AnchorLinkUser anchorLinkUser2 : list) {
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    User user = anchorLinkUser2.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    C21049817Iv c21049817Iv3 = c17jc.LIZJ;
                    if (c21049817Iv3 != null) {
                        str = c21049817Iv3.LJI;
                    } else {
                        str = null;
                    }
                    if (companion.compareEqual(idString, str)) {
                        anchorLinkUser = anchorLinkUser2;
                    }
                }
                if (anchorLinkUser == null) {
                    return;
                }
                C17JC c17jc2 = this.a;
                c17jc2.getClass();
                User user2 = anchorLinkUser.getUser();
                if (user2 != null && (c21049817Iv = c17jc2.LIZJ) != null) {
                    String nickName = user2.getNickName();
                    ImageModel avatarThumb = user2.getAvatarThumb();
                    Integer numValueOf = Integer.valueOf(user2.getGender());
                    FollowInfo followInfo = user2.getFollowInfo();
                    long followerCount = 0;
                    if (followInfo != null) {
                        j = followInfo.followStatus;
                    } else {
                        j = 0;
                    }
                    FollowInfo followInfo2 = user2.getFollowInfo();
                    if (followInfo2 != null) {
                        followerCount = followInfo2.getFollowerCount();
                    }
                    ListUserContent content = anchorLinkUser.getContent();
                    if (content != null && (linkMicContent = content.getLinkMicContent()) != null) {
                        gameName = linkMicContent.getGameName();
                    } else {
                        gameName = null;
                    }
                    C21049917Iw c21049917Iw = new C21049917Iw(nickName, avatarThumb, numValueOf, j, followerCount, gameName, c21049817Iv.LJIIIIZZ, c21049817Iv.LJIIIZ);
                    Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc2.LIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LIZLLL(c21049817Iv.LIZIZ, c21049817Iv.LIZJ, c21049817Iv.LIZLLL, c21049817Iv.LJ, c21049817Iv.LJFF, c21049817Iv.LJI, c21049817Iv.LJII, c21049917Iw);
                    }
                    c17jc2.LIZJ = null;
                }
            }
        }
    };
}
