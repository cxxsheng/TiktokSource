package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.C05FN;
import X.C0XF0;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1366740lYr;
import X.C1366750lYs;
import X.C14OD;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1639270seQ;
import X.C173U;
import X.C176X;
import X.C17PT;
import X.C20901916k2;
import X.C20903916kM;
import X.C20924116nc;
import X.C20932316ow;
import X.C20935816pV;
import X.C20936016pX;
import X.C20939916qA;
import X.C20940916qK;
import X.C20948816rb;
import X.C20954316sU;
import X.C20954716sY;
import X.C20982116wy;
import X.C210148175j;
import X.C210150175l;
import X.C210152175n;
import X.C210234178r;
import X.C210257179o;
import X.C21198317qk;
import X.C21248617yr;
import X.C658270Pl8;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC20901816k1;
import X.InterfaceC20946916rI;
import X.InterfaceC20981816wv;
import X.InterfaceC20984116xI;
import X.InterfaceC20984416xL;
import X.InterfaceC20984616xN;
import X.InterfaceC210188176x;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.ARunnableS379S0100000_43;
import Y.AUListenerS226S0100000_43;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.utils.FixedForAppBarLayoutManager;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class PkRandomMatchDialogV2 extends LinkCommonDialogFragment implements InterfaceC210188176x, AppBarLayout.OnOffsetChangedListener {
    public static final C210152175n Companion = new Object() { // from class: X.175n
    };
    public static final String avatarUrl;
    public ValueAnimator dialogHeightAnimator;
    public long leftTime;
    public C849740XEz mAdapter;
    public List<Object> mBinderDataList;
    public DataCenter mDataCenter;
    public PkAutoMatchDataContext mPkAutoMatchDataContext;
    public TextView mQuit;
    public PkItemExposeRecyclerView mRecyclerView;
    public TextView mTitle;
    public View rootView;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable disposables = new CompositeDisposable();
    public boolean showCommon = true;
    public final Observer<Long> leftTimeObserver = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 54);

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_link_match_panel";
    }

    @Override // X.InterfaceC210188176x
    public boolean isRequesting(IRoom iRoom) {
        return false;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    public final PkAutoMatchDataContext getMPkAutoMatchDataContext() {
        return this.mPkAutoMatchDataContext;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final String getActivityName() {
        String str;
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext == null || (str = pkAutoMatchDataContext.x) == null) {
            return "";
        }
        return str;
    }

    private final InterfaceC20984416xL getAutoMatchInfo() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null) {
            return pkAutoMatchDataContext.f6126t;
        }
        return null;
    }

    private final boolean getEnableRank() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext == null || pkAutoMatchDataContext.K != 13) {
            return false;
        }
        return true;
    }

    private final InterfaceC20984116xI getLinkAutoMatchModel() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null) {
            return pkAutoMatchDataContext.u;
        }
        return null;
    }

    private final boolean isCohostMatch() {
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext == null || pkAutoMatchDataContext.K != 12) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getWaitedTime() {
        MutableLiveData mutableLiveData;
        Long l;
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null && (mutableLiveData = pkAutoMatchDataContext.B) != null && (l = (Long) mutableLiveData.getValue()) != null) {
            return (int) l.longValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.175n] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/pk_random_guest_avatar.webp");
        avatarUrl = StringBuilderCache.release(sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        MutableLiveData mutableLiveData;
        super.onDetach();
        CompositeDisposable compositeDisposable = this.disposables;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ValueAnimator valueAnimator = this.dialogHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null && (mutableLiveData = pkAutoMatchDataContext.D) != null) {
            mutableLiveData.removeObserver(this.leftTimeObserver);
        }
    }

    private final void updateSpeedUpStatus() {
        long inviteLimitSec;
        InterfaceC20984616xN config;
        updateTitleText();
        if (getEnableRank()) {
            ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac1));
            return;
        }
        long j = this.leftTime;
        InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
        if (autoMatchInfo != null && (config = autoMatchInfo.getConfig()) != null) {
            inviteLimitSec = config.getInviteLimitSec();
        } else {
            inviteLimitSec = 10;
        }
        if (j < inviteLimitSec && this.leftTime > 0) {
            if (isCohostMatch()) {
                ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aab7));
                return;
            } else {
                ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac0));
                return;
            }
        }
        ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aab9));
    }

    private final void updateTitleText() {
        if (getEnableRank()) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.title);
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac2));
                return;
            }
            return;
        }
        if (this.leftTime <= 0) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac6));
                return;
            }
            return;
        }
        if (isCohostMatch()) {
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.title);
            if (textView3 == null) {
                return;
            }
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a72f));
            return;
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.title);
        if (textView4 == null) {
            return;
        }
        textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        C849740XEz c849740XEz;
        updateTitleText();
        ((AppBarLayout) _$_findCachedViewById(R.id.a06)).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = this.mRecyclerView;
        TextView textView = null;
        Object[] objArr = 0;
        if (pkItemExposeRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            pkItemExposeRecyclerView = null;
        }
        pkItemExposeRecyclerView.setInviteIconPanelType("random_trans_invite");
        PkItemExposeRecyclerView pkItemExposeRecyclerView2 = this.mRecyclerView;
        if (pkItemExposeRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            pkItemExposeRecyclerView2 = null;
        }
        pkItemExposeRecyclerView2.setLayoutManager(new FixedForAppBarLayoutManager(getContext()));
        C849740XEz c849740XEz2 = new C849740XEz();
        this.mAdapter = c849740XEz2;
        c849740XEz2.LLLLJI(C1366750lYs.class, new C0XF0<C1366750lYs, C1366740lYr>() { // from class: X.0lYq
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc6, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1366740lYr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1366750lYs c1366750lYs) {
                C1366740lYr holder = (C1366740lYr) viewHolder;
                C1366750lYs item = c1366750lYs;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setText(item.LIZ);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06201a));
            }
        });
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (c849740XEz = this.mAdapter) != null) {
            c849740XEz.LLLLJI(C210148175j.class, new C176X(objArr == true ? 1 : 0, this, dataCenter, getEnableRank(), 24));
        }
        C849740XEz c849740XEz3 = this.mAdapter;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(C210150175l.class, new C210234178r());
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.mRecyclerView;
        if (pkItemExposeRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            pkItemExposeRecyclerView3 = null;
        }
        pkItemExposeRecyclerView3.setAdapter(this.mAdapter);
        TextView textView2 = this.mQuit;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQuit");
        } else {
            textView = textView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS80S0100000_43(this, 39));
        Context context = getContext();
        if (context != null) {
            ((TextView) _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3)).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/clarity_mono_bold.otf"));
            ((TextView) _$_findCachedViewById(R.id._3gp_res_0x7f0abf65)).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/clarity_mono_bold.otf"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logDialogShow() {
        /*
            r9 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            long r5 = r9.leftTime
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L8b
            X.16xL r0 = r9.getAutoMatchInfo()
            if (r0 == 0) goto L88
            X.16xN r0 = r0.getConfig()
            if (r0 == 0) goto L88
            long r3 = r0.getInviteLimitSec()
        L1d:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L8b
            r0 = 0
        L22:
            java.lang.String r1 = "speedup_status"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.put(r1, r0)
            java.lang.String r1 = "match_type"
            java.lang.String r0 = "single"
            r2.put(r1, r0)
            X.16xL r0 = r9.getAutoMatchInfo()
            if (r0 == 0) goto L42
            X.16xN r0 = r0.getConfig()
            if (r0 == 0) goto L42
            long r7 = r0.getPkAutoMatchIndex()
        L42:
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "pk_automatch_type"
            r2.put(r0, r1)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto L8d
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_match_banner_show"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L88:
            r3 = 10
            goto L1d
        L8b:
            r0 = 1
            goto L22
        L8d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2.logDialogShow():void");
    }

    private final void updateAndObserverInviting() {
        int i;
        Disposable disposableSubscribe;
        NextLiveData<C210148175j> nextLiveData;
        NextLiveData<C210148175j> nextLiveData2;
        NextLiveData<C210148175j> nextLiveData3;
        C210148175j value = null;
        PkItemExposeRecyclerView pkItemExposeRecyclerView = null;
        value = null;
        if (isCohostMatch()) {
            PkItemExposeRecyclerView pkItemExposeRecyclerView2 = this.mRecyclerView;
            if (pkItemExposeRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                pkItemExposeRecyclerView = pkItemExposeRecyclerView2;
            }
            pkItemExposeRecyclerView.setVisibility(8);
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.d46), UtilityKotlinExtentionsKt.LJIIJ(123));
            return;
        }
        LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.d46), UtilityKotlinExtentionsKt.LJIIJ(420));
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.mRecyclerView;
        if (pkItemExposeRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            pkItemExposeRecyclerView3 = null;
        }
        pkItemExposeRecyclerView3.setVisibility(0);
        if (getEnableRank()) {
            i = 6;
        } else {
            i = 2;
        }
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null && (nextLiveData2 = pkAutoMatchDataContext.s) != null && nextLiveData2.getValue() != null) {
            PkAutoMatchDataContext pkAutoMatchDataContext2 = this.mPkAutoMatchDataContext;
            if (pkAutoMatchDataContext2 != null && (nextLiveData3 = pkAutoMatchDataContext2.s) != null) {
                value = nextLiveData3.getValue();
            }
            updateListByInvitingUser(value, true);
        } else {
            Observable observableLJJJJJ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJJJJ(i, 0, true, 0, getActivityName(), IRivalRankRecommendResponse.LoadType.All.ordinal());
            if (observableLJJJJJ != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJJJJJ.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 146), 307), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(73), 310))) != null) {
                    this.disposables.add(disposableSubscribe);
                }
            }
        }
        PkAutoMatchDataContext pkAutoMatchDataContext3 = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext3 != null && (nextLiveData = pkAutoMatchDataContext3.s) != null) {
            nextLiveData.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 53));
        }
    }

    public static final Unit updateAndObserverInviting$lambda$12(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    public final void setMPkAutoMatchDataContext(PkAutoMatchDataContext pkAutoMatchDataContext) {
        this.mPkAutoMatchDataContext = pkAutoMatchDataContext;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public static final void updateAndObserverInviting$lambda$16$lambda$15(PkRandomMatchDialogV2 pkRandomMatchDialogV2) {
        pkRandomMatchDialogV2.updateHeightAnim(C1621630sBy.LIZJ(484.0f));
    }

    @Override // X.InterfaceC210188176x
    public void onCancel(IRoom iRoom) {
        PkAutoMatchDataContext pkAutoMatchDataContext;
        if (iRoom != null && (pkAutoMatchDataContext = this.mPkAutoMatchDataContext) != null) {
            pkAutoMatchDataContext.Zk1(null);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.175k
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final String formatDuration(long j) {
        long j2 = 60;
        String str = String.format(Locale.CHINA, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf(j % j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void onFetchSuccess(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        if (iRivalRankRecommendResponse != null) {
            List<?> listUpdateAdapterItemList = updateAdapterItemList(iRivalRankRecommendResponse);
            this.mBinderDataList = listUpdateAdapterItemList;
            if (listUpdateAdapterItemList != null) {
                PkItemExposeRecyclerView pkItemExposeRecyclerView = this.mRecyclerView;
                if (pkItemExposeRecyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    pkItemExposeRecyclerView = null;
                }
                pkItemExposeRecyclerView.LJIJJLI();
                C849740XEz c849740XEz = this.mAdapter;
                if (c849740XEz != null) {
                    c849740XEz.setItems(listUpdateAdapterItemList);
                }
            }
            C849740XEz c849740XEz2 = this.mAdapter;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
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

    private final void updateHeightAnim(int i) {
        ValueAnimator duration;
        ValueAnimator valueAnimator = this.dialogHeightAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        float f = 484.0f;
        if (i == C1621630sBy.LIZJ(484.0f)) {
            f = 300.0f;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C1621630sBy.LIZJ(f), i);
        this.dialogHeightAnimator = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS226S0100000_43(this, 8));
        }
        ValueAnimator valueAnimator2 = this.dialogHeightAnimator;
        if (valueAnimator2 != null && (duration = valueAnimator2.setDuration(80L)) != null) {
            duration.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logClickAction(java.lang.String r10) {
        /*
            r9 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            long r5 = r9.leftTime
            r7 = 0
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L89
            X.16xL r0 = r9.getAutoMatchInfo()
            if (r0 == 0) goto L86
            X.16xN r0 = r0.getConfig()
            if (r0 == 0) goto L86
            long r3 = r0.getInviteLimitSec()
        L1d:
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L89
            r0 = 0
        L22:
            java.lang.String r1 = "speedup_status"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.put(r1, r0)
            X.16xL r0 = r9.getAutoMatchInfo()
            if (r0 == 0) goto L3b
            X.16xN r0 = r0.getConfig()
            if (r0 == 0) goto L3b
            long r7 = r0.getPkAutoMatchIndex()
        L3b:
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "pk_automatch_type"
            r2.put(r0, r1)
            java.lang.String r0 = "action"
            r2.put(r0, r10)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto L8b
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_match_banner_click"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L86:
            r3 = 10
            goto L1d
        L89:
            r0 = 1
            goto L22
        L8b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2.logClickAction(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<java.lang.Object> updateAdapterItemList(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse r11) {
        /*
            r10 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab r0 = r11.getTabRivals()
            r9 = 0
            if (r0 == 0) goto La7
            java.util.Map r2 = r0.getGroupRivals()
            if (r2 == 0) goto La7
            com.bytedance.android.livesdk.link.model.IGroupRivals$GroupType r0 = com.bytedance.android.livesdk.link.model.IGroupRivals.GroupType.GroupRivalsFeedAutoMatchSelfIn
            int r0 = r0.ordinal()
            long r0 = (long) r0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r4 = r2.get(r0)
            com.bytedance.android.livesdk.link.model.IGroupRivals r4 = (com.bytedance.android.livesdk.link.model.IGroupRivals) r4
        L23:
            r8 = 1
            r7 = 0
            java.lang.String r5 = ""
            if (r4 == 0) goto La4
            java.util.List r3 = r4.getRivals()
            java.lang.String r2 = r4.getGroupName()
            r1 = 2131860576(0x7f119c60, float:1.9355E38)
            if (r2 != 0) goto L3c
            java.lang.String r2 = X.C1621630sBy.LJJIII(r1)
            if (r2 == 0) goto L42
        L3c:
            int r0 = r2.length()
            if (r0 != 0) goto L46
        L42:
            java.lang.String r2 = X.C1621630sBy.LJJIII(r1)
        L46:
            java.lang.String r4 = r4.getImprId()
            if (r4 != 0) goto L4d
        L4c:
            r4 = r5
        L4d:
            X.0lYs r0 = new X.0lYs
            r0.<init>()
            r0.LIZ = r2
            r6.add(r0)
            if (r3 == 0) goto Laa
            java.util.Iterator r3 = r3.iterator()
        L5d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r2 = r3.next()
            com.bytedance.android.livesdk.link.model.IBattleRival r2 = (com.bytedance.android.livesdk.link.model.IBattleRival) r2
            X.175j r1 = new X.175j
            r1.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r2.getRoom()
            r1.LIZIZ = r0
            int r0 = r2.getServerInviteType()
            r1.LJ = r0
            com.bytedance.android.livesdk.link.model.IRivalExtraInfo r0 = r2.getRivalExtraInfo()
            r1.LJFF = r0
            java.util.List r0 = r2.getBattleRivalTagList()
            r1.LJI = r0
            r1.LIZ = r2
            r1.LJIIIIZZ = r8
            r1.LJIIIZ = r5
            r1.LJIIJ = r9
            r0 = 2
            r1.LJIIL = r0
            r11.getSkinType()
            r1.LJII = r4
            r1.LJIILLIIL = r7
            com.bytedance.android.livesdk.link.model.IBattleRivalRankSeasonInfo r0 = r2.getRankSeasonInfo()
            r1.LJIIZILJ = r0
            r6.add(r1)
            int r7 = r7 + 1
            goto L5d
        La4:
            r3 = r9
            r2 = r9
            goto L4c
        La7:
            r4 = r9
            goto L23
        Laa:
            X.175l r1 = new X.175l
            r1.<init>()
            r0 = 2131864255(0x7f11aabf, float:1.9362462E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.LIZ = r0
            r6.add(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2.updateAdapterItemList(com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse):java.util.List");
    }

    public final void updateLeftTime(long j) {
        IImageModel avatarThumb;
        this.leftTime = j;
        String duration = formatDuration(j);
        ((TextView) _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3)).setText(duration);
        ((TextView) _$_findCachedViewById(R.id._3gp_res_0x7f0abf65)).setText(duration);
        if (this.leftTime == 0) {
            _$_findCachedViewById(R.id._3gp_res_0x7f0abf65).setVisibility(8);
            _$_findCachedViewById(R.id._3ko_res_0x7f0ac00b).setVisibility(8);
            _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3).setVisibility(8);
            _$_findCachedViewById(R.id._3kt_res_0x7f0ac010).setVisibility(0);
        }
        updateSpeedUpStatus();
        if (j <= 0) {
            if (!this.showCommon) {
                return;
            }
            this.showCommon = false;
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.vcx);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.vcn);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
            C05FN.LIZ((SimpleDraweeView) _$_findCachedViewById(R.id.vcr), avatarUrl);
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.vcj);
            if (currentUser != null) {
                avatarThumb = currentUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImageUtil.LJIIL(imageView, avatarThumb);
            return;
        }
        if (this.showCommon) {
            return;
        }
        this.showCommon = true;
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.vcx);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.vcn);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(0);
        }
    }

    public static final void leftTimeObserver$lambda$1(PkRandomMatchDialogV2 pkRandomMatchDialogV2, Long l) {
        if (l != null) {
            pkRandomMatchDialogV2.updateLeftTime(l.longValue());
        }
    }

    public static final Unit updateAndObserverInviting$lambda$10(PkRandomMatchDialogV2 pkRandomMatchDialogV2, ExtraResponse extraResponse) {
        IRivalRankRecommendResponse iRivalRankRecommendResponse;
        if (extraResponse != null) {
            iRivalRankRecommendResponse = (IRivalRankRecommendResponse) extraResponse.LIZJ;
        } else {
            iRivalRankRecommendResponse = null;
        }
        pkRandomMatchDialogV2.onFetchSuccess(iRivalRankRecommendResponse);
        return Unit.INSTANCE;
    }

    public static final void updateHeightAnim$lambda$19(PkRandomMatchDialogV2 pkRandomMatchDialogV2, ValueAnimator animation) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = pkRandomMatchDialogV2.rootView;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            Object animatedValue = animation.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
        }
        View view2 = pkRandomMatchDialogV2.rootView;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    public static final void updateListByInvitingUser$lambda$17(boolean z, PkRandomMatchDialogV2 pkRandomMatchDialogV2) {
        ViewGroup.LayoutParams layoutParams;
        if (z) {
            View view = pkRandomMatchDialogV2.rootView;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height = C1621630sBy.LIZJ(300.0f);
            }
            View view2 = pkRandomMatchDialogV2.rootView;
            if (view2 != null) {
                view2.requestLayout();
                return;
            }
            return;
        }
        pkRandomMatchDialogV2.updateHeightAnim(C1621630sBy.LIZJ(300.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        long jLongValue;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Long l;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        PkAutoMatchDataContext pkAutoMatchDataContext = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext != null && (mutableLiveData2 = pkAutoMatchDataContext.D) != null && (l = (Long) mutableLiveData2.getValue()) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        updateLeftTime(jLongValue);
        updateAndObserverInviting();
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext2 != null && (mutableLiveData = pkAutoMatchDataContext2.D) != null) {
            mutableLiveData.observeForever(this.leftTimeObserver);
        }
        logDialogShow();
    }

    public static final void updateAndObserverInviting$lambda$16(PkRandomMatchDialogV2 pkRandomMatchDialogV2, C210148175j c210148175j) {
        List<?> list;
        if (c210148175j == null) {
            PkAutoMatchDataContext pkAutoMatchDataContext = pkRandomMatchDialogV2.mPkAutoMatchDataContext;
            PkItemExposeRecyclerView pkItemExposeRecyclerView = null;
            if (pkAutoMatchDataContext != null && (list = pkAutoMatchDataContext.r) != null) {
                pkRandomMatchDialogV2.mBinderDataList = list;
                C849740XEz c849740XEz = pkRandomMatchDialogV2.mAdapter;
                if (c849740XEz != null) {
                    c849740XEz.setItems(list);
                }
                View view = pkRandomMatchDialogV2.rootView;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new ARunnableS379S0100000_43(pkRandomMatchDialogV2, 11));
                }
                C849740XEz c849740XEz2 = pkRandomMatchDialogV2.mAdapter;
                if (c849740XEz2 != null) {
                    c849740XEz2.notifyDataSetChanged();
                }
            }
            PkItemExposeRecyclerView pkItemExposeRecyclerView2 = pkRandomMatchDialogV2.mRecyclerView;
            if (pkItemExposeRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                pkItemExposeRecyclerView = pkItemExposeRecyclerView2;
            }
            pkItemExposeRecyclerView.setLayoutManager(new FixedForAppBarLayoutManager(pkRandomMatchDialogV2.getContext()));
            return;
        }
        pkRandomMatchDialogV2.updateListByInvitingUser(c210148175j, false);
    }

    private final void updateListByInvitingUser(C210148175j c210148175j, final boolean z) {
        ArrayList arrayList = new ArrayList();
        C1366750lYs c1366750lYs = new C1366750lYs();
        c1366750lYs.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11aabe);
        arrayList.add(c1366750lYs);
        if (c210148175j != null) {
            arrayList.add(c210148175j);
        }
        C849740XEz c849740XEz = this.mAdapter;
        if (c849740XEz != null) {
            c849740XEz.setItems(arrayList);
        }
        View view = this.rootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.175m
                @Override // java.lang.Runnable
                public final void run() {
                    PkRandomMatchDialogV2.updateListByInvitingUser$lambda$17(z, this);
                }
            });
        }
        C849740XEz c849740XEz2 = this.mAdapter;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        ((AppBarLayout) _$_findCachedViewById(R.id.a06)).setExpanded(true);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = this.mRecyclerView;
        PkItemExposeRecyclerView pkItemExposeRecyclerView2 = null;
        if (pkItemExposeRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            pkItemExposeRecyclerView = null;
        }
        pkItemExposeRecyclerView.scrollToPosition(0);
        final Context context = getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2$updateListByInvitingUser$mLinearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        };
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.mRecyclerView;
        if (pkItemExposeRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            pkItemExposeRecyclerView2 = pkItemExposeRecyclerView3;
        }
        pkItemExposeRecyclerView2.setLayoutManager(linearLayoutManager);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        int totalScrollRange;
        boolean z;
        if (appBarLayout != null) {
            totalScrollRange = appBarLayout.getTotalScrollRange();
        } else {
            totalScrollRange = 0;
        }
        if (Math.abs(i / totalScrollRange) == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && !getEnableRank()) {
            if (this.leftTime == 0) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id._3gp_res_0x7f0abf65);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                TextView textView = (TextView) _$_findCachedViewById(R.id.title);
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac9));
                    return;
                }
                return;
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._3gp_res_0x7f0abf65);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
            if (textView2 == null) {
                return;
            }
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac5));
            return;
        }
        updateTitleText();
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._3gp_res_0x7f0abf65);
        if (view_$_findCachedViewById3 == null) {
            return;
        }
        view_$_findCachedViewById3.setVisibility(8);
    }

    public static final void initView$lambda$26(PkRandomMatchDialogV2 pkRandomMatchDialogV2, View view) {
        IBattleAttachedInfo iBattleAttachedInfo;
        C20982116wy c20982116wy;
        C20954716sY c20954716sY;
        String str;
        C20982116wy c20982116wyLIZIZ;
        HashMap map = new HashMap();
        InterfaceC20984116xI linkAutoMatchModel = pkRandomMatchDialogV2.getLinkAutoMatchModel();
        if (linkAutoMatchModel != null) {
            map.put("wait_time_left", String.valueOf(linkAutoMatchModel.getExpectTime() - pkRandomMatchDialogV2.getWaitedTime()));
            map.put("total_wait_time", String.valueOf(pkRandomMatchDialogV2.getWaitedTime()));
            map.put("system_assign_wait_time", String.valueOf(linkAutoMatchModel.getExpectTime()));
        }
        map.put("source", "pk_banner");
        map.put("anchor_connect_status", "0");
        map.put("room_status", "live");
        map.put("is_reinvite", "0");
        map.put("click_from", "wait_banner");
        map.put("pk_description", "routine");
        String str2 = "";
        map.put("pk_activity_type", "");
        InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
        if (interfaceC20946916rILJJIL != null && (c20982116wyLIZIZ = interfaceC20946916rILJJIL.LIZIZ()) != null) {
            c20982116wyLIZIZ.LIZ(map);
        }
        if (pkRandomMatchDialogV2.isCohostMatch()) {
            map.put("match_type", "game_matching");
            map.put("connection_type", "game_matching");
            PkAutoMatchDataContext pkAutoMatchDataContext = pkRandomMatchDialogV2.mPkAutoMatchDataContext;
            if (pkAutoMatchDataContext != null && (str = pkAutoMatchDataContext.L) != null) {
                str2 = str;
            }
            map.put("open_game_app_id", str2);
        } else {
            map.put("match_type", "single");
        }
        PkAutoMatchDataContext pkAutoMatchDataContext2 = pkRandomMatchDialogV2.mPkAutoMatchDataContext;
        if (pkAutoMatchDataContext2 != null && (c20982116wy = pkAutoMatchDataContext2.p) != null && (c20954716sY = c20982116wy.LIZLLL) != null) {
            iBattleAttachedInfo = c20954716sY.LIZ;
        } else {
            iBattleAttachedInfo = null;
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(map);
        C20948816rb.LJI(c1148680ft9, iBattleAttachedInfo);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        new C20935816pV(c210257179oQR).LIZIZ(300);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            InterfaceC20946916rI interfaceC20946916rILJJIL2 = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL2 != null) {
                interfaceC20946916rILJJIL2.LJIIIIZZ(AutoMatchSource.Manual);
            }
            pkRandomMatchDialogV2.dismiss();
            pkRandomMatchDialogV2.logClickAction("cancel");
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a61, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.mTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.va0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.mQuit = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.mRecyclerView = (PkItemExposeRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        return this.rootView;
    }

    @Override // X.InterfaceC210188176x
    public /* bridge */ /* synthetic */ void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List list, int i3, int i4, String str, HashMap map, Boolean bool) {
        onInvite(iRoom, i, iRivalExtraInfo, i2, iBattleRival, (List<IBattleRivalTag>) list, i3, i4, str, (HashMap<String, String>) map, bool.booleanValue());
    }

    public void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List<IBattleRivalTag> list, int i3, int i4, String str, HashMap<String, String> logMap, boolean z) {
        C173U c173uLJJJ;
        String strLIZ;
        C173U c173uLJJJ2;
        String strLIZ2;
        List<Object> list2;
        PkAutoMatchDataContext pkAutoMatchDataContext;
        IBattleConfigSetting iBattleConfigSetting;
        C20924116nc c20924116ncL2;
        IRivalExtraInfo rivalExtraInfo;
        String idString;
        String secUid;
        String battleAttachedInfo;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        C20939916qA c20939916qAR1;
        NextLiveData<C210148175j> nextLiveData;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (iRoom == null) {
            return;
        }
        logClickAction("invite_recommend");
        long j = this.leftTime;
        if (1 <= j && j < 11) {
            C21198317qk.LIZ(R.string.__res_0x7f11aabd, 0);
            C1148580fsz c1148580fsz = new C1148580fsz();
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_unable_invite_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.mPkAutoMatchDataContext;
        if ((pkAutoMatchDataContext2 == null || (nextLiveData = pkAutoMatchDataContext2.s) == null || nextLiveData.getValue() == null) && (c173uLJJJ = C20901916k2.LJJJ()) != null) {
            IBaseUser owner = iRoom.getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            if (c173uLJJJ.LIZJ(i, 0, strLIZ) && (c173uLJJJ2 = C20901916k2.LJJJ()) != null) {
                IBaseUser owner2 = iRoom.getOwner();
                if (owner2 != null) {
                    strLIZ2 = C1639270seQ.LIZ(owner2);
                } else {
                    strLIZ2 = null;
                }
                if (c173uLJJJ2.LIZ(i, strLIZ2) && (list2 = this.mBinderDataList) != null && (pkAutoMatchDataContext = this.mPkAutoMatchDataContext) != null) {
                    boolean enableRank = getEnableRank();
                    if (pkAutoMatchDataContext.r == null) {
                        pkAutoMatchDataContext.j = true;
                        pkAutoMatchDataContext.r = list2;
                        if (enableRank) {
                            iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                            iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.SeasonRank.getType());
                        } else {
                            iBattleConfigSetting = null;
                        }
                        IPKLinkBizDataService iPKLinkBizDataServiceGl1 = pkAutoMatchDataContext.gl1();
                        if (iPKLinkBizDataServiceGl1 != null) {
                            long id = iRoom.getId();
                            IBaseUser owner3 = iRoom.getOwner();
                            if (owner3 != null) {
                                idString = owner3.getIdString();
                            } else {
                                idString = null;
                            }
                            IBaseUser owner4 = iRoom.getOwner();
                            if (owner4 != null) {
                                secUid = owner4.getSecUid();
                            } else {
                                secUid = null;
                            }
                            if (iBattleRival != null) {
                                battleAttachedInfo = iBattleRival.getBattleAttachedInfo();
                            } else {
                                battleAttachedInfo = null;
                            }
                            InterfaceC20901816k1 interfaceC20901816k1 = pkAutoMatchDataContext.d;
                            if (interfaceC20901816k1 != null && (c20939916qAR1 = interfaceC20901816k1.R1()) != null) {
                                iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qAR1, C20932316ow.LIZJ, null, str, null, null, null, 120);
                            } else {
                                iClientAttachedInfoLIZIZ = null;
                            }
                            iPKLinkBizDataServiceGl1.mK(iRoom, id, idString, secUid, 0, i, new C20940916qK(null, null, 0, null, 0, iBattleConfigSetting, battleAttachedInfo, 0, 0L, iClientAttachedInfoLIZIZ, null, null, 6975));
                        }
                        InterfaceC20901816k1 interfaceC20901816k12 = pkAutoMatchDataContext.d;
                        if (interfaceC20901816k12 != null && (c20924116ncL2 = interfaceC20901816k12.L2()) != null) {
                            if (iBattleRival != null) {
                                rivalExtraInfo = iBattleRival.getRivalExtraInfo();
                            } else {
                                rivalExtraInfo = null;
                            }
                            c20924116ncL2.LIZLLL(iRoom, i2, null, rivalExtraInfo, null, 0, 0L, null);
                        }
                    }
                }
            }
        }
    }
}
