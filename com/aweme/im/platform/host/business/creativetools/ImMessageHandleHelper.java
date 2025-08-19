package com.aweme.im.platform.host.business.creativetools;

import X.C0MGU;
import X.C0MGX;
import X.C1746240vQx;
import X.C1754270vdu;
import X.C1900090zR6;
import X.C521200KPj;
import X.InterfaceC1746250vQy;
import android.app.Activity;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogImageUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemImageContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ImMessageHandleHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, Message message, BaseContent baseContent, String entrance, Aweme aweme) {
        int iIntValue;
        PlogItemBaseContent realContent;
        PlogItemImageContent plogItemImageContent;
        List<String> urlList;
        PlogElement plogElement;
        String extra;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        final ALambdaS94S1200000_12 aLambdaS94S1200000_12 = new ALambdaS94S1200000_12(entrance, message, activity, 0);
        String uri = null;
        if (message.getMsgType() == 155) {
            if (baseContent == null) {
                Object contentObj = message.getContentObj();
                if ((contentObj != null || (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj instanceof BaseContent)) {
                    contentObj = null;
                }
                if (contentObj instanceof AIPlogMsgContent) {
                    baseContent = (AIPlogMsgContent) contentObj;
                } else {
                    baseContent = null;
                }
            }
            if (!(baseContent instanceof AIPlogMsgContent)) {
                aLambdaS94S1200000_12.invoke(null);
                return;
            }
            if (aweme != null && (extra = aweme.getExtra()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(extra)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = -1;
            }
            List<PlogElement> plogElements = ((AIPlogMsgContent) baseContent).getPlogElements();
            if (plogElements != null && (plogElement = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(plogElements, iIntValue)) != null) {
                realContent = plogElement.getRealContent();
            } else {
                realContent = null;
            }
            if ((realContent instanceof PlogItemImageContent) && (plogItemImageContent = (PlogItemImageContent) realContent) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message.getUuid());
                sb.append("_plog_");
                sb.append(iIntValue);
                String strLIZ = C521200KPj.LIZ(activity, StringBuilderCache.release(sb), false);
                if (C521200KPj.LIZIZ(strLIZ)) {
                    aLambdaS94S1200000_12.invoke(strLIZ);
                    return;
                }
                UrlModel urlModel = new UrlModel();
                PlogImageUrlModel resourceUrl = plogItemImageContent.getResourceUrl();
                if (resourceUrl != null) {
                    urlList = resourceUrl.getUrlList();
                } else {
                    urlList = null;
                }
                urlModel.setUrlList(urlList);
                PlogImageUrlModel resourceUrl2 = plogItemImageContent.getResourceUrl();
                if (resourceUrl2 != null) {
                    uri = resourceUrl2.getUri();
                }
                urlModel.setUri(uri);
                C0MGU c0mgu = new C0MGU();
                c0mgu.LJ = strLIZ;
                c0mgu.LIZJ = urlModel;
                new C1746240vQx(c0mgu).LIZ(new InterfaceC1746250vQy() { // from class: X.0KJD
                    @Override // X.InterfaceC1746250vQy
                    public final void LIZ(String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        aLambdaS94S1200000_12.invoke(path);
                    }

                    @Override // X.InterfaceC1746250vQy
                    public final void LIZIZ(Reason reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        aLambdaS94S1200000_12.invoke(null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reason = ");
                        sb2.append(reason.name());
                        IMLog.i(StringBuilderCache.release(sb2));
                    }
                });
                return;
            }
            aLambdaS94S1200000_12.invoke(null);
            return;
        }
        if (baseContent == null) {
            Object contentObj2 = message.getContentObj();
            if ((contentObj2 != null || (contentObj2 = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj2 instanceof BaseContent)) {
                contentObj2 = null;
            }
            if (contentObj2 instanceof StoryPictureContent) {
                baseContent = (StoryPictureContent) contentObj2;
            } else {
                baseContent = null;
            }
        }
        if (!(baseContent instanceof StoryPictureContent)) {
            aLambdaS94S1200000_12.invoke(null);
            return;
        }
        StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
        String picturePath = storyPictureContent.getPicturePath(message);
        String uuid = message.getUuid();
        uuid.toString();
        String strLIZ2 = C521200KPj.LIZ(activity, uuid, false);
        if (C521200KPj.LIZIZ(strLIZ2)) {
            aLambdaS94S1200000_12.invoke(strLIZ2);
            return;
        }
        if (C521200KPj.LIZIZ(picturePath)) {
            C1900090zR6.LIZJ(picturePath, strLIZ2);
            aLambdaS94S1200000_12.invoke(strLIZ2);
            return;
        }
        UrlModel url = storyPictureContent.getUrl();
        C0MGU c0mgu2 = new C0MGU();
        c0mgu2.LJ = strLIZ2;
        c0mgu2.LIZJ = C0MGX.LJ(url, picturePath);
        new C1746240vQx(c0mgu2).LIZ(new InterfaceC1746250vQy() { // from class: X.0KJC
            @Override // X.InterfaceC1746250vQy
            public final void LIZ(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                aLambdaS94S1200000_12.invoke(path);
            }

            @Override // X.InterfaceC1746250vQy
            public final void LIZIZ(Reason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                aLambdaS94S1200000_12.invoke(null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reason = ");
                sb2.append(reason.name());
                IMLog.i(StringBuilderCache.release(sb2));
            }
        });
    }
}
