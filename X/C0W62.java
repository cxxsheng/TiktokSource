package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendKevaHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W62, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W62 {
    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        boolean z;
        boolean z2;
        int iLIZ;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        VideoItemParams videoItemParams3;
        C1318760kJT c1318760kJT;
        Aweme aweme2;
        VideoItemParams videoItemParams4;
        Aweme aweme3;
        String strLJIIJJI;
        String str;
        Lazy lazy;
        Set<String> stringSet;
        boolean z3 = qModel instanceof VideoItemParams;
        String eventType = null;
        if (z3) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        boolean z4 = true;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && aweme2.getEcomFriendBoughtLabel() != null) {
            z = true;
            Lazy lazy2 = EcomTagFriendKevaHelper.LIZ;
            if (z3 && (videoItemParams4 = (VideoItemParams) qModel) != null && (aweme3 = videoItemParams4.getAweme()) != null) {
                String aid = aweme3.getAid();
                try {
                    strLJIIJJI = C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme3);
                    str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
                    lazy = EcomTagFriendKevaHelper.LIZ;
                    Object value = lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    stringSet = ((Keva) value).getStringSet(strLJIIJJI + '_' + AccountProxyService.userService().getCurUserId() + '_' + str, SetsKt__SetsKt.emptySet());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.fri5.eco57", "gandsto1cuussta1", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (stringSet.isEmpty()) {
                    Object value2 = lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((Keva) value2).storeStringSet(strLJIIJJI + '_' + AccountProxyService.userService().getCurUserId() + '_' + str, SetsKt__SetsJVMKt.setOf(aid));
                } else if (!stringSet.contains(aid)) {
                    stringSet.add(aid);
                    if (stringSet.size() <= EcomTagFriendKevaHelper.LIZ(strLJIIJJI)) {
                        Object value3 = lazy.getValue();
                        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                        ((Keva) value3).storeStringSet(strLJIIJJI + '_' + AccountProxyService.userService().getCurUserId() + '_' + str, stringSet);
                    }
                    z2 = false;
                    iLIZ = C0W1N.LIZIZ.LIZ(0, "goods_rec_to_friend");
                }
                z2 = true;
                iLIZ = C0W1N.LIZIZ.LIZ(0, "goods_rec_to_friend");
            } else {
                z2 = false;
                iLIZ = C0W1N.LIZIZ.LIZ(0, "goods_rec_to_friend");
            }
        } else {
            z = false;
            z2 = false;
            iLIZ = 0;
        }
        if (z3) {
            videoItemParams2 = (VideoItemParams) qModel;
        } else {
            videoItemParams2 = null;
        }
        TagReverseType tagReverseType = TagReverseType.TAG_REVERSE_ID;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        boolean zLIZIZ = C419901dS.LIZIZ(tagReverseType, "reverse_exp_commerce_top", eventType, aweme);
        if (!z || !z2 || iLIZ != 0 || zLIZIZ) {
            z4 = false;
        }
        if (z3 && (videoItemParams3 = (VideoItemParams) qModel) != null && (c1318760kJT = videoItemParams3.mDataCenter) != null) {
            c1318760kJT.bl1(Boolean.valueOf(z4), "key_e_commerce_white_tag_show_or_hide");
        }
        if (z4) {
            return 0;
        }
        return 8;
    }
}
