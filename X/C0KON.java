package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0KON, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KON {
    public static void LIZIZ(C0KOM c0kom, ChatRelation chatRelation) {
        Intrinsics.checkNotNullParameter(chatRelation, "chatRelation");
        try {
            c0kom.LJIIL(C1855840yHj.LIZIZ(chatRelation));
            String relationId = chatRelation.getRelationId();
            if (relationId != null) {
                c0kom.LJ(relationId);
            }
            List<RelationIdentity> identityList = chatRelation.getIdentityList();
            if (identityList != null) {
                for (RelationIdentity relationIdentity : identityList) {
                    String relationId2 = chatRelation.getRelationId();
                    if (relationId2 == null) {
                        relationId2 = "";
                    }
                    c0kom.LIZ(C1856000yHz.LIZ(relationIdentity, relationId2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.db.ii", "ucha3rel1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("updateChatRelation fail: ", e.getMessage()));
        }
    }

    public static List<ChatRelation> LIZ(C0KOM c0kom, int i) {
        try {
            List<C1855900yHp> listLIZLLL = c0kom.LIZLLL();
            List<C1856020yI1> listLIZJ = c0kom.LIZJ();
            ArrayList arrayList = new ArrayList();
            for (C1855900yHp c1855900yHp : listLIZLLL) {
                ChatRelation chatRelationLIZ = C1855840yHj.LIZ(c1855900yHp);
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            arrayList.add(chatRelationLIZ);
                        }
                    } else if (!chatRelationLIZ.isGroupChat()) {
                        arrayList.add(chatRelationLIZ);
                    }
                } else if (chatRelationLIZ.isGroupChat()) {
                    arrayList.add(chatRelationLIZ);
                }
                List<RelationIdentity> identityList = chatRelationLIZ.getIdentityList();
                if (!TypeIntrinsics.isMutableList(identityList)) {
                    identityList = null;
                }
                Iterator<C1856020yI1> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    C1856020yI1 next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, c1855900yHp.LIZIZ)) {
                        if (identityList != null) {
                            identityList.add(C1856000yHz.LIZIZ(next));
                        }
                        it.remove();
                    }
                }
            }
            if (listLIZJ.size() > 0) {
                IMLog.e("IChatRelationDao", "queryAllRelations but allIdentities is not empty, deletesize=" + listLIZJ.size());
                c0kom.LJFF(listLIZJ);
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.db.ii", "qalrel9", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("queryAllRelations fail: " + e.getMessage());
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
