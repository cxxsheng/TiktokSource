package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.abtest.ImEnterPriseGuestActionBarExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.ActionBarServiceRoleIdWhiteList;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.ActionbarServiceImDelegate$fetchActionBarData$1;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarRequest;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0urM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724170urM implements InterfaceC1720680ulj {
    public static final /* synthetic */ int LJFF = 0;
    public GetActionBarInfoResponse LIZ;
    public GetActionBarInfoResponse LIZIZ;
    public final Object LIZJ = new Object();
    public int LIZLLL;
    public volatile boolean LJ;

    @Override // X.InterfaceC1720680ulj
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1720680ulj
    public final String getScene() {
        return "service_im_action_bar";
    }

    @Override // X.InterfaceC1720680ulj
    public final boolean isValid() {
        return true;
    }

    @Override // X.InterfaceC1720680ulj
    public final int LIZIZ() {
        ActionbarConf actionbarConfLJJLIIIJLJLI;
        List<ActionbarButtonConf> listLIZJ;
        ActionbarConf actionbarConfLJJLIIIJLJLI2;
        List<ActionbarButtonConf> listLIZJ2;
        if (ABServiceAcbSceneUnify.LIZ()) {
            return this.LIZLLL;
        }
        GetActionBarInfoResponse getActionBarInfoResponse = this.LIZ;
        if (getActionBarInfoResponse != null && getActionBarInfoResponse.LJJLIIIJLJLI() != null) {
            GetActionBarInfoResponse getActionBarInfoResponse2 = this.LIZ;
            if (getActionBarInfoResponse2 != null && (actionbarConfLJJLIIIJLJLI2 = getActionBarInfoResponse2.LJJLIIIJLJLI()) != null && (listLIZJ2 = actionbarConfLJJLIIIJLJLI2.LIZJ()) != null) {
                return listLIZJ2.size();
            }
            return 0;
        }
        GetActionBarInfoResponse getActionBarInfoResponse3 = this.LIZIZ;
        if (getActionBarInfoResponse3 != null && (actionbarConfLJJLIIIJLJLI = getActionBarInfoResponse3.LJJLIIIJLJLI()) != null && (listLIZJ = actionbarConfLJJLIIIJLJLI.LIZJ()) != null) {
            return listLIZJ.size();
        }
        return 0;
    }

    public static boolean LIZLLL(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                ActionBarServiceRoleIdWhiteList.LIZ.getClass();
                if (((HashSet) ActionBarServiceRoleIdWhiteList.LIZJ.getValue()).contains(String.valueOf(jLongValue))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1720680ulj
    public final List LIZ(SessionInfo sessionInfo, List list) throws NumberFormatException {
        String uid;
        long j;
        int i;
        long j2;
        String strLJIIL;
        LinkedHashMap linkedHashMap;
        List<ActionbarButtonConf> listLIZJ;
        ActionbarConf actionbarConfLJJLIIIJLJLI;
        int size;
        ActionbarConf actionbarConfLJJLIIIJLJLI2;
        ActionbarConf actionbarConfLJJLIIIJLJLI3;
        List<ActionbarButtonConf> listLIZJ2;
        ActionbarConf actionbarConfLJJLIIIJLJLI4;
        ActionbarConf actionbarConfLJJLIIIJLJLI5;
        List<ActionbarButtonConf> listLIZJ3;
        List<ActionbarButtonConf> listLIZJ4;
        ActionbarConf actionbarConfLJJLIIIJLJLI6;
        ActionbarConf actionbarConfLJJLIIIJLJLI7;
        ActionbarConf actionbarConfLJJLIIIJLJLI8;
        List<ActionbarButtonConf> listLIZJ5;
        ActionbarConf actionbarConfLJJLIIIJLJLI9;
        ActionbarConf actionbarConfLJJLIIIJLJLI10;
        List<ActionbarButtonConf> listLIZJ6;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (list == null) {
            return list;
        }
        if (!ImEnterPriseGuestActionBarExp.LIZ()) {
            this.LIZLLL = list.size();
            return list;
        }
        if (list.size() != 1) {
            this.LIZLLL = list.size();
            return list;
        }
        int size2 = 0;
        Integer numLJIILIIL = ((ActionbarButtonConf) list.get(0)).LJIILIIL();
        List listLIZJ7 = null;
        if (sessionInfo.isSingleChat()) {
            IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
            if (singleChatFromUser != null && !TextUtils.isEmpty(singleChatFromUser.getUid())) {
                uid = singleChatFromUser.getUid();
            } else {
                if (singleChatFromUser == null) {
                    IMLog.LIZJ("the user is null");
                } else {
                    IMLog.LIZJ("the uid invalid");
                }
                this.LIZLLL = list.size();
                return list;
            }
        } else {
            uid = null;
        }
        if (C568800MCl.LJFF()) {
            IMLog.LIZJ("is in main thread ");
            this.LIZLLL = list.size();
            return list;
        }
        if (numLJIILIIL != null && numLJIILIIL.intValue() == 27) {
            Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("im_enterprise_actionBar_quick_reply", String.valueOf(ImEnterPriseGuestActionBarExp.LIZIZ())));
            if (uid != null) {
                j = Long.parseLong(uid);
            } else {
                j = -1;
            }
            if (sessionInfo.isGroupChat()) {
                i = 2;
            } else {
                i = 1;
            }
            if (sessionInfo.isGroupChat()) {
                j2 = Long.parseLong(sessionInfo.getConversationId());
            } else {
                j2 = 0;
            }
            ActionbarButtonConf actionbarButtonConf = (ActionbarButtonConf) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (actionbarButtonConf != null) {
                strLJIIL = actionbarButtonConf.LJIIL();
            } else {
                strLJIIL = null;
            }
            if (sessionInfo instanceof SingleSessionInfo) {
                linkedHashMap = new LinkedHashMap();
                SingleSessionInfo singleSessionInfo = (SingleSessionInfo) sessionInfo;
                C1724780usL.LIZIZ(linkedHashMap, singleSessionInfo, singleSessionInfo.getSingleChatFromUser(), true, false);
                C1724780usL.LIZ(linkedHashMap, singleSessionInfo, 2);
            } else {
                linkedHashMap = null;
            }
            GetActionBarRequest getActionBarRequest = new GetActionBarRequest(1, j, mapMapOf, i, j2, strLJIIL, linkedHashMap);
            GetActionBarInfoResponse getActionBarInfoResponse = this.LIZ;
            if (getActionBarInfoResponse != null && getActionBarInfoResponse.LJJLIIIJLJLI() != null) {
                GetActionBarInfoResponse getActionBarInfoResponse2 = this.LIZ;
                if (getActionBarInfoResponse2 != null && (actionbarConfLJJLIIIJLJLI10 = getActionBarInfoResponse2.LJJLIIIJLJLI()) != null && (listLIZJ6 = actionbarConfLJJLIIIJLJLI10.LIZJ()) != null) {
                    size2 = listLIZJ6.size();
                }
                this.LIZLLL = size2;
                GetActionBarInfoResponse getActionBarInfoResponse3 = this.LIZ;
                if (getActionBarInfoResponse3 == null || (actionbarConfLJJLIIIJLJLI9 = getActionBarInfoResponse3.LJJLIIIJLJLI()) == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI9.LIZJ();
            }
            GetActionBarInfoResponse getActionBarInfoResponse4 = this.LIZIZ;
            if (getActionBarInfoResponse4 != null && getActionBarInfoResponse4.LJJLIIIJLJLI() != null) {
                GetActionBarInfoResponse getActionBarInfoResponse5 = this.LIZIZ;
                if (getActionBarInfoResponse5 != null && (actionbarConfLJJLIIIJLJLI8 = getActionBarInfoResponse5.LJJLIIIJLJLI()) != null && (listLIZJ5 = actionbarConfLJJLIIIJLJLI8.LIZJ()) != null) {
                    size2 = listLIZJ5.size();
                }
                this.LIZLLL = size2;
                GetActionBarInfoResponse getActionBarInfoResponse6 = this.LIZIZ;
                if (getActionBarInfoResponse6 == null || (actionbarConfLJJLIIIJLJLI7 = getActionBarInfoResponse6.LJJLIIIJLJLI()) == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI7.LIZJ();
            }
            GetActionBarInfoResponse getActionBarInfoResponseLJI = C1729860v0X.LJI(ConfType.SERVICE_ACB.getType(), sessionInfo.getConversationId());
            if (getActionBarInfoResponseLJI != null && (actionbarConfLJJLIIIJLJLI6 = getActionBarInfoResponseLJI.LJJLIIIJLJLI()) != null) {
                listLIZJ = actionbarConfLJJLIIIJLJLI6.LIZJ();
            } else {
                listLIZJ = null;
            }
            if (listLIZJ != null) {
                this.LIZIZ = getActionBarInfoResponseLJI;
                IMLog.i("service acb use local acb");
                GetActionBarInfoResponse getActionBarInfoResponse7 = this.LIZ;
                if ((getActionBarInfoResponse7 == null || getActionBarInfoResponse7.LJJLIIIJLJLI() == null) && !this.LJ) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ActionbarServiceImDelegate$fetchActionBarData$1(this, getActionBarRequest, sessionInfo, null), 3, null);
                }
                ActionbarConf actionbarConfLJJLIIIJLJLI11 = getActionBarInfoResponseLJI.LJJLIIIJLJLI();
                if (actionbarConfLJJLIIIJLJLI11 != null && (listLIZJ4 = actionbarConfLJJLIIIJLJLI11.LIZJ()) != null) {
                    size2 = listLIZJ4.size();
                }
                this.LIZLLL = size2;
                ActionbarConf actionbarConfLJJLIIIJLJLI12 = getActionBarInfoResponseLJI.LJJLIIIJLJLI();
                if (actionbarConfLJJLIIIJLJLI12 == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI12.LIZJ();
            }
            if (this.LJ) {
                synchronized (this.LIZJ) {
                    try {
                        this.LIZJ.wait(5000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.act34", "becon1actbarsi", "java/lang/InterruptedException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the exception is ");
                        sb.append(e);
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                    }
                }
            }
            GetActionBarInfoResponse getActionBarInfoResponse8 = this.LIZ;
            if (getActionBarInfoResponse8 != null && getActionBarInfoResponse8.LJJLIIIJLJLI() != null) {
                GetActionBarInfoResponse getActionBarInfoResponse9 = this.LIZ;
                if (getActionBarInfoResponse9 != null && (actionbarConfLJJLIIIJLJLI5 = getActionBarInfoResponse9.LJJLIIIJLJLI()) != null && (listLIZJ3 = actionbarConfLJJLIIIJLJLI5.LIZJ()) != null) {
                    size2 = listLIZJ3.size();
                }
                this.LIZLLL = size2;
                GetActionBarInfoResponse getActionBarInfoResponse10 = this.LIZ;
                if (getActionBarInfoResponse10 == null || (actionbarConfLJJLIIIJLJLI4 = getActionBarInfoResponse10.LJJLIIIJLJLI()) == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI4.LIZJ();
            }
            this.LJ = true;
            try {
                try {
                    this.LIZ = ChatRoomApiUtil.LIZ.getActionBarCustomData(getActionBarRequest).get();
                    this.LJ = false;
                    IMLog.i("the response is " + this.LIZ);
                    GetActionBarInfoResponse getActionBarInfoResponse11 = this.LIZ;
                    String conversationId = sessionInfo.getConversationId();
                    if (getActionBarInfoResponse11 != null) {
                        getActionBarInfoResponse11.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
                    }
                    C1729860v0X.LJIIIIZZ(getActionBarInfoResponse11, conversationId, ConfType.SERVICE_ACB.getType());
                    GetActionBarInfoResponse getActionBarInfoResponse12 = this.LIZ;
                    if (getActionBarInfoResponse12 != null) {
                        actionbarConfLJJLIIIJLJLI = getActionBarInfoResponse12.LJJLIIIJLJLI();
                    } else {
                        actionbarConfLJJLIIIJLJLI = null;
                    }
                    if (actionbarConfLJJLIIIJLJLI != null) {
                        GetActionBarInfoResponse getActionBarInfoResponse13 = this.LIZ;
                        if (getActionBarInfoResponse13 != null && (actionbarConfLJJLIIIJLJLI3 = getActionBarInfoResponse13.LJJLIIIJLJLI()) != null && (listLIZJ2 = actionbarConfLJJLIIIJLJLI3.LIZJ()) != null) {
                            size = listLIZJ2.size();
                        } else {
                            size = 0;
                        }
                        this.LIZLLL = size;
                        GetActionBarInfoResponse getActionBarInfoResponse14 = this.LIZ;
                        if (getActionBarInfoResponse14 != null && (actionbarConfLJJLIIIJLJLI2 = getActionBarInfoResponse14.LJJLIIIJLJLI()) != null) {
                            listLIZJ7 = actionbarConfLJJLIIIJLJLI2.LIZJ();
                        }
                    } else {
                        this.LIZLLL = list.size();
                        listLIZJ7 = list;
                    }
                    synchronized (this.LIZJ) {
                        this.LIZJ.notify();
                    }
                    return listLIZJ7;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.act34", "becon1actbarsi", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e2, false, false, 12);
                    synchronized (this.LIZJ) {
                        this.LIZJ.notify();
                        return list;
                    }
                }
            } catch (Throwable th) {
                synchronized (this.LIZJ) {
                    this.LIZJ.notify();
                    throw th;
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the type is ");
        sb2.append(numLJIILIIL);
        sb2.append(' ');
        IMLog.LIZJ(StringBuilderCache.release(sb2));
        this.LIZLLL = list.size();
        return list;
    }
}
