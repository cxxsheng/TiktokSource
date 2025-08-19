package X;

import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0vYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750770vYG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Message message) {
        StoryPictureContent storyPictureContent;
        BaseContent baseContentLJIJ = C1754270vdu.LIZIZ().LJIJ(message);
        if (C20456814uR.LIZIZ(message) && !message.isSelf()) {
            if (!(baseContentLJIJ instanceof ExchangeMediaContent)) {
                return false;
            }
            return ExchangeMediaContentKt.isGroupPFPType((ExchangeMediaContent) baseContentLJIJ);
        }
        if (!ABIMExchangeLocationSetting.LIZ() || !(baseContentLJIJ instanceof ExchangePictureContent) || (storyPictureContent = (StoryPictureContent) baseContentLJIJ) == null || !storyPictureContent.isExchangeLocation()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(SharePackage sharePackage, IMContact iMContact) {
        Serializable serializable;
        Bundle extras;
        if (iMContact != null && (iMContact instanceof IMConversation)) {
            IMConversation iMConversation = (IMConversation) iMContact;
            if (iMConversation.isGroupChat() && !iMConversation.isNormalGroup()) {
                if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                    serializable = extras.getSerializable("share_cur_content");
                } else {
                    serializable = null;
                }
                if ((serializable instanceof ExchangePictureContent) || (serializable instanceof ExchangeVideoContent)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void LIZ(Object obj, Map map, List list) {
        Object extra;
        String string;
        if (obj instanceof IMUser) {
            string = ((IMContact) obj).getSecUid();
        } else if (obj instanceof Conversation) {
            string = ((Conversation) obj).getConversationId();
        } else if (!(obj instanceof IMContact) || (extra = ((IMContact) obj).getExtra(PlatformAbility.LIZIZ.getFlowBiz().LJI())) == null) {
            return;
        } else {
            string = extra.toString();
        }
        if (string != null) {
            HashMap map2 = (HashMap) map;
            if (!map2.containsKey(string)) {
                ((ArrayList) list).add(obj);
                map2.put(string, obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00cf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r14, java.util.List r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1750770vYG.LIZLLL(java.lang.String, java.util.List, boolean):void");
    }
}
