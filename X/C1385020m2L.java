package X;

import Y.ACallableS416S0100000_29;
import Y.AContinuationS663S0100000_12;
import Y.AContinuationS677S0100000_29;
import Y.AContinuationS68S1200000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendHorizontalView$2;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendsViewModel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0m2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385020m2L extends FrameLayout implements InterfaceC1385170m2a, InterfaceC1385050m2O {
    public InterfaceC1385060m2P a;
    public InterfaceC1385080m2R b;
    public final AtFriendsViewModel c;
    public final Lazy d;
    public final RecyclerView e;
    public final AtFriendHorizontalView$2 f;
    public final C0QVQ g;
    public final C1383800m0N h;
    public final C1383820m0P i;
    public final int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3298m;

    public final C1385120m2V getMSummonFriendSearchPresenter() {
        return (C1385120m2V) this.d.getValue();
    }

    @Override // X.InterfaceC1385170m2a
    public final void LLIIIILZ() {
        if (this.i.getItemCount() == 0) {
            LIZLLL(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!EventBus.getDefault().isRegistered(this)) {
            C428370GkC.LIZIZ(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((LinkedHashMap) C1383850m0S.LIZ).clear();
        ((LinkedHashMap) C2046407tD.LIZ).clear();
        Lazy<AtFriendLogPbManager> lazy = AtFriendLogPbManager.LIZIZ;
        C1383860m0T.LIZ().LIZ();
        if (EventBus.getDefault().isRegistered(this)) {
            C428370GkC.LIZJ(this);
        }
    }

    public final void LIZJ() {
        boolean z;
        List<User> list;
        C1383820m0P c1383820m0P = this.i;
        c1383820m0P.getClass();
        c1383820m0P.c = "";
        List<? extends User> list2 = this.h.b;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C2080007yd c2080007yd = this.h.c;
            List<User> list3 = null;
            if (c2080007yd != null && (list = c2080007yd.LJFF) != null && !list.isEmpty()) {
                C1383800m0N c1383800m0N = this.h;
                C2080007yd c2080007yd2 = c1383800m0N.c;
                if (c2080007yd2 != null) {
                    list3 = c2080007yd2.LJFF;
                }
                c1383800m0N.b = list3;
                c1383800m0N.notifyDataSetChanged();
                this.e.scrollToPosition(0);
                LJ(-1);
                return;
            }
            LIZLLL(0);
            C1383820m0P c1383820m0P2 = this.i;
            c1383820m0P2.getClass();
            c1383820m0P2.c = "";
            LIZ(0, true);
            return;
        }
        LJ(-1);
        this.e.scrollToPosition(0);
    }

    public final void LIZIZ() {
        Task taskContinueWithTask;
        List<User> listLIZJ = this.c.LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            User user = (User) obj;
            if (user.getFollowStatus() == 1 || user.getFollowStatus() == 2) {
                arrayList.add(obj);
            }
        }
        AtFriendsViewModel atFriendsViewModel = this.c;
        String keyWord = atFriendsViewModel.LIZIZ;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        atFriendsViewModel.LIZIZ = keyWord;
        if (!atFriendsViewModel.LJI) {
            Task taskCallInBackground = Task.callInBackground(new CallableC1385100m2T(false, atFriendsViewModel, 0L, false, false));
            Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "queryFriends(...)");
            taskContinueWithTask = taskCallInBackground.continueWithTask(new AContinuationS68S1200000_29(atFriendsViewModel, keyWord, arrayList, 1));
            Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        } else {
            taskContinueWithTask = Task.callInBackground(new C03D9(atFriendsViewModel, keyWord, arrayList)).continueWithTask(new AContinuationS663S0100000_12(atFriendsViewModel, 26), Task.UI_THREAD_EXECUTOR);
            Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        }
        taskContinueWithTask.continueWith(new AContinuationS677S0100000_29(this, 4), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1385050m2O
    public void setUseDarkStyle(boolean z) {
        this.f3298m = z;
    }

    @Override // X.InterfaceC1385050m2O
    public void setAtFriendViewCallback(InterfaceC1385060m2P callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }

    @Override // X.InterfaceC1385050m2O
    public void setOnMentionShowListener(InterfaceC1385080m2R onMentionCanShowListener) {
        Intrinsics.checkNotNullParameter(onMentionCanShowListener, "onMentionCanShowListener");
        this.b = onMentionCanShowListener;
    }

    @Override // X.InterfaceC1385050m2O
    public void setSelectedUser(User user) {
        this.i.e = user;
        this.h.a = user;
    }

    public final void LJFF(Integer num) {
        if (!Intrinsics.areEqual(this.e.getAdapter(), this.i)) {
            C1383820m0P c1383820m0P = this.i;
            c1383820m0P.g = this.f3298m;
            this.e.setAdapter(c1383820m0P);
        }
        LIZLLL(num);
    }

    @Override // X.InterfaceC1385170m2a
    public final void A4(String str) {
        this.k = false;
        if (!TextUtils.isEmpty(this.i.c) && Intrinsics.areEqual(this.i.c, str) && this.i.getItemCount() == 0) {
            LIZIZ();
        }
    }

    public final void LJ(int i) {
        if (!Intrinsics.areEqual(this.e.getAdapter(), this.h)) {
            this.e.setAdapter(this.h);
        }
        C1383800m0N c1383800m0N = this.h;
        boolean z = c1383800m0N.h;
        boolean z2 = this.f3298m;
        if (z != z2) {
            c1383800m0N.h = z2;
            c1383800m0N.notifyDataSetChanged();
        }
        LIZLLL(Integer.valueOf(i));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.men2.AtFriendHorizontalView", "com_ss_android_ugc_aweme_sticker_interact_animator_mention_AtFriendHorizontalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                InterfaceC1385080m2R interfaceC1385080m2R = this.b;
                if (interfaceC1385080m2R == null || !interfaceC1385080m2R.LJFF()) {
                    setVisibility(0);
                }
                this.l = false;
                if (!Intrinsics.areEqual(this.e.getAdapter(), this.g)) {
                    C0QVQ c0qvq = this.g;
                    c0qvq.a = this.f3298m;
                    this.e.setAdapter(c0qvq);
                    return;
                }
                return;
            }
            if (num.intValue() == 1 || num.intValue() == 2) {
                if (!Intrinsics.areEqual(this.e.getAdapter(), this.g)) {
                    C0QVQ c0qvq2 = this.g;
                    c0qvq2.a = this.f3298m;
                    this.e.setAdapter(c0qvq2);
                }
                setVisibility(4);
                this.l = false;
                return;
            }
        }
        InterfaceC1385080m2R interfaceC1385080m2R2 = this.b;
        if (interfaceC1385080m2R2 == null || !interfaceC1385080m2R2.LJFF()) {
            setVisibility(0);
        }
        this.l = true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSummonFriendClickEvent(C1383840m0R c1383840m0R) {
        if (c1383840m0R != null && isShown()) {
            if (Intrinsics.areEqual(this.e.getAdapter(), this.h)) {
                setSelectedUser(c1383840m0R.LIZ);
                this.h.notifyDataSetChanged();
            } else if (Intrinsics.areEqual(this.e.getAdapter(), this.i)) {
                setSelectedUser(c1383840m0R.LIZ);
                this.i.notifyDataSetChanged();
            }
            InterfaceC1385060m2P interfaceC1385060m2P = this.a;
            if (interfaceC1385060m2P != null) {
                interfaceC1385060m2P.LJJJJ(c1383840m0R.LIZ);
            }
        }
    }

    public final void LIZ(final int i, final boolean z) {
        if (!this.k) {
            this.k = true;
            this.c.LIZ(z, false).continueWith(new Continuation() { // from class: X.0m2M
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    C1385110m2U c1385110m2U;
                    List<User> list;
                    int i2 = 1;
                    if (!task.isCancelled() && !task.isFaulted() && !CreativeLoginDSLKt.LJIIIIZZ() && (c1385110m2U = (C1385110m2U) task.getResult()) != null && (list = c1385110m2U.LIZ) != null && !list.isEmpty()) {
                        if (TextUtils.isEmpty(this.i.c)) {
                            this.h.b = ((C1385110m2U) task.getResult()).LIZ;
                            this.h.notifyDataSetChanged();
                            if (z) {
                                this.e.scrollToPosition(0);
                            }
                            C1385020m2L c1385020m2L = this;
                            if (c1385020m2L.h.getItemCount() != 0) {
                                i2 = -1;
                            }
                            c1385020m2L.LJ(i2);
                        } else {
                            return null;
                        }
                    } else {
                        boolean z2 = z;
                        if (z2) {
                            C1385020m2L c1385020m2L2 = this;
                            c1385020m2L2.k = false;
                            AtFriendsViewModel atFriendsViewModel = c1385020m2L2.c;
                            atFriendsViewModel.getClass();
                            Task taskCallInBackground = Task.callInBackground(new ACallableS416S0100000_29(atFriendsViewModel, 3));
                            Intrinsics.checkNotNullExpressionValue(taskCallInBackground, "callInBackground(...)");
                            taskCallInBackground.continueWith(new AContinuationS677S0100000_29(c1385020m2L2, 5), Task.UI_THREAD_EXECUTOR);
                        } else {
                            int i3 = i;
                            if (i3 < 3) {
                                C1385020m2L c1385020m2L3 = this;
                                c1385020m2L3.k = false;
                                c1385020m2L3.LIZ(i3 + 1, z2);
                            }
                        }
                    }
                    this.k = false;
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendHorizontalView$2] */
    public C1385020m2L(final Context context, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        AtFriendsViewModel atFriendsViewModel = new AtFriendsViewModel();
        atFriendsViewModel.LIZ = true;
        this.c = atFriendsViewModel;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(550));
        this.g = new C0QVQ();
        this.h = new C1383800m0N();
        C1383820m0P c1383820m0P = new C1383820m0P();
        this.i = c1383820m0P;
        this.j = 8;
        this.l = true;
        View.inflate(context, R.layout.__res_0x7f0d4469, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = recyclerView;
        c1383820m0P.d = new InterfaceC1383870m0U() { // from class: X.0m2N
            @Override // X.InterfaceC1383870m0U
            public final String getRequestId() {
                String str = this.LIZ.getMSummonFriendSearchPresenter().LIZJ;
                Intrinsics.checkNotNullExpressionValue(str, "getRequestId(...)");
                return str;
            }
        };
        ?? r0 = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendHorizontalView$2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return this.l;
            }
        };
        this.f = r0;
        recyclerView.setLayoutManager(r0);
        LJ(0);
        c1383820m0P.c = "";
        LIZ(0, true);
        recyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    @Override // X.InterfaceC1385170m2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLI(java.lang.String r7, java.util.List r8) {
        /*
            r6 = this;
            r0 = 0
            r6.k = r0
            X.0m0P r0 = r6.i
            java.lang.String r0 = r0.c
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lad
            X.0m0P r0 = r6.i
            java.lang.String r0 = r0.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto Lad
            X.0m2V r0 = r6.getMSummonFriendSearchPresenter()
            T extends X.0m2Z<?> r0 = r0.LIZ
            r5 = 0
            if (r0 == 0) goto L4f
            T r0 = r0.c
            com.ss.android.ugc.aweme.friends.model.SummonFriendList r0 = (com.ss.android.ugc.aweme.friends.model.SummonFriendList) r0
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.friends.model.SugMonitorBean r2 = r0.sugMonitorBean
            if (r2 == 0) goto L31
            X.0m0P r0 = r6.i
            java.lang.String r0 = r0.f
            r2.setSugSessionId(r0)
        L31:
            if (r8 == 0) goto L51
            java.util.Iterator r3 = r8.iterator()
        L37:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r0 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r0
            com.ss.android.ugc.aweme.friends.model.SugMonitorBean r1 = r0.sugMonitorBean
            if (r1 == 0) goto L37
            X.0m0P r0 = r6.i
            java.lang.String r0 = r0.f
            r1.setSugSessionId(r0)
            goto L37
        L4f:
            r2 = r5
            goto L31
        L51:
            X.0m2V r0 = r6.getMSummonFriendSearchPresenter()
            T extends X.0m2Z<?> r0 = r0.LIZ
            X.0m2Y r0 = (X.C1385150m2Y) r0
            if (r0 == 0) goto L7a
            boolean r0 = r0.e
        L5d:
            java.lang.String r4 = "trending_show"
            r3 = 1
            if (r0 == 0) goto L7c
            if (r8 == 0) goto L6a
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L7e
        L6a:
            if (r2 == 0) goto L76
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 650(0x28a, float:9.11E-43)
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r4, r1)
        L76:
            r6.LIZIZ()
            return
        L7a:
            r0 = 0
            goto L5d
        L7c:
            if (r8 == 0) goto L94
        L7e:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r0 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r0
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.friends.model.SugMonitorBean r2 = r0.sugMonitorBean
            if (r2 == 0) goto L94
            kotlin.jvm.internal.ALambdaS908S0100000_24 r1 = new kotlin.jvm.internal.ALambdaS908S0100000_24
            r0 = 650(0x28a, float:9.11E-43)
            r1.<init>(r2, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r4, r1)
        L94:
            X.0m0P r0 = r6.i
            r0.a = r5
            r0.b = r8
            r0.notifyDataSetChanged()
            X.0m0P r0 = r6.i
            int r0 = r0.getItemCount()
            if (r0 == 0) goto La6
            r3 = -1
        La6:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r6.LJFF(r0)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1385020m2L.LLI(java.lang.String, java.util.List):void");
    }
}
