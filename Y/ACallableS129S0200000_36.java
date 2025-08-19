package Y;

import X.AbstractC1839390xrC;
import X.AnonymousClass0978;
import X.C0FF8;
import X.C0FQE;
import X.C1082790eAs;
import X.C1723450uqC;
import X.C1726800uvb;
import X.C1730050v0q;
import X.C1740710vI2;
import X.C1747030vSE;
import X.C1754270vdu;
import X.C1835800xlP;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839590xrW;
import X.C1839780xrp;
import X.C1840420xsr;
import X.C1840600xt9;
import X.C1840670xtG;
import X.C1841200xu7;
import X.C1842280xvr;
import X.C1844780xzt;
import X.C1845010y0G;
import X.C1849560y7b;
import X.C1853330yDg;
import X.C1853340yDh;
import X.C1854550yFe;
import X.C1854560yFf;
import X.C1856370yIa;
import X.C1859640yNr;
import X.C1860240yOp;
import X.C1866710yZG;
import X.C20433714qi;
import X.C23641098a;
import X.C568800MCl;
import X.C778250UYa;
import X.InterfaceC1840840xtX;
import X.InterfaceC383400Etr;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$1$doSearch$2;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCanInviteCFSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.UserExtra;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFans;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResponse;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.setting.IMShareReportRecentShareOptSettings;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBUserExtraColumn;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.LoadallType;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public class ACallableS129S0200000_36 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object call$14(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        C1860240yOp.LIZIZ((List) aCallableS129S0200000_36.l0, (List) aCallableS129S0200000_36.l1);
        return (List) aCallableS129S0200000_36.l1;
    }

    public static final Object call$11(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        String str;
        new C1854550yFe();
        SharePackage sharePackage = (SharePackage) aCallableS129S0200000_36.l0;
        if (((SearchShareFragment) aCallableS129S0200000_36.l1).getMInitShareContent() == null) {
            str = "";
        } else {
            str = "chat_forward";
        }
        C1854550yFe.LLILZIL(sharePackage, null, true, false, str, "search_share");
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        long jLongValue;
        List list = (List) aCallableS129S0200000_36.l0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1845010y0G.LJFF(new C1844780xzt(list, jCurrentTimeMillis + jLongValue));
        if (!((Boolean) IMShareReportRecentShareOptSettings.LIZ.getValue()).booleanValue()) {
            AnonymousClass0978.LIZ((List) aCallableS129S0200000_36.l1);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        InterfaceC1840840xtX<IMContact> interfaceC1840840xtX = ((C1840420xsr) aCallableS129S0200000_36.l0).a;
        if (interfaceC1840840xtX != null) {
            List list = (List) aCallableS129S0200000_36.l1;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.IMContact>");
            interfaceC1840840xtX.zi1(TypeIntrinsics.asMutableList(list), ((C1840420xsr) aCallableS129S0200000_36.l0).j, LoadallType.FASTSHOW, true);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        Integer numValueOf;
        String strLIZ;
        String strLIZ2;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT_GROUP, status = ");
        C1842280xvr c1842280xvr = (C1842280xvr) aCallableS129S0200000_36.l0;
        Integer numValueOf2 = null;
        if (c1842280xvr != null) {
            numValueOf = Integer.valueOf(c1842280xvr.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", cid = ");
        C1842280xvr c1842280xvr2 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr2 != null) {
            strLIZ = c1842280xvr2.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        IMLog.i("pitaya_ImPanelUtils", StringBuilderCache.release(sb));
        Function3 function3 = (Function3) aCallableS129S0200000_36.l1;
        C1842280xvr c1842280xvr3 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr3 != null) {
            strLIZ2 = c1842280xvr3.LIZ();
        } else {
            strLIZ2 = null;
        }
        C1842280xvr c1842280xvr4 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr4 != null) {
            string = c1842280xvr4.LIZIZ.getString("conversation_short_id");
        } else {
            string = null;
        }
        C1842280xvr c1842280xvr5 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr5 != null) {
            numValueOf2 = Integer.valueOf(c1842280xvr5.LIZ);
        }
        function3.invoke(strLIZ2, string, numValueOf2);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        Integer numValueOf;
        String strLIZ;
        String strLIZ2;
        String string;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PANEL_ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HlgPanelUtils, CREATE_GROUP, status = ");
        C1842280xvr c1842280xvr = (C1842280xvr) aCallableS129S0200000_36.l0;
        Integer numValueOf2 = null;
        if (c1842280xvr != null) {
            numValueOf = Integer.valueOf(c1842280xvr.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", cid = ");
        C1842280xvr c1842280xvr2 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr2 != null) {
            strLIZ = c1842280xvr2.LIZ();
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function3 function3 = (Function3) aCallableS129S0200000_36.l1;
        C1842280xvr c1842280xvr3 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr3 != null) {
            strLIZ2 = c1842280xvr3.LIZ();
        } else {
            strLIZ2 = null;
        }
        C1842280xvr c1842280xvr4 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr4 != null) {
            string = c1842280xvr4.LIZIZ.getString("conversation_short_id");
        } else {
            string = null;
        }
        C1842280xvr c1842280xvr5 = (C1842280xvr) aCallableS129S0200000_36.l0;
        if (c1842280xvr5 != null) {
            numValueOf2 = Integer.valueOf(c1842280xvr5.LIZ);
        }
        function3.invoke(strLIZ2, string, numValueOf2);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        IMUser fromUser = ((FormatUserInfoServiceLogic) aCallableS129S0200000_36.l0).d.getFromUser();
        if (fromUser != null) {
            IMUser iMUser = (IMUser) aCallableS129S0200000_36.l1;
            if (IMCanInviteCFSetting.LIZ()) {
                fromUser.setNewFriendType(iMUser.getNewFriendType());
            }
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                IMUserRepository.LJJJJIZL("WHAT_QUERY_USER", iMUser.getFromUid(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(fromUser));
            } else {
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(fromUser));
                c23641098a.LIZJ = "WHAT_QUERY_USER";
                c23641098a.LIZLLL = iMUser.getFromUid();
                C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
                iMUserRepository.getClass();
                IMUserRepository.LJJJJI(c1849560y7bLIZ);
                if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                    IMUserRepository.LJJJJIZL("WHAT_QUERY_USER", iMUser.getFromUid(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(fromUser));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(((StrangerBox) aCallableS129S0200000_36.l0).LIZIZ, "FilteredSessionDataModel", false, false);
        if (iMBaseSessionLIZJ == null) {
            IMLog.LIZJ("onStrangerBoxUpdate session null");
            FilteredSessionDataModel filteredSessionDataModel = (FilteredSessionDataModel) aCallableS129S0200000_36.l1;
            synchronized (filteredSessionDataModel) {
                filteredSessionDataModel.l = true;
            }
            return null;
        }
        int i = ((StrangerBox) aCallableS129S0200000_36.l0).LIZ;
        if (i > 0) {
            iMBaseSessionLIZJ.LJJJJLL(i);
        }
        C1726800uvb.LIZ(((StrangerBox) aCallableS129S0200000_36.l0).LIZIZ.getLastMessage());
        C1859640yNr c1859640yNrLLFFF = C1859640yNr.LLFFF(iMBaseSessionLIZJ, (StrangerBox) aCallableS129S0200000_36.l0);
        FilteredSessionDataModel filteredSessionDataModel2 = (FilteredSessionDataModel) aCallableS129S0200000_36.l1;
        synchronized (filteredSessionDataModel2) {
            filteredSessionDataModel2.l = true;
            filteredSessionDataModel2.f10720m = c1859640yNrLLFFF;
            filteredSessionDataModel2.fl1();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        boolean z;
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        C1853330yDg data = (C1853330yDg) aCallableS129S0200000_36.l0;
        int layoutPosition = ((C1853340yDh) aCallableS129S0200000_36.l1).getLayoutPosition();
        Intrinsics.checkNotNullParameter(data, "data");
        String str4 = data.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Familiar_page_");
        sb.append("chat_cell_show");
        sb.append('_');
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, Boolean> concurrentHashMap = C778250UYa.LIZ;
        Boolean bool = concurrentHashMap.get(strRelease);
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(data.LIZIZ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = data.LIZJ;
            c0ff8.LIZ.LJ = "FamiliarMobController-logChatCellShow";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(data.LIZ);
            if (data.LIZLLL == 20) {
                z = true;
            } else {
                z = false;
            }
            String string = null;
            if (z) {
                str = "group";
                if (!ConversationExtKt.LLD(conversationLJII)) {
                    str2 = "group";
                } else {
                    str2 = "fans_group";
                }
                if (ConversationExtKt.LLIIZ(conversationLJII)) {
                    str2 = "nearby_group";
                }
                if (ConversationExtKt.LLJ(conversationLJII)) {
                    str2 = "school_group";
                }
                numValueOf = null;
            } else {
                if (iMUserLJJIFFI != null) {
                    numValueOf = Integer.valueOf(iMUserLJJIFFI.getFollowStatus());
                } else {
                    numValueOf = null;
                }
                str = "private";
                str2 = null;
            }
            String uid = data.LIZIZ;
            if (uid == null && (iMUserLJJIFFI == null || (uid = iMUserLJJIFFI.getUid()) == null)) {
                uid = "";
            }
            new C1854550yFe();
            String str5 = data.LIZ;
            if (numValueOf != null) {
                string = numValueOf.toString();
            }
            String strValueOf2 = String.valueOf(data.LJI);
            if (data.LJII) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            C1854550yFe.LJJLIIIJ("familiar_chat_skylight_show", new C1854560yFf(str, uid, str5, string, str2, strValueOf2, str3, String.valueOf(layoutPosition + 1)));
            concurrentHashMap.put(strRelease, bool2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        ArrayList arrayList;
        List<C1082790eAs> listLIZIZ;
        String strLIZLLL;
        SharePanelViewModel sharePanelViewModel = (SharePanelViewModel) aCallableS129S0200000_36.l0;
        IMChatShareHelper.LIZ.getClass();
        C1844780xzt c1844780xztLIZ = C1845010y0G.LIZ();
        if (c1844780xztLIZ != null && (listLIZIZ = c1844780xztLIZ.LIZIZ()) != null) {
            arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (C1082790eAs c1082790eAs : listLIZIZ) {
                if (2 == c1082790eAs.LIZJ()) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1082790eAs.LIZIZ());
                    if (conversationLJII != null) {
                        arrayList.add(ConversationExtKt.LLLF(conversationLJII));
                    }
                } else if (1 == c1082790eAs.LIZJ() && (strLIZLLL = c1082790eAs.LIZLLL()) != null) {
                    linkedHashSet.add(strLIZLLL);
                }
            }
            if (!linkedHashSet.isEmpty()) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZLLL = CollectionsKt___CollectionsKt.filterNotNull(linkedHashSet);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "IMChatShareHelper-loadRecentShareContact";
                List<IMUser> listLJIJJ = IMUserRepository.LJIJJ(userRequestParam);
                if (listLJIJJ != null) {
                    arrayList.addAll(listLJIJJ);
                }
            }
        } else {
            arrayList = null;
        }
        sharePanelViewModel.s = arrayList;
        Function1 function1 = (Function1) aCallableS129S0200000_36.l1;
        if (function1 == null) {
            return null;
        }
        function1.invoke(((SharePanelViewModel) aCallableS129S0200000_36.l0).s);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        String str;
        new C1854550yFe();
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        String str2 = ((FollowTopBarLogic) aCallableS129S0200000_36.l0).uid;
        boolean zIsUserUnFollowFamiliar = ((IMUser) aCallableS129S0200000_36.l1).isUserUnFollowFamiliar();
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("from_user_id", strLIZ);
        map.put("to_user_id", str2);
        if (zIsUserUnFollowFamiliar) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_familiar", str);
        C1866710yZG.LJFF("close_follow_button_bar", map);
        boolean z = true;
        UserExtra userExtra = new UserExtra(((IMUser) aCallableS129S0200000_36.l1).getUid(), true, false);
        if (C1856370yIa.LIZ == null) {
            synchronized (C1856370yIa.class) {
                if (C1856370yIa.LIZ == null) {
                    C1856370yIa.LIZ = new C1856370yIa();
                }
            }
        }
        C1856370yIa.LIZ.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBUserExtraColumn.COLUMN_UID.key, userExtra.getUid());
        contentValues.put(DBUserExtraColumn.COLUMN_IS_DISABLE_SHOW_FOLLOW_BAR.key, Integer.valueOf(userExtra.getIsDisableShowFollowBar() ? 1 : 0));
        contentValues.put(DBUserExtraColumn.COLUMN_IS_SAY_HELLO_LOGGER.key, Integer.valueOf(userExtra.getIsSayHelloLogger() ? 1 : 0));
        if (C1754270vdu.LIZJ().LIZJ("USER_EXTRA", contentValues) <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$4(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        IMUser fromUser = ((SingleUserInfoServiceLogic) aCallableS129S0200000_36.l0).d.getFromUser();
        if (fromUser != null) {
            IMUser iMUser = (IMUser) aCallableS129S0200000_36.l1;
            if (IMCanInviteCFSetting.LIZ()) {
                fromUser.setNewFriendType(iMUser.getNewFriendType());
            }
            IMContactAdaptDataLayer.LIZ.getClass();
            if (!IMContactAdaptDataLayer.LJIIJ()) {
                IMUserRepository.LJJJJIZL("WHAT_QUERY_USER", iMUser.getFromUid(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(fromUser));
            } else {
                IMUserRepository iMUserRepository = IMUserRepository.LIZ;
                C23641098a c23641098a = new C23641098a(CollectionsKt__CollectionsKt.mutableListOf(fromUser));
                c23641098a.LIZJ = "WHAT_QUERY_USER";
                c23641098a.LIZLLL = iMUser.getFromUid();
                C1849560y7b c1849560y7bLIZ = c23641098a.LIZ();
                iMUserRepository.getClass();
                IMUserRepository.LJJJJI(c1849560y7bLIZ);
                if (IMContactAdaptDataLayer.LJIIIIZZ()) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = fromUser.getUid();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "SingleUserInfoServiceLogic_handleMsg";
                    userRequestParam.LJFF = true;
                    IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(iMUser, 136));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS129S0200000_36 r25) {
        /*
            r0 = r25
            java.lang.Object r3 = r0.l0
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder r3 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.FormatSessionViewHolder) r3
            int r11 = r3.getAdapterPosition()
            java.lang.Object r6 = r0.l1
            com.bytedance.im.core.model.Conversation r6 = (com.bytedance.im.core.model.Conversation) r6
            if (r6 == 0) goto L83
            java.lang.String r0 = r6.getConversationId()
            long r0 = X.C1754620veT.LJ(r0)
            java.lang.String r9 = java.lang.String.valueOf(r0)
            r10 = -1
            java.lang.String r12 = "ai_private"
            X.0yKm r0 = r3.g1
            r4 = 0
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.im.service.rips.UnreadState r2 = r0.LIZIZ()
            if (r2 == 0) goto L91
            int r0 = r2.LIZLLL()
        L2e:
            r1 = 1
            if (r0 <= 0) goto L8e
            if (r2 == 0) goto L37
            com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r4 = r2.LIZJ()
        L37:
            com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r0 = com.ss.android.ugc.aweme.im.service.rips.UnreadState.UnreadStyle.Dot
            if (r4 != r0) goto L8c
            r2 = 1
        L3c:
            boolean r0 = r6.isMute()
            if (r0 != 0) goto L44
            if (r2 != r1) goto L86
        L44:
            long r7 = r6.getUnreadCount()
            r4 = 0
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 <= 0) goto L86
            r14 = 1
        L4f:
            java.lang.String r13 = r6.getConversationId()
            java.lang.String r15 = "chat"
            boolean r16 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLFF(r6)
            java.lang.String r17 = "0"
            r20 = 0
            r18 = 0
            java.lang.String r22 = ""
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = r3.b
            java.lang.String r3 = X.C1863320yTn.LIZJ(r1)
            java.lang.String r1 = "message_page_from"
            r0.put(r1, r3)
            java.lang.String r24 = ""
            r25 = 9216(0x2400, float:1.2914E-41)
            X.0yNn r8 = new X.0yNn
            r19 = r2
            r21 = r18
            r23 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            X.C1859610yNo.LIZ(r8)
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L86:
            long r0 = r6.getUnreadCount()
            int r14 = (int) r0
            goto L4f
        L8c:
            r2 = 2
            goto L3c
        L8e:
            r2 = 0
            goto L3c
        L90:
            r2 = r4
        L91:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS129S0200000_36.call$7(Y.ACallableS129S0200000_36):java.lang.Object");
    }

    public static final Object call$8(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        RelationFetchManager relationFetchManager = RelationFetchManager.a;
        relationFetchManager.LJIILIIL();
        if (relationFetchManager.LJIIJ()) {
            IMLog.i("signalFromForeground ");
            RelationFetchScene fetchScene = (RelationFetchScene) aCallableS129S0200000_36.l0;
            Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
            if (fetchScene == RelationFetchScene.SHARETAB_INFO) {
                if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
                    relationFetchManager.LJ((RelationFetchScene) aCallableS129S0200000_36.l0);
                    return Boolean.FALSE;
                }
                RelationFetchScene relationFetchScene = (RelationFetchScene) aCallableS129S0200000_36.l0;
                IBDNetworkTagContextProvider iBDNetworkTagContextProvider = (IBDNetworkTagContextProvider) aCallableS129S0200000_36.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doShareSortFetchSync [");
                sb.append(relationFetchScene);
                sb.append("] start");
                relationFetchManager.LJIIJJI(StringBuilderCache.release(sb));
                long jLIZLLL = C568800MCl.LIZLLL();
                Triple<RelationFetchResponse, Throwable, Integer> tripleLIZLLL = relationFetchManager.LIZLLL(relationFetchScene, 0L, 0L, iBDNetworkTagContextProvider);
                RelationFetchResponse first = tripleLIZLLL.getFirst();
                Throwable second = tripleLIZLLL.getSecond();
                if (second != null) {
                    IMLog.e("RelationFetchManager", second);
                }
                relationFetchManager.LJIILJJIL(jLIZLLL, first);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doShareSortFetchSync [");
                sb2.append(relationFetchScene);
                sb2.append(']');
                relationFetchManager.LJIIJJI(StringBuilderCache.release(sb2));
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public static final Object call$3(ACallableS129S0200000_36 aCallableS129S0200000_36) {
        ArrayList arrayList;
        List<String> arrayList2;
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        String str = ((FansGroupGuideAfterCreateCellUI) aCallableS129S0200000_36.l0).conversationId;
        if (str == null) {
            str = "";
        }
        List listLJIIJ = GroupMemberManager.LJIIJ(str);
        List<RecommendFans> listLJJLIIIJLJLI = ((RecommendFansResponse) aCallableS129S0200000_36.l1).LJJLIIIJLJLI();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (listLJJLIIIJLJLI != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(((RecommendFans) it.next()).LIZIZ());
            }
        }
        if (linkedHashSet.isEmpty()) {
            ((FansGroupGuideAfterCreateCellUI) aCallableS129S0200000_36.l0).enterFullPageAddMember();
        } else {
            IIMInternalService iIMInternalService = IMInternalProxy.get();
            if (iIMInternalService != null) {
                final ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((IMContact) it2.next()).getUidS());
                }
                if (listLJIIJ != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJ, 10));
                    Iterator it3 = listLJIIJ.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((IMContact) it3.next()).getUidS());
                    }
                } else {
                    arrayList = null;
                }
                FragmentActivity activity = ((FansGroupGuideAfterCreateCellUI) aCallableS129S0200000_36.l0).getMHolderContext().getActivity();
                if ((activity instanceof FragmentActivity) && activity != null) {
                    final FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI = (FansGroupGuideAfterCreateCellUI) aCallableS129S0200000_36.l0;
                    IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
                    C1839780xrp c1839780xrp = new C1839780xrp();
                    C1841200xu7 c1841200xu7 = new C1841200xu7("inject_user_2", 0, 0, null, null, null, 0, 254);
                    c1841200xu7.LJIIJ = CollectionsKt___CollectionsKt.toList(linkedHashSet);
                    List<C1841200xu7> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1841200xu7);
                    Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
                    c1839780xrp.LIZ = listMutableListOf;
                    c1839780xrp.LJFF = new C1840670xtG("邀请铁粉", new C1840600xt9(0));
                    List<C1839780xrp> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(c1839780xrp);
                    Intrinsics.checkNotNullParameter(listMutableListOf2, "<set-?>");
                    iMContactSelectDataConfig.LIZ = listMutableListOf2;
                    IIMContactSelectPanelService contactSelectPanelService = iIMInternalService.getContactSelectPanelService();
                    ContactParams.Builder builder = new ContactParams.Builder();
                    SearchParams.Builder builder2 = new SearchParams.Builder();
                    builder2.searchHeightType(SearchHeightType.SHORT);
                    builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lqs
                        public Disposable LIZ;

                        @Override // X.InterfaceC383400Etr
                        public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                            Intrinsics.checkNotNullParameter(keyword, "keyword");
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                            this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$1$doSearch$2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                                    List<IMContact> list2 = list;
                                    Intrinsics.checkNotNullParameter(list2, "list");
                                    return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                                }
                            }, 18)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$1$doSearch$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                                    searchCallback.invoke(keyword, list, null);
                                    return Unit.INSTANCE;
                                }
                            }, 43), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$1$doSearch$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                    searchCallback.invoke(keyword, null, th);
                                    return Unit.INSTANCE;
                                }
                            }, 43));
                        }
                    };
                    builder.LIZ.LJI = builder2.build();
                    ListParams.Builder builder3 = new ListParams.Builder();
                    builder3.chooseMode(C1839590xrW.LIZIZ);
                    builder3.showType(ShowType.HIGH);
                    List<String> defaultSelectedList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                    builder3.getClass();
                    Intrinsics.checkNotNullParameter(defaultSelectedList, "defaultSelectedList");
                    builder3.LJ = defaultSelectedList;
                    AFLambdaS421S0000000_8 detailProvider = AFLambdaS421S0000000_8.get$arr$(87);
                    Intrinsics.checkNotNullParameter(detailProvider, "detailProvider");
                    builder3.LJIILL = detailProvider;
                    if (arrayList == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)) == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    builder3.LJII = 1;
                    builder3.LJI = arrayList2;
                    builder3.LJIIIIZZ = null;
                    builder3.contactListConfig(iMContactSelectDataConfig);
                    builder.LIZIZ(builder3.build());
                    C1839420xrF c1839420xrF = new C1839420xrF();
                    c1839420xrF.LIZ = "一键邀请";
                    c1839420xrF.LIZLLL = new AbstractC1839390xrC() { // from class: X.0vWS
                        @Override // X.AbstractC1839390xrC, X.InterfaceC1840180xsT
                        public final boolean LIZIZ(final TextView view, List selectedList, final BottomSheetDialog bottomSheetDialog) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(selectedList, "selectedList");
                            List<String> list = arrayList3;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : selectedList) {
                                if (!list.contains(((IMContact) obj).getUidS())) {
                                    arrayList4.add(obj);
                                }
                            }
                            List<String> list2 = arrayList3;
                            final ArrayList arrayList5 = new ArrayList();
                            for (Object obj2 : list2) {
                                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectedList, 10));
                                Iterator it4 = selectedList.iterator();
                                while (it4.hasNext()) {
                                    arrayList6.add(((IMContact) it4.next()).getUidS());
                                }
                                if (arrayList6.contains(obj2)) {
                                    arrayList5.add(obj2);
                                }
                            }
                            if (arrayList4.isEmpty()) {
                                FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI2 = fansGroupGuideAfterCreateCellUI;
                                Context context = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                fansGroupGuideAfterCreateCellUI2.sendInviteCard(context, arrayList5, fansGroupGuideAfterCreateCellUI.conversationId);
                                FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI3 = fansGroupGuideAfterCreateCellUI;
                                fansGroupGuideAfterCreateCellUI3.inviteFrequency(fansGroupGuideAfterCreateCellUI3.conversationId);
                                if (bottomSheetDialog != null) {
                                    bottomSheetDialog.dismiss();
                                    return true;
                                }
                                return true;
                            }
                            FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI4 = fansGroupGuideAfterCreateCellUI;
                            Context context2 = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            final FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI5 = fansGroupGuideAfterCreateCellUI;
                            fansGroupGuideAfterCreateCellUI4.inviteMemberDirectly(context2, arrayList4, fansGroupGuideAfterCreateCellUI5.conversationId, bottomSheetDialog, new Function3<CheckMsgInfo, IMError, List<? extends Member>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI$enterChooseContact$1$2$3$onClick$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v1, types: [com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupguideaftercreate.FansGroupGuideAfterCreateCellUI] */
                                /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
                                /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
                                /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(CheckMsgInfo checkMsgInfo, IMError iMError, List<? extends Member> list3) throws Resources.NotFoundException {
                                    Integer statusCode;
                                    ?? EmptyList;
                                    CheckMsgInfo checkMsgInfo2 = checkMsgInfo;
                                    IMError iMError2 = iMError;
                                    List<? extends Member> list4 = list3;
                                    if (checkMsgInfo2 == null || ((statusCode = checkMsgInfo2.getStatusCode()) != null && statusCode.intValue() == 0)) {
                                        FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI6 = fansGroupGuideAfterCreateCellUI5;
                                        Context context3 = view.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                        fansGroupGuideAfterCreateCellUI6.sendInviteCard(context3, arrayList5, fansGroupGuideAfterCreateCellUI5.conversationId);
                                        FansGroupGuideAfterCreateCellUI fansGroupGuideAfterCreateCellUI7 = fansGroupGuideAfterCreateCellUI5;
                                        fansGroupGuideAfterCreateCellUI7.inviteFrequency(fansGroupGuideAfterCreateCellUI7.conversationId);
                                        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                                        if (bottomSheetDialog2 != null) {
                                            bottomSheetDialog2.dismiss();
                                        }
                                    } else {
                                        C1835800xlP.LJ(checkMsgInfo2, iMError2);
                                        ?? r3 = fansGroupGuideAfterCreateCellUI5;
                                        Context context4 = view.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                        String str2 = fansGroupGuideAfterCreateCellUI5.conversationId;
                                        Intrinsics.checkNotNull(str2);
                                        if (list4 != null) {
                                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                            Iterator it5 = list4.iterator();
                                            while (it5.hasNext()) {
                                                EmptyList.add(String.valueOf(((Member) it5.next()).getUid()));
                                            }
                                        } else {
                                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        r3.parseCheckMsg(context4, str2, checkMsgInfo2, EmptyList, arrayList5, bottomSheetDialog);
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                            return true;
                        }
                    };
                    C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                    Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                    builder.LIZ.LJIILL = mainBtnParams;
                    contactSelectPanelService.startContactSelectPanel(activity, builder.build());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS129S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
