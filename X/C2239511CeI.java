package X;

import Y.ASListenerS34S0100000_48;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.mention.IMentionView;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendDataStrategy;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendType;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtListState;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtListType;
import com.ss.android.ugc.aweme.interaction.mention.userlist.AtFriendView$initList$1;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239511CeI extends FrameLayout implements InterfaceC2238521Cch, IMentionView {
    public final C2238541Ccj a;
    public RecyclerView b;
    public AtFriendView$initList$1 c;
    public final C0QVS d;
    public final C19451610wh e;
    public final C19451610wh f;
    public final int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1062900den f4647m;
    public InterfaceC19451810wj n;
    public Function1<? super AtListState, Unit> o;
    public final List<User> p;
    public IUserActiveViewModel q;

    @Override // X.InterfaceC2238521Cch
    public View getView() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void initView() {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void loadDefaultUsers() {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoadComplete(String keyword, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItem(SummonFriendItem summonFriendItem) {
        Intrinsics.checkNotNullParameter(summonFriendItem, "summonFriendItem");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void refreshItemByUid(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showFooter() {
    }

    @Override // X.InterfaceC2238521Cch
    public List<User> getAllUsers() {
        return this.p;
    }

    public final C2238541Ccj getParam() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IUserActiveViewModel iUserActiveViewModel = this.q;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        this.q = null;
    }

    @Override // X.InterfaceC2238521Cch
    public AtListType getListType() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (Intrinsics.areEqual(adapter, this.e)) {
            return AtListType.DEFAULT;
        }
        if (Intrinsics.areEqual(adapter, this.f)) {
            return AtListType.SEARCH;
        }
        return AtListType.NONE;
    }

    @Override // X.InterfaceC2238521Cch
    public final void LIZJ(C2238481Ccd c2238481Ccd) {
        this.n = c2238481Ccd;
    }

    @Override // X.InterfaceC2238521Cch
    public final void LIZLLL(Function1<? super AtListState, Unit> function1) {
        this.o = function1;
    }

    @Override // X.InterfaceC2238521Cch
    public final void LIZIZ(List<String> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LJII((String) it.next());
            }
        }
        this.e.notifyDataSetChanged();
        this.f.notifyDataSetChanged();
    }

    public final void LJII(String str) {
        if (str != null && str.length() != 0) {
            for (User user : this.p) {
                if (Intrinsics.areEqual(user.getUid(), str)) {
                    if (user != null) {
                        ((ArrayList) this.p).remove(user);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LJIIIZ(int i) {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            adapter = recyclerView2.getAdapter();
        } else {
            adapter = null;
        }
        if (!Intrinsics.areEqual(adapter, this.e) && (recyclerView = this.b) != null) {
            recyclerView.setAdapter(this.e);
        }
        LJIIIIZZ(Integer.valueOf(i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.userlist.AtFriendView", "com_ss_android_ugc_aweme_interaction_mention_userlist_AtFriendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2238521Cch
    public final void LIZ(String str) {
        if (str == null) {
            str = "";
        }
        C19451610wh c19451610wh = this.f;
        c19451610wh.getClass();
        c19451610wh.c = str;
        if (TextUtils.isEmpty(str)) {
            C19451610wh c19451610wh2 = this.f;
            c19451610wh2.getClass();
            c19451610wh2.c = "";
            List<? extends User> list = this.e.b;
            if (list != null && !list.isEmpty()) {
                LJIIIZ(-1);
                RecyclerView recyclerView = this.b;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(0);
                    return;
                }
                return;
            }
            LJIIIIZZ(0);
            C19451610wh c19451610wh3 = this.f;
            c19451610wh3.getClass();
            c19451610wh3.c = "";
            InterfaceC1062900den interfaceC1062900den = this.f4647m;
            if (interfaceC1062900den == null) {
                return;
            }
            interfaceC1062900den.LJIILIIL(true, false);
            return;
        }
        LJIIIIZZ(0);
        if (this.f.b != null && (!r0.isEmpty())) {
            this.f.b = CollectionsKt__CollectionsKt.emptyList();
        }
        this.f.notifyDataSetChanged();
        InterfaceC1062900den interfaceC1062900den2 = this.f4647m;
        if (interfaceC1062900den2 == null) {
            return;
        }
        interfaceC1062900den2.LJFF(str, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // X.InterfaceC2238521Cch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L76
            java.util.Iterator r5 = r7.iterator()
        L6:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r4 = r5.next()
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L6
            int r0 = r4.length()
            if (r0 == 0) goto L6
            X.10wh r0 = r6.e
            java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User> r0 = r0.b
            r3 = 0
            if (r0 == 0) goto L40
            java.util.Iterator r2 = r0.iterator()
        L25:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L25
        L3c:
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1
            if (r1 != 0) goto L67
        L40:
            X.10wh r0 = r6.f
            java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User> r0 = r0.b
            if (r0 == 0) goto L6b
            java.util.Iterator r2 = r0.iterator()
        L4a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L62
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L4a
            r3 = r1
        L62:
            com.ss.android.ugc.aweme.profile.model.User r3 = (com.ss.android.ugc.aweme.profile.model.User) r3
            if (r3 == 0) goto L6b
            r1 = r3
        L67:
            r6.LJFF(r1)
            goto L6
        L6b:
            com.ss.android.ugc.aweme.profile.model.User r1 = new com.ss.android.ugc.aweme.profile.model.User
            r1.<init>()
            r1.setUid(r4)
            goto L67
        L74:
            r1 = r3
            goto L3c
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2239511CeI.LJ(java.util.List):void");
    }

    public final void LJFF(User user) {
        String uid = user.getUid();
        if (uid != null && uid.length() != 0) {
            List<User> list = this.p;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((User) it.next()).getUid(), user.getUid())) {
                        return;
                    }
                }
            }
            ((ArrayList) this.p).add(user);
        }
    }

    public final void LJI(List<String> list) {
        UserActiveFetchScene userActiveFetchScene;
        UserActiveFetchScene userActiveFetchScene2;
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        IImUserActiveService userActiveStatusService;
        C2238541Ccj c2238541Ccj = this.a;
        if (c2238541Ccj != null && (userActiveFetchScene = c2238541Ccj.LIZLLL) != null && list != null && !list.isEmpty()) {
            C2238541Ccj c2238541Ccj2 = this.a;
            if (c2238541Ccj2 != null && (userActiveFetchScene2 = c2238541Ccj2.LIZLLL) != null && this.q == null) {
                IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
                    iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(getContext(), userActiveFetchScene2);
                } else {
                    iUserActiveViewModelLIZJ = null;
                }
                this.q = iUserActiveViewModelLIZJ;
            }
            IUserActiveViewModel iUserActiveViewModel = this.q;
            if (iUserActiveViewModel != null) {
                iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), userActiveFetchScene, 0);
            }
        }
    }

    public final void LJIIIIZZ(Integer num) {
        Function1<? super AtListState, Unit> function1;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.Adapter adapter = null;
        if (num != null && num.intValue() == 0) {
            this.i = false;
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 != null) {
                adapter = recyclerView3.getAdapter();
            }
            if (!Intrinsics.areEqual(adapter, this.d) && (recyclerView2 = this.b) != null) {
                recyclerView2.setAdapter(this.d);
            }
            Function1<? super AtListState, Unit> function12 = this.o;
            if (function12 != null) {
                function12.invoke(AtListState.LOADING);
                return;
            }
            return;
        }
        if (num != null && (num.intValue() == 1 || num.intValue() == 2)) {
            RecyclerView recyclerView4 = this.b;
            if (recyclerView4 != null) {
                adapter = recyclerView4.getAdapter();
            }
            if (!Intrinsics.areEqual(adapter, this.d) && (recyclerView = this.b) != null) {
                recyclerView.setAdapter(this.d);
            }
            this.i = false;
            if (num.intValue() == 1) {
                Function1<? super AtListState, Unit> function13 = this.o;
                if (function13 == null) {
                    return;
                }
                function13.invoke(AtListState.EMPTY);
                return;
            }
            if (num.intValue() != 2 || (function1 = this.o) == null) {
                return;
            }
            function1.invoke(AtListState.ERROR);
            return;
        }
        this.i = true;
        Function1<? super AtListState, Unit> function14 = this.o;
        if (function14 == null) {
            return;
        }
        function14.invoke(AtListState.SUCCESS);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onSearchKeyChanged(String oldSearchKey, String newSearchKey) {
        Intrinsics.checkNotNullParameter(oldSearchKey, "oldSearchKey");
        Intrinsics.checkNotNullParameter(newSearchKey, "newSearchKey");
        this.l = newSearchKey;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void onUserListLoading(String keyword, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() > 0 && this.f.getItemCount() == 0) {
            LJIIIIZZ(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showUserListError(String keyword, int i) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            LJIIIIZZ(1);
            return;
        }
        this.h = false;
        if (TextUtils.isEmpty(this.f.c) || !Intrinsics.areEqual(this.f.c, keyword) || this.f.getItemCount() != 0) {
            return;
        }
        LJIIIIZZ(2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0QVS] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.interaction.mention.userlist.AtFriendView$initList$1] */
    public C2239511CeI(Context context, C2238541Ccj c2238541Ccj) {
        int value;
        int value2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c2238541Ccj;
        this.d = new RecyclerView.Adapter<C0QVU>() { // from class: X.0QVS
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return 10;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C0QVU(parent);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0QVU holder = (C0QVU) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                TextView textView = holder.a;
                C0QZ3 c0qz3 = new C0QZ3();
                c0qz3.LIZLLL(0);
                c0qz3.LIZJ(DimensUtilKt.LIZIZ(3));
                c0qz3.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getResources(), R.color.__res_0x7f060040));
                textView.setBackground(c0qz3.LIZ());
                holder.a.getLayoutParams().width = DimensUtilKt.LIZIZ(Integer.valueOf(holder.c));
                holder.a.requestLayout();
                holder.b.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040);
            }
        };
        C19451610wh c19451610wh = new C19451610wh(c2238541Ccj);
        this.e = c19451610wh;
        C19451610wh c19451610wh2 = new C19451610wh(c2238541Ccj);
        this.f = c19451610wh2;
        this.g = 8;
        this.i = true;
        this.l = "";
        View.inflate(context, R.layout.__res_0x7f0d1d81, this);
        final Context context2 = getContext();
        this.c = new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.interaction.mention.userlist.AtFriendView$initList$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return this.a.i;
            }
        };
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.c);
        }
        LJIIIZ(0);
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS34S0100000_48(this, 1));
        }
        InterfaceC19451810wj interfaceC19451810wj = new InterfaceC19451810wj() { // from class: X.1CeJ
            @Override // X.InterfaceC19451810wj
            public final void LIZIZ(User user) {
                this.LIZ.LJII(user.getUid());
                InterfaceC19451810wj interfaceC19451810wj2 = this.LIZ.n;
                if (interfaceC19451810wj2 != null) {
                    interfaceC19451810wj2.LIZIZ(user);
                }
            }

            @Override // X.InterfaceC19451810wj
            public final boolean LIZ(int i, User user) {
                boolean z;
                InterfaceC19451810wj interfaceC19451810wj2 = this.LIZ.n;
                if (interfaceC19451810wj2 != null && !interfaceC19451810wj2.LIZ(i, user)) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (z2) {
                    this.LIZ.LJFF(user);
                }
                return z2;
            }
        };
        c19451610wh.d = interfaceC19451810wj;
        c19451610wh2.d = interfaceC19451810wj;
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 218);
        c19451610wh.e = aLambdaS893S0100000_9;
        c19451610wh2.e = aLambdaS893S0100000_9;
        MentionService mentionService = MentionService.INSTANCE;
        AtFriendType atFriendType = c2238541Ccj.LIZ;
        if (atFriendType != null) {
            value = atFriendType.getValue();
        } else {
            value = 1;
        }
        AtFriendDataStrategy atFriendDataStrategy = c2238541Ccj.LIZIZ;
        if (atFriendDataStrategy != null) {
            value2 = atFriendDataStrategy.getValue();
        } else {
            value2 = 1;
        }
        String str = c2238541Ccj.LIZJ;
        InterfaceC1062900den interfaceC1062900denLIZJ = mentionService.LIZJ(value, value2, str == null ? "" : str, this);
        this.f4647m = interfaceC1062900denLIZJ;
        if (interfaceC1062900denLIZJ != null) {
            interfaceC1062900denLIZJ.onCreate();
        }
        c19451610wh2.c = "";
        if (interfaceC1062900denLIZJ != null) {
            interfaceC1062900denLIZJ.LJIILIIL(true, false);
        }
        this.p = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showDefaultUserList(SummonFriendList users, boolean z) {
        ArrayList arrayList;
        int i;
        RecyclerView recyclerView;
        String secUid;
        Intrinsics.checkNotNullParameter(users, "users");
        if (!TextUtils.isEmpty(this.f.c)) {
            return;
        }
        this.j = users.isHasMore();
        List<SummonFriendItem> items = users.getItems();
        ArrayList arrayList2 = null;
        if (items != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                User user = ((SummonFriendItem) it.next()).getUser();
                if (user == null || (secUid = user.getSecUid()) == null) {
                    secUid = "";
                }
                arrayList.add(secUid);
            }
        } else {
            arrayList = null;
        }
        LJI(arrayList);
        if (z) {
            C19451610wh c19451610wh = this.e;
            List<SummonFriendItem> items2 = users.getItems();
            if (items2 != null) {
                arrayList2 = new ArrayList();
                Iterator<T> it2 = items2.iterator();
                while (it2.hasNext()) {
                    User user2 = ((SummonFriendItem) it2.next()).getUser();
                    if (user2 != null) {
                        arrayList2.add(user2);
                    }
                }
            }
            c19451610wh.getClass();
            ArrayList arrayList3 = new ArrayList();
            List<? extends User> list = c19451610wh.b;
            if (list != null) {
                arrayList3.addAll(list);
            }
            if (arrayList2 != null) {
                arrayList3.addAll(arrayList2);
            }
            c19451610wh.b = arrayList3;
        } else {
            C19451610wh c19451610wh2 = this.e;
            List<SummonFriendItem> items3 = users.getItems();
            if (items3 != null) {
                arrayList2 = new ArrayList();
                Iterator<T> it3 = items3.iterator();
                while (it3.hasNext()) {
                    User user3 = ((SummonFriendItem) it3.next()).getUser();
                    if (user3 != null) {
                        arrayList2.add(user3);
                    }
                }
            }
            c19451610wh2.b = arrayList2;
        }
        this.e.notifyDataSetChanged();
        if (!z && (recyclerView = this.b) != null) {
            recyclerView.scrollToPosition(0);
        }
        if (this.e.getItemCount() == 0) {
            i = 1;
        } else {
            i = -1;
        }
        LJIIIZ(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Iterable, java.util.Collection, java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1CeI] */
    @Override // com.ss.android.ugc.aweme.interaction.api.mention.IMentionView
    public final void showSearchUserList(String keyword, SummonFriendList users, boolean z) {
        ?? EmptyList;
        int i;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(users, "users");
        this.h = false;
        if (!TextUtils.isEmpty(this.f.c) && Intrinsics.areEqual(this.f.c, keyword)) {
            this.k = users.isHasMore();
            List<SummonFriendItem> items = users.getItems();
            if (items != null) {
                EmptyList = new ArrayList();
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    User user = ((SummonFriendItem) it.next()).getUser();
                    if (user != null) {
                        EmptyList.add(user);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
            Iterator it2 = EmptyList.iterator();
            while (it2.hasNext()) {
                String secUid = ((User) it2.next()).getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                arrayList.add(secUid);
            }
            LJI(arrayList);
            if (z) {
                C19451610wh c19451610wh = this.f;
                c19451610wh.getClass();
                ArrayList arrayList2 = new ArrayList();
                List<? extends User> list = c19451610wh.b;
                if (list != null) {
                    arrayList2.addAll(list);
                }
                arrayList2.addAll(EmptyList);
                c19451610wh.b = arrayList2;
            } else {
                this.f.b = EmptyList;
            }
            this.f.notifyDataSetChanged();
            if (this.f.getItemCount() == 0) {
                i = 1;
            } else {
                i = -1;
            }
            Integer numValueOf = Integer.valueOf(i);
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                adapter = recyclerView2.getAdapter();
            } else {
                adapter = null;
            }
            if (!Intrinsics.areEqual(adapter, this.f) && (recyclerView = this.b) != null) {
                recyclerView.setAdapter(this.f);
            }
            LJIIIIZZ(numValueOf);
        }
    }
}
