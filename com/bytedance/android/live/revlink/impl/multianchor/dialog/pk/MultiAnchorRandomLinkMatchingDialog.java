package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.AbstractC20964916uC;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C20867316eS;
import X.C20871516f8;
import X.C20881916go;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903916kM;
import X.C20936016pX;
import X.C20948816rb;
import X.C20964716uA;
import X.C20965216uF;
import X.C20965316uG;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC20867216eR;
import X.InterfaceC20938116ps;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorRandomLinkMatchingDialog extends LinkCommonDialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public CompositeDisposable disposables = new CompositeDisposable();
    public long leftTime;

    private final C20881916go getMatchContext() {
        return C20901916k2.LJJIJIIJI();
    }

    private final InterfaceC20964616u9 getMatchService() {
        return C20901916k2.LJJIJIL();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        CompositeDisposable compositeDisposable = this.disposables;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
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

    private final void sendMatchCancelLog() {
        String str;
        String strLIZ;
        InterfaceC1702406ep<InterfaceC20964616u9> interfaceC1702406epGl1;
        InterfaceC20964616u9 value;
        Map<String, String> logMap;
        HashMap map = new HashMap();
        map.put("live_type", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getLiveTypeForLog());
        if (getMatchStatus().LIZIZ == 9) {
            str = "single_link";
        } else {
            str = "triple_link";
        }
        map.put("match_type", str);
        map.put("speedup_status", "0");
        map.put("speedup_time", "0");
        map.put("source", "link_banner");
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String strLJIIZILJ = "";
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI2.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        if (getMatchStatus() instanceof C20965316uG) {
            map.put("room_status", "nlink_waiting");
        }
        InterfaceC20964616u9 matchService = getMatchService();
        if (matchService != null) {
            long jQd = matchService.Qd();
            if (jQd > 0) {
                map.put("match_time", String.valueOf(C20867316eS.LIZ(jQd) / 1000));
            }
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
        if (c20881916goLJJIJIIJI != null && (interfaceC1702406epGl1 = c20881916goLJJIJIIJI.gl1()) != null && (value = interfaceC1702406epGl1.getValue()) != null && (logMap = value.getLogMap()) != null) {
            c1148680ft9.LIZIZ(logMap);
        }
        C20948816rb.LJFF(c1148680ft9, C20901916k2.LJJIJIIJI());
        c1148680ft9.LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_match_cancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void updateTitle() {
        boolean z;
        boolean z2;
        AbstractC20964916uC matchStatus = getMatchStatus();
        if (matchStatus != null && matchStatus.LIZIZ == 9) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a72f));
            return;
        }
        AbstractC20964916uC matchStatus2 = getMatchStatus();
        if (matchStatus2 != null && matchStatus2.LIZIZ == 10) {
            z2 = true;
        } else {
            z2 = false;
        }
        Long lValueOf = null;
        if (z2) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a72d);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            Object[] objArr = new Object[1];
            InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
            if (autoMatchInfo != null) {
                lValueOf = Long.valueOf(autoMatchInfo.getWaitSec());
            }
            objArr[0] = lValueOf;
            String str = String.format(strLJJIII, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 4, 6, 17);
            ((TextView) _$_findCachedViewById(R.id.title)).setText(spannableStringBuilder);
            return;
        }
        AbstractC20964916uC matchStatus3 = getMatchStatus();
        if (matchStatus3 != null && matchStatus3.LIZIZ == 11) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a72e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            Object[] objArr2 = new Object[1];
            InterfaceC20984416xL autoMatchInfo2 = getAutoMatchInfo();
            if (autoMatchInfo2 != null) {
                lValueOf = Long.valueOf(autoMatchInfo2.getWaitSec());
            }
            objArr2[0] = lValueOf;
            String str2 = String.format(strLJJIII2, Arrays.copyOf(objArr2, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")), 4, 6, 17);
            ((TextView) _$_findCachedViewById(R.id.title)).setText(spannableStringBuilder2);
            return;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a72d));
        sb.append(':');
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        return dialogOnCreateDialog;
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

    private final void updateLeftTime(long j) {
        long waitSec;
        this.leftTime = j;
        long j2 = 60;
        String str = String.format(Locale.CHINA, "%01d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j / j2), Long.valueOf(this.leftTime % j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ((TextView) _$_findCachedViewById(R.id._3kq_res_0x7f0ac00d)).setText(str);
        _$_findCachedViewById(R.id._3kq_res_0x7f0ac00d).setVisibility(0);
        long j3 = this.leftTime;
        InterfaceC20984416xL autoMatchInfo = getAutoMatchInfo();
        if (autoMatchInfo != null) {
            waitSec = autoMatchInfo.getWaitSec();
        } else {
            waitSec = 0;
        }
        if (j3 < waitSec && this.leftTime > 0) {
            ((TextView) _$_findCachedViewById(R.id.baq)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a72a));
            _$_findCachedViewById(R.id.psv).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id._3ko_res_0x7f0ac00b).setVisibility(4);
            ((TextView) _$_findCachedViewById(R.id._3kq_res_0x7f0ac00d)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aac9));
            ((TextView) _$_findCachedViewById(R.id.baq)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a72b));
            _$_findCachedViewById(R.id.psv).setVisibility(0);
        }
        if (this.leftTime <= 0 && getMatchStatus().LIZIZ == 9) {
            ((TextView) _$_findCachedViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a730));
        } else {
            updateTitle();
        }
        AbstractC20964916uC matchStatus = getMatchStatus();
        if (matchStatus != null && matchStatus.LIZIZ == 11) {
            ((TextView) _$_findCachedViewById(R.id.c2j)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a729));
        }
    }

    public static final Unit onViewCreated$lambda$2(MultiAnchorRandomLinkMatchingDialog multiAnchorRandomLinkMatchingDialog, Long l) {
        Intrinsics.checkNotNull(l);
        multiAnchorRandomLinkMatchingDialog.updateLeftTime(l.longValue());
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$0(MultiAnchorRandomLinkMatchingDialog multiAnchorRandomLinkMatchingDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        multiAnchorRandomLinkMatchingDialog.sendMatchCancelLog();
        InterfaceC20964616u9 matchService = multiAnchorRandomLinkMatchingDialog.getMatchService();
        if (matchService != null) {
            matchService.ld(0, "cancel_button click");
        }
        multiAnchorRandomLinkMatchingDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$5(MultiAnchorRandomLinkMatchingDialog multiAnchorRandomLinkMatchingDialog, AbstractC20964916uC abstractC20964916uC) {
        abstractC20964916uC.getClass();
        if ((abstractC20964916uC instanceof C20871516f8) || C20964716uA.LIZ(C20901916k2.LJJIJIL())) {
            multiAnchorRandomLinkMatchingDialog.dismiss();
        }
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c2j), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 182)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 68));
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtBl1 = matchContext.bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 183), 374))) != null) {
            this.disposables.add(disposableSubscribe2);
        }
        C20881916go matchContext2 = getMatchContext();
        if (matchContext2 != null && (interfaceC1162204ZtCl1 = matchContext2.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 185), 375))) != null) {
            this.disposables.add(disposableSubscribe);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a39, viewGroup, false);
    }
}
