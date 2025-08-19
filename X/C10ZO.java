package X;

import Y.AConsumerS125S0100000_38;
import Y.AConsumerS190S0000000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import Y.ARunnableS169S0200000_38;
import Y.AUListenerS224S0200000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.BlockInteractionPopupInfo;
import com.ss.android.ugc.aweme.feed.utils.Source;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorExperiment;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageOptimizeEnable;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10ZO, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZO extends C10TV implements InterfaceC19359610hr, ByteXGenericLifecycleObserver {

    /* renamed from: t, reason: collision with root package name */
    public static final int f3930t = PandaViewUtils.LJIIL(4.0f);
    public LinearLayout d;
    public C10ZV e;
    public InterfaceC19319110bK f;
    public User g;
    public boolean h;
    public Disposable i;
    public final List<C10ZK> j = new ArrayList();
    public C10ZK k = null;
    public C10ZC l = null;

    /* renamed from: m, reason: collision with root package name */
    public C10ZK f3931m = null;
    public C10ZX n = null;
    public C10ZK o = null;
    public C10ZK p = null;
    public boolean q = false;
    public boolean r = false;
    public final C10ZR s = new C10ZR(this);

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionAreaOther";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.g = null;
        if (!ProfileFunctionAreaRefactorExperiment.LIZ()) {
            this.e.LJ();
        }
        PandaViewUtils.LJIIIZ(this.d);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C10ZV c10zv;
        if (!ProfileFunctionAreaRefactorExperiment.LIZ() && (c10zv = this.e) != null) {
            LinearLayout linearLayout = c10zv.b;
            if (linearLayout != null) {
                linearLayout.removeOnLayoutChangeListener(c10zv.V0);
            }
            ValueAnimator valueAnimator = c10zv.e;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = c10zv.f;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = c10zv.g;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            if (c10zv.LJIILIIL() instanceof FragmentActivity) {
                AbstractC21647719h2 abstractC21647719h2Ql1 = AbstractC21647719h2.Ql1((FragmentActivity) c10zv.LJIILIIL());
                AObjectS175S0100000_38 observer = c10zv.f3935Y;
                abstractC21647719h2Ql1.getClass();
                Intrinsics.checkNotNullParameter(observer, "observer");
                abstractC21647719h2Ql1.b.removeObserver(observer);
            }
            c10zv.LJIL();
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(FollowStatus followStatus) {
        this.h = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PandaHeaderFunctionAreaOther_onFollowSuccess");
        transmitHandler.post(new ARunnableS169S0200000_38(followStatus, this, 2));
        if (this.g != null) {
            IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJIJ = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
            followStatus.getFollowStatus();
            String userId = followStatus.getUserId();
            this.g.getUid();
            iGoldFamiliarFollowServiceLJIJ.LJIILJJIL(userId);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Aweme aweme;
        this.g = user;
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            LJJLJ(user, true, false);
            return;
        }
        C10ZV c10zv = this.e;
        if (user == null) {
            c10zv.getClass();
            CrashlyticsWrapper.catchException(new IllegalArgumentException("User must not null"));
            return;
        }
        c10zv.C = user;
        c10zv.M = true;
        C19293610Tj c19293610Tj = c10zv.W;
        C19348710g6 c19348710g6 = c10zv.D;
        if (c19348710g6 == null) {
            aweme = null;
        } else {
            aweme = c19348710g6.LIZIZ;
        }
        c19293610Tj.getClass();
        int iLIZ = C19293610Tj.LIZ(aweme, user);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account env result:");
        sb.append(iLIZ);
        RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
        c10zv.LJJIZ(user.getFollowStatus(), user.getFollowerStatus());
        ProfileMoreItemViewModel profileMoreItemViewModel = c10zv.P;
        if (profileMoreItemViewModel != null) {
            profileMoreItemViewModel.setUser(user);
        }
        c10zv.LJJJJLI(user);
        InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = c10zv.P0;
        if (interfaceC19374710kI == null) {
            return;
        }
        interfaceC19374710kI.LIZJ(new AObjectS327S0100000_38(c10zv, 18));
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        User user;
        User user2 = this.g;
        if (user2 != null) {
            String uid = user2.getUid();
            String userId = this.f.getUserId();
            if (userId != null && TextUtils.equals(uid, userId)) {
                C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "profile", "follow", null);
                FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                if (!C1279540jID.LIZ(fragmentActivityLJJIJIIJI, fragmentActivityLJJIJIIJI, new BlockInteractionPopupInfo(Source.FOLLOW, exc))) {
                    C819590Vyk.LJFF(LJJIJIIJI(), exc, R.string.__res_0x7f11316d);
                }
                C10ZV c10zv = this.e;
                String userId2 = this.f.getUserId();
                if (userId2 != null) {
                    User user3 = c10zv.C;
                    if (user3 != null && userId2.equals(user3.getUid())) {
                        C10ZW c10zw = c10zv.g1;
                        c10zw.getClass();
                        if ((C19362310iI.LIZIZ.LJI().LIZIZ() || MateAndFollowCoexistExp.LIZ()) && (user = c10zw.LIZ.getUser()) != null) {
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailFollow user.uid == uid2MateRelation.first = ");
                            sb.append(Intrinsics.areEqual(user.getUid(), c10zw.LIZIZ.getFirst()));
                            log.d("ProfileMateBtnController", StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(user.getUid(), c10zw.LIZIZ.getFirst())) {
                                C19308410Zb.LJI(user, c10zw.LIZIZ.getSecond());
                                c10zw.LIZIZ = TuplesKt.to(null, null);
                            }
                        }
                        c10zv.D.LJJIIJZLJL = c10zv.C.getFollowStatus();
                        c10zv.LJJIZ(c10zv.C.getFollowStatus(), c10zv.C.getFollowerStatus());
                        c10zv.LJJIJ();
                    }
                } else {
                    c10zv.getClass();
                }
                this.h = false;
            }
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(final User user) {
        this.g = user;
        if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
            ViewUtils.LJIILLIIL(this.d);
            LJJLJ(user, false, false);
            return;
        }
        if (user != null && ((!C19295010Tx.LJJIJ(user) || LJJJLIIL()) && user.getOriginalMusician() != null && user.getOriginalMusician().getLunaDiversion() != null && !TextUtils.isEmpty(user.getOriginalMusician().getLunaDiversion().getArtistId()))) {
            String uid = user.getUid();
            IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
            if (uid == null) {
                uid = "";
            }
            this.i = iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.getArtistInfo(uid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38(this, 117), new AConsumerS190S0000000_38(0));
        } else {
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
                this.i = null;
            }
        }
        C10ZV c10zv = this.e;
        if (c10zv == null) {
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.10VH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJJJZ(user);
                }
            });
        } else {
            if (user == null) {
                CrashlyticsWrapper.catchException(new IllegalArgumentException("User must not null"));
            } else {
                c10zv.C = user;
                c10zv.M = false;
                ProfileMoreItemViewModel profileMoreItemViewModel = c10zv.P;
                if (profileMoreItemViewModel != null) {
                    profileMoreItemViewModel.setUser(user);
                }
                int followStatus = user.getFollowStatus();
                int followerStatus = user.getFollowerStatus();
                C19348710g6 c19348710g6 = c10zv.D;
                c19348710g6.LJJIIJ = followStatus;
                c19348710g6.LJJIIZ = followerStatus;
                c19348710g6.LJJIIJZLJL = followStatus;
                C19293610Tj c19293610Tj = c10zv.W;
                Aweme aweme = c19348710g6.LIZIZ;
                c19293610Tj.getClass();
                int iLIZ = C19293610Tj.LIZ(aweme, user);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("account env result:");
                sb.append(iLIZ);
                RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
                c10zv.LJJIZ(user.getFollowStatus(), user.getFollowerStatus());
                c10zv.LJJIJ();
                String str = C10ZT.LIZ;
                String uid2 = user.getUid();
                if (!Intrinsics.areEqual(C10ZT.LIZ, uid2)) {
                    C10ZT.LJ = false;
                }
                C10ZT.LIZ = uid2;
                c10zv.LJJJLZIJ(user);
                c10zv.LJJJJLI(user);
                InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = c10zv.P0;
                if (interfaceC19374710kI != null) {
                    interfaceC19374710kI.LIZIZ(new C19360110hw(c10zv.C));
                }
            }
            int i = C10ZJ.LIZ;
            if (C10ZJ.LIZ(user, LJJJJLL())) {
                C10ZV c10zv2 = this.e;
                c10zv2.c.LIZJ(c10zv2.C);
            }
        }
        ViewUtils.LJIILLIIL(this.d);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.10WI] */
    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            LJJLIIIJILLIZJL(this);
            LJJLIIJ(new AObjectS175S0100000_38(this, 133));
            LJJLIIIJJI(new AObjectS175S0100000_38(this, 137));
            LinearLayout linearLayout2 = (LinearLayout) viewGroup;
            this.d = linearLayout2;
            linearLayout2.addView(PandaViewUtils.LJII(fragmentActivity, C10ZQ.LIZ(), LJJJLIIL()));
            if (ProfileFunctionAreaRefactorExperiment.LIZ()) {
                this.k = (C10ZK) LJJLIIIIJ(PandaHeaderFunctionFollowOther.class, fragmentActivity, viewGroup);
                this.l = (C10ZC) LJJLIIIIJ(C10ZC.class, fragmentActivity, viewGroup);
                this.f3931m = (C10ZK) LJJLIIIIJ(C10ZY.class, fragmentActivity, viewGroup);
                this.n = (C10ZX) LJJLIIIIJ(C10ZX.class, fragmentActivity, viewGroup);
                this.o = (C10ZK) LJJLIIIIJ(C10ZE.class, fragmentActivity, viewGroup);
                this.p = (C10ZK) LJJLIIIIJ(C10ZG.class, fragmentActivity, viewGroup);
                ((ArrayList) this.j).add(this.k);
                ((ArrayList) this.j).add(this.l);
                ((ArrayList) this.j).add(this.f3931m);
                ((ArrayList) this.j).add(this.n);
                ((ArrayList) this.j).add(this.o);
                ((ArrayList) this.j).add(this.p);
                Iterator it = ((ArrayList) this.j).iterator();
                while (it.hasNext()) {
                    for (TextView textView : ((C10ZK) it.next()).LJJLJ()) {
                        if (textView != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            textView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(15));
                            if (ProfileRelationManageOptimizeEnable.LIZ()) {
                                textView.setTypeface(textView.getTypeface(), 1);
                            }
                        }
                    }
                }
                if (MateAndFollowCoexistExp.LIZ() && (linearLayout = this.d) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(linearLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10ZL
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            C10ZO c10zo = this.a;
                            if (c10zo.d != null && !c10zo.q) {
                                Iterator it2 = ((ArrayList) c10zo.j).iterator();
                                while (it2.hasNext()) {
                                    C10ZK c10zk = (C10ZK) it2.next();
                                    if (c10zk.g && c10zk.LJJJJZ() != null && c10zk.LJJJJZ().getWidth() < c10zk.LJL()) {
                                        C10ZC c10zc = c10zo.l;
                                        if (c10zc.g && !c10zc.k) {
                                            c10zc.k = true;
                                            c10zc.LJLIIL(true);
                                        }
                                    }
                                }
                            }
                        }
                    });
                }
            } else {
                View viewLJJJJZ = LJJJJZ();
                if (viewLJJJJZ != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZ, R.id.uym);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                C10ZV c10zv = new C10ZV(fragmentActivity, LJJJJLL(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, LJJIJLIJ(), new C10WL() { // from class: X.10WI
                    @Override // X.C10WL
                    public final Boolean LIZ(User user) {
                        C10TZ c10tz = this.LIZ.b;
                        if (c10tz != null) {
                            C19348610g5 c19348610g5 = c10tz.r;
                            if (c19348610g5 != null) {
                                return c19348610g5.LIZ(user);
                            }
                            return Boolean.FALSE;
                        }
                        EnsureManager.ensureNotReachHere("mPandaZoo is null !!");
                        return null;
                    }
                }, RelationService.INSTANCE.recUserService().LJII(fragmentActivity, LJJJJL(), this.d), LJJJIL(), LJJIL());
                this.e = c10zv;
                c10zv.V = this.s;
                InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
                this.f = interfaceC19319110bKLIZJ;
                interfaceC19319110bKLIZJ.LJIIIZ(this);
            }
            LinearLayout linearLayout3 = this.d;
            if (linearLayout3 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.uym);
                int i = PandaViewUtils.LJII;
                int i2 = f3930t;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(i, i2, i, i2);
            }
            PandaViewUtils.LJIIIZ(this.d);
            return this.d;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }

    public final void LJJLJ(User user, boolean z, boolean z2) {
        LJJLJLI(user, z, z2, 300L);
    }

    public final void LJJLJLI(User user, boolean z, boolean z2, long j) {
        if (this.q) {
            this.r = true;
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            C10ZK c10zk = (C10ZK) it.next();
            c10zk.LJLIL(user, z);
            if (!c10zk.g && c10zk.canShow()) {
                arrayList2.add(c10zk);
            } else if (c10zk.g && !c10zk.canShow()) {
                arrayList.add(c10zk);
            }
            c10zk.LJLIIIL();
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return;
        }
        if (this.f3931m.canShow() && this.l.canShow()) {
            C10ZC c10zc = this.l;
            if (!c10zc.k) {
                c10zc.k = true;
                if (c10zc.g) {
                    c10zc.LJLIIL(true);
                }
            }
        } else {
            C10ZC c10zc2 = this.l;
            if (c10zc2.k) {
                c10zc2.k = false;
                if (c10zc2.g) {
                    c10zc2.LJLIIL(true);
                }
            }
        }
        if (this.n.canShow() && (!MateAndFollowCoexistExp.LIZ() || this.f3931m.canShow())) {
            arrayList2.remove(this.k);
            C10ZK c10zk2 = this.k;
            if (c10zk2.g) {
                arrayList.add(c10zk2);
            }
        }
        if (!MateAndFollowCoexistExp.LIZ()) {
            if (arrayList.contains(this.k) && arrayList2.contains(this.n)) {
                arrayList.remove(this.k);
                arrayList2.remove(this.n);
                this.k.LJLIIL(false);
                this.n.LJLIIL(true);
            }
            if (arrayList2.contains(this.k) && arrayList.contains(this.n)) {
                arrayList2.remove(this.k);
                arrayList.remove(this.n);
                this.k.LJLIIL(true);
                this.n.LJLIIL(false);
            }
        }
        if (!z2) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((C10ZK) it2.next()).LJLIIL(true);
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((C10ZK) it3.next()).LJLIIL(false);
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS224S0200000_29(arrayList2, arrayList, 8));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.10ZM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.c.q = true;
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    ((C10ZK) it4.next()).LJLIIL(true);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    ((C10ZK) it4.next()).LJLIIL(false);
                }
                C10ZO c10zo = this.c;
                c10zo.q = false;
                if (c10zo.r) {
                    c10zo.r = false;
                    c10zo.LJJLJ(c10zo.g, false, false);
                }
            }
        });
        valueAnimatorOfFloat.start();
    }
}
