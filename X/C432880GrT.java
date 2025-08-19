package X;

import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432880GrT {
    public static final EpTemplate LIZ(NewMvItem newMvItem) {
        User author;
        String title;
        String description;
        String templateUrl;
        int fragmentCount;
        long usageAmount;
        String extra;
        String sdkVersion;
        int itemType;
        String md5;
        String openShareId;
        String openClientKey;
        String nleTemplateUrl;
        String nleTemplateMd5;
        Intrinsics.checkNotNullParameter(newMvItem, "<this>");
        long id = newMvItem.getId();
        Video video = newMvItem.getVideo();
        boolean collect = newMvItem.getCollect();
        CutsameDataItem cutsameDataItem = newMvItem.getCutsameDataItem();
        Music music = null;
        if (cutsameDataItem != null) {
            author = cutsameDataItem.getAuthor();
        } else {
            author = null;
        }
        CutsameDataItem cutsameDataItem2 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem2 != null) {
            music = cutsameDataItem2.getMusic();
        }
        CutsameDataItem cutsameDataItem3 = newMvItem.getCutsameDataItem();
        String str = "not_set";
        if (cutsameDataItem3 == null || (title = cutsameDataItem3.getTitle()) == null) {
            title = "not_set";
        }
        CutsameDataItem cutsameDataItem4 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem4 == null || (description = cutsameDataItem4.getDescription()) == null) {
            description = "not_set";
        }
        CutsameDataItem cutsameDataItem5 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem5 == null || (templateUrl = cutsameDataItem5.getTemplateUrl()) == null) {
            templateUrl = "not_set";
        }
        CutsameDataItem cutsameDataItem6 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem6 != null) {
            fragmentCount = cutsameDataItem6.getFragmentCount();
        } else {
            fragmentCount = 0;
        }
        CutsameDataItem cutsameDataItem7 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem7 != null) {
            usageAmount = cutsameDataItem7.getUsageAmount();
        } else {
            usageAmount = 0;
        }
        CutsameDataItem cutsameDataItem8 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem8 == null || (extra = cutsameDataItem8.getExtra()) == null) {
            extra = "not_set";
        }
        CutsameDataItem cutsameDataItem9 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem9 == null || (sdkVersion = cutsameDataItem9.getSdkVersion()) == null) {
            sdkVersion = "not_set";
        }
        CutsameDataItem cutsameDataItem10 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem10 != null) {
            itemType = cutsameDataItem10.getItemType();
        } else {
            itemType = -1;
        }
        CutsameDataItem cutsameDataItem11 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem11 == null || (md5 = cutsameDataItem11.getMd5()) == null) {
            md5 = "not_set";
        }
        CutsameDataItem cutsameDataItem12 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem12 == null || (openShareId = cutsameDataItem12.getOpenShareId()) == null) {
            openShareId = "not_set";
        }
        CutsameDataItem cutsameDataItem13 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem13 == null || (openClientKey = cutsameDataItem13.getOpenClientKey()) == null) {
            openClientKey = "not_set";
        }
        CutsameDataItem cutsameDataItem14 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem14 == null || (nleTemplateUrl = cutsameDataItem14.getNleTemplateUrl()) == null) {
            nleTemplateUrl = "not_set";
        }
        CutsameDataItem cutsameDataItem15 = newMvItem.getCutsameDataItem();
        if (cutsameDataItem15 != null && (nleTemplateMd5 = cutsameDataItem15.getNleTemplateMd5()) != null) {
            str = nleTemplateMd5;
        }
        return new EpTemplate(new MergedTemplateItem(newMvItem.getId(), -1, new TemplateResponseItem(id, author, music, video, title, description, templateUrl, fragmentCount, usageAmount, extra, collect, sdkVersion, itemType, md5, openShareId, openClientKey, nleTemplateUrl, str, 0, null), null, null), new ArrayList(), null, null, newMvItem.getMvRequestId(), newMvItem.getLokiId());
    }
}
