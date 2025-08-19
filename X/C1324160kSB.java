package X;

import Y.ACListenerS2S1300000_4;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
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
import com.ss.android.ugc.aweme.sticker.vote.VoteDetailResponse;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324160kSB extends AmeBaseFragment implements InterfaceC1512505pI, C0XH9<User> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3172m = 0;
    public String c;
    public Aweme d;
    public VoteStruct e;
    public int f;
    public View g;
    public RecyclerView h;
    public DmtStatusView j;
    public C2244108k0 k;
    public C1324170kSC l;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/vote/VoteDetailFragment";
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
        C1324170kSC c1324170kSC = this.l;
        if (c1324170kSC != null) {
            c1324170kSC.LIZJ.dispose();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C2244108k0 c2244108k0;
        if (isViewValid() && (c2244108k0 = this.k) != null) {
            c2244108k0.showLoadMoreLoading();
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
        final C1324170kSC c1324170kSC = this.l;
        if (c1324170kSC != null) {
            VoteStruct voteStruct = this.e;
            Intrinsics.checkNotNull(voteStruct);
            long voteId = voteStruct.getVoteId();
            VoteStruct voteStruct2 = this.e;
            if (voteStruct2 != null && (options = voteStruct2.getOptions()) != null && (optionsBean = (OptionsBean) CollectionsKt___CollectionsKt.getOrNull(options, this.f)) != null) {
                optionId = optionsBean.getOptionId();
            } else {
                optionId = 0;
            }
            c1324170kSC.LIZIZ.getVoteDetail(voteId, optionId, c1324170kSC.LIZLLL.LIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<VoteDetailResponse>() { // from class: X.0kSE
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    c1324170kSC.LIZ.showLoadMoreError(new Exception(e));
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    c1324170kSC.LIZJ.add(d);
                    c1324170kSC.LIZ.showLoadMoreLoading();
                }

                @Override // io.reactivex.Observer
                public final void onNext(VoteDetailResponse voteDetailResponse) {
                    VoteDetailResponse t2 = voteDetailResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1324170kSC c1324170kSC2 = c1324170kSC;
                    int offset = t2.getOffset();
                    t2.getHasMore();
                    C1324210kSG c1324210kSG = new C1324210kSG(offset);
                    c1324170kSC2.getClass();
                    c1324170kSC2.LIZLLL = c1324210kSG;
                    List<User> users = t2.getUsers();
                    if (users == null) {
                        users = CollectionsKt__CollectionsKt.emptyList();
                    }
                    c1324170kSC.LIZ.onLoadMoreResult(users, t2.getHasMore());
                }
            });
        }
    }

    public final void vV() {
        long optionId;
        List<OptionsBean> options;
        OptionsBean optionsBean;
        final C1324170kSC c1324170kSC = this.l;
        if (c1324170kSC != null) {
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
                c1324170kSC.LIZIZ.getVoteDetail(voteId, optionId, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<VoteDetailResponse>() { // from class: X.0kSD
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c1324170kSC.LIZ.showLoadError(new Exception(e));
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        c1324170kSC.LIZJ.add(d);
                        c1324170kSC.LIZ.showLoading();
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(VoteDetailResponse voteDetailResponse) {
                        VoteDetailResponse t2 = voteDetailResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C1324170kSC c1324170kSC2 = c1324170kSC;
                        int offset = t2.getOffset();
                        t2.getHasMore();
                        C1324210kSG c1324210kSG = new C1324210kSG(offset);
                        c1324170kSC2.getClass();
                        c1324170kSC2.LIZLLL = c1324210kSG;
                        if (CollectionUtils.isEmpty(t2.getUsers())) {
                            c1324170kSC.LIZ.showLoadEmpty();
                        } else {
                            c1324170kSC.LIZ.onRefreshResult(t2.getUsers(), t2.getHasMore());
                        }
                    }
                });
            } else {
                c1324170kSC.LIZ.showLoadEmpty();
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
        C2244108k0 c2244108k0;
        if (isViewValid() && (c2244108k0 = this.k) != null) {
            c2244108k0.showLoadMoreError();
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
        this.l = new C1324170kSC(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        vV();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (!z) {
            C2244108k0 c2244108k0 = this.k;
            if (c2244108k0 != null) {
                c2244108k0.LLLLLLLLLL();
            }
        } else {
            C2244108k0 c2244108k02 = this.k;
            if (c2244108k02 != null) {
                c2244108k02.resetLoadMoreState();
            }
        }
        DmtStatusView dmtStatusView = this.j;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        C2244108k0 c2244108k03 = this.k;
        if (c2244108k03 != null) {
            c2244108k03.setData(list);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<User> list, boolean z) {
        List arrayList;
        if (!isViewValid()) {
            return;
        }
        C2244108k0 c2244108k0 = this.k;
        if (c2244108k0 != null) {
            c2244108k0.setShowFooter(false);
        }
        if (!z) {
            C2244108k0 c2244108k02 = this.k;
            if (c2244108k02 != null) {
                c2244108k02.LLLLLLLLLL();
            }
        } else {
            C2244108k0 c2244108k03 = this.k;
            if (c2244108k03 != null) {
                c2244108k03.resetLoadMoreState();
            }
        }
        C2244108k0 c2244108k04 = this.k;
        if (c2244108k04 == null || (arrayList = c2244108k04.mItems) == null) {
            arrayList = new ArrayList();
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
            C2244108k0 c2244108k05 = this.k;
            if (c2244108k05 != null) {
                c2244108k05.LLLLZI(arrayList);
            }
        }
        C2244108k0 c2244108k06 = this.k;
        if (c2244108k06 != null) {
            c2244108k06.setShowFooter(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.08k0, X.0kiK, androidx.recyclerview.widget.RecyclerView$Adapter] */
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
        ?? r2 = new AbstractC1331840keZ<User>(aweme, str) { // from class: X.08k0
            public final Aweme B;
            public final String C;

            {
                this.B = aweme;
                this.C = str;
            }

            @Override // X.AbstractC1331840keZ
            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d44cb, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C2244208k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // X.AbstractC1331840keZ
            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.vote.VoteUserViewHolder");
                C2244208k1 c2244208k1 = (C2244208k1) viewHolder;
                Object obj = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                User user = (User) obj;
                Aweme aweme2 = this.B;
                String str2 = this.C;
                c2244208k1.getClass();
                Intrinsics.checkNotNullParameter(user, "user");
                FrescoHelper.LJIIJJI(user.getAvatarMedium(), c2244208k1.a);
                DmtTextView dmtTextView = c2244208k1.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(UserNameUtils.LIZIZ(user, ""));
                dmtTextView.setText(StringBuilderCache.release(sb));
                ACListenerS2S1300000_4 aCListenerS2S1300000_4 = new ACListenerS2S1300000_4(c2244208k1, user, aweme2, str2, 2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2244208k1.a, aCListenerS2S1300000_4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2244208k1.b, aCListenerS2S1300000_4);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewUV, new ACListenerS40S0100000_2(this, 4080));
                builderCreateDefaultBuilder.setEmptyView(dmtTextViewUV2);
                builderCreateDefaultBuilder.setErrorView(dmtTextViewUV);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.vot2.vot1", "inv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        return this.g;
    }
}
