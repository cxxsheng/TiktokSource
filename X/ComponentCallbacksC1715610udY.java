package X;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.utils.RomUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ActionMultiThreadMode;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoPreloadControlExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImRemindFriendOpenPushSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMChatRoomActionBarMemCache;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.split.mv_api.ksp.KspMsgContentResolver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.0udY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class ComponentCallbacksC1715610udY implements ComponentCallbacks {
    public static final ComponentCallbacksC1715610udY a = new ComponentCallbacksC1715610udY();
    public static final List<InterfaceC1715540udR<?>> b;
    public static final List<AbstractC1715550udS<?>> c;
    public static final Map<Class<?>, String> d;
    public static final ConcurrentHashMap<String, C1715640udb> e;
    public static final CopyOnWriteArrayList<String> f;
    public static String g;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        Iterator<String> it = f.iterator();
        while (it.hasNext()) {
            C1715640udb c1715640udbRemove = e.remove(it.next());
            if (c1715640udbRemove != null) {
                c1715640udbRemove.LIZIZ.LIZIZ();
                C1715560udT c1715560udT = c1715640udbRemove.LIZ;
                c1715560udT.LIZ();
                ((LinkedHashMap) c1715560udT.LIZJ).clear();
            }
        }
        f.clear();
        IMLog.i("IMPreloadManager", "onLowMemory reset cache");
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1715470udK());
        arrayList.add(new InterfaceC1715540udR<String>() { // from class: X.0udk
            @Override // X.InterfaceC1715540udR
            public final String name() {
                return "msg_pic";
            }

            @Override // X.InterfaceC1715540udR
            public final ActionMultiThreadMode LIZIZ(PreloadScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return ActionMultiThreadMode.MULTI;
            }

            @Override // X.InterfaceC1715540udR
            public final boolean LIZLLL(Conversation conversation, String str) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return true;
            }

            @Override // X.InterfaceC1715540udR
            public final boolean LIZ(Conversation conversation, List input, String str, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (conversation.isConsultChat()) {
                    IMLog.i("consult chat ignore msg pic preload");
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1715540udR
            public final String LIZJ(Conversation conversation, List input, String str, PreloadScene scene) {
                int iLIZJ;
                UrlModel avatarThumb;
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(scene, "scene");
                boolean zIsGroupChat = conversation.isGroupChat();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                if ((scene == PreloadScene.ENTER_CHAT || scene == PreloadScene.BEFORE_ENTER_CHAT) && ImFrescoPreloadControlExp.LIZ()) {
                    iLIZJ = ((C1716570uf6) ImFrescoPreloadControlExp.LIZIZ.getValue()).LIZJ();
                } else {
                    iLIZJ = 15;
                }
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(input.size(), iLIZJ);
                int i = 0;
                int i2 = 0;
                while (true) {
                    int iLJIIIZ = 1;
                    if (i >= iCoerceAtMost || i2 >= iLIZJ) {
                        break;
                    }
                    Message message = (Message) input.get(i);
                    if (zIsGroupChat && !message.isSelf() && !message.isDeleted() && !message.isRecalled()) {
                        linkedHashSet2.add(message);
                    }
                    SplitDataEx<?> splitDataExLIZIZ = C1715240ucx.LIZ.LIZIZ(message);
                    if (splitDataExLIZIZ instanceof C577040MdP) {
                        C577040MdP c577040MdP = (C577040MdP) splitDataExLIZIZ;
                        List<C1746200vQt> listLJIIJJI = c577040MdP.LJIIJJI();
                        if (listLJIIJJI != null) {
                            Iterator<T> it = listLJIIJJI.iterator();
                            while (it.hasNext()) {
                                linkedHashSet.add(it.next());
                            }
                        }
                        if (!c577040MdP.LIZ.isRecalled()) {
                            if (c577040MdP.LIZ.isDeleted()) {
                                iLJIIIZ = 0;
                            } else {
                                iLJIIIZ = c577040MdP.LJIIIZ();
                            }
                        }
                        i2 += iLJIIIZ;
                    } else {
                        i2 += 2;
                    }
                    i++;
                }
                Pair pair = TuplesKt.to(linkedHashSet, linkedHashSet2);
                Set<C1746200vQt> set = (Set) pair.getFirst();
                Set<Message> set2 = (Set) pair.getSecond();
                for (C1746200vQt c1746200vQt : set) {
                    if (!C1745420vPd.LJIJ(c1746200vQt.LIZIZ) && !C1745420vPd.LJIJJ(c1746200vQt.LIZIZ)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                    if (scene == PreloadScene.SESSION_LIST) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ImFrescoHelper.LJJIJLIJ(imFrescoHelper, c1746200vQt, z3, z4, "MsgPicAction", 8);
                }
                for (Message message2 : set2) {
                    GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                    String conversationId = conversation.getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    long sender = message2.getSender();
                    message2.getSecSender();
                    GroupMemberManager.LJIILL(sender, new ALambdaS897S0100000_13(scene, 369), conversationId, "MessageAdapter-preload-avatar");
                }
                if (conversation.isGroupChat()) {
                    UrlModel urlModelLJJII = C1754270vdu.LIZLLL().LJJII(conversation);
                    Bitmap.Config config = Bitmap.Config.RGB_565;
                    boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
                    if (scene == PreloadScene.SESSION_LIST) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ImFrescoHelper.LJJIJIL(urlModelLJJII, config, zUserFrescoImPrivateCache, false, z2, "MsgPicAction1");
                    return null;
                }
                IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversation, "preload");
                if (iMUserLJIJJLI == null || (avatarThumb = iMUserLJIJJLI.getAvatarThumb()) == null) {
                    return null;
                }
                Bitmap.Config config2 = Bitmap.Config.RGB_565;
                boolean zUserFrescoImPrivateCache2 = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
                if (scene == PreloadScene.SESSION_LIST) {
                    z = true;
                } else {
                    z = false;
                }
                ImFrescoHelper.LJJIJIL(avatarThumb, config2, zUserFrescoImPrivateCache2, false, z, "MsgPicAction2");
                return null;
            }
        });
        arrayList.add(new InterfaceC1715540udR<C1714870ucM>() { // from class: X.0ucv
            @Override // X.InterfaceC1715540udR
            public final String name() {
                return "aweme_state";
            }

            @Override // X.InterfaceC1715540udR
            public final ActionMultiThreadMode LIZIZ(PreloadScene scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                return ActionMultiThreadMode.MULTI;
            }

            @Override // X.InterfaceC1715540udR
            public final boolean LIZLLL(Conversation conversation, C1714870ucM c1714870ucM) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return true;
            }

            @Override // X.InterfaceC1715540udR
            public final boolean LIZ(Conversation conversation, List input, C1714870ucM c1714870ucM, PreloadScene scene) {
                String uuid;
                C1714870ucM c1714870ucM2 = c1714870ucM;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (c1714870ucM2 == null) {
                    return true;
                }
                if (input.isEmpty()) {
                    return false;
                }
                Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(input);
                if (message != null) {
                    uuid = message.getUuid();
                } else {
                    uuid = null;
                }
                return true ^ Intrinsics.areEqual(uuid, c1714870ucM2.LIZIZ);
            }

            @Override // X.InterfaceC1715540udR
            public final C1714870ucM LIZJ(Conversation conversation, List input, C1714870ucM c1714870ucM, PreloadScene scene) throws JSONException {
                C1714870ucM c1714870ucM2 = c1714870ucM;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(scene, "scene");
                String uuid = null;
                if (c1714870ucM2 == null) {
                    IMLog.i("aweme status apply full");
                    AwemePreloadHandler awemePreloadHandler = new AwemePreloadHandler();
                    awemePreloadHandler.LIZJ(new C1729070uzG());
                    awemePreloadHandler.LIZJ(new C1729520uzz());
                    if (C1748690vUu.LIZIZ(input)) {
                        AwemePreloadHandler.LJ(awemePreloadHandler, CollectionsKt___CollectionsKt.toMutableList((Collection) input));
                    }
                    Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(input);
                    if (message != null) {
                        uuid = message.getUuid();
                    }
                    c1714870ucM2 = new C1714870ucM(awemePreloadHandler, uuid);
                } else {
                    IMLog.i("aweme status apply increment");
                    Iterator it = input.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((Message) it.next()).getUuid(), c1714870ucM2.LIZIZ)) {
                            if (i > 0) {
                                AwemePreloadHandler awemePreloadHandler2 = c1714870ucM2.LIZ;
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) input.subList(0, i));
                                awemePreloadHandler2.getClass();
                                AwemePreloadHandler.LJ(awemePreloadHandler2, mutableList);
                                AwemePreloadHandler awemePreloadHandler3 = c1714870ucM2.LIZ;
                                Message message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull(input);
                                if (message2 != null) {
                                    uuid = message2.getUuid();
                                }
                                return new C1714870ucM(awemePreloadHandler3, uuid);
                            }
                        } else {
                            i++;
                        }
                    }
                }
                return c1714870ucM2;
            }
        });
        b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new AbstractC1715550udS<Boolean>() { // from class: X.0Mga
            public static boolean LIZIZ;

            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "init_class";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return !LIZIZ;
            }

            @Override // X.AbstractC1715550udS
            public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                LIZIZ = true;
                KspMsgContentResolver kspMsgContentResolver = KspMsgContentResolver.LIZ;
                Map<Class<?>, Pair<Integer, Integer>> map = C577570MeG.LIZ;
                ImRemindFriendOpenPushSetting.LIZIZ.getValue();
                Gson gson = C1743770vMy.LIZ;
                C1743770vMy.LIZIZ();
                return Boolean.TRUE;
            }
        });
        arrayList2.add(new AbstractC1715550udS<String>() { // from class: X.0udM
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "room_nita";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, String str, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.COLD_START) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1715550udS
            public final String LIZJ(Conversation conversation, String str, PreloadScene scene) {
                int iCoerceAtLeast;
                int iCoerceAtLeast2;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene != PreloadScene.BEFORE_ENTER_CHAT) {
                    Nita nita = Nita.INSTANCE;
                    nita.getClass();
                    int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(5 - Nita.LIZIZ("chat_room_action_bar", R.layout.__res_0x7f0d18d5, null), 0);
                    if (conversation.isConsultChat()) {
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1 - Nita.LIZIZ("chat_room_input", R.layout.__res_0x7f0d1ac4, null), 0);
                    } else {
                        iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(1 - Nita.LIZIZ("chat_room_input", ShareMergeMsgPart3.LIZ(), null), 0);
                    }
                    if (conversation.isConsultChat()) {
                        iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(2 - Nita.LIZIZ("chat_room_input", R.layout.__res_0x7f0d1920, null), 0);
                    } else {
                        iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(5 - Nita.LIZIZ("chat_room_input", R.layout.__res_0x7f0d1920, null), 0);
                    }
                    if (iCoerceAtLeast != 0 || iCoerceAtLeast2 != 0 || iCoerceAtLeast3 != 0) {
                        Context contextLIZJ = C1865790yXm.LIZJ();
                        if (contextLIZJ == null) {
                            contextLIZJ = C1740710vI2.LJ();
                        }
                        if (contextLIZJ instanceof FragmentActivity) {
                            contextLIZJ = ZoomUtils.LJIILJJIL((FragmentActivity) contextLIZJ, C1846950y3O.LIZ);
                        }
                        if (contextLIZJ == null) {
                            contextLIZJ = C1740710vI2.LIZJ();
                        }
                        Intrinsics.checkNotNull(contextLIZJ);
                        Context contextLIZ = C1711140uWL.LIZ(contextLIZJ);
                        PlatformAbility.LIZIZ.getAwemeMain().T0();
                        C12ZZ c12zz = new C12ZZ(contextLIZ, R.style.__res_0x7f1200b0);
                        WeakReference<Context> weakReference = c12zz.LIZ;
                        if (weakReference != null && weakReference.get() != null) {
                            nita.addNitaView(new C1715770udo());
                            nita.preCreateView("chat_room_action_bar", 1, c12zz);
                            if (conversation.isConsultChat()) {
                                nita.addNitaView(new C1715800udr());
                                nita.preCreateView("chat_room_input", 1, c12zz);
                            } else {
                                nita.addNitaView(new C1715760udn());
                                nita.preCreateView("chat_room_input", 1, c12zz);
                            }
                            return conversation.getConversationId();
                        }
                        IMLog.LIZJ("context has gc");
                        return str;
                    }
                }
                return null;
            }
        });
        arrayList2.add(new AbstractC1715550udS<List<? extends C1721670unK>>() { // from class: X.0udj
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "action_bar";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZ(Conversation conversation, List<? extends C1721670unK> list) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                return ((Boolean) AbIMChatRoomActionBarMemCache.LIZIZ.getValue()).booleanValue();
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, List<? extends C1721670unK> list, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return true;
            }

            @Override // X.AbstractC1715550udS
            public final List<? extends C1721670unK> LIZJ(Conversation conversation, List<? extends C1721670unK> list, PreloadScene scene) throws JSONException {
                int intValue;
                long jLJ;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                IMUser iMUser = null;
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                if (conversation.isSingleChat()) {
                    intValue = ChatRoomEnterType.TypeFriend.getIntValue();
                } else {
                    intValue = ChatRoomEnterType.TypeGroup.getIntValue();
                }
                C0LKR c0lkr = new C0LKR(intValue);
                c0lkr.LIZLLL = conversation.getConversationId();
                c0lkr.LJI = "message";
                c0lkr.LJII = "click_online_board_cell";
                if (conversation.isSingleChat()) {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    try {
                        jLJ = C1754620veT.LJ(conversationId);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.pre1.biz.act50", "geusi", "java/lang/Throwable", ProfileManager.VERSION);
                        jLJ = -1;
                    }
                    if (jLJ <= 0) {
                        IMLog.i("acb preload limit by conversationId invalid: " + conversationId + ", " + jLJ);
                    } else {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "act_preload";
                        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                        if (iMUserLJJIFFI == null) {
                            IMLog.i("acb preload limit by localUser is null");
                        } else {
                            iMUser = iMUserLJJIFFI;
                        }
                    }
                }
                if (iMUser != null) {
                    c0lkr.LIZIZ = iMUser.getUid();
                    c0lkr.LIZJ = iMUser.getSecUid();
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversation.getConversationId());
                SessionInfo.Companion companion = SessionInfo.Companion;
                Application applicationLIZIZ = C1740710vI2.LIZIZ();
                EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
                companion.getClass();
                SessionInfo sessionInfoLIZJ = SessionInfo.Companion.LIZJ(applicationLIZIZ, enterChatParamsV2LIZ, iMUser, conversationLJII);
                boolean z = true;
                sessionInfoLIZJ.setPreloadTmp(true);
                C1719980ukb c1719980ukb = C1719980ukb.LIZ;
                InputPanelParams inputPanelParams = new InputPanelParams(sessionInfoLIZJ);
                if (scene == PreloadScene.ENTER_CHAT || scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    z = false;
                }
                return c1719980ukb.LJII(inputPanelParams, z);
            }
        });
        arrayList2.add(new AbstractC1715550udS<Boolean>() { // from class: X.0udZ
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "reverse_exp_action";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (bool == null && conversation.isSingleChat()) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1715550udS
            public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                if (bool != null || !conversation.isSingleChat()) {
                    return bool;
                }
                String strLJI = C11A6.LJI(conversation);
                if (strLJI != null) {
                    List<String> list = C1754140vdh.LIZ;
                    C1754140vdh.LIZLLL("from_chatRoom", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"exchange_answer_reverse_receiver", "light_interaction_reverse_receiver"}), CollectionsKt__CollectionsJVMKt.listOf(strLJI));
                }
                return Boolean.TRUE;
            }
        });
        arrayList2.add(new AbstractC1715550udS<C1715660udd>() { // from class: X.0uda
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "draft";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZ(Conversation conversation, C1715660udd c1715660udd) {
                String str;
                C1715660udd c1715660udd2 = c1715660udd;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                String draftContent = conversation.getDraftContent();
                if (c1715660udd2 != null) {
                    str = c1715660udd2.LIZIZ;
                } else {
                    str = null;
                }
                return !Intrinsics.areEqual(draftContent, str);
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, C1715660udd c1715660udd, PreloadScene scene) {
                String str;
                C1715660udd c1715660udd2 = c1715660udd;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                String draftContent = conversation.getDraftContent();
                if (c1715660udd2 != null) {
                    str = c1715660udd2.LIZIZ;
                } else {
                    str = null;
                }
                return !Intrinsics.areEqual(draftContent, str);
            }

            @Override // X.AbstractC1715550udS
            public final C1715660udd LIZJ(Conversation conversation, C1715660udd c1715660udd, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT || TextUtils.isEmpty(conversation.getDraftContent())) {
                    return null;
                }
                C1716740ufN c1716740ufNLIZ = C1717120ufz.LIZ(conversation.getDraftContent());
                String draftContent = conversation.getDraftContent();
                Intrinsics.checkNotNullExpressionValue(draftContent, "getDraftContent(...)");
                return new C1715660udd(c1716740ufNLIZ, draftContent);
            }
        });
        arrayList2.add(new AbstractC1715550udS<String>() { // from class: X.0Lof
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "chat_wall_paper";
            }

            @Override // X.AbstractC1715550udS
            public final String LIZJ(Conversation conversation, String str, PreloadScene scene) {
                ChatThemeBg usingBgV3;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
                if (chatThemeLIZ != null) {
                    usingBgV3 = chatThemeLIZ.getUsingBgV3();
                } else {
                    usingBgV3 = null;
                }
                boolean z = true;
                if (IMChatThemeEntranceSettings.LIZ()) {
                    if (usingBgV3 == null || usingBgV3.getUrl() == null) {
                        return null;
                    }
                    C555440Ljf c555440Ljf = new C555440Ljf(null);
                    c555440Ljf.LIZ("cause_theme_chat_preload");
                    c555440Ljf.LIZ.setConfig(Bitmap.Config.RGB_565);
                    c555440Ljf.LIZ.LJJIJIL = true;
                    String url = usingBgV3.getUrl();
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = url;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "preload themeBg", null);
                    return usingBgV3.getUrl();
                }
                if (!C558280LoF.LJFF(conversation.getConversationId())) {
                    return null;
                }
                String conversationId = conversation.getConversationId();
                if (scene != PreloadScene.SESSION_LIST) {
                    z = false;
                }
                C558280LoF.LJIIJ(conversationId, z);
                return C553540Lgb.LIZ(conversation);
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, String str, PreloadScene scene) {
                String strLJ;
                boolean zIsInBitmapMemoryCache;
                ChatThemeBg usingBgV3;
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
                if (chatThemeLIZ != null && (usingBgV3 = chatThemeLIZ.getUsingBgV3()) != null && usingBgV3.getUrl() != null) {
                    zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(Uri.parse(usingBgV3.getUrl()));
                } else {
                    if (!C558280LoF.LJFF(conversation.getConversationId()) || (strLJ = C558280LoF.LJ(conversation.getConversationId())) == null || strLJ.length() == 0) {
                        return false;
                    }
                    zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(Uri.parse(strLJ));
                }
                return !zIsInBitmapMemoryCache;
            }
        });
        arrayList2.add(new AbstractC1715550udS<Boolean>() { // from class: X.0udc
            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "emoji_action";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (bool == null) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1715550udS
            public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                EmojiServiceProxy.get().preloadResources(true);
                return Boolean.TRUE;
            }
        });
        arrayList2.add(new AbstractC1715550udS<Boolean>() { // from class: X.0udi
            public static boolean LIZIZ;

            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "rom_utils";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return !LIZIZ;
            }

            @Override // X.AbstractC1715550udS
            public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) throws Throwable {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                LIZIZ = true;
                ((Boolean) RomUtils.LIZ.getValue()).booleanValue();
                ((Boolean) RomUtils.LIZIZ.getValue()).booleanValue();
                com.ss.android.ugc.aweme.utils.imm.RomUtils.isVivoRom();
                com.ss.android.ugc.aweme.utils.imm.RomUtils.isLenovoRom();
                com.ss.android.ugc.aweme.utils.imm.RomUtils.isOppoRom();
                com.ss.android.ugc.aweme.utils.imm.RomUtils.isMiuiRom();
                return Boolean.TRUE;
            }
        });
        arrayList2.add(new AbstractC1715550udS<Boolean>() { // from class: X.0udg
            public static boolean LIZIZ;

            @Override // X.AbstractC1715550udS
            public final String LIZIZ() {
                return "bullet_init";
            }

            @Override // X.AbstractC1715550udS
            public final boolean LIZLLL(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return !LIZIZ;
            }

            @Override // X.AbstractC1715550udS
            public final Boolean LIZJ(Conversation conversation, Boolean bool, PreloadScene scene) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene == PreloadScene.BEFORE_ENTER_CHAT) {
                    return null;
                }
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                Context contextLIZJ = C1740710vI2.LIZJ();
                Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                bulletSdk.ensureDefaultBidReady(contextLIZJ);
                LIZIZ = true;
                return Boolean.TRUE;
            }
        });
        C1716430ues c1716430uesLJJJJLL = PlatformAbility.LIZIZ.getXrtcAwemeService().LJJJJLL();
        if (c1716430uesLJJJJLL != null) {
            Intrinsics.checkNotNull(c1716430uesLJJJJLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.ConversationAction<*>");
            arrayList2.add(c1716430uesLJJJJLL);
        }
        c = arrayList2;
        d = new LinkedHashMap();
        e = new ConcurrentHashMap<>();
        f = new CopyOnWriteArrayList<>();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AbstractC1715550udS abstractC1715550udS = (AbstractC1715550udS) it.next();
            d.put(abstractC1715550udS.getClass(), abstractC1715550udS.LIZIZ());
        }
        for (InterfaceC1715540udR<?> interfaceC1715540udR : b) {
            d.put(interfaceC1715540udR.getClass(), interfaceC1715540udR.name());
        }
        C1740710vI2.LIZJ().registerComponentCallbacks(a);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0udW] */
    public static C1715640udb LIZ(Conversation conversation) {
        ConcurrentHashMap<String, C1715640udb> concurrentHashMap = e;
        String conversationId = conversation.getConversationId();
        C1715640udb c1715640udbPutIfAbsent = concurrentHashMap.get(conversationId);
        if (c1715640udbPutIfAbsent == null) {
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            final C1715600udX c1715600udX = new C1715600udX(conversationId2);
            List<InterfaceC1715540udR<?>> list = b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                final InterfaceC1715540udR interfaceC1715540udR = (InterfaceC1715540udR) it.next();
                arrayList.add(new InterfaceC1715540udR<Object>(interfaceC1715540udR, c1715600udX) { // from class: X.0udU
                    public final InterfaceC1715540udR<Result> LIZ;
                    public final C1715600udX LIZIZ;

                    @Override // X.InterfaceC1715540udR
                    public final String name() {
                        return this.LIZ.name();
                    }

                    @Override // X.InterfaceC1715540udR
                    public final ActionMultiThreadMode LIZIZ(PreloadScene scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        return this.LIZ.LIZIZ(scene);
                    }

                    @Override // X.InterfaceC1715540udR
                    public final boolean LIZLLL(Conversation input, Object obj) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        return this.LIZ.LIZLLL(input, obj);
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1715540udR, "action");
                        Intrinsics.checkNotNullParameter(c1715600udX, "monitor");
                        this.LIZ = interfaceC1715540udR;
                        this.LIZIZ = c1715600udX;
                        c1715600udX.LIZIZ(interfaceC1715540udR.name());
                    }

                    @Override // X.InterfaceC1715540udR
                    public final boolean LIZ(Conversation conversation2, List<Message> input, Object obj, PreloadScene scene) {
                        Intrinsics.checkNotNullParameter(conversation2, "conversation");
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        return this.LIZ.LIZ(conversation2, input, obj, scene);
                    }

                    @Override // X.InterfaceC1715540udR
                    public final Object LIZJ(Conversation input, List<Message> list2, Object obj, PreloadScene scene) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(list2, "list");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.LIZIZ.LIZ(this.LIZ.name());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload task ");
                        sb.append(this.LIZ.name());
                        sb.append(" start at ");
                        sb.append(jCurrentTimeMillis);
                        IMLog.LIZIZ("IMPreloadManager", StringBuilderCache.release(sb));
                        try {
                            InterfaceC1715540udR<Result> interfaceC1715540udR2 = this.LIZ;
                            if (obj == null) {
                                obj = null;
                            }
                            return interfaceC1715540udR2.LIZJ(input, list2, obj, scene);
                        } finally {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("preload task ");
                            sb2.append(this.LIZ.name());
                            sb2.append(" action finish cast ");
                            sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                            IMLog.i("IMPreloadManager", StringBuilderCache.release(sb2));
                            this.LIZIZ.LIZJ(this.LIZ.name());
                        }
                    }
                });
            }
            C1715530udQ c1715530udQ = new C1715530udQ(conversation, arrayList, new InterfaceC1715510udO() { // from class: X.0udW
                @Override // X.InterfaceC1715510udO
                public final void LIZ() {
                    c1715600udX.LIZJ("messageModel");
                }

                @Override // X.InterfaceC1715510udO
                public final void onPreloadStart() {
                    c1715600udX.LIZ("messageModel");
                }
            });
            List<AbstractC1715550udS<?>> list2 = c;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = ((ArrayList) list2).iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C1715580udV((AbstractC1715550udS) it2.next(), c1715600udX));
            }
            C1715560udT c1715560udT = new C1715560udT(conversation, arrayList2);
            c1715600udX.LIZIZ("messageModel");
            C1715640udb c1715640udb = new C1715640udb(c1715560udT, c1715530udQ, c1715600udX);
            c1715640udbPutIfAbsent = concurrentHashMap.putIfAbsent(conversationId, c1715640udb);
            if (c1715640udbPutIfAbsent == null) {
                c1715640udbPutIfAbsent = c1715640udb;
            }
        }
        return c1715640udbPutIfAbsent;
    }
}
