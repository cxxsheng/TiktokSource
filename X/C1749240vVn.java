package X;

import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.DisplayTagSettingSource;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagManager;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagRequestParams;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749240vVn extends AbstractC1712730uYu {
    public static final C1749240vVn LIZIZ = new C1749240vVn();
    public static final Map<String, Map<String, Map<String, UserTagModel>>> LIZJ = new LinkedHashMap();
    public static final HashSet<String> LIZLLL = new HashSet<>();

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ConvCellSmartPredictConfig.LIZIZ();
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIIZ(p.getChatType(), p.getSessionId());
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIIZ(sessionInfo.getChatType(), sessionInfo.getConversationId());
    }

    @Override // X.AbstractC1712730uYu
    public final void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        super.LJI(i, cid);
        LIZJ.remove(cid);
        LIZLLL.remove(cid);
    }

    public final void LJIIIZ(int i, final String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (str != null && ConversationExtKt.LLJLLIL(conversationLJII) && ConversationExtKt.LJJIJIL(conversationLJII, SetsKt__SetsKt.hashSetOf(DisplayTagSettingSource.SETTING, DisplayTagSettingSource.DEFAULT, DisplayTagSettingSource.EXPIRE_DEFAULT)).isTagSwitchOpen()) {
            LIZLLL.add(str);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = GroupMemberTagManager.LIZ;
            C1749290vVs c1749290vVs = new C1749290vVs();
            c1749290vVs.LIZJ(GroupMemberTagRequestParams.Type.DB);
            c1749290vVs.LIZ(str);
            c1749290vVs.LIZIZ(GroupMemberTagRequestParams.ResultType.TAG_INFO);
            c1749290vVs.LIZ.LJIIJ = false;
            InterfaceC375780EhZ interfaceC375780EhZ = new InterfaceC375780EhZ() { // from class: X.0vVt
                @Override // X.InterfaceC375780EhZ
                public final void LIZ(C375840Ehf result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (C1749240vVn.LIZLLL.contains(str)) {
                        Map<String, Map<String, UserTagModel>> map = result.LIZIZ;
                        String str2 = str;
                        C1749240vVn.LIZIZ.getClass();
                        C1749240vVn.LIZJ.put(str2, map);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupMemberTagPreloader preload cost:");
                    sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            };
            GroupMemberTagRequestParams groupMemberTagRequestParams = c1749290vVs.LIZ;
            groupMemberTagRequestParams.LJIIIZ = interfaceC375780EhZ;
            GroupMemberTagManager.LIZ(groupMemberTagRequestParams);
        }
    }
}
