package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x3S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808550x3S {
    @JvmStatic
    public static final GlobalMicroAppParams.MicroShareInfo LIZ(GlobalMicroAppParams.MicroShareInfo shareInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        GlobalMicroAppParams.MicroShareInfo microShareInfo = new GlobalMicroAppParams.MicroShareInfo();
        microShareInfo.setChannel(shareInfo.getChannel());
        microShareInfo.setTitle(shareInfo.getTitle());
        microShareInfo.setImageUrl(shareInfo.getImageUrl());
        microShareInfo.setQueryString(shareInfo.getQueryString());
        microShareInfo.setExtra(shareInfo.getExtra());
        microShareInfo.setEntryPath(shareInfo.getEntryPath());
        microShareInfo.setToken(shareInfo.getToken());
        microShareInfo.setMiniImageUrl(shareInfo.getMiniImageUrl());
        microShareInfo.setUgUrl(shareInfo.getUgUrl());
        microShareInfo.setSchema(shareInfo.getSchema());
        microShareInfo.setShareType(shareInfo.getShareType());
        microShareInfo.setDesc(shareInfo.getDesc());
        microShareInfo.setChannel(shareInfo.getChannel());
        GlobalMicroAppParams.AppInfoEntity appInfoEntity = new GlobalMicroAppParams.AppInfoEntity();
        appInfoEntity.setAppId(shareInfo.getAppInfo().getAppId());
        appInfoEntity.setIcon(shareInfo.getAppInfo().getIcon());
        appInfoEntity.setAppName(shareInfo.getAppInfo().getAppName());
        appInfoEntity.setStartPage(shareInfo.getAppInfo().getStartPage());
        appInfoEntity.setQuery(shareInfo.getAppInfo().getQuery());
        appInfoEntity.setType(shareInfo.getAppInfo().getType());
        appInfoEntity.setOrientation(shareInfo.getAppInfo().getOrientation());
        microShareInfo.setAppInfo(appInfoEntity);
        microShareInfo.setShieldSelf(shareInfo.isShieldSelf());
        if (shareInfo.getImMsgType() > -1 && !TextUtils.isEmpty(shareInfo.getImMsgContent())) {
            microShareInfo.setImMsgType(shareInfo.getImMsgType());
            microShareInfo.setImMsgContent(shareInfo.getImMsgContent());
        }
        return microShareInfo;
    }
}
