package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0v2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731290v2q {
    public static final boolean LJIIJJI(Message message) {
        if (message == null || message.getMsgType() != 509) {
            return false;
        }
        return true;
    }

    public static final String LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return message.getExt().get("a:s_async_hide_msg");
    }

    public static final boolean LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 118) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 97) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIJ(Message message) {
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof RefContent)) {
            contentObj = null;
        }
        RefContent refContent = (RefContent) contentObj;
        if (refContent == null) {
            return false;
        }
        return refContent.isShareRefContent();
    }

    public static final int LIZJ(Message message) {
        BaseContent baseContent;
        if (message == null) {
            return 0;
        }
        if (message.getContentObj() != null) {
            Object contentObj = message.getContentObj();
            if (!(contentObj instanceof BaseContent) || (baseContent = (BaseContent) contentObj) == null) {
                return 0;
            }
            return baseContent.getType();
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        message.setContentObj(baseContentLJLIL);
        if (baseContentLJLIL == null) {
            return 0;
        }
        return baseContentLJLIL.getType();
    }

    public static final boolean LJIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getMsgType() == 136 && CommonExtKt.LJJJLL(message)) {
            return true;
        }
        return Intrinsics.areEqual(ProfileManager.VERSION, message.getExt().get("a:s_async_hide_status"));
    }

    public static final void LJIILIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> localExt = message.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        localExt.put("is_local_mock_msg", ProfileManager.VERSION);
        message.setLocalExt(localExt);
        Map<String, String> ext = message.getExt();
        if (ext == null) {
            ext = new LinkedHashMap<>();
        }
        ext.put("is_local_mock_msg", ProfileManager.VERSION);
        message.setExt(ext);
    }

    public static final boolean LJIILJJIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, String> ext = message.getExt();
        if (ext != null && ext.containsKey("a:oe_state") && (!Intrinsics.areEqual(ext.get("a:oe_state"), "2")) && !LJIIIZ(message)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(com.bytedance.im.core.model.Message r3) {
        /*
            if (r3 != 0) goto L5
            java.lang.String r0 = ""
            return r0
        L5:
            int r1 = r3.getMsgType()
            r0 = 7
            r2 = 0
            if (r1 == r0) goto L66
            r0 = 8
            if (r1 == r0) goto L55
            r0 = 12
            if (r1 == r0) goto L44
            r0 = 77
            if (r1 == r0) goto L33
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 == r0) goto L22
            r0 = 168(0xa8, float:2.35E-43)
            if (r1 == r0) goto L55
        L21:
            return r2
        L22:
            java.lang.Object r1 = r3.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.getShareId()
            return r2
        L33:
            java.lang.Object r1 = r3.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.getShareId()
            return r2
        L44:
            java.lang.Object r1 = r3.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.getShareId()
            return r2
        L55:
            java.lang.Object r1 = r3.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.getShareId()
            return r2
        L66:
            java.lang.Object r1 = r3.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.getShareId()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731290v2q.LJ(com.bytedance.im.core.model.Message):java.lang.String");
    }

    public static final String LJFF(Message message) {
        if (message == null) {
            return null;
        }
        String str = message.getExt().get("a:effect_ugc_id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect_UGC, get from message, get effectUGCId = ");
        sb.append(str);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        if (str == null) {
            return null;
        }
        Regex regex = new Regex("[^{:]*");
        if (StringsKt__StringsKt.isBlank(str) || !regex.matches(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ugc_id", str);
        jSONObject.put(Scene.SCENE_SERVICE, "im_shootsame");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static final boolean LJIIIZ(Message message) {
        List<LocalPropertyItem> list;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap != null && propertyItemListMap.containsKey("a:oe_action") && (list = propertyItemListMap.get("a:oe_action")) != null) {
            for (LocalPropertyItem localPropertyItem : list) {
                if (Intrinsics.areEqual(localPropertyItem.key, "a:oe_action") && Intrinsics.areEqual(localPropertyItem.value, "2")) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final String LIZLLL(Message message) {
        ShareAwemeContent shareAwemeContent;
        ShareAwemeContent shareAwemeContent2;
        StoryReplyContent storyReplyContent;
        StoryContent storyContent;
        SelfStoryReplyContent selfStoryReplyContent;
        StoryContent storyContent2;
        ShareAwemeContent shareAwemeContent3;
        RefContent refContent;
        CommentShareContent commentShareContent;
        ShareCloseFriendContent shareCloseFriendContent;
        ImBulletViewContent imBulletViewContent;
        LightInteractiveReplyContent lightInteractiveReplyContent;
        ShareLongVideoContent shareLongVideoContent;
        ChapterShareContent chapterShareContent;
        BaseContent baseContent;
        ExternalRefInfo externalRefInfo;
        Intrinsics.checkNotNullParameter(message, "<this>");
        switch (message.getMsgType()) {
            case 8:
            case 168:
                Object contentObj = message.getContentObj();
                if (!(contentObj instanceof ShareAwemeContent) || (shareAwemeContent = (ShareAwemeContent) contentObj) == null) {
                    return null;
                }
                return shareAwemeContent.getItemId();
            case 12:
                Object contentObj2 = message.getContentObj();
                if (!(contentObj2 instanceof SharePictureContent) || (shareAwemeContent2 = (ShareAwemeContent) contentObj2) == null) {
                    return null;
                }
                return shareAwemeContent2.getItemId();
            case 32:
                Object contentObj3 = message.getContentObj();
                if (!(contentObj3 instanceof StoryReplyContent) || (storyReplyContent = (StoryReplyContent) contentObj3) == null || (storyContent = storyReplyContent.getStoryContent()) == null) {
                    return null;
                }
                return storyContent.getStoryId();
            case 53:
                Object contentObj4 = message.getContentObj();
                if (!(contentObj4 instanceof SelfStoryReplyContent) || (selfStoryReplyContent = (SelfStoryReplyContent) contentObj4) == null || (storyContent2 = selfStoryReplyContent.getStoryContent()) == null) {
                    return null;
                }
                return storyContent2.getStoryId();
            case 77:
                Object contentObj5 = message.getContentObj();
                if (!(contentObj5 instanceof SharePhotosContent) || (shareAwemeContent3 = (ShareAwemeContent) contentObj5) == null) {
                    return null;
                }
                return shareAwemeContent3.getItemId();
            case 83:
                Object contentObj6 = message.getContentObj();
                if (!(contentObj6 instanceof RefContent) || (refContent = (RefContent) contentObj6) == null) {
                    return null;
                }
                return refContent.getItemId();
            case 105:
                Object contentObj7 = message.getContentObj();
                if (!(contentObj7 instanceof CommentShareContent) || (commentShareContent = (CommentShareContent) contentObj7) == null) {
                    return null;
                }
                return commentShareContent.getAwemeId();
            case 108:
                Object contentObj8 = message.getContentObj();
                if (!(contentObj8 instanceof ShareCloseFriendContent) || (shareCloseFriendContent = (ShareCloseFriendContent) contentObj8) == null) {
                    return null;
                }
                return shareCloseFriendContent.getItemId();
            case 110:
                Object contentObj9 = message.getContentObj();
                if (!(contentObj9 instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) contentObj9) == null) {
                    return null;
                }
                return imBulletViewContent.getItemId();
            case 114:
                Object contentObj10 = message.getContentObj();
                if (!(contentObj10 instanceof LightInteractiveReplyContent) || (lightInteractiveReplyContent = (LightInteractiveReplyContent) contentObj10) == null) {
                    return null;
                }
                return lightInteractiveReplyContent.getItemId();
            case 117:
                Object contentObj11 = message.getContentObj();
                if (!(contentObj11 instanceof ShareLongVideoContent) || (shareLongVideoContent = (ShareLongVideoContent) contentObj11) == null) {
                    return null;
                }
                return shareLongVideoContent.getAwemeId();
            case 154:
                Object contentObj12 = message.getContentObj();
                if (!(contentObj12 instanceof ChapterShareContent) || (chapterShareContent = (ChapterShareContent) contentObj12) == null) {
                    return null;
                }
                return chapterShareContent.getAwemeId();
            default:
                Object contentObj13 = message.getContentObj();
                if (!(contentObj13 instanceof BaseContent) || (baseContent = (BaseContent) contentObj13) == null || (externalRefInfo = baseContent.getExternalRefInfo()) == null) {
                    return null;
                }
                return externalRefInfo.getAwemeId();
        }
    }

    public static final String LIZIZ(Message message, Aweme aweme) {
        String strLJFF;
        if (message == null) {
            if (aweme == null) {
                return "";
            }
        } else {
            if (aweme != null) {
            }
            if (message != null || (strLJFF = LJFF(message)) == null) {
                return "";
            }
            return strLJFF;
        }
        String str = aweme.effectSocialData;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return str;
        }
        if (message != null) {
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(android.content.Context r6, com.bytedance.im.core.model.Message r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            java.lang.String r5 = ""
            if (r7 == 0) goto L8e
            if (r6 == 0) goto L8e
            if (r8 == 0) goto L24
            java.util.Set<java.lang.Integer> r1 = X.C393001Xx.LIZ
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()
            if (r0 == 0) goto L74
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L74
            int r0 = r0.intValue()
        L1a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L77
        L24:
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            r4 = 1
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = r0.LJLIL(r7, r4)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
            r2 = 0
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r3
            if (r3 == 0) goto L77
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent$ContentAnchorInfo r0 = r3.getAnchorInfo()
            if (r0 == 0) goto L72
            int r0 = r0.getAnchorType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L44:
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent$ContentAnchorInfo r0 = r3.getAnchorInfo()
            if (r0 == 0) goto L56
            java.lang.String[] r0 = r0.getAnchorId()
            if (r0 == 0) goto L56
            java.lang.Object r2 = kotlin.collections.ArraysKt.firstOrNull(r0)
            java.lang.String r2 = (java.lang.String) r2
        L56:
            if (r1 == 0) goto L77
            int r1 = r1.intValue()
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r1 != r0) goto L77
            if (r2 == 0) goto L77
            boolean r0 = X.C1748690vUu.LIZ(r2)
            if (r0 != r4) goto L77
            r2.toString()
            boolean r0 = X.C1731300v2r.LIZ(r7, r2)
            if (r0 == 0) goto L76
            return r5
        L72:
            r1 = r2
            goto L44
        L74:
            r0 = -1
            goto L1a
        L76:
            return r2
        L77:
            java.util.Map r1 = r7.getExt()
            java.lang.String r0 = "a:sticker_id"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L86
            r1 = r5
        L86:
            boolean r0 = X.C1731300v2r.LIZ(r7, r1)
            if (r0 == 0) goto L8d
            return r5
        L8d:
            return r1
        L8e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731290v2q.LIZ(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
