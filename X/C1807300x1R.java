package X;

import com.byted.mgl.merge.service.api.share.BdpShareBaseInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;

/* renamed from: X.0x1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807300x1R {
    public static GlobalMicroAppParams.MicroShareInfo LIZ(BdpShareBaseInfo bdpShareBaseInfo) {
        GlobalMicroAppParams.MicroShareInfo microShareInfo = new GlobalMicroAppParams.MicroShareInfo();
        microShareInfo.setChannel(bdpShareBaseInfo.innerChannel);
        microShareInfo.setDesc(bdpShareBaseInfo.desc);
        microShareInfo.setToken(bdpShareBaseInfo.shareToken);
        microShareInfo.setEntryPath(bdpShareBaseInfo.entryPath);
        microShareInfo.setExtra(bdpShareBaseInfo.getExtraString());
        microShareInfo.setSchema(bdpShareBaseInfo.shareAppInfo.schema);
        microShareInfo.setImageUrl(bdpShareBaseInfo.imageUrl);
        microShareInfo.setQueryString(bdpShareBaseInfo.queryString);
        microShareInfo.setMiniImageUrl(bdpShareBaseInfo.miniImageUrl);
        microShareInfo.setShareType(bdpShareBaseInfo.shareType);
        microShareInfo.setTitle(bdpShareBaseInfo.title);
        microShareInfo.setUgUrl(bdpShareBaseInfo.outerShareUrl);
        microShareInfo.setShieldSelf(bdpShareBaseInfo.isShieldSelf);
        microShareInfo.setImMsgType(bdpShareBaseInfo.imMsgType);
        microShareInfo.setImMsgContent(bdpShareBaseInfo.imMsgContent);
        GlobalMicroAppParams.AppInfoEntity appInfoEntity = new GlobalMicroAppParams.AppInfoEntity();
        appInfoEntity.setAppId(bdpShareBaseInfo.shareAppInfo.appId);
        appInfoEntity.setAppName(bdpShareBaseInfo.shareAppInfo.appName);
        appInfoEntity.setIcon(bdpShareBaseInfo.shareAppInfo.appIcon);
        appInfoEntity.setQuery(bdpShareBaseInfo.queryString);
        appInfoEntity.setStartPage(bdpShareBaseInfo.path);
        appInfoEntity.setType(bdpShareBaseInfo.shareAppInfo.type);
        appInfoEntity.setOrientation(bdpShareBaseInfo.shareAppInfo.orientation);
        microShareInfo.setAppInfo(appInfoEntity);
        microShareInfo.setPosition(bdpShareBaseInfo.position);
        microShareInfo.setScreenshotShareInfo(bdpShareBaseInfo.screenshotShareInfo);
        return microShareInfo;
    }
}
