package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.AbstractC20964916uC;
import X.C05F3;
import X.C05FN;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C14OD;
import X.C1621630sBy;
import X.C20871516f8;
import X.C20881916go;
import X.C20901916k2;
import X.C20936016pX;
import X.C20964516u8;
import X.C20965216uF;
import X.C20983016x7;
import X.C210155175q;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC20867216eR;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.PKListItemShadowView;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkMatchingDialog extends LinkCommonDialogFragment {
    public static final C210155175q Companion = new Object() { // from class: X.175q
    };
    public final String SPEED_UP_WEBP_URL;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable disposables;
    public long leftTime;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_link_match_panel";
    }

    private final C20881916go getMatchContext() {
        return C20901916k2.LJJIJIIJI();
    }

    private final InterfaceC20964616u9 getMatchService() {
        return C20901916k2.LJJIJIL();
    }

    private final boolean isSpeedUp() {
        return getMatchStatus().LIZJ;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void speedUp() {
        InterfaceC20964616u9 matchService = getMatchService();
        if (matchService != null) {
            matchService.K2();
        }
        updateSpeedUpStatus();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.disposables.dispose();
    }

    private final long getCountDownTime() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtBl1 = matchContext.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue().longValue();
        }
        return 0L;
    }

    private final AbstractC20964916uC getMatchStatus() {
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        AbstractC20964916uC value;
        C20881916go matchContext = getMatchContext();
        if (matchContext == null || (interfaceC1162204ZtCl1 = matchContext.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null) {
            return new C20871516f8();
        }
        return value;
    }

    public MultiAnchorTeamPkMatchingDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C14OD.LIZ;
        sb.append(C14OD.LIZ);
        sb.append("/obj/live-android/ttlive_pk_auto_match_speed_up.webp");
        this.SPEED_UP_WEBP_URL = StringBuilderCache.release(sb);
        this.disposables = new CompositeDisposable();
    }

    private final InterfaceC20984416xL getAutoMatchInfo() {
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyEl1;
        AbstractC20964916uC matchStatus = getMatchStatus();
        matchStatus.getClass();
        if (matchStatus instanceof C20965216uF) {
            C20881916go matchContext = getMatchContext();
            if (matchContext == null || (interfaceC1162704ZyEl1 = matchContext.el1()) == null) {
                return null;
            }
            return interfaceC1162704ZyEl1.getValue();
        }
        C20881916go matchContext2 = getMatchContext();
        if (matchContext2 == null || (interfaceC1162704ZyFl1 = matchContext2.fl1()) == null) {
            return null;
        }
        return interfaceC1162704ZyFl1.getValue();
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

    private final void handlePassiveMatching() {
        long jLIZ;
        AbstractC20964916uC matchStatus = getMatchStatus();
        matchStatus.getClass();
        if (matchStatus instanceof C20965216uF) {
            _$_findCachedViewById(R.id.psv).setVisibility(8);
            _$_findCachedViewById(R.id._2wb_res_0x7f0abb90).setVisibility(0);
            long j = this.leftTime;
            InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
            if (autoMatchInfo != null) {
                jLIZ = C20983016x7.LIZ(autoMatchInfo);
            } else {
                jLIZ = 10;
            }
            if (j < jLIZ && this.leftTime > 0) {
                ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac0));
            } else {
                ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a765));
            }
        }
    }

    private final void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.psv), new ACListenerS80S0100000_43(this, 69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c2j), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 184)));
        Context context = getContext();
        if (context != null) {
            ((TextView) _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3)).setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/clarity_mono_bold.otf"));
        }
    }

    private final void logDialogShow() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("match_type", "team_double");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_match_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void updateSpeedUpStatus() {
        long jLIZ;
        long j = this.leftTime;
        InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
        if (autoMatchInfo != null) {
            jLIZ = C20983016x7.LIZ(autoMatchInfo);
        } else {
            jLIZ = 10;
        }
        if (j < jLIZ && this.leftTime > 0) {
            if (isSpeedUp() && _$_findCachedViewById(R.id.nua).getVisibility() != 0) {
                ((ImageView) _$_findCachedViewById(R.id.nua)).setVisibility(0);
                C05FN.LIZ((SimpleDraweeView) _$_findCachedViewById(R.id.nua), this.SPEED_UP_WEBP_URL);
                ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac3));
            } else if (!isSpeedUp() && _$_findCachedViewById(R.id.nua).getVisibility() != 8) {
                ((ImageView) _$_findCachedViewById(R.id.nua)).setVisibility(8);
                ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a766));
            }
        } else if (isSpeedUp() && _$_findCachedViewById(R.id.psw).getVisibility() != 0) {
            _$_findCachedViewById(R.id.psv).setVisibility(8);
            _$_findCachedViewById(R.id.psw).setVisibility(0);
            _$_findCachedViewById(R.id._2wb_res_0x7f0abb90).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac3));
            ((ImageView) _$_findCachedViewById(R.id.nua)).setVisibility(0);
            C05FN.LIZ((SimpleDraweeView) _$_findCachedViewById(R.id.nua), this.SPEED_UP_WEBP_URL);
            PKListItemShadowView pKListItemShadowView = (PKListItemShadowView) _$_findCachedViewById(R.id.tj__res_0x7f0a80b7);
            pKListItemShadowView.a = -1;
            pKListItemShadowView.k = true;
            pKListItemShadowView.requestLayout();
            pKListItemShadowView.invalidate();
        } else if (!isSpeedUp() && _$_findCachedViewById(R.id.psv).getVisibility() != 0) {
            _$_findCachedViewById(R.id.psv).setVisibility(0);
            _$_findCachedViewById(R.id.psw).setVisibility(8);
            _$_findCachedViewById(R.id._2wb_res_0x7f0abb90).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a766));
            ((ImageView) _$_findCachedViewById(R.id.nua)).setVisibility(8);
        }
        handlePassiveMatching();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.175p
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

    public final void updateLeftTime(long j) {
        long jLIZ;
        LinearLayout.LayoutParams layoutParams;
        this.leftTime = j;
        ((TextView) _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3)).setText(formatDuration(j));
        long j2 = this.leftTime;
        InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
        if (autoMatchInfo != null) {
            jLIZ = C20983016x7.LIZ(autoMatchInfo);
        } else {
            jLIZ = 10;
        }
        if (j2 < jLIZ && this.leftTime > 0) {
            _$_findCachedViewById(R.id.psv).setVisibility(8);
            _$_findCachedViewById(R.id.psw).setVisibility(8);
            _$_findCachedViewById(R.id._2wb_res_0x7f0abb90).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id._2wb_res_0x7f0abb90)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac0));
            updateSpeedUpStatus();
        } else if (this.leftTime == 0) {
            _$_findCachedViewById(R.id._3ko_res_0x7f0ac00b).setVisibility(8);
            _$_findCachedViewById(R.id._2kj_res_0x7f0ab9b3).setVisibility(8);
            _$_findCachedViewById(R.id._3kq_res_0x7f0ac00d).setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.pst).getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.topMargin = C1621630sBy.LIZJ(17.0f);
            }
            updateSpeedUpStatus();
            if (!getMatchStatus().LIZJ) {
                ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a764));
            }
        }
        handlePassiveMatching();
    }

    public static final void initView$lambda$8(MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog, View view) {
        multiAnchorTeamPkMatchingDialog.speedUp();
        C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
        if (c20964516u8LJJIJIIJIL != null) {
            c20964516u8LJJIJIIJIL.LJIIIZ(6);
        }
    }

    public static final Unit onViewCreated$lambda$1(MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog, Long l) {
        Intrinsics.checkNotNull(l);
        multiAnchorTeamPkMatchingDialog.updateLeftTime(l.longValue());
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$4(MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog, AbstractC20964916uC abstractC20964916uC) {
        abstractC20964916uC.getClass();
        if (abstractC20964916uC instanceof C20871516f8) {
            multiAnchorTeamPkMatchingDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final Unit initView$lambda$9(MultiAnchorTeamPkMatchingDialog multiAnchorTeamPkMatchingDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
        if (c20964516u8LJJIJIIJIL != null) {
            c20964516u8LJJIJIIJIL.LIZIZ(6);
        }
        C20964516u8 c20964516u8LJJIJIIJIL2 = C20901916k2.LJJIJIIJIL();
        if (c20964516u8LJJIJIIJIL2 != null) {
            c20964516u8LJJIJIIJIL2.LIZ(6);
        }
        InterfaceC20964616u9 matchService = multiAnchorTeamPkMatchingDialog.getMatchService();
        if (matchService != null) {
            matchService.ld(0, "clickCancel");
        }
        multiAnchorTeamPkMatchingDialog.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        Observable<AbstractC20964916uC> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        Observable<Long> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        updateSpeedUpStatus();
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtBl1 = matchContext.bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 180), 371))) != null) {
            this.disposables.add(disposableSubscribe2);
        }
        C20881916go matchContext2 = getMatchContext();
        if (matchContext2 != null && (interfaceC1162204ZtCl1 = matchContext2.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 181), 373))) != null) {
            this.disposables.add(disposableSubscribe);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 67));
        updateLeftTime(getCountDownTime());
        logDialogShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a3a, viewGroup, false);
    }
}
