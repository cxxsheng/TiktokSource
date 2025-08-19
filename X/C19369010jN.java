package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.userview.AddMateComponentComposer;
import com.ss.android.ugc.aweme.userview.RecommendNegativeComponentComposer;
import com.ss.android.ugc.aweme.userview.UserAvatarComponentComposer;
import com.ss.android.ugc.aweme.userview.UserNameComponentComposer;
import com.ss.android.ugc.aweme.userview.avatar.UserAvatarLogic;
import com.ss.android.ugc.aweme.userview.dislike.RecommendMateNegativeLogic;
import com.ss.android.ugc.aweme.userview.mate.AddMateLogic;
import com.ss.android.ugc.aweme.userview.name.UserNameLogic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19369010jN {
    public static final InterfaceC19345210fX LIZIZ() {
        RelationService.INSTANCE.userViewService().LIZ();
        return new InterfaceC19345210fX() { // from class: X.10jZ
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.10jB] */
    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.10jA] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.10jC] */
    public static final InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> LIZ(C19368510jI context, Function1<? super AddMateComponentComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(init, "init");
        AddMateComponentComposer addMateComponentComposer = new AddMateComponentComposer(context);
        init.invoke(addMateComponentComposer);
        C19345910fe c19345910feInvoke = addMateComponentComposer.LIZIZ.invoke();
        LIZIZ();
        C19369310jQ c19369310jQ = C19369310jQ.LIZ;
        C19368510jI c19368510jI = addMateComponentComposer.LIZ;
        final C19367510j8 c19367510j8 = new C19367510j8();
        Function1<? super C19367510j8, Unit> init2 = addMateComponentComposer.LIZJ;
        Intrinsics.checkNotNullParameter(init2, "init");
        init2.invoke(c19367510j8);
        final ?? r2 = new InterfaceC19312310aE() { // from class: X.10jC
            @Override // X.InterfaceC19312310aE
            public final void onDialogDismiss() {
                Function0<Unit> function0 = c19367510j8.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC19312310aE
            public final void onDialogShow() {
                Function0<Unit> function0 = c19367510j8.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        final ?? r1 = new InterfaceC19311910aA<AddMateResponse>() { // from class: X.10jA
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
                Function0<Unit> function0 = c19367510j8.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                c19367510j8.getClass();
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
                c19367510j8.getClass();
            }
        };
        AddMateLogic addMateLogicLIZ = c19369310jQ.LIZ(c19368510jI, c19345910feInvoke, new InterfaceC19368210jF(c19367510j8, r2, r1) { // from class: X.10jB
            public final C19367310j6 LIZ;

            @Override // X.InterfaceC19368210jF
            public final InterfaceC19368310jG LIZ() {
                return this.LIZ;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.10j6] */
            {
                this.LIZ = new InterfaceC19368310jG() { // from class: X.10j6
                    @Override // X.InterfaceC19368310jG
                    public final void LIZ(Activity activity, C19345910fe config, C19366110iu state) {
                        C19360110hw c19360110hw;
                        User user;
                        String uid;
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Function3<? super Activity, ? super C19345910fe, ? super C19366110iu, Boolean> function3 = c19367510j8.LIZ;
                        if ((function3 != null && function3.invoke(activity, config, state).booleanValue()) || (c19360110hw = state.LIZ) == null || (user = c19360110hw.LIZ) == null || (uid = user.getUid()) == null) {
                            return;
                        }
                        C1DCZ.LIZIZ.LIZJ().LIZ();
                        MateOperator mateOperator = MateOperator.LIZ;
                        C19311510a6 c19311510a6 = new C19311510a6(uid);
                        c19311510a6.LIZIZ = state.LIZ.LIZ;
                        AddMateExtraParams addMateExtraParams = config.LIZ;
                        if (addMateExtraParams == null) {
                            addMateExtraParams = new AddMateExtraParams();
                        }
                        mateOperator.LIZ(activity, addMateExtraParams, c19311510a6, r2, r1);
                    }
                };
            }
        });
        AddMateComponentComposer.UIComposer uIComposer = new AddMateComponentComposer.UIComposer(addMateComponentComposer);
        Function1<? super AddMateComponentComposer.UIComposer, Unit> init3 = addMateComponentComposer.LIZLLL;
        Intrinsics.checkNotNullParameter(init3, "init");
        init3.invoke(uIComposer);
        LIZIZ();
        return RelationService.INSTANCE.userViewService().LJFF(addMateComponentComposer.LIZ, c19345910feInvoke, addMateLogicLIZ, c19369310jQ.LIZIZ(addMateComponentComposer.LIZ, (InterfaceC19367210j5) uIComposer.LIZ.invoke(), uIComposer.LIZIZ, addMateLogicLIZ));
    }

    public static final InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> LIZJ(C19368510jI context, Function1<? super RecommendNegativeComponentComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(init, "init");
        RecommendNegativeComponentComposer recommendNegativeComponentComposer = new RecommendNegativeComponentComposer(context);
        init.invoke(recommendNegativeComponentComposer);
        C19357310hU c19357310hUInvoke = recommendNegativeComponentComposer.LIZIZ.invoke();
        LIZIZ();
        C19338910eW c19338910eW = C19338910eW.LIZ;
        RecommendMateNegativeLogic recommendMateNegativeLogicLIZ = c19338910eW.LIZ(recommendNegativeComponentComposer.LIZ, c19357310hUInvoke);
        C19369810jV c19369810jV = new C19369810jV();
        Function1<? super C19369810jV, Unit> init2 = recommendNegativeComponentComposer.LIZJ;
        Intrinsics.checkNotNullParameter(init2, "init");
        init2.invoke(c19369810jV);
        final C19368810jL c19368810jL = new C19368810jL();
        c19369810jV.LIZ.invoke(c19368810jL);
        recommendMateNegativeLogicLIZ.LJFF = new InterfaceC19357510hW() { // from class: X.10jM
            @Override // X.InterfaceC19357510hW
            public final void LIZ() {
                c19368810jL.getClass();
            }

            @Override // X.InterfaceC19357510hW
            public final void LIZIZ(Throwable tr) {
                Intrinsics.checkNotNullParameter(tr, "tr");
                c19368810jL.getClass();
            }

            @Override // X.InterfaceC19357510hW
            public final void LIZJ(boolean z, boolean z2) {
                Function2<? super Boolean, ? super Boolean, Unit> function2 = c19368810jL.LIZ;
                if (function2 != null) {
                    function2.invoke(Boolean.valueOf(z), Boolean.valueOf(z2));
                }
            }
        };
        LIZIZ();
        C19368510jI c19368510jI = recommendNegativeComponentComposer.LIZ;
        RecommendNegativeComponentComposer.UIComposer uIComposer = new RecommendNegativeComponentComposer.UIComposer(recommendNegativeComponentComposer);
        Function1<? super RecommendNegativeComponentComposer.UIComposer, Unit> init3 = recommendNegativeComponentComposer.LIZLLL;
        Intrinsics.checkNotNullParameter(init3, "init");
        init3.invoke(uIComposer);
        return RelationService.INSTANCE.userViewService().LIZLLL(recommendNegativeComponentComposer.LIZ, c19357310hUInvoke, recommendMateNegativeLogicLIZ, c19338910eW.LIZIZ(c19368510jI, uIComposer.LIZIZ.invoke(), recommendMateNegativeLogicLIZ));
    }

    public static final InterfaceC19374710kI<InterfaceC19373110k2, C19373010k1, InterfaceC19372810jz> LIZLLL(C19368510jI context, Function1<? super UserAvatarComponentComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(init, "init");
        UserAvatarComponentComposer userAvatarComponentComposer = new UserAvatarComponentComposer(context);
        init.invoke(userAvatarComponentComposer);
        C19373010k1 c19373010k1Invoke = userAvatarComponentComposer.LIZIZ.invoke();
        LIZIZ();
        C19369410jR c19369410jR = C19369410jR.LIZ;
        C19368510jI c19368510jI = userAvatarComponentComposer.LIZ;
        C19369610jT c19369610jT = new C19369610jT();
        Function1<? super C19369610jT, Unit> init2 = userAvatarComponentComposer.LIZJ;
        Intrinsics.checkNotNullParameter(init2, "init");
        init2.invoke(c19369610jT);
        UserAvatarLogic userAvatarLogicLIZ = c19369410jR.LIZ(c19368510jI, c19373010k1Invoke, c19369610jT.LIZ);
        LIZIZ();
        C19368510jI c19368510jI2 = userAvatarComponentComposer.LIZ;
        UserAvatarComponentComposer.UIComposer uIComposer = new UserAvatarComponentComposer.UIComposer(userAvatarComponentComposer);
        Function1<? super UserAvatarComponentComposer.UIComposer, Unit> init3 = userAvatarComponentComposer.LIZLLL;
        Intrinsics.checkNotNullParameter(init3, "init");
        init3.invoke(uIComposer);
        return RelationService.INSTANCE.userViewService().LIZIZ(userAvatarComponentComposer.LIZ, c19373010k1Invoke, userAvatarLogicLIZ, c19369410jR.LIZIZ(c19368510jI2, uIComposer.LIZ.invoke(), userAvatarLogicLIZ));
    }

    public static final InterfaceC19374710kI<InterfaceC19371310jk, C19370010jX, InterfaceC19371510jm> LJ(C19368510jI context, Function1<? super UserNameComponentComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(init, "init");
        UserNameComponentComposer userNameComponentComposer = new UserNameComponentComposer(context);
        init.invoke(userNameComponentComposer);
        C19370010jX c19370010jXInvoke = userNameComponentComposer.LIZIZ.invoke();
        LIZIZ();
        C19369510jS c19369510jS = C19369510jS.LIZ;
        C19368510jI c19368510jI = userNameComponentComposer.LIZ;
        C19369710jU c19369710jU = new C19369710jU();
        Function1<? super C19369710jU, Unit> init2 = userNameComponentComposer.LIZJ;
        Intrinsics.checkNotNullParameter(init2, "init");
        init2.invoke(c19369710jU);
        UserNameLogic userNameLogicLIZ = c19369510jS.LIZ(c19368510jI, c19370010jXInvoke, c19369710jU.LIZ);
        LIZIZ();
        C19368510jI c19368510jI2 = userNameComponentComposer.LIZ;
        UserNameComponentComposer.UIComposer uIComposer = new UserNameComponentComposer.UIComposer(userNameComponentComposer);
        Function1<? super UserNameComponentComposer.UIComposer, Unit> init3 = userNameComponentComposer.LIZLLL;
        Intrinsics.checkNotNullParameter(init3, "init");
        init3.invoke(uIComposer);
        return RelationService.INSTANCE.userViewService().LJ(userNameComponentComposer.LIZ, c19370010jXInvoke, userNameLogicLIZ, c19369510jS.LIZIZ(c19368510jI2, uIComposer.LIZ.invoke(), userNameLogicLIZ));
    }
}
