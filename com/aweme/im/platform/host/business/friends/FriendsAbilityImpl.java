package com.aweme.im.platform.host.business.friends;

import X.C03WM;
import X.C104F;
import X.C1405130mYm;
import X.C1726340uur;
import X.C1857870yL0;
import X.C1857880yL1;
import X.C1857890yL2;
import X.C1857900yL3;
import X.C1857920yL5;
import X.C19308410Zb;
import X.C19311510a6;
import X.C19362310iI;
import X.C19380310lC;
import X.C19391710n2;
import X.C194921117s;
import X.C1DCZ;
import X.C1I30;
import X.C1I31;
import X.C2381141I2z;
import X.C379470EnW;
import X.C379630Enm;
import X.C381700Er7;
import X.C382480EsN;
import X.C397640Fbj;
import X.C470940ISb;
import X.C854700XYb;
import X.InterfaceC1851520yAl;
import X.InterfaceC19311910aA;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AObjectS175S0100000_38;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.friends.wrapper.AddMateActionTypeStub;
import com.aweme.im.platform.host.business.friends.wrapper.AddMateResponseStub;
import com.aweme.im.platform.host.business.friends.wrapper.TransitionSceneStub;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendsSyncConfig;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.friends.service.IRecommendDependentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.follow.SRFollowType;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.services.RecommendDependentImpl;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateActionType;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendsAbilityImpl implements InterfaceC1851520yAl {
    public static final FriendsAbilityImpl LIZ = new FriendsAbilityImpl();

    @Override // X.InterfaceC1851520yAl
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJ() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJI() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIII() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIJIIJI() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIJL() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIJLIJ() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJJJJ() {
    }

    @Override // X.InterfaceC1851520yAl
    public final TransitionSceneStub LJIJJ() {
        return TransitionSceneStub.IM_SKYLINE;
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LIZ() {
        return CloseFriendsRelationService.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1851520yAl
    public final int LIZIZ() {
        return C194921117s.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1851520yAl
    public final int LIZJ() {
        return CloseFriendsRelationService.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LIZLLL() {
        return CloseFriendsRelationService.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC1851520yAl
    public final String LJ() {
        return C194921117s.LIZIZ.LJ();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJIIIIZZ() {
        return C19362310iI.LIZIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJIIJ() {
        return C194921117s.LIZIZ.LJIIJ();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJIIJJI() {
        return C1I30.LIZIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJJIIZ() {
        return C19362310iI.LIZIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJJIJIL() {
        return StoryExpService.INSTANCE.isNewStoryListEnable();
    }

    @Override // X.InterfaceC1851520yAl
    public final long getOnboardingTimeStamp() {
        return CloseFriendsRelationService.LIZIZ.getOnboardingTimeStamp();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean isExperimentOn() {
        return C194921117s.LIZIZ.isExperimentOn();
    }

    @Override // X.InterfaceC1851520yAl
    public final Observable LJJJJ() {
        return CloseFriendsDataService.INSTANCE.ensureDataSyncReady(new CloseFriendsSyncConfig("UserActivePrivacy"));
    }

    @Override // X.InterfaceC1851520yAl
    public final Observable<C397640Fbj> LJJIFFI() {
        Observable observableLJIJ = C19391710n2.LIZIZ.LJIJ(100, 0, 23, true);
        if (observableLJIJ != null) {
            return observableLJIJ.map(new AFunctionS470S0100000_38(AFLambdaS360S0000000_8.get$arr$(129), 0));
        }
        return null;
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJIIIZ(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJIIZILJ(String str) {
        return CloseFriendsDataService.INSTANCE.LJIILJJIL(str).isForwardCf();
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIJ(C1I31 skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        C1I30.LIZIZ.LIZ(new C2381141I2z(skyline));
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJJJI(C1I31 skyline) {
        Intrinsics.checkNotNullParameter(skyline, "skyline");
        C1I30.LIZIZ.LIZIZ(new C2381141I2z(skyline));
    }

    @Override // X.InterfaceC1851520yAl
    public final C1726340uur LJFF(String str) {
        C382480EsN c382480EsNLJFF = CloseFriendsRelationService.LIZIZ.LJFF(str);
        if (c382480EsNLJFF != null) {
            return new C1726340uur(c382480EsNLJFF.LIZJ, c382480EsNLJFF.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJJIJIIJIL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1DCZ.LIZIZ.LIZ().LIZIZ("im freiends ability", uid);
    }

    @Override // X.InterfaceC1851520yAl
    public final int LJJJ(MateRelationStructData mateRelationStructData) {
        if (mateRelationStructData.getMateStatus() == 1) {
            return 3;
        }
        if (mateRelationStructData.getMateApplyReverse() == 1) {
            return 2;
        }
        if (C19308410Zb.LIZLLL(mateRelationStructData)) {
            return 1;
        }
        return 0;
    }

    @Override // X.InterfaceC1851520yAl
    public final int LJJIIJ(String str) {
        SRFollowType sRFollowType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadUtils.isMainThread() = ");
        sb.append(C470940ISb.LIZ());
        IMLog.LIZIZ("InMainThread", StringBuilderCache.release(sb));
        if (C470940ISb.LIZ() || (sRFollowType = (SRFollowType) C1DCZ.LIZIZ.LIZ().LIZLLL(str).LIZIZ()) == null) {
            return 0;
        }
        return sRFollowType.getValue();
    }

    @Override // X.InterfaceC1851520yAl
    public final boolean LJJJI(String str) {
        C379630Enm result;
        if (str == null) {
            return false;
        }
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTable = ApiTable.FamiliarConfidence;
        if (c381700Er7.LJJIFFI(apiTable)) {
            return C1DCZ.LIZIZ.LIZ().LJ("im friends ability", str);
        }
        if (C470940ISb.LIZ() || (result = c381700Er7.LJIIIIZZ(apiTable, C379470EnW.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(str))).get().getResult()) == null || result.LJFF == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJJIL(C1857900yL3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C104F c104fLJIILL = C19362310iI.LIZIZ.LJIILL();
        int i = params.LIZ;
        switch (i) {
            case 28:
                i = 28;
                break;
            case 29:
                i = 29;
                break;
            case 30:
                i = 30;
                break;
            case 31:
                i = 31;
                break;
        }
        RxExtKt.LIZ(c104fLJIILL.LIZ(new C03WM(i, params.LIZIZ))).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(5), 0), new AConsumerS125S0100000_38(new Function1<Throwable, Unit>() { // from class: com.aweme.im.platform.host.business.friends.FriendsAbilityImpl$mateReport$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mateReport error: ");
                sb.append(th);
                IMLog.i(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 0));
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIL(String str, Function0 function0) {
        C194921117s.LIZIZ.LJFF(str, function0, false);
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJI(LifecycleOwner lifecycleOwner, Function1<? super List<String>, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C194921117s.LIZIZ.LJI(lifecycleOwner, callback);
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJII(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        CloseFriendsRelationService.LIZIZ.LJII(i, uid);
    }

    @Override // X.InterfaceC1851520yAl
    public final DialogFragment LJJJJIZL(FragmentManager fragmentManager, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return C194921117s.LIZIZ.LJIILLIIL(fragmentManager, "online_status", new CloseFriendsInviteDialogConfig("im_online_setting", "online_status"), function0);
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIL(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IRecommendDependentService iRecommendDependentServiceCreateIRecommendDependentServicebyMonsterPlugin = RecommendDependentImpl.createIRecommendDependentServicebyMonsterPlugin(false);
        TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams("find_friends", "", 0, false, -1, null, null);
        tokenShareDialogParams.setNeedMobShow(true);
        tokenShareDialogParams.setTargetChannelKey("weixin");
        tokenShareDialogParams.setForceNewStyle(true);
        if (z) {
            tokenShareDialogParams.setWechatDowngrade(true);
        }
        iRecommendDependentServiceCreateIRecommendDependentServicebyMonsterPlugin.inviteFriendsByChannel(activity, tokenShareDialogParams);
    }

    @Override // X.InterfaceC1851520yAl
    public final Disposable LJIJJLI(String uid, LifecycleOwner owner, Observer<C1726340uur> observer) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        return CloseFriendsRelationService.LIZIZ.u8(uid).e3(owner, new AObjectS175S0100000_38(observer, 0));
    }

    @Override // X.InterfaceC1851520yAl
    public final String LJIILL(RecommendTemplateStruct recommendTemplateStruct, String str, RecommendReasonData recommendReasonData, User user) {
        return C19391710n2.LIZIZ.LJIJJLI(recommendTemplateStruct, str, recommendReasonData, new RecommendReasonRevealParams(user));
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJIIJZLJL(Activity activity, C1857870yL0 userParams, C1857880yL1 addMateExtraParams, C1857920yL5 c1857920yL5, final C1857890yL2 c1857890yL2) {
        AddMateActionType addMateActionType;
        Intrinsics.checkNotNullParameter(userParams, "userParams");
        Intrinsics.checkNotNullParameter(addMateExtraParams, "addMateExtraParams");
        C1DCZ.LIZIZ.LIZJ().LIZ();
        MateOperator mateOperator = MateOperator.LIZ;
        C19311510a6 c19311510a6 = new C19311510a6(userParams.LIZ);
        c19311510a6.LIZIZ = userParams.LIZIZ;
        AddMateActionTypeStub addMateActionTypeStub = userParams.LIZJ;
        if (addMateActionTypeStub != null) {
            int i = C1405130mYm.LIZIZ[addMateActionTypeStub.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        addMateActionType = AddMateActionType.PASS;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    addMateActionType = AddMateActionType.ADD;
                }
            } else {
                addMateActionType = AddMateActionType.DEFAULT;
            }
        } else {
            addMateActionType = null;
        }
        c19311510a6.LIZJ = addMateActionType;
        c19311510a6.LIZLLL = null;
        c19311510a6.LJ = null;
        c19311510a6.LJFF = false;
        c19311510a6.LJI = null;
        AddMateExtraParams addMateExtraParams2 = new AddMateExtraParams();
        addMateExtraParams.getClass();
        addMateExtraParams2.LJI = "";
        addMateExtraParams2.LJII = addMateExtraParams.LIZIZ;
        addMateExtraParams2.LJIIIIZZ = addMateExtraParams.LIZJ;
        addMateExtraParams2.LJIIIZ = addMateExtraParams.LIZLLL;
        addMateExtraParams2.LJIIJ = "";
        addMateExtraParams2.LJIIL = "";
        addMateExtraParams2.LIZLLL = addMateExtraParams.LIZ;
        Intrinsics.checkNotNullParameter(c1857920yL5, "<this>");
        C19380310lC c19380310lC = new C19380310lC(c1857920yL5);
        Intrinsics.checkNotNullParameter(c1857890yL2, "<this>");
        mateOperator.LIZ(activity, addMateExtraParams2, c19311510a6, c19380310lC, new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10al
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
                c1857890yL2.LIZIZ();
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
                c1857890yL2.LJJJJJ();
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                AddMateResponse addMateResponse = (AddMateResponse) operateMateResponse;
                InterfaceC19315710am interfaceC19315710am = c1857890yL2;
                if (addMateResponse != null) {
                    new AddMateResponseStub();
                    addMateResponse.getMateInfo();
                    addMateResponse.getFollowStatus();
                }
                interfaceC19315710am.LIZ();
            }
        });
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJJII(Context context, int i, String enterFrom, String previousPage, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        C854700XYb c854700XYb = new C854700XYb();
        c854700XYb.LIZ = i;
        c854700XYb.LIZIZ = 4;
        c854700XYb.LIZJ = enterFrom;
        c854700XYb.LIZLLL = previousPage;
        c854700XYb.LJ = str;
        if (map != null) {
            c854700XYb.LJII = map;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, c19391710n2.LJIILJJIL(context, c854700XYb.LIZ()));
    }

    @Override // X.InterfaceC1851520yAl
    public final void LJIJI(String uid, int i, String enterFrom, String previousPage, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Map<String, String> extraMob) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        CloseFriendsRelationService.LIZIZ.s8(uid, i, 7, enterFrom, previousPage, new ALambdaS907S0100000_23(function0, (Function0<Unit>) 0), function1, extraMob);
    }
}
