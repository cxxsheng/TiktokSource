package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImSharePanelRemoveWechat;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeMoreContact;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeWeChatContact;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082520eAR {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(C1082370eAC c1082370eAC, Aweme aweme, int i) {
        if (!((Boolean) AbImSharePanelRemoveWechat.LIZ.getValue()).booleanValue()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getRelation().LJI()) {
                if ((!platformAbility.getShare().isAwemeSharePackage(c1082370eAC.LIZLLL) || platformAbility.getRelation().LJIIIZ(aweme)) && C1847910y4w.LIZ("getAddWechatFriendInsertIndex") <= 5 && c1082370eAC.LJFF && !AbImShareCandidateReduceExp.LIZ().LIZ()) {
                    return Math.min(platformAbility.getRelation().LJJJJJL(true), i);
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public static void LIZ(C1082370eAC c1082370eAC, String str, Function1 function1, Aweme aweme, String str2, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMContact iMContact = (IMContact) obj;
            if (!(iMContact instanceof IMUser) || !Intrinsics.areEqual(((IMUser) iMContact).getUid(), str2)) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContacts size ");
        sb.append(mutableList.size());
        CrashlyticsWrapper.log("afterLoadShareUsers", StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add wechat: getAddWechatFriendInsertIndex=");
        sb2.append(LIZIZ(c1082370eAC, aweme, 0));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (mutableList.isEmpty() && LIZIZ(c1082370eAC, aweme, 0) < 0) {
            C1754270vdu.LJFF().LJIIJJI("no_user");
            function1.invoke(new ArrayList());
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Share panel SocialDataPresenter isPanelB ");
        sb3.append(PlatformAbility.LIZIZ.getShare().isDialogB());
        sb3.append(" blackUid ");
        sb3.append(str2);
        sb3.append(' ');
        IMLog.i(StringBuilderCache.release(sb3));
        C1849720y7r.LIZ.LIZ("SocialDataPresenter", mutableList);
        int iLIZIZ = LIZIZ(c1082370eAC, aweme, mutableList.size());
        if (iLIZIZ >= 0 && iLIZIZ <= mutableList.size()) {
            mutableList.add(iLIZIZ, new IMShareFakeWeChatContact());
        }
        if (c1082370eAC.LJJ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("add fake from ");
            sb4.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
            mutableList.add(new IMShareFakeMoreContact());
        }
        function1.invoke(mutableList);
    }
}
