package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import java.util.ArrayList;

/* renamed from: X.0l2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346870l2o implements Function<AVChallenge, Challenge> {
    public static final /* synthetic */ int a = 0;

    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ Challenge apply(AVChallenge aVChallenge) {
        return LIZ(aVChallenge);
    }

    public static Challenge LIZ(AVChallenge aVChallenge) {
        int type;
        String id;
        String content;
        UrlModel icon;
        String title;
        String openUrl;
        String mpUrl;
        String webUrl = null;
        if (aVChallenge == null) {
            return null;
        }
        Challenge challenge = new Challenge();
        challenge.setCid(aVChallenge.cid);
        challenge.setChallengeName(aVChallenge.challengeName);
        challenge.setStickerId(aVChallenge.stickerId);
        challenge.setType(aVChallenge.type);
        challenge.setUserCount(aVChallenge.userCount);
        challenge.setCommerce(aVChallenge.isCommerce);
        ArrayList arrayList = new ArrayList();
        new Music().setMid(aVChallenge.musicId);
        challenge.setConnectMusics(arrayList);
        challenge.setMvId(aVChallenge.mvId);
        CommerceChallengeTask commerceChallengeTask = new CommerceChallengeTask();
        TaskAnchorInfo taskAnchorInfoLIZ = C702220RZp.LIZ(aVChallenge);
        com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo taskAnchorInfo = new com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo();
        if (taskAnchorInfoLIZ != null) {
            type = taskAnchorInfoLIZ.getType();
        } else {
            type = -1;
        }
        taskAnchorInfo.setType(type);
        if (taskAnchorInfoLIZ != null) {
            id = taskAnchorInfoLIZ.getId();
        } else {
            id = null;
        }
        taskAnchorInfo.setId(id);
        if (taskAnchorInfoLIZ != null) {
            content = taskAnchorInfoLIZ.getContent();
        } else {
            content = null;
        }
        taskAnchorInfo.setContent(content);
        if (taskAnchorInfoLIZ != null) {
            icon = taskAnchorInfoLIZ.getIcon();
        } else {
            icon = null;
        }
        taskAnchorInfo.setIcon(icon);
        if (taskAnchorInfoLIZ != null) {
            title = taskAnchorInfoLIZ.getTitle();
        } else {
            title = null;
        }
        taskAnchorInfo.setTitle(title);
        if (taskAnchorInfoLIZ != null) {
            openUrl = taskAnchorInfoLIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        taskAnchorInfo.setOpenUrl(openUrl);
        if (taskAnchorInfoLIZ != null) {
            mpUrl = taskAnchorInfoLIZ.getMpUrl();
        } else {
            mpUrl = null;
        }
        taskAnchorInfo.setMpUrl(mpUrl);
        if (taskAnchorInfoLIZ != null) {
            webUrl = taskAnchorInfoLIZ.getWebUrl();
        }
        taskAnchorInfo.setWebUrl(webUrl);
        commerceChallengeTask.setAnchor(taskAnchorInfo);
        commerceChallengeTask.setMentionedUsers(C702220RZp.LIZIZ(aVChallenge));
        commerceChallengeTask.setId(C702220RZp.LIZLLL(aVChallenge));
        challenge.setCommerceChallengeTask(commerceChallengeTask);
        return challenge;
    }
}
