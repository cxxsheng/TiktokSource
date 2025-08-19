package X;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import java.util.ArrayList;

/* renamed from: X.0l2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346810l2i implements Function<NationalTask, AVNationalTask> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ AVNationalTask apply(NationalTask nationalTask) {
        return LIZ(nationalTask);
    }

    public static AVNationalTask LIZIZ(NationalTask nationalTask) {
        if (nationalTask != null) {
            return LIZ(nationalTask);
        }
        return null;
    }

    public static AVNationalTask LIZ(NationalTask nationalTask) {
        int type;
        String id;
        String content;
        UrlModel icon;
        String title;
        String openUrl;
        String mpUrl;
        AVNationalTask aVNationalTask = new AVNationalTask();
        aVNationalTask.setId(nationalTask.getId());
        aVNationalTask.setChallengeNames(nationalTask.getChallengeNames());
        ArrayList arrayList = new ArrayList();
        boolean canModifyAnchor = false;
        if (nationalTask.getConnectMusic() != null) {
            for (int i = 0; i < nationalTask.getConnectMusic().size(); i++) {
                arrayList.add(nationalTask.getConnectMusic().get(i).convertToMusicModel());
            }
        }
        TaskAnchorInfo anchor = nationalTask.getAnchor();
        com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo taskAnchorInfo = new com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo();
        if (anchor != null) {
            type = anchor.getType();
        } else {
            type = AnchorBusinessType.NO_TYPE.getTYPE();
        }
        taskAnchorInfo.setType(type);
        String webUrl = null;
        if (anchor != null) {
            id = anchor.getId();
        } else {
            id = null;
        }
        taskAnchorInfo.setId(id);
        if (anchor != null) {
            content = anchor.getContent();
        } else {
            content = null;
        }
        taskAnchorInfo.setContent(content);
        if (anchor != null) {
            icon = anchor.getIcon();
        } else {
            icon = null;
        }
        taskAnchorInfo.setIcon(icon);
        if (anchor != null) {
            title = anchor.getTitle();
        } else {
            title = null;
        }
        taskAnchorInfo.setTitle(title);
        if (anchor != null) {
            openUrl = anchor.getOpenUrl();
        } else {
            openUrl = null;
        }
        taskAnchorInfo.setOpenUrl(openUrl);
        if (anchor != null) {
            mpUrl = anchor.getMpUrl();
        } else {
            mpUrl = null;
        }
        taskAnchorInfo.setMpUrl(mpUrl);
        if (anchor != null) {
            webUrl = anchor.getWebUrl();
        }
        taskAnchorInfo.setWebUrl(webUrl);
        if (anchor != null) {
            canModifyAnchor = anchor.getCanModifyAnchor();
        }
        taskAnchorInfo.setCanModifyAnchor(canModifyAnchor);
        aVNationalTask.setAnchor(taskAnchorInfo);
        aVNationalTask.setConnectMusic(Lists.newArrayList(Lists.LIZIZ(arrayList, new C1DWQ())));
        aVNationalTask.setStickerIds(nationalTask.getStickerIds());
        aVNationalTask.setMvIds(nationalTask.getMvIds());
        aVNationalTask.setMvType(nationalTask.getMvType());
        aVNationalTask.setMentionedUsers(nationalTask.getMentionedUsers());
        aVNationalTask.setOptionalMaterials(nationalTask.getOptionalMaterials());
        aVNationalTask.setMissionId(nationalTask.getMissionId());
        aVNationalTask.setMissionType(nationalTask.getMissionType());
        aVNationalTask.setMissionName(nationalTask.getMissionName());
        aVNationalTask.setHasShoppingCartAuthority(nationalTask.getHasShoppingCartAuthority());
        aVNationalTask.setLimited(nationalTask.isLimited());
        aVNationalTask.setStickerText(nationalTask.getStickerText());
        aVNationalTask.setStarAtlasExtra(nationalTask.getStarAtlasExtra());
        aVNationalTask.setTaskType(nationalTask.getTaskType());
        aVNationalTask.setDynamicRecordActivityInfo(nationalTask.getDynamicActivityInfo());
        return aVNationalTask;
    }
}
