package com.aweme.im.platform.host.business.relation;

import X.AbstractC2246591Cpi;
import X.AnonymousClass1053;
import X.C019C;
import X.C104P;
import X.C105O;
import X.C105U;
import X.C105V;
import X.C105W;
import X.C1081040e83;
import X.C10XW;
import X.C1376630loo;
import X.C1376710low;
import X.C1736950vBy;
import X.C192315105m;
import X.C19294910Tw;
import X.C19304810Xr;
import X.C19320110bU;
import X.C19321110be;
import X.C19322910bw;
import X.C19323410c1;
import X.C19323610c3;
import X.C19323710c4;
import X.C19323810c5;
import X.C19323910c6;
import X.C19324010c7;
import X.C19324110c8;
import X.C19326010cR;
import X.C19326110cS;
import X.C19326210cT;
import X.C19326410cV;
import X.C19326610cX;
import X.C19326710cY;
import X.C19327410cf;
import X.C19327510cg;
import X.C19334810dr;
import X.C19454810xD;
import X.C2247981Crx;
import X.C559630LqQ;
import X.C579310Mh4;
import X.C784800Ujj;
import X.InterfaceC1081930e9U;
import X.InterfaceC1085040eEV;
import X.InterfaceC1843410xxg;
import X.InterfaceC1844670xzi;
import X.InterfaceC1847830y4o;
import X.InterfaceC1847900y4v;
import X.InterfaceC19305110Xu;
import X.InterfaceC2248001Crz;
import X.InterfaceC2251081Cwx;
import X.InterfaceC2255241D8t;
import X.InterfaceC375520Eh9;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.aweme.im.platform.host.business.relation.wrapper.RelationRPServiceProxyKt$wrap$1;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.RelationSharePanelAddWeChatFriendHolder;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelWeChatFriendConfigSettings;
import com.ss.android.ugc.aweme.concatadapter.ConcatAdapter;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.invite.model.DIAweTypeEnum;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteReportParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecUserExitConfig;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes33.dex */
public final class RelationAbilityImpl implements InterfaceC1847830y4o {
    public static final RelationAbilityImpl LIZ = new RelationAbilityImpl();

