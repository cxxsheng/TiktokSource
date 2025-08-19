package X;

import Y.AOSubscribeS777S0100000_34;
import Y.AObjectS128S0000000_36;
import Y.ARunnableS161S0000000_36;
import Y.ARunnableS372S0100000_36;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.FoldGroupBox;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.cache.LIRSCache;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.abtest.ImFetchGroupMemberSyncSetting;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.StrangerEntranceSolidifyExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.FoldManager;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserPreloader$preloadSingleChatUsers$1;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty;
import com.ss.android.ugc.aweme.im.sdk.module.session.like.DmFlavorHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.StrangerBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.sdk.setting.ImFetchUserCheckUidFixSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchManager;
import com.ss.android.ugc.aweme.im.service.experiment.MessageTabPerfKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0yOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859830yOA implements InterfaceC1865550yXO, InterfaceC20409714mq, InterfaceC20442114s4 {
    public static volatile C1859830yOA s;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f3836t;
    public boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public final Map<String, AbstractC1859050yMu> f;
    public final C1714830ucI g;
    public final HandlerC470210IPg j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f3837m;
    public final C1754330ve0 n;
    public final InterfaceC1715060ucf o;
    public final C1858810yMW p;
    public final C1858800yMV q;
    public volatile String r;
    public volatile int a = -1;
    public final FoldManager h = new FoldManager();
    public final WorkBenchManager i = new WorkBenchManager();

    @Override // X.InterfaceC20442114s4
    public final void LIZ() {
        C1859880yOF.LIZLLL(null, "SessionListManager_onRemoveBox");
    }

    public final C1859870yOE LJI() {
        FoldManager foldManager = this.h;
        if (foldManager.LJ) {
            return foldManager.LIZLLL;
        }
        return null;
    }

    public static boolean LJ() {
        C1730050v0q.LIZ().getClass();
        return SDKManager.o.getIIMSdkEnvService().isPagination();
    }

    public static C1859830yOA LJIIIIZZ() {
        if (s == null) {
            synchronized (C1859830yOA.class) {
                if (s == null) {
                    s = new C1859830yOA();
                }
            }
        }
        return s;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ve0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yMW] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yMV] */
    public C1859830yOA() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0IPg
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SessionListManager_<init>_mMainThreadHandler");
        this.j = (HandlerC470210IPg) transmitHandler;
        this.k = false;
        this.l = Long.MAX_VALUE;
        this.f3837m = false;
        this.n = new InterfaceC1710080uUd() { // from class: X.0ve0
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLeaveConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
                IConversationObserver.CC.$default$onLoadMember2(this, str, list);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onCreateConversation(Conversation conversation) {
                TraceLog traceLog = new TraceLog();
                traceLog.LIZIZ("SessionListManager_onCreateConversation", true);
                BaseSessionListLogic.Companion.getClass();
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                BaseSessionListLogic.Companion.LJI(conversation, traceLog, "createConversation", null);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDissolveConversation(Conversation conversation) {
                BaseSessionListLogic.Companion.getClass();
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                traceLog.LIZIZ("dissolveConversation", true);
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (!c1838840xqJ.quit().LIZIZ(conversation)) {
                    BaseSessionListLogic.Companion.LJI(conversation, traceLog, "dissolveConversation", null);
                } else {
                    if (c1838840xqJ.LIZJ().LJ(conversation)) {
                        return;
                    }
                    BaseSessionListLogic.Companion.LIZJ(conversation, traceLog);
                }
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
                TraceLog traceLog = updateConversationInfo.LJII;
                traceLog.LIZIZ("SessionListManager_onUpdateConversation2", true);
                HashMap map = new HashMap();
                map.put("opID", Long.valueOf(updateConversationInfo.LJII.LIZ));
                map.put("isBatchConversations", Boolean.valueOf(updateConversationInfo.isBatchConversations()));
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListManager_onUpdateConversation2", map);
                if (updateConversationInfo.isBatchConversations()) {
                    C560910LsU c560910LsU = C560950LsY.LIZ;
                    List<? extends Conversation> conversations = Arrays.asList(updateConversationInfo.conversations);
                    Intrinsics.checkNotNullParameter(conversations, "conversations");
                    if (!conversations.isEmpty() && C560950LsY.LIZJ.contains(C560950LsY.LIZIZ)) {
                        IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                        StringBuilder sb = new StringBuilder("checkAndUpdateB2CLabel(cid=");
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(conversations, 10));
                        Iterator it = conversations.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Conversation) it.next()).getConversationId());
                        }
                        sb.append(CollectionsKt___CollectionsKt.toSet(arrayList));
                        sb.append(')');
                        IMLog2.LJIIJ(iMModuleTag, sb.toString(), null);
                        HashSet<Conversation> hashSetLIZJ = C560950LsY.LIZIZ.LIZJ(conversations);
                        ArrayList<Conversation> arrayList2 = new ArrayList<>();
                        Iterator<Conversation> it2 = hashSetLIZJ.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next());
                        }
                        if (!arrayList2.isEmpty()) {
                            C1723450uqC.LIZ().LIZIZ("labelHistoryConv", arrayList2);
                        }
                    }
                    BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                    List listAsList = Arrays.asList(updateConversationInfo.conversations);
                    companion.getClass();
                    BaseSessionListLogic.Companion.LJIIJ(listAsList, "onUpdateConversation2", traceLog);
                } else {
                    C560910LsU c560910LsU2 = C560950LsY.LIZ;
                    C560950LsY.LIZ(updateConversationInfo.conversation);
                    BaseSessionListLogic.Companion companion2 = BaseSessionListLogic.Companion;
                    Conversation conversation = updateConversationInfo.conversation;
                    companion2.getClass();
                    BaseSessionListLogic.Companion.LJIILJJIL(conversation, updateConversationInfo, traceLog);
                }
                List<Long> list = ImDropMonitor.LIZ;
                ImDropMonitor.LJI("30_up2");
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onPreloadMember(Map<String, Map<String, Member>> map) {
                UserRequestParam.Scene scene;
                long jLongValue;
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "call GroupMember onPreloadMember", null);
                if (!map.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, Map<String, Member>> entry : map.entrySet()) {
                        entry.getKey();
                        for (Map.Entry<String, Member> entry2 : entry.getValue().entrySet()) {
                            String key = entry2.getKey();
                            entry2.getValue();
                            arrayList.add(key);
                        }
                    }
                    if (((Boolean) ImFetchGroupMemberSyncSetting.LIZ.getValue()).booleanValue()) {
                        scene = UserRequestParam.Scene.CACHE_DB;
                    } else {
                        scene = UserRequestParam.Scene.CACHE_DB_NET;
                    }
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZJ = arrayList;
                    c0ff8.LIZIZ(scene);
                    c0ff8.LIZ.LJII = !ImFetchUserCheckUidFixSettings.LIZ();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "GroupMemberManager-getIMUser4";
                    List<IMUser> listLJIJ = IMUserRepository.LJIJ(userRequestParam);
                    HashMap map2 = new HashMap();
                    for (IMUser iMUser : listLJIJ) {
                        String uid = iMUser.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        map2.put(uid, iMUser);
                    }
                    for (Map.Entry<String, Map<String, Member>> entry3 : map.entrySet()) {
                        String key2 = entry3.getKey();
                        Map<String, Member> value = entry3.getValue();
                        if (value != null && !value.isEmpty()) {
                            for (Map.Entry<String, Member> entry4 : value.entrySet()) {
                                String key3 = entry4.getKey();
                                Member value2 = entry4.getValue();
                                IMUser iMUser2 = (IMUser) map2.get(key3);
                                if (iMUser2 != null) {
                                    IMMember iMMember = new IMMember();
                                    iMMember.setMember(value2);
                                    iMMember.setImUser(iMUser2);
                                    InterfaceC1866510yYw interfaceC1866510yYwLJIJJLI = GroupMemberManager.LJIJJLI();
                                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(key3);
                                    if (longOrNull != null) {
                                        jLongValue = longOrNull.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    interfaceC1866510yYwLJIJJLI.put(GroupMemberManager.LJ(jLongValue, key2), iMMember);
                                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onPreloadMember add ");
                                    sb.append(key2);
                                    sb.append(" to cache map");
                                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                } else {
                                    IMLog2.LJIIJ(IMModuleTag.GROUP_MEMBER, "not found member info and user info", null);
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
                TraceLog traceLog = new TraceLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SessionListManager_onDeleteConversation#");
                sb.append(deleteConversationInfo.LIZ);
                traceLog.LIZIZ(StringBuilderCache.release(sb), true);
                if (conversation != null) {
                    BaseSessionListLogic.Companion.getClass();
                    BaseSessionListLogic.Companion.LIZJ(conversation, traceLog);
                    if (deleteConversationInfo.LIZ == 0) {
                        Set<String> set = C778900UaD.LIZ;
                        String conversationId = conversation.getConversationId();
                        if (conversationId != null) {
                            C778900UaD.LIZ.remove(conversationId);
                            Keva.getRepo("keva_repo_name_enterprisewarmtip_cache").storeBoolean(conversationId, false);
                        }
                        Observable.create(new AOSubscribeS777S0100000_34(conversation, 2)).subscribeOn(ImThreadManager.LIZLLL()).subscribe();
                    }
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) throws NumberFormatException {
                String str;
                int mark_read;
                updateConversationInfo.LJII.LIZIZ("SessionListManager_onUpdateConversation", true);
                HashMap map = new HashMap();
                map.put("opID", Long.valueOf(updateConversationInfo.LJII.LIZ));
                map.put("cid", conversation.getConversationId());
                map.put("unreadCount", Long.valueOf(conversation.getUnreadCount()));
                map.put("unreadSkipMuteCount", Integer.valueOf(conversation.getUnreadSkipMuteCount()));
                map.put("canPending", Boolean.FALSE);
                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListManager_onUpdateConversation", map);
                List<Long> list = ImDropMonitor.LIZ;
                ImDropMonitor.LJI("30");
                C1738040vDj.LIZ.incrementAndGet();
                HashSet<IMEnum.ConversationChangeReason> hashSet = updateConversationInfo.LJFF;
                if (hashSet != null && hashSet.contains(IMEnum.ConversationChangeReason.REFRESH_ALL) && updateConversationInfo.LIZJ) {
                    Gson gson = C1743770vMy.LIZ;
                    Map<String, String> ext = conversation.getExt();
                    if (ext != null && (str = ext.get("a:msg_reaction_read_status")) != null) {
                        try {
                            int i = Integer.parseInt(str);
                            IMLog.LIZ(" from = net hasUnRead " + i);
                            LastMessageProperty lastMessagePropertyLJIIIIZZ = C1743770vMy.LJIIIIZZ(conversation);
                            if (lastMessagePropertyLJIIIIZZ != null) {
                                if (i == 1) {
                                    mark_read = 0;
                                } else if (Intrinsics.areEqual("net", "local")) {
                                    mark_read = 1;
                                } else if (Intrinsics.areEqual("net", "net")) {
                                    mark_read = 2;
                                } else {
                                    mark_read = lastMessagePropertyLJIIIIZZ.getMark_read();
                                }
                                if (lastMessagePropertyLJIIIIZZ.getMark_read() != mark_read) {
                                    lastMessagePropertyLJIIIIZZ.setMark_read(mark_read);
                                    C1743770vMy.LJIIJ(conversation, lastMessagePropertyLJIIIIZZ);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.dmh", "trulaspro1rea", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.LIZJ(String.valueOf(e));
                        }
                    }
                }
                C560910LsU c560910LsU = C560950LsY.LIZ;
                C560950LsY.LIZ(updateConversationInfo.conversation);
                BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                TraceLog traceLog = updateConversationInfo.LJII;
                companion.getClass();
                BaseSessionListLogic.Companion.LJIILJJIL(conversation, updateConversationInfo, traceLog);
                if (3 == updateConversationInfo.getOldReason()) {
                    PlatformAbility.LIZIZ.getInnerPush().LJIL(conversation);
                }
                List<Long> list2 = ImDropMonitor.LIZ;
                ImDropMonitor.LJI("30_up1");
                return true;
            }

            @Override // com.bytedance.im.core.model.IConversationListObserver
            public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
                if (SettingsManager.getInstance().getIntValue("im_debug_setting", 0) > 6) {
                    return;
                }
                traceLog.LIZIZ("SessionListManager_onQueryConversationPage", true);
                this.a.d = true;
                this.a.c = true;
                HashMap map = new HashMap();
                map.put("opID", Long.valueOf(traceLog.LIZ));
                map.put("hasMore", Boolean.valueOf(z));
                map.put("from", str);
                IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
                IMLog2.LJIIJ(iMModuleTag, "SessionListManager_onQueryConversationPage", map);
                this.a.getClass();
                if (!C1859830yOA.LJ()) {
                    C1859830yOA.f3836t = true;
                }
                MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
                MessageListPerfMonitor.LIZJ(100);
                C530050Kjo.LIZ().LIZIZ(list);
                C205057155o.LIZ();
                C20553215Nv.LIZIZ.preload(list);
                NormalGroupRecommendManager.LIZ.getClass();
                NormalGroupRecommendManager.LIZJ();
                WorkBenchManager workBenchManager = this.a.i;
                if (!workBenchManager.LIZLLL && WorkBenchManager.LJFF()) {
                    QmiHandler.removeMessages2(workBenchManager.LIZIZ(), 1001);
                    workBenchManager.LIZIZ().sendMessage(Message.obtain(workBenchManager.LIZIZ(), 1001));
                    workBenchManager.LIZLLL = true;
                }
                C1859830yOA c1859830yOA = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_mPageListObserver");
                String strRelease = StringBuilderCache.release(sb);
                c1859830yOA.getClass();
                traceLog.LIZIZ("SessionListManager_dealPageQueryData", true);
                c1859830yOA.k = z;
                if (j >= 0 || c1859830yOA.l == Long.MAX_VALUE) {
                    c1859830yOA.l = j;
                }
                boolean z2 = !z;
                RedPointReporter.a.getClass();
                AtomicBoolean atomicBoolean = RedPointReporter.f;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(z2);
                }
                C1859830yOA.f3836t = !c1859830yOA.k;
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                concurrentHashMap.put("opID", Long.valueOf(traceLog.LIZ));
                concurrentHashMap.put("size", Integer.valueOf(list.size()));
                concurrentHashMap.put("hasMore", Boolean.valueOf(z));
                concurrentHashMap.put("nextCursor", Long.valueOf(j));
                concurrentHashMap.put("from", strRelease);
                IMLog2.LJIIJ(iMModuleTag, "SessionListManager_dealPageQueryData", concurrentHashMap);
                ArrayList arrayList = new ArrayList();
                if (!list.isEmpty()) {
                    for (Conversation conversation : list) {
                        if (conversation != null) {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversation.getConversationId());
                            if (conversationLJII != null) {
                                arrayList.add(conversationLJII);
                            } else {
                                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                                concurrentHashMap2.put("opID", Long.valueOf(traceLog.LIZ));
                                concurrentHashMap2.put("cid", conversation.getConversationId());
                                concurrentHashMap2.put("cname", ConversationExtKt.LJJLIIIJLJLI(conversation));
                                IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionListManager_dealPageQueryData conversation not in cache", concurrentHashMap2);
                            }
                        }
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                    concurrentHashMap3.put("opID", Long.valueOf(traceLog.LIZ));
                    IMLog2.LJIIJ(iMModuleTag, "SessionListManager_dealPageQueryData conversationList is empty", concurrentHashMap3);
                }
                BaseSessionListLogic.Companion.getClass();
                BaseSessionListLogic.Companion.LJIIJ(arrayList, strRelease, traceLog);
                c1859830yOA.e = true;
                if (!list.isEmpty()) {
                    for (Conversation conversation2 : list) {
                        if (conversation2.isSingleChat()) {
                            String strLJIJ = ConversationExtKt.LJIJ(conversation2);
                            if (!TextUtils.isEmpty(strLJIJ)) {
                                IMUserRepository.LJII(strLJIJ, "SessionListManager-updatePrivacyChatUserInfo", null);
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((Conversation) obj).isSingleChat()) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ()), null, null, new IMUserPreloader$preloadSingleChatUsers$1(arrayList2, "SessionListManager-onQueryConversationPage", null), 3, null);
            }
        };
        this.o = new InterfaceC1715060ucf() { // from class: X.0yOB
            @Override // X.InterfaceC1715060ucf
            public final void updatePartly(Object obj, int i) {
            }

            @Override // X.InterfaceC1715060ucf
            public final void updateData(int i) {
                this.a.getClass();
                boolean zLJ = C1859830yOA.LJ();
                if (!this.a.e && zLJ) {
                    return;
                }
                this.a.getClass();
                if (!C1859830yOA.LJ()) {
                    List listLIZIZ = ((LIRSCache) C1723450uqC.LIZ().LJIILIIL()).LIZIZ(new AObjectS128S0000000_36(0));
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    TraceLog traceLogLIZIZ = C20437114rG.LIZIZ.LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SessionListManager_combineSessionListDouyin#");
                    sb.append(i);
                    traceLogLIZIZ.LIZIZ(StringBuilderCache.release(sb), true);
                    BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SessionListManager_combineSessionListDouyin#");
                    sb2.append(i);
                    String strRelease = StringBuilderCache.release(sb2);
                    companion.getClass();
                    BaseSessionListLogic.Companion.LJIIJ(listLIZIZ, strRelease, traceLogLIZIZ);
                }
            }
        };
        this.p = new InterfaceC1858650yMG() { // from class: X.0yMW
            @Override // X.InterfaceC1858650yMG
            public final void LIZ(boolean z, String str, AbstractC1861480yQp abstractC1861480yQp) {
                C568800MCl.LIZ();
                DefaultFlavorService.LIZIZ().isImReduction();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConsultBoxUpdate delete=");
                sb.append(z);
                sb.append(", sessionId=");
                sb.append(str);
                sb.append(", session=");
                sb.append(abstractC1861480yQp);
                IMLog.i(StringBuilderCache.release(sb));
                TraceLog traceLog = new TraceLog();
                traceLog.LIZIZ("SessionListManager_onConsultBoxUpdateRips", true);
                int iLIZLLL = 0;
                if (z) {
                    this.LIZ.getClass();
                    C1859830yOA.LJFF(str, traceLog);
                    C1861990yRe.LJFF().LJIIIZ(0);
                } else {
                    if (abstractC1861480yQp == null) {
                        return;
                    }
                    this.LIZ.getClass();
                    C1859830yOA.LJIIL(abstractC1861480yQp, traceLog);
                    UnreadState unreadStateLIZIZ = abstractC1861480yQp.LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ != null) {
                        iLIZLLL = unreadStateLIZIZ.LIZLLL();
                    }
                    C1861990yRe.LJFF().LJIIIZ(iLIZLLL);
                    C1858030yLG.LIZ(C1858710yMM.LIZ, iLIZLLL);
                }
            }
        };
        this.q = new InterfaceC1858650yMG() { // from class: X.0yMV
            @Override // X.InterfaceC1858650yMG
            public final void LIZ(boolean z, String str, AbstractC1861480yQp abstractC1861480yQp) {
                C568800MCl.LIZ();
                DefaultFlavorService.LIZIZ().isImReduction();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStaffBoxUpdate delete=");
                sb.append(z);
                sb.append(", sessionId=");
                sb.append(str);
                sb.append(", session=");
                sb.append(abstractC1861480yQp);
                IMLog.i(StringBuilderCache.release(sb));
                TraceLog traceLog = new TraceLog();
                traceLog.LIZIZ("SessionListManager_onConsultBoxUpdateRips", true);
                if (z) {
                    this.LIZ.getClass();
                    C1859830yOA.LJFF(str, traceLog);
                    C1861990yRe.LJFF().LJIIJ(0);
                } else {
                    if (abstractC1861480yQp == null) {
                        return;
                    }
                    this.LIZ.getClass();
                    C1859830yOA.LJIIL(abstractC1861480yQp, traceLog);
                    int iLIZLLL = abstractC1861480yQp.LJIIJ().LIZIZ().LIZLLL();
                    C1861990yRe.LJFF().LJIIJ(iLIZLLL);
                    C1858030yLG.LIZ(C1858710yMM.LIZIZ, iLIZLLL);
                }
            }
        };
        this.r = "";
        this.f = new ConcurrentHashMap();
        C1714830ucI c1714830ucI = new C1714830ucI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this.o);
        this.g = c1714830ucI;
        c1714830ucI.LIZJ.setName("sessionManager");
        PlatformAbility.LIZIZ.getDonation().LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    public final void LJIIIZ() {
        int iLIZJ = C1861990yRe.LJFF().LIZJ(null);
        C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
        c1861990yReLJFF.getClass();
        C1723450uqC.LIZ().getClass();
        c1861990yReLJFF.LIZIZ = C20433614qh.LJ().i0();
        ?? r0 = c1861990yReLJFF.LIZIZ;
        if (iLIZJ > 0 || r0 > 0) {
            DmFlavorHelper dmFlavorHelper = C1743770vMy.LIZIZ;
            dmFlavorHelper.getClass();
            IMLog.LIZIZ("DmFlavorHelper", "markNoticeDotRead");
            dmFlavorHelper.LIZ.storeLong("last_dot_read_time", System.currentTimeMillis());
            C1861990yRe.LJFF().LIZIZ = false;
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("message_tab_read_time", System.currentTimeMillis());
            if (C568800MCl.LJFF()) {
                C1861990yRe.LJFF().LJI(0);
            } else {
                post(new ARunnableS372S0100000_36(this, 5));
            }
        }
        if (IMMsgSupportBubbleExp.LIZIZ()) {
            C1754270vdu.LIZIZ().LJLJL();
        }
        C482901nc.LIZ(new ARunnableS161S0000000_36(2));
        WorkBenchManager workBenchManager = this.i;
        workBenchManager.LIZJ = true;
        workBenchManager.LJ();
    }

    public final void LJIIJ() {
        Class clsLIZJ;
        IMLog.i("SessionListManager unsubscribe");
        C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
        c1861990yReLJFF.getClass();
        C1723450uqC.LIZ().LJJIFFI(c1861990yReLJFF.LJIIL, true);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_unsubscribe", null);
        c1861990yReLJFF.LJIIIZ.LIZJ.removeMessages(2);
        c1861990yReLJFF.LIZ = 0;
        c1861990yReLJFF.LIZIZ = false;
        c1861990yReLJFF.LIZLLL = 0;
        c1861990yReLJFF.LIZJ = 0;
        C1862000yRf.LIZJ.set(0);
        C1862000yRf.LIZIZ.set(0);
        c1861990yReLJFF.LJ = 0;
        c1861990yReLJFF.LJFF = 0;
        c1861990yReLJFF.LJI = 0;
        C1862000yRf.LIZ.set(0);
        C1723450uqC.LIZ().LJJI(this.n);
        C1860330yOy.LIZ().getClass();
        ((CopyOnWriteArraySet) StrangerBoxModelImpl.c.getValue()).remove(this);
        C1859940yOL.LIZ().getClass();
        C20433614qh.LIZIZ(C1859930yOK.LIZJ).D0(this);
        IMConsultMsgManager.LIZJ = null;
        IMConsultMsgManager.LIZLLL = null;
        this.g.LIZJ.removeMessages(2);
        this.r = "";
        ((ConcurrentHashMap) this.f).clear();
        this.c = false;
        this.d = false;
        this.e = false;
        C530050Kjo.LIZ().LIZ();
        WorkBenchManager workBenchManager = this.i;
        workBenchManager.LIZLLL = false;
        workBenchManager.LIZJ = false;
        QmiHandler.removeCallbacksAndMessages2(workBenchManager.LIZIZ(), null);
        workBenchManager.LJFF.clear();
        C1861990yRe.LJFF().LIZ = 0;
        final ARunnableS372S0100000_36 aRunnableS372S0100000_36 = new ARunnableS372S0100000_36(this, 6);
        if (MessageTabPerfKt.isMainThread()) {
            aRunnableS372S0100000_36.run();
        } else {
            Task.call(new Callable() { // from class: X.01co
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aRunnableS372S0100000_36.run();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getFlowBiz().LIZ() && (clsLIZJ = platformAbility.getBizSession().LIZJ()) != null) {
            BusinessSessionProxyManager.INSTANCE.onLogout("SessionManager.clear", clsLIZJ);
        }
        this.f3837m = false;
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        IMLog.i("msg_split unSubscribe");
        C1853290yDc.LIZIZ = true;
        C1853290yDc.LJI.clear();
        C1853290yDc.LIZJ.clear();
        C1853290yDc.LJFF.clear();
        C1853290yDc.LIZLLL.clear();
        C1853290yDc.LJ.clear();
        C1853300yDd c1853300yDd = C1853290yDc.LJII;
        if (c1853300yDd != null) {
            c1853300yDd.LIZLLL.Zk1().removeObserver(c1853300yDd.LJ);
            c1853300yDd.LIZLLL.Yk1();
        }
        C1853290yDc.LJII = null;
        if (IMServiceInitOptAB.LIZ()) {
            final ARunnableS161S0000000_36 aRunnableS161S0000000_36 = new ARunnableS161S0000000_36(1);
            if (MessageTabPerfKt.isMainThread()) {
                aRunnableS161S0000000_36.run();
                return;
            } else {
                Task.call(new Callable() { // from class: X.01co
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        aRunnableS161S0000000_36.run();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return;
            }
        }
        platformAbility.getGlobalPlane().LIZ();
    }

    @Override // X.InterfaceC20442114s4
    public final void LIZIZ(CSBBox cSBBox) {
        C1859880yOF.LIZLLL(cSBBox, "SessionListManager_onUpdateBox");
    }

    public static AbstractC1861480yQp LJII(String str) {
        BaseSessionListLogic.Companion.getClass();
        return BaseSessionListLogic.Companion.LJFF(str);
    }

    @Override // X.InterfaceC20409714mq
    public final void LIZLLL(ArrayList arrayList) {
        TraceLog traceLog = new TraceLog();
        traceLog.LIZIZ("SessionListManager_onBatchConversationBoxUpdate", true);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            BaseSessionListLogic.Companion.getClass();
            BaseSessionListLogic.Companion.LIZJ(conversation, traceLog);
        }
    }

    @Override // X.InterfaceC1865550yXO
    public final void FV(StrangerBox strangerBox) {
        C568800MCl.LIZ();
        TraceLog traceLog = new TraceLog();
        traceLog.LIZIZ("SessionListManager_onStrangerBoxUpdate", true);
        if (strangerBox == null || strangerBox.LIZIZ == null) {
            long j = IMKevaConfig.get().getUidKeva().getLong("stranger_box_last_msg_ts", 0L);
            if (1 == ((Number) StrangerEntranceSolidifyExperiment.LIZ.getValue()).intValue() && j > 0) {
                IMLog.i("SessionListManager", "onStrangerBoxUpdate, strangerBox is null");
            } else {
                IMKevaConfig.get().getUidKeva().storeLong("stranger_box_last_msg_ts", 0L);
                LJIIIIZZ().getClass();
                LJFF("stranger_1", traceLog);
                return;
            }
        }
        DefaultFlavorService.LIZIZ().isImReduction();
        StrangerBoxSessionInteract.LJIJJLI(strangerBox);
    }

    public static void LJIIL(AbstractC1861480yQp abstractC1861480yQp, TraceLog traceLog) {
        BaseSessionListLogic.Companion.getClass();
        BaseSessionListLogic.Companion.LJIILL(abstractC1861480yQp, traceLog);
    }

    public static void LJFF(String str, TraceLog traceLog) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteSession-sessionId: ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            BaseSessionListLogic.Companion.getClass();
            BaseSessionListLogic.Companion.LJ(str, traceLog);
        }
    }

    @Override // X.InterfaceC20409714mq
    public final void LIZJ(FoldGroupBox foldGroupBox, Conversation conversation, int i) {
        TraceLog traceLog = new TraceLog();
        traceLog.LIZIZ("SessionListManager_onFoldGroupBoxUpdate", true);
        if (foldGroupBox != null && foldGroupBox.LIZ != null) {
            DefaultFlavorService.LIZIZ().isImReduction();
            FoldGroupBoxSessionInteract.LJIL(foldGroupBox, conversation, i);
            return;
        }
        if (conversation != null) {
            BaseSessionListLogic.Companion.getClass();
            BaseSessionListLogic.Companion.LJIILJJIL(conversation, null, traceLog);
        }
        LJIIIIZZ().getClass();
        LJFF("fold_group_box", traceLog);
    }

    public static void LJIIJJI(Conversation conversation, int i, FoldGroupBoxSessionInteract foldGroupBoxSessionInteract) {
        TraceLog traceLog = new TraceLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionListManager_updateFoldSessionData#");
        sb.append(i);
        traceLog.LIZIZ(StringBuilderCache.release(sb), true);
        if (LJ() && conversation != null) {
            if (i == 1) {
                BaseSessionListLogic.Companion.getClass();
                BaseSessionListLogic.Companion.LIZJ(conversation, traceLog);
            } else if (i == 2) {
                BaseSessionListLogic.Companion.getClass();
                BaseSessionListLogic.Companion.LJIILJJIL(conversation, null, traceLog);
            }
        }
        BaseSessionListLogic.Companion.getClass();
        BaseSessionListLogic.Companion.LJIILL(foldGroupBoxSessionInteract, traceLog);
    }
}
