package com.bytedance.android.live.broadcast.preview.ui.chooseuser;

import X.C05DS;
import X.C07IB;
import X.C1440720nUB;
import X.C1440940nUX;
import X.C1441080nUl;
import X.C1441090nUm;
import X.C1441130nUq;
import X.C1441220nUz;
import X.C1479180oUD;
import X.C1621630sBy;
import X.C1IDY;
import X.C303170Bnk;
import X.C635680Opn;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS117S0100000_30;
import Y.ASListenerS20S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.StatusViewBinder;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewBinder;
import com.bytedance.android.live.broadcast.preview.ui.common.LimitListLoadingView;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.viewmodel.ListViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ChooseLimitUserListFragment extends DialogFragment implements SceneInterface {
    public static final C1441090nUm Companion = new Object() { // from class: X.0nUm
    };
    public final String TAG;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isTrial;
    public C1440940nUX mAdapter;
    public CompositeDisposable mCd;
    public C05DS mCenterEmptyView;
    public C05DS mCenterErrorView;
    public final Lazy mClickLogMap$delegate;
    public boolean mIsSecretUser;
    public int mSelectedFilter;
    public int mType;
    public final Lazy maxSelectCount$delegate;
    public final PreviewWidgetContext previewWidgetContext;
    public C1479180oUD selectStateMachine;
    public StartLiveViewModel startLiveViewModel;
    public StartLiveVisibilityContext visibilityContext;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/ui/chooseuser/ChooseLimitUserListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChooseLimitUserListFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final Map<String, String> getMClickLogMap() {
        return (Map) this.mClickLogMap$delegate.getValue();
    }

    public final Integer getMaxSelectCount() {
        return (Integer) this.maxSelectCount$delegate.getValue();
    }

    public final void hideCenterStatus() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
        }
    }

    public final void setLogTagSearch() {
        getMClickLogMap().put("tag_search", ProfileManager.VERSION);
    }

    private final void registerCompleteBtnClickEvent() {
        ViewOnClickListenerC1274604s1 viewOnClickListenerC1274604s1 = new ViewOnClickListenerC1274604s1(new ALambdaS914S0100000_30(this, 219), 500L);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.yzj);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, viewOnClickListenerC1274604s1);
        }
    }

    public final String getMCurrentUserId() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    public final boolean needShowGroupLimitTag() {
        if (C635680Opn.LIZ().booleanValue() && this.mType == 77) {
            return true;
        }
        return false;
    }

    public final void refreshUserFilter() {
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            startLiveVisibilityContext.Kl1(this.mSelectedFilter, startLiveVisibilityContext.nl1().getValue(), this.isTrial);
        }
    }

    public final void showCenterLoading() {
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (loadingStatusView != null) {
            UtilityKotlinExtentionsKt.LJIL(loadingStatusView);
            loadingStatusView.LIZLLL();
        }
    }

    public final void disableCompleteButton() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.yzj);
        if (textView != null) {
            textView.setEnabled(false);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.yzj);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackgroundResource(R.drawable.__res_0x7f086e60);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.yzj);
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b01c));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.yzj);
        if (textView3 != null) {
            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062313));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            startLiveVisibilityContext.cl1().removeObservers(this);
            startLiveVisibilityContext.bl1().removeObservers(this);
            ((LiveData) startLiveVisibilityContext.e.getValue()).removeObservers(this);
        }
        this.visibilityContext = null;
        this.mCd.dispose();
    }

    public ChooseLimitUserListFragment() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TAG_ChooseLimitUserListFragment[");
        sb.append(hashCode());
        sb.append(']');
        this.TAG = StringBuilderCache.release(sb);
        this.mCd = new CompositeDisposable();
        this.maxSelectCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 186));
        this.mType = 79;
        this.mAdapter = new C1440940nUX();
        PreviewWidgetContext.H.getClass();
        this.previewWidgetContext = C303170Bnk.LIZ();
        this.mClickLogMap$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 185));
    }

    public final void showCenterError() {
        View view_$_findCachedViewById;
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById2);
        }
        if (needShowGroupLimitTag() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.c___res_0x7f0a1968)) != null) {
            view_$_findCachedViewById.setBackgroundColor(-1);
        }
        C05DS c05ds = this.mCenterErrorView;
        if (c05ds != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b021);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c05ds.setMainTitle(strLJJIII);
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b026);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            c05ds.setSubTitle(strLJJIII2);
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (loadingStatusView != null) {
            loadingStatusView.LIZJ();
        }
    }

    private final void initStatusView() {
        Context context = getContext();
        if (context != null) {
            C05DS c05ds = new C05DS(context);
            this.mCenterErrorView = c05ds;
            c05ds.setOnClickListenerForRetry(new ALambdaS914S0100000_30(this, 218));
            C05DS c05ds2 = this.mCenterErrorView;
            if (c05ds2 != null) {
                c05ds2.getIvCenterImg().setImageResource(R.drawable.__res_0x7f08631e);
            }
            C05DS c05ds3 = new C05DS(context);
            this.mCenterEmptyView = c05ds3;
            TextView tvRetryButton = c05ds3.getTvRetryButton();
            if (tvRetryButton != null) {
                UtilityKotlinExtentionsKt.LJIJI(tvRetryButton);
            }
            C05DS c05ds4 = this.mCenterEmptyView;
            if (c05ds4 != null) {
                if (C635680Opn.LIZ().booleanValue()) {
                    c05ds4.getIvCenterImg().setImageResource(R.drawable.__res_0x7f086781);
                } else {
                    c05ds4.getIvCenterImg().setImageResource(R.drawable.__res_0x7f086780);
                }
            }
            LimitListLoadingView limitListLoadingView = new LimitListLoadingView(context, null, 6);
            C07IB c07ibLIZ = C07IB.LIZ(getContext());
            c07ibLIZ.LIZIZ = limitListLoadingView;
            c07ibLIZ.LIZJ = this.mCenterEmptyView;
            c07ibLIZ.LIZLLL = this.mCenterErrorView;
            LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.c___res_0x7f0a1968);
            if (loadingStatusView != null) {
                loadingStatusView.setBuilder(c07ibLIZ);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.yzj);
            if (view_$_findCachedViewById != null) {
                LayoutParamExtensionsKt.LJIIJJI(view_$_findCachedViewById, 0);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.yzm);
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("最多支持选择");
                sb.append(getMaxSelectCount());
                sb.append((char) 20154);
                textView.setText(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeConfirmBtnStatus() {
        /*
            r7 = this;
            com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext r0 = r7.visibilityContext
            if (r0 == 0) goto L1e
            X.04Zt r0 = r0.nl1()
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            int r6 = r0.size()
            boolean r0 = r7.isTrial
            if (r0 == 0) goto L18
            int r6 = r6 + 1
        L18:
            r1 = 1
            if (r6 > 0) goto L1f
            r7.disableCompleteButton()
        L1e:
            return
        L1f:
            r4 = 2131403469(0x7f0aa2cd, float:1.8427877E38)
            android.view.View r0 = r7._$_findCachedViewById(r4)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setEnabled(r1)
            android.view.View r1 = r7._$_findCachedViewById(r4)
            if (r1 == 0) goto L37
            r0 = 2131258974(0x7f086e5e, float:1.8134807E38)
            r1.setBackgroundResource(r0)
        L37:
            r0 = 2131865628(0x7f11b01c, float:1.9365247E38)
            java.lang.String r5 = X.C1621630sBy.LJJIII(r0)
            java.lang.Boolean r0 = X.C635680Opn.LIZ()
            boolean r0 = r0.booleanValue()
            r3 = 40
            if (r0 == 0) goto L94
            X.0oUD r0 = r7.selectStateMachine
            if (r0 == 0) goto L92
            com.bytedance.android.live.core.utils.StateMachine<X.1IDi, X.0nUk, X.1IDX> r0 = r0.LIZIZ
            if (r0 == 0) goto L92
            java.lang.Object r1 = r0.LIZIZ()
        L56:
            X.1IDg r0 = X.C2383811IDg.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            android.view.View r2 = r7._$_findCachedViewById(r4)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L7f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r3)
            r1.append(r6)
            java.lang.String r0 = "个群)"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
        L7f:
            android.view.View r1 = r7._$_findCachedViewById(r4)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L1e
            r0 = 2131108623(0x7f06230f, float:1.7829859E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r1.setTextColor(r0)
            return
        L92:
            r1 = 0
            goto L56
        L94:
            android.view.View r2 = r7._$_findCachedViewById(r4)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L7f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            r1.append(r3)
            r1.append(r6)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment.changeConfirmBtnStatus():void");
    }

    public final void showCenterLoadEmpty() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
        }
        C05DS c05ds = this.mCenterEmptyView;
        if (c05ds != null) {
            int i = this.mSelectedFilter;
            if (i != 0 && i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b020);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            c05ds.setMainTitle(strLJJIII);
                            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b025);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                            c05ds.setSubTitle(strLJJIII2);
                        }
                    } else {
                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11b01e);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                        c05ds.setMainTitle(strLJJIII3);
                        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11b023);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                        c05ds.setSubTitle(strLJJIII4);
                    }
                } else {
                    String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11b01d);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                    c05ds.setMainTitle(strLJJIII5);
                    String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11b022);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                    c05ds.setSubTitle(strLJJIII6);
                }
            } else {
                String strLJJIII7 = C1621630sBy.LJJIII(R.string.__res_0x7f11b01f);
                Intrinsics.checkNotNullExpressionValue(strLJJIII7, "getString(...)");
                c05ds.setMainTitle(strLJJIII7);
                String strLJJIII8 = C1621630sBy.LJJIII(R.string.__res_0x7f11b024);
                Intrinsics.checkNotNullExpressionValue(strLJJIII8, "getString(...)");
                c05ds.setSubTitle(strLJJIII8);
            }
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.c___res_0x7f0a1968);
        if (loadingStatusView != null) {
            loadingStatusView.LIZIZ();
        }
    }

    private final void initActions() {
        UserTypeFilterView userTypeFilterView;
        View viewLIZ;
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            C1440940nUX c1440940nUX = this.mAdapter;
            ALambdaS606S0200000_30 aLambdaS606S0200000_30 = new ALambdaS606S0200000_30(this, startLiveVisibilityContext, 0);
            c1440940nUX.getClass();
            UserViewBinder userViewBinder = c1440940nUX.d;
            userViewBinder.getClass();
            userViewBinder.b = aLambdaS606S0200000_30;
            C1441080nUl c1441080nUl = c1440940nUX.e;
            c1441080nUl.getClass();
            c1441080nUl.b = aLambdaS606S0200000_30;
            C1440940nUX c1440940nUX2 = this.mAdapter;
            ALambdaS503S0200000_30 aLambdaS503S0200000_30 = new ALambdaS503S0200000_30(startLiveVisibilityContext, this, 21);
            c1440940nUX2.getClass();
            UserViewBinder userViewBinder2 = c1440940nUX2.d;
            userViewBinder2.getClass();
            userViewBinder2.c = aLambdaS503S0200000_30;
            C1441080nUl c1441080nUl2 = c1440940nUX2.e;
            c1441080nUl2.getClass();
            c1441080nUl2.c = aLambdaS503S0200000_30;
            if (C635680Opn.LIZ().booleanValue() && this.selectStateMachine != null) {
                C1440940nUX c1440940nUX3 = this.mAdapter;
                ALambdaS503S0200000_30 aLambdaS503S0200000_302 = new ALambdaS503S0200000_30(this, startLiveVisibilityContext, 22);
                c1440940nUX3.getClass();
                UserViewBinder userViewBinder3 = c1440940nUX3.d;
                userViewBinder3.getClass();
                userViewBinder3.d = aLambdaS503S0200000_302;
                C1441080nUl c1441080nUl3 = c1440940nUX3.e;
                c1441080nUl3.getClass();
                c1441080nUl3.d = aLambdaS503S0200000_302;
            }
            C1440940nUX c1440940nUX4 = this.mAdapter;
            ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30(this, startLiveVisibilityContext, 5);
            c1440940nUX4.getClass();
            StatusViewBinder statusViewBinder = c1440940nUX4.f;
            statusViewBinder.getClass();
            statusViewBinder.c = aLambdaS555S0200000_30;
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.woi);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
            }
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.woi);
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.mAdapter);
            }
            RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.woi);
            if (recyclerView3 != null) {
                recyclerView3.addOnScrollListener(new ASListenerS20S0100000_30(this, 1));
            }
            Disposable disposableSubscribe = startLiveVisibilityContext.jl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, startLiveVisibilityContext, 23), 124));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.mCd);
            }
            ListViewModel.dl1(startLiveVisibilityContext, this, C1441130nUq.LIZ(new ALambdaS861S0100000_30(this, 184), new ALambdaS914S0100000_30(this, 216), new ALambdaS606S0200000_30(this, startLiveVisibilityContext, 1)), C1441130nUq.LIZ(new ALambdaS861S0100000_30(this, 183), new ALambdaS914S0100000_30(this, 215), new ALambdaS967S0100000_30(this, 34)));
            Disposable disposableSubscribe2 = startLiveVisibilityContext.nl1().onValueChanged().startWith((Observable<Set<C1441220nUz>>) startLiveVisibilityContext.nl1().getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, startLiveVisibilityContext, 20), 124));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.mCd);
            }
        }
        UserTypeFilterView userTypeFilterView2 = (UserTypeFilterView) _$_findCachedViewById(R.id.yzl);
        if (userTypeFilterView2 != null) {
            userTypeFilterView2.setOnFilterSelectedListener(new ALambdaS914S0100000_30(this, 217));
        }
        if (needShowGroupLimitTag()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.yzl);
            if ((view_$_findCachedViewById instanceof UserTypeFilterView) && (userTypeFilterView = (UserTypeFilterView) view_$_findCachedViewById) != null && (viewLIZ = userTypeFilterView.LIZ(R.id._1___res_0x7f0ab7ea)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewLIZ);
            }
        }
        registerCompleteBtnClickEvent();
    }

    public final void updateRoomMemberLimitUsers(List<? extends User> list) {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id._3xy_res_0x7f0ac222);
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
            liveDoubleColorBallAnimationView.startAnimate();
        }
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            startLiveVisibilityContext.Ul1(list, new ALambdaS861S0100000_30(this, 187));
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0nUW] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mCd = new CompositeDisposable();
        if (needShowGroupLimitTag()) {
            this.selectStateMachine = new C1479180oUD(new C1IDY() { // from class: X.0nUW
                @Override // X.C1IDY
                public final Context getContext() {
                    return this.LIZ.getContext();
                }

                @Override // X.C1IDY
                public final int getGroupCount() {
                    InterfaceC1162204Zt<Set<C1441220nUz>> interfaceC1162204ZtNl1;
                    Set<C1441220nUz> value;
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    int i = 0;
                    if (startLiveVisibilityContext != null && (interfaceC1162204ZtNl1 = startLiveVisibilityContext.nl1()) != null && (value = interfaceC1162204ZtNl1.getValue()) != null && (!(value instanceof Collection) || !value.isEmpty())) {
                        Iterator<T> it = value.iterator();
                        while (it.hasNext()) {
                            if ((it.next() instanceof C953180anp) && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    return i;
                }

                @Override // X.C1IDY
                public final int getUserCount() {
                    InterfaceC1162204Zt<Set<C1441220nUz>> interfaceC1162204ZtNl1;
                    Set<C1441220nUz> value;
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    int i = 0;
                    if (startLiveVisibilityContext != null && (interfaceC1162204ZtNl1 = startLiveVisibilityContext.nl1()) != null && (value = interfaceC1162204ZtNl1.getValue()) != null && (!(value instanceof Collection) || !value.isEmpty())) {
                        Iterator<T> it = value.iterator();
                        while (it.hasNext()) {
                            if ((!(it.next() instanceof C953180anp)) && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    return i;
                }

                @Override // X.C1IDY
                public final void LIZ(C1441220nUz userItem) {
                    Intrinsics.checkNotNullParameter(userItem, "userItem");
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null) {
                        startLiveVisibilityContext.Nl1(userItem);
                    }
                }

                @Override // X.C1IDY
                public final void LJFF(C1441220nUz userItem) {
                    Intrinsics.checkNotNullParameter(userItem, "userItem");
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null) {
                        startLiveVisibilityContext.Nl1(userItem);
                    }
                }

                @Override // X.C1IDY
                public final void LIZLLL(C953180anp groupViewItem) {
                    Intrinsics.checkNotNullParameter(groupViewItem, "groupViewItem");
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null) {
                        startLiveVisibilityContext.nl1().getValue().add(groupViewItem);
                    }
                }

                @Override // X.C1IDY
                public final void LIZJ(C953180anp groupItem) {
                    Intrinsics.checkNotNullParameter(groupItem, "groupItem");
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null) {
                        for (Object obj : startLiveVisibilityContext.nl1().getValue()) {
                            if (Intrinsics.areEqual(obj, groupItem)) {
                                if (obj != null) {
                                    startLiveVisibilityContext.nl1().getValue().remove(obj);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }

                @Override // X.C1IDY
                public final void LIZIZ(C953180anp groupViewItem) {
                    InterfaceC1616790s4A<Unit> interfaceC1616790s4APl1;
                    Intrinsics.checkNotNullParameter(groupViewItem, "groupViewItem");
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null) {
                        startLiveVisibilityContext.nl1().getValue().clear();
                        startLiveVisibilityContext.nl1().getValue().add(groupViewItem);
                    }
                    StartLiveVisibilityContext startLiveVisibilityContext2 = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext2 != null && (interfaceC1616790s4APl1 = startLiveVisibilityContext2.pl1()) != null) {
                        interfaceC1616790s4APl1.LIZ(Unit.INSTANCE);
                    }
                    this.LIZ.mAdapter.notifyDataSetChanged();
                    this.LIZ.changeConfirmBtnStatus();
                }

                @Override // X.C1IDY
                public final boolean LJ(C1441220nUz c1441220nUz) {
                    int size;
                    Long lValueOf;
                    InterfaceC1162204Zt<Set<C1441220nUz>> interfaceC1162204ZtNl1;
                    Set<C1441220nUz> value;
                    if (c1441220nUz == null) {
                        return false;
                    }
                    StartLiveVisibilityContext startLiveVisibilityContext = this.LIZ.visibilityContext;
                    if (startLiveVisibilityContext != null && (interfaceC1162204ZtNl1 = startLiveVisibilityContext.nl1()) != null && (value = interfaceC1162204ZtNl1.getValue()) != null) {
                        size = value.size();
                    } else {
                        size = 0;
                    }
                    if (size >= this.LIZ.getMaxSelectCount().intValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("不可选择超过");
                        sb.append(this.LIZ.getMaxSelectCount());
                        sb.append("人，请重新选择");
                        ToastUtil.centerToast(StringBuilderCache.release(sb));
                        String str = this.LIZ.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("select up to limit:");
                        sb2.append(this.LIZ.getMaxSelectCount());
                        sb2.append(",skip");
                        ALogger.d(str, StringBuilderCache.release(sb2));
                        return false;
                    }
                    if (this.LIZ.mIsSecretUser && !C945820abx.LIZ(c1441220nUz.LIZ) && !C945820abx.LIZIZ(c1441220nUz.LIZ)) {
                        int i = this.LIZ.mType;
                        int i2 = R.string.__res_0x7f11b033;
                        if (i != 77 && i == 79) {
                            i2 = R.string.__res_0x7f11b034;
                        }
                        ToastUtil.centerToast(i2);
                        String str2 = this.LIZ.TAG;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("select not fan :");
                        sb3.append(c1441220nUz.LIZ.getIdStr());
                        sb3.append(" followStatus:");
                        FollowInfo followInfo = c1441220nUz.LIZ.getFollowInfo();
                        if (followInfo != null) {
                            lValueOf = Long.valueOf(followInfo.followStatus);
                        } else {
                            lValueOf = null;
                        }
                        sb3.append(lValueOf);
                        sb3.append(",skip");
                        ALogger.d(str2, StringBuilderCache.release(sb3));
                        return false;
                    }
                    return true;
                }
            });
        }
        initStatusView();
        initActions();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e39, viewGroup, false);
    }

    public final void updateVisibilityUsers(List<? extends User> list, int i, String str) {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id._3xy_res_0x7f0ac222);
        if (liveDoubleColorBallAnimationView != null) {
            UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
            liveDoubleColorBallAnimationView.startAnimate();
        }
        StartLiveVisibilityContext startLiveVisibilityContext = this.visibilityContext;
        if (startLiveVisibilityContext != null) {
            StartLiveVisibilityApi.LIZ.getClass();
            startLiveVisibilityContext.Sl1(i, str, C1440720nUB.LIZ(i), list, new ALambdaS861S0100000_30(this, 188));
        }
    }
}