    @Override // X.InterfaceC1847830y4o
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIJJLI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJII() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIII() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJIIJI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIJLIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJIL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJIL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJJLL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJJZ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJJZI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJLZIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJZ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJJI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJLJLI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJLLLLLLLZ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIJ() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLJLI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJZZI() {
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJL() {
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIJI() {
        return C019C.LIZ();
    }

    @Override // X.InterfaceC1847830y4o
    public final String LJJJJIZL() {
        return SharePanelWeChatFriendConfigSettings.LIZ();
    }

    @Override // X.InterfaceC1847830y4o
    public final void LIZJ() {
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.LIZJ();
        }
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJI() {
        return RelationService.INSTANCE.sharePanelEntryService().LJI();
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIIJ() {
        return RelationService.INSTANCE.sharePanelEntryService().LJIIJ();
    }

    @Override // X.InterfaceC1847830y4o
    public final int LJIIL() {
        RelationService.INSTANCE.sharePanelEntryService().LJIIL();
        return R.drawable.__res_0x7f0852a4;
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIILJJIL() {
        return RelationService.INSTANCE.abService().LJIILJJIL();
    }

    @Override // X.InterfaceC1847830y4o
    public final String LJJIIZI() {
        return ((C1081040e83) SharePanelWeChatFriendConfigSettings.LIZIZ.getValue()).LIZ();
    }

    @Override // X.InterfaceC1847830y4o
    public final String getUniqueKey() {
        return RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
    }

    @Override // X.InterfaceC1847830y4o
    public final RelationRPServiceProxyKt$wrap$1 rpService() {
        InterfaceC2255241D8t interfaceC2255241D8tRpService = RelationService.INSTANCE.rpService();
        Intrinsics.checkNotNullParameter(interfaceC2255241D8tRpService, "<this>");
        return new RelationRPServiceProxyKt$wrap$1(interfaceC2255241D8tRpService);
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJII(InterfaceC1844670xzi interfaceC1844670xzi) {
        return RelationService.INSTANCE.remarkNameService().LJII(interfaceC1844670xzi);
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIIIZ(Aweme aweme) {
        return RelationService.INSTANCE.sharePanelEntryService().LJIIIZ(aweme);
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIILIIL(int i) {
        return RelationService.INSTANCE.getRecUserListExitManager().LJIILIIL(i);
    }

    @Override // X.InterfaceC1847830y4o
    public final int LJIILLIIL(User user) {
        return RelationService.INSTANCE.recommendService().LJIILLIIL(user);
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJIIZILJ(Aweme aweme) {
        return RelationService.INSTANCE.rpService().LJIIZILJ(aweme);
    }

    @Override // X.InterfaceC1847830y4o
    public final int LJJJJJL(boolean z) {
        return RelationService.INSTANCE.abService().LJIIJJI();
    }

    @Override // X.InterfaceC1847830y4o
    public final Boolean LIZ(AbstractC2246591Cpi abstractC2246591Cpi) {
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            return Boolean.valueOf(familiarInviteService.LIZ(abstractC2246591Cpi));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1847830y4o
    public final void LJFF(RecyclerView.ViewHolder holder) {
        InterfaceC1081930e9U interfaceC1081930e9U;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof InterfaceC1081930e9U) && (interfaceC1081930e9U = (InterfaceC1081930e9U) holder) != null) {
            interfaceC1081930e9U.onViewAttachedToWindow();
        }
    }

    @Override // X.InterfaceC1847830y4o
    public final boolean LJJJJ(Integer num) {
        for (DIAweTypeEnum dIAweTypeEnum : DIAweTypeEnum.values()) {
            int aweType = dIAweTypeEnum.getAweType();
            if (num != null && num.intValue() == aweType) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJLIIL(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIIIZ(new C784800Ujj(uniqueKey, "message"));
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJILLIZJL(Function3<? super String, ? super String, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1376630loo c1376630loo = EnterF2fParams.Companion;
        C1376710low c1376710low = new C1376710low();
        c1376710low.LIZ = new ALambdaS949S0100000_12(callback, (Function3<? super String, ? super String, ? super Integer, Unit>) 0);
        c1376710low.LIZIZ = new ALambdaS843S0100000_12(callback, (Function3<? super String, ? super String, ? super Integer, Unit>) 1);
        c1376630loo.getClass();
        EnterF2fParams.enterF2fCallback = c1376710low;
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJLIIIJJIZ(String str) {
        InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
        C10XW c10xw = new C10XW();
        c10xw.LIZIZ = "chat";
        c10xw.LIZJ = "show_remarks";
        c10xw.LIZ = null;
        c10xw.LJFF = str;
        interfaceC19305110XuRemarkNameService.LJFF(new C19304810Xr(c10xw));
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIIJJI(String str, Function1<? super Boolean, Unit> function1) {
        RelationService.INSTANCE.sharePanelEntryService().LJIIJJI(str, function1);
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJJL(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C192315105m.LIZIZ(i, msg);
    }

    @Override // X.InterfaceC1847830y4o
    public final void LIZIZ(String str, List userList) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            familiarInviteService.LIZIZ(str, TypeIntrinsics.asMutableList(userList));
        }
    }

    @Override // X.InterfaceC1847830y4o
    public final AbstractC2246591Cpi LJJZ(Context context, InterfaceC1847900y4v message) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService != null) {
            return familiarInviteService.LJFF(context, (NoticePushMessage) message);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.10cg] */
    @Override // X.InterfaceC1847830y4o
    public final C19327510cg LJJJJJ(Context context, InterfaceC2248001Crz bizHost) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizHost, "bizHost");
        final AbsRecUserBizModule absRecUserBizModuleLJIIIZ = RelationService.INSTANCE.recUserService().LJIIIZ(context, new C2247981Crx(bizHost));
        Intrinsics.checkNotNullParameter(absRecUserBizModuleLJIIIZ, "<this>");
        return new InterfaceC1843410xxg() { // from class: X.10cg
            public final C0FFS LIZ;

            @Override // X.C15EJ
            public final Object LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1843410xxg
            public final void LJIIJJI() {
                this.LIZIZ.LJIIJJI();
            }

            @Override // X.InterfaceC1843410xxg
            public final void LJJI() {
                this.LIZIZ.LIZJ(false);
            }

            @Override // X.InterfaceC1843410xxg
            public final ConcatAdapter adapter() {
                return this.LIZIZ.adapter();
            }

            {
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1843410xxg
            public final void LJIJI(C19327410cf resp) {
                Intrinsics.checkNotNullParameter(resp, "resp");
                C0FFS c0ffs = this.LIZIZ;
                boolean z = resp.LIZ;
                int i = resp.LIZIZ;
                c0ffs.LJFF(new C19334810dr(z, i, resp.LIZJ, i));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1847830y4o
    public final C19326210cT LJJJJLI(Context context, Function0 checkVisibleCallback) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkVisibleCallback, "checkVisibleCallback");
        C19320110bU c19320110bU = new C19320110bU();
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "message";
        builder.LIZIZ = "message";
        builder.LJJ = 10;
        builder.LJIIJ = 8;
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        builder.LJJII = false;
        c19320110bU.LIZLLL = new RelationItemViewMobParams(builder);
        RelationAdapterConfig.Builder builder2 = new RelationAdapterConfig.Builder();
        C105W c105w = new C105W();
        c105w.LIZ = true;
        c105w.LJ = false;
        builder2.LIZIZ = new C105V(c105w);
        C19323410c1 c19323410c1 = new C19323410c1();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            c19323410c1.LIZ = lifecycleOwner;
        }
        C19323610c3 c19323610c3 = new C19323610c3();
        c19323610c3.LIZ = 16;
        c19323410c1.LJ = new C19323910c6(c19323610c3);
        C19321110be c19321110be = new C19321110be();
        c19321110be.LIZIZ = true;
        c19323410c1.LJI = new RelationActionConfig(c19321110be);
        C19323710c4 c19323710c4 = new C19323710c4();
        c19323710c4.LIZ = UnitUtils.dp2px(58.0d);
        c19323710c4.LIZJ = UnitUtils.dp2px(56.0d);
        c19323410c1.LIZLLL = new C19324110c8(c19323710c4);
        C19323810c5 c19323810c5 = new C19323810c5();
        c19323810c5.LIZ = 14;
        c19323410c1.LJFF = new C19324010c7(c19323810c5);
        builder2.LIZLLL = new C19322910bw(c19323410c1);
        C105U c105u = new C105U();
        c105u.LIZ = true;
        c105u.LIZIZ = UnitUtils.dp2px(56.0d);
        builder2.LIZJ = new C105O(c105u);
        c19320110bU.LJ = new RelationAdapterConfig(builder2);
        RecUserModelConfig.Builder builder3 = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LJIIJ = "message";
        c19326610cX.LIZIZ = 10;
        builder3.LIZ = new C19326710cY(c19326610cX);
        c19320110bU.LJFF = builder3.LIZ();
        RecUserExitConfig.Builder builder4 = new RecUserExitConfig.Builder();
        builder4.LIZ = true;
        builder4.LIZIZ = checkVisibleCallback;
        c19320110bU.LJI = builder4.LIZ();
        C104P c104pLIZ = c19320110bU.LIZ();
        Intrinsics.checkNotNullParameter(c104pLIZ, "<this>");
        return new C19326210cT(c104pLIZ);
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIILL(String str, String str2, Map<String, String> map) {
        RelationService.INSTANCE.mobService().LJIILL(str, str2, map);
    }

    @Override // X.InterfaceC1847830y4o
    public final C19327410cf LJJIZ(int i, boolean z, boolean z2) {
        new C19334810dr(z, i, z2, i);
        return new C19327410cf(z, i, z2);
    }

    @Override // X.InterfaceC1847830y4o
    public final EnterF2fParams LJJJLL(String enterFrom, String enterMethod, HashMap map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EnterF2fParams enterF2fParams = new EnterF2fParams();
        enterF2fParams.setEnterMethodLog(enterMethod);
        enterF2fParams.setEnterFromLog(enterFrom);
        enterF2fParams.setExtMobParams(map);
        return enterF2fParams;
    }

    @Override // X.InterfaceC1847830y4o
    public final C19326210cT LJJLJ(IncentiveChatSearchShareFragment lifecycleOwner, String str, String str2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C19320110bU c19320110bU = new C19320110bU();
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZJ = "invite_chat_panel";
        builder.LIZ = "invite_chat_panel";
        builder.LJ = str;
        builder.LJFF = str2;
        builder.LJJ = 1008;
        builder.LJIIJ = 353;
        builder.LJIIIZ = 12;
        RelationItemViewMobParams relationItemViewMobParams = new RelationItemViewMobParams(builder);
        AnonymousClass1053 anonymousClass1053 = AnonymousClass1053.LIZ;
        Intrinsics.checkNotNullParameter(anonymousClass1053, "<set-?>");
        c19320110bU.LIZIZ = anonymousClass1053;
        c19320110bU.LIZLLL = relationItemViewMobParams;
        RecUserModelConfig.Builder builder2 = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LJIIJ = "incentive_chat_friends_list";
        c19326610cX.LIZ = 20;
        c19326610cX.LIZIZ = 1008;
        builder2.LIZ = new C19326710cY(c19326610cX);
        c19320110bU.LJFF = builder2.LIZ();
        RelationAdapterConfig.Builder builder3 = new RelationAdapterConfig.Builder();
        builder3.LIZ = lifecycleOwner;
        C19323410c1 c19323410c1 = new C19323410c1();
        C19321110be c19321110be = new C19321110be();
        c19321110be.LIZ = false;
        c19321110be.LJIIIIZZ = 3;
        c19323410c1.LJI = new RelationActionConfig(c19321110be);
        C19323710c4 c19323710c4 = new C19323710c4();
        c19323710c4.LIZ = UnitUtils.dp2px(58.0d);
        c19323710c4.LIZJ = UnitUtils.dp2px(56.0d);
        c19323410c1.LIZLLL = new C19324110c8(c19323710c4);
        C19323610c3 c19323610c3 = new C19323610c3();
        c19323610c3.LIZ = 15;
        c19323410c1.LJ = new C19323910c6(c19323610c3);
        C19323810c5 c19323810c5 = new C19323810c5();
        c19323810c5.LIZ = 14;
        c19323410c1.LJFF = new C19324010c7(c19323810c5);
        C105W c105w = new C105W();
        c105w.LIZ = false;
        c105w.LIZIZ = "朋友推荐";
        builder3.LIZIZ = new C105V(c105w);
        builder3.LIZLLL = new C19322910bw(c19323410c1);
        c19320110bU.LJ = new RelationAdapterConfig(builder3);
        RecUserExitConfig.Builder builder4 = new RecUserExitConfig.Builder();
        builder4.LIZ = false;
        c19320110bU.LJI = builder4.LIZ();
        C104P c104pLIZ = c19320110bU.LIZ();
        Intrinsics.checkNotNullParameter(c104pLIZ, "<this>");
        return new C19326210cT(c104pLIZ);
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJIIIIZZ(String str, String str2, String str3, String str4) {
        RelationService.INSTANCE.mobService().LJIIIIZZ(str, str2, str3, str4);
    }

    @Override // X.InterfaceC1847830y4o
    public final String LJJI(InterfaceC375520Eh9 interfaceC375520Eh9, boolean z, boolean z2, boolean z3) {
        int iLJ;
        IMUser iMUser = (IMUser) interfaceC375520Eh9;
        if (iMUser == null) {
            iLJ = 0;
        } else {
            IMUser.Companion.getClass();
            iLJ = C19294910Tw.LJ(IMUser.Companion.LIZLLL(iMUser));
        }
        return C19294910Tw.LIZIZ(iLJ, z, z2, z3);
    }

    @Override // X.InterfaceC1847830y4o
    public final RecyclerView.ViewHolder LJJLIL(ViewGroup parent, String str, boolean z, Function0<Unit> clickCallBack) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        InterfaceC1085040eEV interfaceC1085040eEVSharePanelEntryService = RelationService.INSTANCE.sharePanelEntryService();
        C19326110cS c19326110cS = new C19326110cS();
        c19326110cS.LIZ = str;
        c19326110cS.LIZIZ = clickCallBack;
        c19326110cS.LIZJ = z;
        RelationSharePanelAddWeChatFriendHolder relationSharePanelAddWeChatFriendHolderLJII = interfaceC1085040eEVSharePanelEntryService.LJII(parent, new C19326010cR(c19326110cS));
        relationSharePanelAddWeChatFriendHolderLJII.getClass();
        return relationSharePanelAddWeChatFriendHolderLJII;
    }

    @Override // X.InterfaceC1847830y4o
    public final void LJJJJI(int i, C19326410cV content, Message message, String showType) {
        String functionType;
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(showType, "showType");
        InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
        if (familiarInviteService == null) {
            return;
        }
        DirectInviteContent directInviteContent = (DirectInviteContent) content.LIZ;
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        FamiliarInviteReportParam familiarInviteReportParam = new FamiliarInviteReportParam();
        familiarInviteReportParam.LIZJ = directInviteContent.getOwnerId();
        familiarInviteReportParam.LIZLLL = directInviteContent.getItemIdStr();
        String strValueOf = String.valueOf(message.getSender());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        familiarInviteReportParam.LJIJ = strValueOf;
        familiarInviteReportParam.LJIJI = showType;
        Integer numValueOf = Integer.valueOf(directInviteContent.getType());
        DIAweTypeEnum[] dIAweTypeEnumArrValues = DIAweTypeEnum.values();
        int length = dIAweTypeEnumArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                DIAweTypeEnum dIAweTypeEnum = dIAweTypeEnumArrValues[i2];
                int aweType = dIAweTypeEnum.getAweType();
                if (numValueOf != null && numValueOf.intValue() == aweType) {
                    functionType = dIAweTypeEnum.getFunctionType();
                    break;
                }
                i2++;
            } else {
                functionType = "";
                break;
            }
        }
        Intrinsics.checkNotNullParameter(functionType, "<set-?>");
        familiarInviteReportParam.LJFF = functionType;
        if (TextUtils.equals(uid, String.valueOf(message.getSender()))) {
            str = "send";
        } else {
            str = "receive";
        }
        familiarInviteReportParam.LJIJJ = str;
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown reportType ");
                sb.append(i);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                return;
            }
            familiarInviteService.LJIILIIL();
            C19454810xD.LIZ.LIZ(familiarInviteReportParam);
            return;
        }
        familiarInviteService.LJIILIIL();
        C19454810xD.LIZ.LIZIZ(familiarInviteReportParam);
    }
}
