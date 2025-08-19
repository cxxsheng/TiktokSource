package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.CommonServiceActionbarDelegate$fetchActionBarData$1;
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
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0urN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724180urN implements InterfaceC1720680ulj {
    public GetActionBarInfoResponse LIZ;
    public GetActionBarInfoResponse LIZIZ;
    public final Object LIZJ = new Object();
    public volatile boolean LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1720680ulj
    public final String getScene() {
        return "actionbar";
    }

    @Override // X.InterfaceC1720680ulj
    public final boolean LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1720680ulj
    public final boolean isValid() {
        return this.LJ;
    }

    @Override // X.InterfaceC1720680ulj
    public final int LIZIZ() {
        ActionbarConf actionbarConfLJJLIIIJLJLI;
        List<ActionbarButtonConf> listLIZJ;
        ActionbarConf actionbarConfLJJLIIIJLJLI2;
        List<ActionbarButtonConf> listLIZJ2;
        GetActionBarInfoResponse getActionBarInfoResponse = this.LIZ;
        if (getActionBarInfoResponse != null && getActionBarInfoResponse.LJJLIIIJLJLI() != null) {
            GetActionBarInfoResponse getActionBarInfoResponse2 = this.LIZ;
            if (getActionBarInfoResponse2 == null || (actionbarConfLJJLIIIJLJLI2 = getActionBarInfoResponse2.LJJLIIIJLJLI()) == null || (listLIZJ2 = actionbarConfLJJLIIIJLJLI2.LIZJ()) == null) {
                return 0;
            }
            return listLIZJ2.size();
        }
        GetActionBarInfoResponse getActionBarInfoResponse3 = this.LIZIZ;
        if (getActionBarInfoResponse3 == null || (actionbarConfLJJLIIIJLJLI = getActionBarInfoResponse3.LJJLIIIJLJLI()) == null || (listLIZJ = actionbarConfLJJLIIIJLJLI.LIZJ()) == null) {
            return 0;
        }
        return listLIZJ.size();
    }

    @Override // X.InterfaceC1720680ulj
    public final List LIZ(SessionInfo sessionInfo, List list) throws NumberFormatException {
        String uid;
        long j;
        String strLJIIL;
        LinkedHashMap linkedHashMap;
        List<ActionbarButtonConf> listLIZJ;
        ActionbarConf actionbarConfLJJLIIIJLJLI;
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
        this.LJ = false;
        List listLIZJ7 = null;
        if (list == null) {
            return null;
        }
        if (sessionInfo.isSingleChat()) {
            IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
            if (singleChatFromUser != null && !TextUtils.isEmpty(singleChatFromUser.getUid())) {
                uid = singleChatFromUser.getUid();
            } else {
                if (singleChatFromUser == null) {
                    IMLog.LIZJ("the user is null");
                    return null;
                }
                IMLog.LIZJ("the uid invalid");
                return null;
            }
        } else {
            uid = null;
        }
        if (list.size() != 1) {
            list.size();
            return list;
        }
        Integer numLJIILIIL = ((ActionbarButtonConf) list.get(0)).LJIILIIL();
        if (numLJIILIIL != null && numLJIILIIL.intValue() == 40) {
            if (C568800MCl.LJFF()) {
                IMLog.LIZJ("is in main thread ");
                list.size();
                return list;
            }
            this.LJ = true;
            if (uid != null) {
                j = Long.parseLong(uid);
            } else {
                j = -1;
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
            GetActionBarRequest getActionBarRequest = new GetActionBarRequest(1, j, null, 1, 0L, strLJIIL, linkedHashMap);
            GetActionBarInfoResponse getActionBarInfoResponse = this.LIZ;
            if (getActionBarInfoResponse != null && getActionBarInfoResponse.LJJLIIIJLJLI() != null) {
                GetActionBarInfoResponse getActionBarInfoResponse2 = this.LIZ;
                if (getActionBarInfoResponse2 != null && (actionbarConfLJJLIIIJLJLI10 = getActionBarInfoResponse2.LJJLIIIJLJLI()) != null && (listLIZJ6 = actionbarConfLJJLIIIJLJLI10.LIZJ()) != null) {
                    listLIZJ6.size();
                }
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
                    listLIZJ5.size();
                }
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
                IMLog.i("format acb use local acb");
                GetActionBarInfoResponse getActionBarInfoResponse7 = this.LIZ;
                if ((getActionBarInfoResponse7 == null || getActionBarInfoResponse7.LJJLIIIJLJLI() == null) && !this.LIZLLL) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CommonServiceActionbarDelegate$fetchActionBarData$1(this, getActionBarRequest, sessionInfo, null), 3, null);
                }
                ActionbarConf actionbarConfLJJLIIIJLJLI11 = getActionBarInfoResponseLJI.LJJLIIIJLJLI();
                if (actionbarConfLJJLIIIJLJLI11 != null && (listLIZJ4 = actionbarConfLJJLIIIJLJLI11.LIZJ()) != null) {
                    listLIZJ4.size();
                }
                ActionbarConf actionbarConfLJJLIIIJLJLI12 = getActionBarInfoResponseLJI.LJJLIIIJLJLI();
                if (actionbarConfLJJLIIIJLJLI12 == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI12.LIZJ();
            }
            if (this.LIZLLL) {
                synchronized (this.LIZJ) {
                    try {
                        this.LIZJ.wait(5000L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.com128", "becon1actbarsi", "java/lang/InterruptedException", ProfileManager.VERSION);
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
                    listLIZJ3.size();
                }
                GetActionBarInfoResponse getActionBarInfoResponse10 = this.LIZ;
                if (getActionBarInfoResponse10 == null || (actionbarConfLJJLIIIJLJLI4 = getActionBarInfoResponse10.LJJLIIIJLJLI()) == null) {
                    return null;
                }
                return actionbarConfLJJLIIIJLJLI4.LIZJ();
            }
            this.LIZLLL = true;
            try {
                try {
                    this.LIZ = ChatRoomApiUtil.LIZ.getActionBarCustomData(getActionBarRequest).get();
                    this.LIZLLL = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the response is ");
                    sb2.append(this.LIZ);
                    IMLog.i(StringBuilderCache.release(sb2));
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
                            listLIZJ2.size();
                        }
                        GetActionBarInfoResponse getActionBarInfoResponse14 = this.LIZ;
                        if (getActionBarInfoResponse14 != null && (actionbarConfLJJLIIIJLJLI2 = getActionBarInfoResponse14.LJJLIIIJLJLI()) != null) {
                            listLIZJ7 = actionbarConfLJJLIIIJLJLI2.LIZJ();
                        }
                    } else {
                        list.size();
                        listLIZJ7 = list;
                    }
                    synchronized (this.LIZJ) {
                        this.LIZJ.notify();
                    }
                    return listLIZJ7;
                } catch (Throwable th) {
                    synchronized (this.LIZJ) {
                        this.LIZJ.notify();
                        throw th;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.com128", "becon1actbarsi", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 12);
                synchronized (this.LIZJ) {
                    this.LIZJ.notify();
                    return null;
                }
            }
        }
        list.size();
        return list;
    }
}
