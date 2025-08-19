package Y;

import X.AnonymousClass1108;
import X.AnonymousClass1117;
import X.C0LWJ;
import X.C103N;
import X.C103O;
import X.C10TZ;
import X.C10VI;
import X.C10XW;
import X.C10ZO;
import X.C10ZV;
import X.C19301210Wh;
import X.C19301510Wk;
import X.C19304610Xp;
import X.C19311010a1;
import X.C19315810an;
import X.C19317010az;
import X.C19317810b7;
import X.C19340810ep;
import X.C19342510f6;
import X.C19342710f8;
import X.C19344110fM;
import X.C19345910fe;
import X.C19348710g6;
import X.C19362310iI;
import X.C19442610vF;
import X.C2262271DZu;
import X.C404860FnN;
import X.C821320W3r;
import X.InterfaceC19301610Wl;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.pad_api.profile.IPadProfileMobService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.RelationReasonPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.setting.adapter.BlackHolder;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.MateRelationStructData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObjectS327S0100000_38 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$12(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        return ((UserPresenter) aObjectS327S0100000_38.l0).lambda$handleUserInfoUpdateResult$7((C821320W3r) obj);
    }

    public static final Object invoke$22(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        return BlackHolder.lambda$new$0((Activity) aObjectS327S0100000_38.l0, (C0LWJ) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            default:
                return null;
        }
    }

    public AObjectS327S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = (LifecycleOwner) aObjectS327S0100000_38.l0;
        return null;
    }

    public static final Object invoke$13(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C821320W3r c821320W3r = (C821320W3r) obj;
        c821320W3r.LIZLLL = ((C19304610Xp) aObjectS327S0100000_38.l0).d;
        c821320W3r.LJ = 0;
        return null;
    }

    public static final Object invoke$16(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = (AbsFragment) aObjectS327S0100000_38.l0;
        return null;
    }

    public static final Object invoke$2(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = (LifecycleOwner) aObjectS327S0100000_38.l0;
        return null;
    }

    public static final Object invoke$24(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        BlackListActivity blackListActivity = (BlackListActivity) aObjectS327S0100000_38.l0;
        blackListActivity.getClass();
        ((C0LWJ) obj).LIZ = blackListActivity;
        return null;
    }

    public static final Object invoke$25(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        BlackListActivity blackListActivity = (BlackListActivity) aObjectS327S0100000_38.l0;
        blackListActivity.getClass();
        ((C0LWJ) obj).LIZ = blackListActivity;
        return null;
    }

    public static final Object invoke$26(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        BlackListActivity blackListActivity = (BlackListActivity) aObjectS327S0100000_38.l0;
        blackListActivity.getClass();
        ((C0LWJ) obj).LIZ = blackListActivity;
        return null;
    }

    public static final Object invoke$32(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = ((C19442610vF) aObjectS327S0100000_38.l0).a.getLifeCycleOwner();
        return null;
    }

    public static final Object invoke$33(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = ((C19442610vF) aObjectS327S0100000_38.l0).a.getLifeCycleOwner();
        return null;
    }

    public static final Object invoke$6(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = ((AnonymousClass1108) aObjectS327S0100000_38.l0).p;
        return null;
    }

    public static final Object invoke$7(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = (LifecycleOwner) ((AnonymousClass1117) aObjectS327S0100000_38.l0).a;
        return null;
    }

    public static final Object invoke$8(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = ((FollowAndMessageBlock) aObjectS327S0100000_38.l0).a.getLifeCycleOwner();
        return null;
    }

    public static final Object invoke$9(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        ((C0LWJ) obj).LIZ = ((FollowAndMessageBlock) aObjectS327S0100000_38.l0).a.getLifeCycleOwner();
        return null;
    }

    public AObjectS327S0100000_38(C19317810b7 c19317810b7, int i) {
        this.$t = i;
        switch (i) {
            case 3:
            case 4:
                this.l0 = c19317810b7;
                break;
            default:
                this.l0 = c19317810b7;
                break;
        }
    }

    public static final Object invoke$10(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        FollowUserEvent followUserEvent = (FollowUserEvent) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        followUserEvent.getClass();
        callScope.on(3, new ARunnableS374S0100000_38(followUserEvent, 2));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$11(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        User user = (User) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS42S0000000_38(8));
        return callScope.onDefault(new AObjectS516S0100000_38(user, 8));
    }

    public static final Object invoke$15(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C10ZV c10zv = (C10ZV) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        c10zv.getClass();
        callScope.on(5, new ARunnableS374S0100000_38(c10zv, 10));
        return callScope.onDefault(new ARunnableS162S0000000_38(4));
    }

    public static final Object invoke$17(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C10ZV c10zv = (C10ZV) aObjectS327S0100000_38.l0;
        c10zv.getClass();
        if (((Integer) obj).intValue() == 1) {
            c10zv.LJIIIZ(false);
            return null;
        }
        return null;
    }

    public static final Object invoke$19(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C10ZV c10zv = (C10ZV) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        c10zv.getClass();
        callScope.on(5, new ARunnableS374S0100000_38(c10zv, 6));
        return callScope.onDefault(new ARunnableS162S0000000_38(4));
    }

    public static final Object invoke$20(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C10ZV c10zv = (C10ZV) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        c10zv.getClass();
        callScope.on(5, new ARunnableS374S0100000_38(c10zv, 7));
        return callScope.onDefault(new ARunnableS162S0000000_38(4));
    }

    public static final Object invoke$21(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C19340810ep c19340810ep = (C19340810ep) aObjectS327S0100000_38.l0;
        C10XW c10xw = (C10XW) obj;
        c10xw.LIZIZ = c19340810ep.p;
        c10xw.LIZJ = "click";
        c10xw.LIZ = c19340810ep.q;
        return null;
    }

    public static final Object invoke$28(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        NotificationDetailActivity notificationDetailActivity = (NotificationDetailActivity) aObjectS327S0100000_38.l0;
        CallScope callScope = (CallScope) obj;
        notificationDetailActivity.getClass();
        callScope.on(5, new ARunnableS374S0100000_38(notificationDetailActivity, 11));
        return callScope.onDefault(new ARunnableS374S0100000_38(notificationDetailActivity, 12));
    }

    public static final Object invoke$29(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        NotificationDetailActivity notificationDetailActivity = (NotificationDetailActivity) aObjectS327S0100000_38.l0;
        notificationDetailActivity.getClass();
        if (!((Boolean) obj).booleanValue()) {
            notificationDetailActivity.finish();
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C0LWJ c0lwj = (C0LWJ) obj;
        Object obj2 = ((C19317810b7) aObjectS327S0100000_38.l0).b;
        if (obj2 instanceof LifecycleOwner) {
            c0lwj.LIZ = (LifecycleOwner) obj2;
            return null;
        }
        return null;
    }

    public static final Object invoke$31(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C19342710f8 c19342710f8 = (C19342710f8) obj;
        ((C19342510f6) aObjectS327S0100000_38.l0).getClass();
        c19342710f8.LIZ = false;
        c19342710f8.LIZIZ = 0;
        c19342710f8.LIZJ = !r1.b;
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C19317810b7 c19317810b7 = (C19317810b7) aObjectS327S0100000_38.l0;
        if (c19317810b7.h != null) {
            c19317810b7.i2();
            C19317810b7 c19317810b72 = (C19317810b7) aObjectS327S0100000_38.l0;
            c19317810b72.h.LLLZIIL(c19317810b72.c);
            return null;
        }
        return null;
    }

    public AObjectS327S0100000_38(C10ZV c10zv, int i) {
        this.$t = i;
        switch (i) {
            case 15:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 19:
            case 20:
                this.l0 = c10zv;
                break;
            case 16:
            case 18:
            default:
                this.l0 = c10zv;
                break;
        }
    }

    public static final Object invoke$27(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C2262271DZu c2262271DZu = (C2262271DZu) aObjectS327S0100000_38.l0;
        int i = C2262271DZu.v1;
        c2262271DZu.getClass();
        IPadProfileMobService.LIZ.getInstance().LIZJ("privacy_album", c2262271DZu.r.findViewHolderForAdapterPosition(((Integer) obj).intValue()), c2262271DZu, c2262271DZu.g);
        return null;
    }

    public static final Object invoke$30(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C19342510f6 c19342510f6 = (C19342510f6) aObjectS327S0100000_38.l0;
        C19342710f8 c19342710f8 = (C19342710f8) obj;
        c19342510f6.getClass();
        c19342710f8.LIZ = true;
        c19342710f8.LIZIZ = ((ArrayList) ((C19344110fM) c19342510f6.mModel).b).size();
        c19342710f8.LIZJ = !c19342510f6.b;
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        List<T> list;
        User user;
        MateRelationStructData mateRelation;
        C19317010az c19317010az = (C19317010az) aObjectS327S0100000_38.l0;
        c19317010az.getClass();
        for (C103N c103n : ((C103O) obj).LIZ) {
            int iLLLZIL = c19317010az.LLLZIL(c103n.LIZ);
            if (iLLLZIL >= 0 && (list = c19317010az.mItems) != 0 && (user = (User) list.get(iLLLZIL)) != null && (mateRelation = user.getMateRelation()) != null) {
                mateRelation.setMateStatus(c103n.LIZIZ ? 1 : 0);
                mateRelation.setMateApplyForward(c103n.LIZJ ? 1 : 0);
                mateRelation.setMateApplyReverse(c103n.LIZLLL ? 1 : 0);
                c19317010az.notifyItemChanged(iLLLZIL);
            }
        }
        return null;
    }

    public static final Object invoke$18(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        AddMateExtraParams addMateExtraParams;
        C19345910fe c19345910fe = (C19345910fe) obj;
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        C19348710g6 c19348710g6 = ((C10ZV) aObjectS327S0100000_38.l0).D;
        if (c19362310iI.LJIJJ(c19348710g6.LIZIZ, c19348710g6.LJFF, "initAddMateButton") && (addMateExtraParams = c19345910fe.LIZ) != null) {
            if (C19311010a1.LIZ(addMateExtraParams.LJIILLIIL)) {
                addMateExtraParams.LJIILJJIL = new AObjectS42S0000000_38(9);
            } else {
                addMateExtraParams.LJIILJJIL = new AObjectS42S0000000_38(10);
            }
            C19348710g6 c19348710g62 = ((C10ZV) aObjectS327S0100000_38.l0).D;
            if (c19348710g62.LIZIZ != null) {
                addMateExtraParams.LJIILL = !r0.showAddMateBtn;
            }
            addMateExtraParams.LJIIIZ = "click_button";
            addMateExtraParams.LJIIJ = c19348710g62.LJFF;
        }
        return c19345910fe;
    }

    public static final Object invoke$23(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        boolean z;
        String uid;
        InterfaceC19301610Wl interfaceC19301610Wl;
        C19301210Wh c19301210Wh = (C19301210Wh) aObjectS327S0100000_38.l0;
        User user = (User) obj;
        c19301210Wh.getClass();
        List<T> list = c19301210Wh.mItems;
        int i = 0;
        if (list != 0 && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && user != null) {
            int size = list.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                User user2 = (User) list.get(i);
                if (user2 != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, user.getUid())) {
                    if (i >= 0) {
                        c19301210Wh.mItems.remove(i);
                        c19301210Wh.notifyDataSetChanged();
                        if (c19301210Wh.mItems.size() == 0 && (interfaceC19301610Wl = c19301210Wh.C) != null) {
                            ((C19301510Wk) interfaceC19301610Wl).LIZ.showLoadEmpty();
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        return null;
    }

    public static final Object invoke$4(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        C19317810b7 c19317810b7 = (C19317810b7) aObjectS327S0100000_38.l0;
        C103O c103o = (C103O) obj;
        if (c103o == null) {
            c19317810b7.getClass();
            return Unit.INSTANCE;
        }
        T t2 = c19317810b7.c;
        if (t2 != 0 && t2.getUid() != null) {
            boolean z = false;
            for (int i = 0; i < c103o.LIZ.size(); i++) {
                C103N c103n = c103o.LIZ.get(i);
                if (c103n != null && t2.getUid().equals(c103n.LIZ)) {
                    MateRelationStructData mateRelationStructData = new MateRelationStructData();
                    mateRelationStructData.setMateStatus(c103n.LIZIZ ? 1 : 0);
                    mateRelationStructData.setMateApplyForward(c103n.LIZJ ? 1 : 0);
                    mateRelationStructData.setMateApplyReverse(c103n.LIZLLL ? 1 : 0);
                    t2.setMateRelation(mateRelationStructData);
                    z = true;
                }
            }
            if (z) {
                c19317810b7.k2();
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS327S0100000_38 aObjectS327S0100000_38, Object obj) {
        MateRelationStructData mateRelation;
        Object next;
        C10VI c10vi;
        RelationReasonPresenter relationReasonPresenter;
        String uid;
        C103O result = (C103O) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        UserPandaFragment userPandaFragment = (UserPandaFragment) aObjectS327S0100000_38.l0;
        userPandaFragment.getClass();
        List<C103N> list = result.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                mateRelation = null;
                if (it.hasNext()) {
                    next = it.next();
                    String str = ((C103N) next).LIZ;
                    User user = userPandaFragment.z;
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(str, uid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C103N c103n = (C103N) next;
            if (c103n != null) {
                User user2 = c103n.LJ;
                if (user2 != null) {
                    mateRelation = user2.getMateRelation();
                }
                User user3 = userPandaFragment.z;
                if (user3 != null) {
                    user3.setMateRelation(mateRelation);
                }
                C10TZ c10tz = userPandaFragment.f;
                if (c10tz != null) {
                    C10ZO c10zo = (C10ZO) c10tz.LIZLLL(C10ZO.class);
                    if (c10zo != null) {
                        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
                            c10zo.LJJLJ(c10zo.g, false, false);
                        } else {
                            C10ZV c10zv = c10zo.e;
                            User user4 = c10zv.C;
                            if (user4 != null) {
                                if (C19315810an.LIZIZ(user4) && !c10zv.e.isRunning() && c10zv.LJJIIJZLJL(false, true) && c10zv.LJIJ()) {
                                    c10zv.LJJJJZI(1.0f);
                                }
                                c10zv.LJJIZ(c10zv.C.getFollowStatus(), c10zv.C.getFollowerStatus());
                            }
                        }
                    }
                    if (C19362310iI.LIZIZ.LJIIIIZZ() && (c10vi = (C10VI) c10tz.LIZLLL(C10VI.class)) != null) {
                        if (mateRelation != null && mateRelation.getMateStatus() == 1) {
                            ProfileMoreItemViewModel profileMoreItemViewModel = c10vi.w;
                            if (profileMoreItemViewModel != null) {
                                profileMoreItemViewModel.Pl1(0);
                            }
                            ProfileMoreItemViewModel profileMoreItemViewModel2 = c10vi.w;
                            if (profileMoreItemViewModel2 != null) {
                                profileMoreItemViewModel2.Ql1(0);
                            }
                        } else {
                            User user5 = c10vi.n;
                            if (user5 != null && (relationReasonPresenter = c10vi.x) != null) {
                                Iterator<C404860FnN> it2 = relationReasonPresenter.c.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        C404860FnN next2 = it2.next();
                                        if (next2.LIZJ.invoke(user5).booleanValue()) {
                                            RelationReasonPresenter.LJJJLL(user5, next2.LIZIZ);
                                            break;
                                        }
                                    } else {
                                        RelationReasonPresenter.LJJJLL(user5, "show_nothing");
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
