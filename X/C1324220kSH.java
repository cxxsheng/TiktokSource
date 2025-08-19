package X;

import Y.ACListenerS2S1300000_4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.data.VoteDetailResponse;
import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.widget.InteractStickerWidget;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324220kSH extends AmeBaseFragment implements InterfaceC1512505pI, C0XH9<User> {
    public static final /* synthetic */ int n = 0;
    public String c;
    public Aweme d;
    public VoteStruct e;
    public int f;
    public View g;
    public RecyclerView h;
    public DmtStatusView j;
    public C2243908jy k;
    public C1324230kSI l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1324310kSQ f3173m;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/infoSticker/interact/consume/fragment/VoteDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VoteDetailFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<User> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1324230kSI c1324230kSI = this.l;
        if (c1324230kSI != null) {
            c1324230kSI.LJ.dispose();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C2243908jy c2243908jy;
        if (isViewValid() && (c2243908jy = this.k) != null) {
            c2243908jy.showLoadMoreLoading();
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.j;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.j;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        long optionId;
        List<OptionsBean> options;
        OptionsBean optionsBean;
        if (this.e == null) {
            showLoadEmpty();
        }
        final C1324230kSI c1324230kSI = this.l;
        if (c1324230kSI != null) {
            VoteStruct voteStruct = this.e;
            Intrinsics.checkNotNull(voteStruct);
            long voteId = voteStruct.getVoteId();
            VoteStruct voteStruct2 = this.e;
            if (voteStruct2 != null && (options = voteStruct2.getOptions()) != null && (optionsBean = (OptionsBean) CollectionsKt___CollectionsKt.getOrNull(options, this.f)) != null) {
                optionId = optionsBean.getOptionId();
            } else {
                optionId = 0;
            }
            c1324230kSI.LIZLLL.getVoteDetail(voteId, optionId, c1324230kSI.LJFF.LIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<VoteDetailResponse>() { // from class: X.0kSJ
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    c1324230kSI.LIZ.showLoadMoreError(new Exception(e));
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c1324230kSI.LJ.add(d);
                    c1324230kSI.LIZ.showLoadMoreLoading();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
                @Override // io.reactivex.Observer
                public final void onNext(VoteDetailResponse voteDetailResponse) {
                    ?? EmptyList;
                    C1324270kSM c1324270kSM;
                    SparseArray<List<User>> sparseArray;
                    VoteDetailResponse t2 = voteDetailResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1324230kSI c1324230kSI2 = c1324230kSI;
                    C1324290kSO c1324290kSO = new C1324290kSO(t2.getOffset(), t2.getHasMore());
                    c1324230kSI2.getClass();
                    c1324230kSI2.LJFF = c1324290kSO;
                    C1324230kSI c1324230kSI3 = c1324230kSI;
                    List<User> users = t2.getUsers();
                    InterfaceC1324310kSQ interfaceC1324310kSQ = c1324230kSI3.LIZIZ;
                    List<User> list = null;
                    if (interfaceC1324310kSQ != null && (c1324270kSM = ((InteractStickerWidget) interfaceC1324310kSQ).z) != null && (sparseArray = c1324270kSM.LIZIZ) != null) {
                        list = sparseArray.get(c1324230kSI3.LIZJ);
                    }
                    if (!CollectionUtils.isEmpty(list) && !CollectionUtils.isEmpty(users)) {
                        if (users != null) {
                            EmptyList = new ArrayList();
                            for (Object obj : users) {
                                User user = (User) obj;
                                if (list != null) {
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            Object next = it.next();
                                            if (TextUtils.equals(user.getUid(), ((User) next).getUid())) {
                                                if (next != null) {
                                                    EmptyList.add(obj);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Intrinsics.checkNotNull(users);
                        ?? arrayList = new ArrayList(users);
                        if (!CollectionUtils.isEmpty(EmptyList)) {
                            arrayList.removeAll(EmptyList);
                        }
                        users = arrayList;
                    } else if (users == null) {
                        users = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c1324230kSI.LIZ.onLoadMoreResult(users, t2.getHasMore());
                    c1324230kSI.LIZ(new ArrayList(users), c1324230kSI.LJFF, true);
                }
            });
        }
    }

    public final void vV() {
        long optionId;
        List<OptionsBean> options;
        OptionsBean optionsBean;
        final C1324230kSI c1324230kSI = this.l;
        if (c1324230kSI != null) {
            VoteStruct voteStruct = this.e;
            Intrinsics.checkNotNull(voteStruct);
            long voteId = voteStruct.getVoteId();
            VoteStruct voteStruct2 = this.e;
            if (voteStruct2 != null && (options = voteStruct2.getOptions()) != null && (optionsBean = (OptionsBean) CollectionsKt___CollectionsKt.getOrNull(options, this.f)) != null) {
                optionId = optionsBean.getOptionId();
            } else {
                optionId = 0;
            }
            if (voteId != 0 && optionId != 0) {
                c1324230kSI.LIZLLL.getVoteDetail(voteId, optionId, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<VoteDetailResponse>() { // from class: X.0kSK
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c1324230kSI.LIZ.showLoadError(new Exception(e));
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        c1324230kSI.LJ.add(d);
                        c1324230kSI.LIZ.showLoading();
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(VoteDetailResponse voteDetailResponse) {
                        VoteDetailResponse t2 = voteDetailResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C1324230kSI c1324230kSI2 = c1324230kSI;
                        C1324290kSO c1324290kSO = new C1324290kSO(t2.getOffset(), t2.getHasMore());
                        c1324230kSI2.getClass();
                        c1324230kSI2.LJFF = c1324290kSO;
                        if (CollectionUtils.isEmpty(t2.getUsers())) {
                            c1324230kSI.LIZ.showLoadEmpty();
                            return;
                        }
                        c1324230kSI.LIZ.onRefreshResult(t2.getUsers(), t2.getHasMore());
                        C1324230kSI c1324230kSI3 = c1324230kSI;
                        List<User> users = t2.getUsers();
                        Intrinsics.checkNotNull(users);
                        c1324230kSI3.LIZ(new ArrayList(users), c1324230kSI.LJFF, false);
                    }
                });
            } else {
                c1324230kSI.LIZ.showLoadEmpty();
            }
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.j) != null) {
            dmtStatusView.showError();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C2243908jy c2243908jy;
        if (isViewValid() && (c2243908jy = this.k) != null) {
            c2243908jy.showLoadMoreError();
        }
    }

    public final DmtTextView uV(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse3));
        dmtTextView.setText(i);
        dmtTextView.setTextSize(13.0f);
        return dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        Serializable serializable;
        Serializable serializable2;
        Aweme aweme;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("key_state");
        } else {
            i = 0;
        }
        this.f = i;
        Bundle arguments2 = getArguments();
        String string = null;
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("key_vote");
        } else {
            serializable = null;
        }
        this.e = (VoteStruct) serializable;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable2 = arguments3.getSerializable("aweme");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof Aweme) {
            aweme = (Aweme) serializable2;
        } else {
            aweme = null;
        }
        this.d = aweme;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            string = arguments4.getString("enter_from");
        }
        this.c = string;
        this.l = new C1324230kSI(this, this.f3173m, this.f);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (!z) {
            C2243908jy c2243908jy = this.k;
            if (c2243908jy != null) {
                c2243908jy.LLLLLLLLLL();
            }
        } else {
            C2243908jy c2243908jy2 = this.k;
            if (c2243908jy2 != null) {
                c2243908jy2.resetLoadMoreState();
            }
        }
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        C2243908jy c2243908jy3 = this.k;
        if (c2243908jy3 != null) {
            c2243908jy3.setData(list);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<User> list, boolean z) {
        List arrayList;
        if (!isViewValid()) {
            return;
        }
        C2243908jy c2243908jy = this.k;
        if (c2243908jy != null) {
            c2243908jy.setShowFooter(false);
        }
        if (!z) {
            C2243908jy c2243908jy2 = this.k;
            if (c2243908jy2 != null) {
                c2243908jy2.LLLLLLLLLL();
            }
        } else {
            C2243908jy c2243908jy3 = this.k;
            if (c2243908jy3 != null) {
                c2243908jy3.resetLoadMoreState();
            }
        }
        C2243908jy c2243908jy4 = this.k;
        if (c2243908jy4 == null || (arrayList = c2243908jy4.mItems) == null) {
            arrayList = new ArrayList();
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
            C2243908jy c2243908jy5 = this.k;
            if (c2243908jy5 != null) {
                c2243908jy5.LLLLZI(arrayList);
            }
        }
        C2243908jy c2243908jy6 = this.k;
        if (c2243908jy6 != null) {
            c2243908jy6.setShowFooter(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final List<User> list;
        final C1324290kSO c1324290kSO;
        C1324270kSM c1324270kSM;
        SparseArray<C1324290kSO> sparseArray;
        C1324270kSM c1324270kSM2;
        SparseArray<List<User>> sparseArray2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1324310kSQ interfaceC1324310kSQ = this.f3173m;
        if (interfaceC1324310kSQ != null && (c1324270kSM2 = ((InteractStickerWidget) interfaceC1324310kSQ).z) != null && (sparseArray2 = c1324270kSM2.LIZIZ) != null) {
            list = sparseArray2.get(this.f);
        } else {
            list = null;
        }
        if (CollectionUtils.isEmpty(list)) {
            vV();
            return;
        }
        InterfaceC1324310kSQ interfaceC1324310kSQ2 = this.f3173m;
        if (interfaceC1324310kSQ2 == null || (c1324270kSM = ((InteractStickerWidget) interfaceC1324310kSQ2).z) == null || (sparseArray = c1324270kSM.LIZ) == null || (c1324290kSO = sparseArray.get(this.f)) == null) {
            c1324290kSO = new C1324290kSO(0, false);
        }
        showLoading();
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0kSL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1324230kSI c1324230kSI = this.a.l;
                if (c1324230kSI != null) {
                    C1324290kSO c1324290kSO2 = c1324290kSO;
                    Intrinsics.checkNotNullParameter(c1324290kSO2, "<set-?>");
                    c1324230kSI.LJFF = c1324290kSO2;
                }
                this.a.onRefreshResult(list, c1324290kSO.LIZIZ);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.08jy, X.0kiK, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44cf, viewGroup, false);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView recyclerView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        } else {
            dmtStatusView = null;
        }
        this.j = dmtStatusView;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vq4);
        }
        this.h = recyclerView;
        final Aweme aweme = this.d;
        final String str = this.c;
        ?? r2 = new AbstractC1331840keZ<User>(aweme, str) { // from class: X.08jy
            public final Aweme B;
            public final String C;

            {
                this.B = aweme;
                this.C = str;
            }

            @Override // X.AbstractC1331840keZ
            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup2) throws Throwable {
                Intrinsics.checkNotNull(viewGroup2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d44cb, viewGroup2, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C2244008jz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // X.AbstractC1331840keZ
            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.vh.VoteUserViewHolder");
                C2244008jz c2244008jz = (C2244008jz) viewHolder;
                Object obj = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                User user = (User) obj;
                Aweme aweme2 = this.B;
                String str2 = this.C;
                c2244008jz.getClass();
                Intrinsics.checkNotNullParameter(user, "user");
                FrescoHelper.LJIIJJI(user.getAvatarMedium(), c2244008jz.a);
                DmtTextView dmtTextView = c2244008jz.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(UserNameUtils.LIZIZ(user, ""));
                dmtTextView.setText(StringBuilderCache.release(sb));
                ACListenerS2S1300000_4 aCListenerS2S1300000_4 = new ACListenerS2S1300000_4(c2244008jz, user, aweme2, str2, 3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2244008jz.a, aCListenerS2S1300000_4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2244008jz.b, aCListenerS2S1300000_4);
            }
        };
        this.k = r2;
        r2.o = this;
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2 != 0) {
            recyclerView2.setAdapter(r2);
        }
        RecyclerView recyclerView3 = this.h;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        DmtStatusView dmtStatusView2 = this.j;
        if (dmtStatusView2 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView2.getContext());
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
            try {
                DmtTextView dmtTextViewUV = uV(R.string.__res_0x7f115413);
                DmtTextView dmtTextViewUV2 = uV(R.string.__res_0x7f11b7f3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewUV, new ACListenerS40S0100000_2(this, 4535));
                builderCreateDefaultBuilder.setEmptyView(dmtTextViewUV2);
                builderCreateDefaultBuilder.setErrorView(dmtTextViewUV);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.inf2.int3.con9.fra.vot1", "inv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        return this.g;
    }
}
