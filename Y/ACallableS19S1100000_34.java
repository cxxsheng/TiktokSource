package Y;

import X.C0HQ7;
import X.C1292670jdO;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1715530udQ;
import X.C1715560udT;
import X.C1715600udX;
import X.C1715640udb;
import X.C1719980ukb;
import X.C1720070ukk;
import X.C1720080ukl;
import X.C1721670unK;
import X.C1730100v0v;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1741500vJJ;
import X.C1742360vKh;
import X.C1743060vLp;
import X.C1743230vM6;
import X.C1743240vM7;
import X.C1744370vNw;
import X.C1744710vOU;
import X.C1744910vOo;
import X.C1745420vPd;
import X.C1748320vUJ;
import X.C1748330vUK;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C527190KfC;
import X.C539450Kyy;
import X.InterfaceC558330LoK;
import X.InterfaceC559030LpS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.experiment.AIEmojiSetting;
import com.ss.android.ugc.aweme.emoji.store.EmojiShopApi;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.abtest.EmojiSizeSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger.StrongDangerTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupMemberServiceLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.AcbMonitorSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.ThreadSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACallableS19S1100000_34 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        ((C1741500vJJ) aCallableS19S1100000_34.l1).LIZJ();
        C1743060vLp c1743060vLp = C1743060vLp.LIZ;
        return C1743060vLp.LJ(aCallableS19S1100000_34.s0);
    }

    public static final Object call$5(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        StrongDangerTopBarLogic strongDangerTopBarLogic = (StrongDangerTopBarLogic) aCallableS19S1100000_34.l1;
        return strongDangerTopBarLogic.getSpContent(aCallableS19S1100000_34.s0, strongDangerTopBarLogic.conversationId);
    }

    public static final Object call$2(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        ((C1741500vJJ) aCallableS19S1100000_34.l1).LIZJ();
        C1743060vLp c1743060vLp = C1743060vLp.LIZ;
        String str = aCallableS19S1100000_34.s0;
        Intrinsics.checkNotNull(str);
        return C1743060vLp.LJ(str);
    }

    public static final Object call$14(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        C1715640udb c1715640udb = (C1715640udb) aCallableS19S1100000_34.l1;
        C1715560udT c1715560udT = c1715640udb.LIZ;
        C1715530udQ c1715530udQ = c1715640udb.LIZIZ;
        C1715600udX c1715600udX = c1715640udb.LIZJ;
        c1715560udT.LIZ();
        c1715530udQ.LIZ();
        c1715600udX.getClass();
        ImTask.callInBackground("PreloadTaskMonitor_reportResult", new ACallableS421S0100000_34(c1715600udX, 61));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expire ");
        sb.append(aCallableS19S1100000_34.s0);
        IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        String str;
        String str2 = aCallableS19S1100000_34.s0;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (((SessionInfo) aCallableS19S1100000_34.l1).isGroupChat()) {
            str = "group_chat";
        } else {
            str = "private_chat";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", str);
        SessionInfo sessionInfo = (SessionInfo) aCallableS19S1100000_34.l1;
        if (sessionInfo.isSingleChat()) {
            c1849320y7D.LJJIFFI("to_user_id", sessionInfo.getSingleChatFromUserId());
        }
        C1866710yZG.LJFF(str2, c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        SessionInfo sessionInfo = ((GroupMemberServiceLogic) aCallableS19S1100000_34.l1).c;
        if (sessionInfo instanceof GroupSessionInfo) {
            Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
            return Boolean.valueOf(((GroupSessionInfo) sessionInfo).onMemberCacheUpdate(aCallableS19S1100000_34.s0));
        }
        if (sessionInfo instanceof ThreadSessionInfo) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static final Object call$8(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        return C1754270vdu.LIZIZ().LJJJJLL("light_interaction_skylight", new C1730100v0v(null, null, aCallableS19S1100000_34.s0, null, (Boolean) aCallableS19S1100000_34.l1, "message_tab_skylight", null, null, null, null, null, null, null, null, false, 65451));
    }

    public static final Object call$9(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        try {
            return CreatorFansGroupApi.CC.getAPI().changeSelfFansGroupShowStatus(((List) aCallableS19S1100000_34.l1).toString(), aCallableS19S1100000_34.s0).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ImApiUtil$5", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw C1292670jdO.LIZ(e);
        }
    }

    public static final Object call$0(ACallableS19S1100000_34 aCallableS19S1100000_34) throws ExecutionException, InterruptedException {
        C1741500vJJ c1741500vJJ = ((C1743240vM7) aCallableS19S1100000_34.l1).LJI;
        if (c1741500vJJ != null) {
            c1741500vJJ.LIZJ();
        }
        ResourcesListAggregationResponse resourcesListAggregationResponse = null;
        try {
            resourcesListAggregationResponse = EmojiApiUtil.LIZIZ.getCloneXEmojiList("AVATAR", C1742360vKh.LIZJ(new C1748330vUK(0, 50, ((C1743240vM7) aCallableS19S1100000_34.l1).LJ, aCallableS19S1100000_34.s0, 1, 0)), null).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.clo4.fet.CloneXNetFetcher$internalFetch$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
        }
        C1741500vJJ c1741500vJJ2 = ((C1743240vM7) aCallableS19S1100000_34.l1).LJI;
        if (c1741500vJJ2 != null) {
            c1741500vJJ2.LIZ();
        }
        return resourcesListAggregationResponse;
    }

    public static final Object call$1(ACallableS19S1100000_34 aCallableS19S1100000_34) throws ExecutionException, InterruptedException {
        C1741500vJJ c1741500vJJ = ((C1743230vM6) aCallableS19S1100000_34.l1).LJII;
        if (c1741500vJJ != null) {
            c1741500vJJ.LIZJ();
        }
        ResourcesListAggregationResponse resourcesListAggregationResponse = null;
        try {
            EmojiShopApi emojiShopApi = EmojiApiUtil.LIZIZ;
            C1743230vM6 c1743230vM6 = (C1743230vM6) aCallableS19S1100000_34.l1;
            resourcesListAggregationResponse = emojiShopApi.getCloneXEmojiList("AVATAR_DUAL", null, C1742360vKh.LIZJ(new C1748320vUJ(0, 50, c1743230vM6.LJFF, aCallableS19S1100000_34.s0, c1743230vM6.LIZJ, 0))).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.clo4.fet.MultipleCloneXNetFetcher$internalFetch$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
        }
        C1741500vJJ c1741500vJJ2 = ((C1743230vM6) aCallableS19S1100000_34.l1).LJII;
        if (c1741500vJJ2 != null) {
            c1741500vJJ2.LIZ();
        }
        return resourcesListAggregationResponse;
    }

    public static final Object call$10(ACallableS19S1100000_34 aCallableS19S1100000_34) throws NoSuchAlgorithmException {
        String strLJIIL = C1745420vPd.LJIIL(aCallableS19S1100000_34.s0, true);
        if (C1745420vPd.LIZLLL(AIEmojiSetting.LIZ().LJIILL(), AIEmojiSetting.LIZ().LJIILL(), aCallableS19S1100000_34.s0, strLJIIL) == 2) {
            ((BehaviorSubject) aCallableS19S1100000_34.l1).onError(new IllegalStateException("compress error"));
        } else {
            final BehaviorSubject behaviorSubject = (BehaviorSubject) aCallableS19S1100000_34.l1;
            UploadManager.LIZJ().LJI(strLJIIL, 0, 1, new InterfaceC558330LoK() { // from class: X.0vC6
                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon) {
                    BehaviorSubject<String> behaviorSubject2 = behaviorSubject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError,errorInfo:");
                    sb.append(c558620Lon);
                    behaviorSubject2.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                }

                @Override // X.InterfaceC558330LoK
                public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                    if (urlModel != null) {
                        String uri = urlModel.getUri();
                        String str2 = "";
                        if (uri == null) {
                            uri = "";
                        }
                        if (uri.length() > 0) {
                            BehaviorSubject<String> behaviorSubject2 = behaviorSubject;
                            String uri2 = urlModel.getUri();
                            if (uri2 != null) {
                                str2 = uri2;
                            }
                            behaviorSubject2.onNext(str2);
                            behaviorSubject2.onComplete();
                            return;
                        }
                    }
                    behaviorSubject.onError(new IllegalStateException("on send photo Complete but no data"));
                }
            }, "", true, false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS19S1100000_34 aCallableS19S1100000_34) throws NoSuchAlgorithmException {
        String strLJIIL = C1745420vPd.LJIIL(aCallableS19S1100000_34.s0, true);
        if (C1745420vPd.LIZLLL(300, 533, aCallableS19S1100000_34.s0, strLJIIL) == 2) {
            ((BehaviorSubject) aCallableS19S1100000_34.l1).onError(new IllegalStateException("compress error"));
        } else {
            C1744370vNw c1744370vNwLJII = C1744370vNw.LJII();
            final BehaviorSubject behaviorSubject = (BehaviorSubject) aCallableS19S1100000_34.l1;
            InterfaceC558330LoK interfaceC558330LoK = new InterfaceC558330LoK() { // from class: X.0vC7
                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon) {
                    BehaviorSubject<String> behaviorSubject2 = behaviorSubject;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError,errorInfo:");
                    sb.append(c558620Lon);
                    behaviorSubject2.onError(new IllegalStateException(StringBuilderCache.release(sb)));
                }

                @Override // X.InterfaceC558330LoK
                public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                    if (urlModel != null) {
                        String uri = urlModel.getUri();
                        String str2 = "";
                        if (uri == null) {
                            uri = "";
                        }
                        if (uri.length() > 0) {
                            BehaviorSubject<String> behaviorSubject2 = behaviorSubject;
                            String uri2 = urlModel.getUri();
                            if (uri2 != null) {
                                str2 = uri2;
                            }
                            behaviorSubject2.onNext(str2);
                            behaviorSubject2.onComplete();
                            return;
                        }
                    }
                    behaviorSubject.onError(new IllegalStateException("on send photo Complete but no data"));
                }
            };
            c1744370vNwLJII.getClass();
            C1744710vOU c1744710vOU = new C1744710vOU();
            c1744710vOU.h = strLJIIL;
            c1744710vOU.LJIL(interfaceC558330LoK);
            c1744710vOU.e = System.currentTimeMillis();
            c1744370vNwLJII.LIZ(c1744710vOU);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        for (Message message : (List) aCallableS19S1100000_34.l1) {
            if (C1736770vBg.LJIIJ(message)) {
                Map<String, C1705260uMr> map = C1705250uMq.LIZ;
                C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZ(aCallableS19S1100000_34.s0);
                if (!c1705260uMrLIZ.LIZJ.contains(Long.valueOf(message.getMsgId())) && (!C539450Kyy.LIZLLL(message) || !C539450Kyy.LIZJ(message))) {
                    if (message.getMsgId() != 0) {
                        c1705260uMrLIZ.LIZJ.add(Long.valueOf(message.getMsgId()));
                    }
                    c1705260uMrLIZ.LJFF.add(message);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        C1744910vOo c1744910vOo = new C1744910vOo();
        File file = new File(aCallableS19S1100000_34.s0);
        if (!FileUtils.isGif(file) && !C0HQ7.LIZ(file)) {
            String str = aCallableS19S1100000_34.s0;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String strLJ = C527190KfC.LJ(str);
            if (strLJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCompressFileName is null, photoParam.path=");
                sb.append(aCallableS19S1100000_34.s0);
                IMLog.e("EmojiUploadHelperV2", StringBuilderCache.release(sb));
                c1744910vOo.LIZ = aCallableS19S1100000_34.s0;
                return c1744910vOo;
            }
            String str3 = aCallableS19S1100000_34.s0;
            if (str3 != null) {
                str2 = str3;
            }
            if (C527190KfC.LIZIZ(str2, strLJ) == 2) {
                if (((File) aCallableS19S1100000_34.l1).length() > EmojiSizeSettings.LIZ()) {
                    c1744910vOo.LIZJ = -4L;
                    c1744910vOo.LIZIZ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113eb1);
                } else {
                    c1744910vOo.LIZ = aCallableS19S1100000_34.s0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadImageAsync checkUploadEmoji-1 fail,compresspath=");
                sb2.append(strLJ);
                sb2.append(",file.len=");
                sb2.append(((File) aCallableS19S1100000_34.l1).length());
                IMLog.e("EmojiUploadHelperV2", StringBuilderCache.release(sb2));
                return c1744910vOo;
            }
            c1744910vOo.LIZ = strLJ;
            return c1744910vOo;
        }
        c1744910vOo.LIZ = aCallableS19S1100000_34.s0;
        return c1744910vOo;
    }

    public static final Object call$3(ACallableS19S1100000_34 aCallableS19S1100000_34) {
        Boolean bool;
        Boolean bool2;
        List arrayList;
        Map map = (Map) AcbMonitorSetting.LIZIZ.getValue();
        if (map != null && (bool2 = (Boolean) map.get("acb_leave_chat_diff")) != null && bool2.booleanValue() && C1720080ukl.LIZ(1.0f)) {
            List<C1721670unK> listLIZJ = C1719980ukb.LIZ.LIZJ((InputPanelParams) aCallableS19S1100000_34.l1, new C1720070ukk(true, false, false, 14));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C1721670unK) it.next()).LIZLLL);
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (mutableList == null) {
                mutableList = new ArrayList();
            }
            List<String> list = C1720080ukl.LIZ.get(aCallableS19S1100000_34.s0);
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList();
            }
            String strLIZJ = ((InputPanelParams) aCallableS19S1100000_34.l1).LIZJ();
            ActionbarConf actionbarConfLIZLLL = C1720080ukl.LIZLLL(aCallableS19S1100000_34.s0);
            String configName = null;
            if (actionbarConfLIZLLL != null) {
                configName = actionbarConfLIZLLL.getConfigName();
            }
            C1720080ukl.LJ(strLIZJ, "leave_chat", configName, C1720080ukl.LIZJ((C1721670unK) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, 0)), arrayList, aCallableS19S1100000_34.s0, mutableList);
        }
        C1720080ukl.LIZ.remove(aCallableS19S1100000_34.s0);
        Map map2 = (Map) AcbMonitorSetting.LIZIZ.getValue();
        if (map2 != null && (bool = (Boolean) map2.get("acb_total_time")) != null && bool.booleanValue()) {
            C1720080ukl.LIZIZ.remove(aCallableS19S1100000_34.s0);
        }
        return Unit.INSTANCE;
    }

    public ACallableS19S1100000_34(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
