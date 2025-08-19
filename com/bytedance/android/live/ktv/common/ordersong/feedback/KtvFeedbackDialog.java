package com.bytedance.android.live.ktv.common.ordersong.feedback;

import X.C05F3;
import X.C0PWM;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C649420PSn;
import X.C651350PZy;
import X.C668970Q5s;
import X.InterfaceC1591810rPs;
import X.InterfaceC651360PZz;
import X.InterfaceC654080PeN;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS153S0100000_15;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.utils.StringUtils;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackDialog;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.rank.model.IssueCategory;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class KtvFeedbackDialog extends BaseKtvDialogFragment {
    public static final C0PWM Companion = new Object() { // from class: X.0PWM
    };
    public boolean isKsong;
    public boolean isKtv;
    public boolean isOnlyFeedbackMode;
    public boolean isRealTimeChorus;
    public String itemSelect;
    public String itemSubSelect;
    public InterfaceC654080PeN listener;
    public int scene;
    public KtvMusicFeedbackViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String requestPage = "";
    public String thirdParty = "ksong";
    public String itemSubTagOtherEditContext = "";
    public boolean isHiddenFeedbackMode = ((Boolean) C668970Q5s.W1.getValue(null, C668970Q5s.LIZ[385])).booleanValue();

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KtvFeedbackDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39e7;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.viewModel;
        if (ktvMusicFeedbackViewModel != null) {
            ktvMusicFeedbackViewModel.LIZJ.clear();
        }
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void adjuestHideFeedInfo() {
        _$_findCachedViewById(R.id._1_h_res_0x7f0ab7cd).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1_h_res_0x7f0ab7cd), new ACListenerS40S0100000_2(this, 344));
    }

    private final boolean fromScenePanelOrLinkPanel() {
        if (!Intrinsics.areEqual(this.requestPage, "scene_panel") && !Intrinsics.areEqual(this.requestPage, "link_panel")) {
            return false;
        }
        return true;
    }

    private final void initData() {
        NextLiveData<Boolean> nextLiveData;
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = new KtvMusicFeedbackViewModel();
        this.viewModel = ktvMusicFeedbackViewModel;
        NextLiveData<List<IssueCategory>> nextLiveData2 = ktvMusicFeedbackViewModel.LIZLLL;
        if (nextLiveData2 != null) {
            nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 16));
        }
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel2 = this.viewModel;
        if (ktvMusicFeedbackViewModel2 != null) {
            ktvMusicFeedbackViewModel2.LIZIZ(this.scene, this.thirdParty);
        }
        KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel3 = this.viewModel;
        if (ktvMusicFeedbackViewModel3 != null && (nextLiveData = ktvMusicFeedbackViewModel3.LJ) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 17));
        }
    }

    public final void updateFeedBackAndFinishState() {
        TextView textView;
        String strLJJIII;
        if (this.isHiddenFeedbackMode && (textView = (TextView) _$_findCachedViewById(R.id.nz0)) != null) {
            if (!StringUtils.isEmpty(this.itemSelect) && (!StringUtils.isEmpty(this.itemSubSelect) || !StringUtils.isEmpty(this.itemSubTagOtherEditContext))) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e39);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e38);
            }
            textView.setText(strLJJIII);
        }
    }

    private final void adjustOnlyFeedbackMode() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.nz3);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e3b));
        }
        ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f119e44);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.nz1);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setAlpha(0.34f);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS40S0100000_2(this, 345));
        }
    }

    public final void trySubmitFeedback() {
        String string;
        String string2;
        if (!((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).getSelectedSet().isEmpty()) {
            String strSubstring = "";
            String strSubstring2 = "";
            for (String str : ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).getSelectedSet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring2);
                sb.append(str);
                sb.append(',');
                strSubstring2 = StringBuilderCache.release(sb);
            }
            if (StringsKt__StringsJVMKt.endsWith$default(strSubstring2, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            Editable text = ((EditText) _$_findCachedViewById(R.id.mi9)).getText();
            if (text != null && (string = text.toString()) != null && string.length() != 0) {
                Editable text2 = ((EditText) _$_findCachedViewById(R.id.mi9)).getText();
                if (text2 != null && (string2 = text2.toString()) != null) {
                    strSubstring = string2;
                }
            } else {
                for (String str2 : ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ilv)).getSelectedSet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strSubstring);
                    sb2.append(str2);
                    sb2.append(',');
                    strSubstring = StringBuilderCache.release(sb2);
                }
                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
            }
            if (this.isHiddenFeedbackMode && StringUtils.isEmpty(strSubstring)) {
                dismiss();
                return;
            }
            KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.viewModel;
            if (ktvMusicFeedbackViewModel != null) {
                ktvMusicFeedbackViewModel.LIZ(this.scene, "", this.thirdParty, "", "", strSubstring2, strSubstring);
                return;
            }
            return;
        }
        dismiss();
    }

    private final void initView() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (this.isKsong) {
            ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f119d64);
            ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f119d65);
        } else if (this.isRealTimeChorus) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && Intrinsics.areEqual(interfaceC1591810rPsLJIIJ.isAnchor(), Boolean.TRUE)) {
                if (fromScenePanelOrLinkPanel()) {
                    ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f11acbc);
                    ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f11acbe);
                } else {
                    ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f11acbd);
                    ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f11acbe);
                }
            } else {
                ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f11acb6);
                ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f11acb2);
            }
        } else if (this.isKtv) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ2 != null && Intrinsics.areEqual(interfaceC1591810rPsLJIIJ2.isAnchor(), Boolean.TRUE)) {
                if (fromScenePanelOrLinkPanel()) {
                    ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f119f21);
                    ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f119f30);
                } else {
                    ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f119f2f);
                    ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f119f30);
                }
            } else {
                ((TextView) _$_findCachedViewById(R.id.nz3)).setText(R.string.__res_0x7f119ec5);
                ((TextView) _$_findCachedViewById(R.id.nz4)).setText(R.string.__res_0x7f119e44);
            }
        }
        ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili)).setOnIssueSelectListener(new AnonymousClass1(this));
        ((KtvFeedbackComponentView) _$_findCachedViewById(R.id.ilv)).setOnIssueSelectListener(new AnonymousClass2(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nz0), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 90)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nzx), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 91)));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.nz0);
        ViewGroup.LayoutParams layoutParams3 = null;
        if (view_$_findCachedViewById != null) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.nz0);
            if (view_$_findCachedViewById2 != null && (layoutParams2 = view_$_findCachedViewById2.getLayoutParams()) != null) {
                if (C649420PSn.LIZLLL()) {
                    layoutParams2.width = (int) (layoutParams2.width / C649420PSn.LIZIZ());
                    layoutParams2.height = (int) (layoutParams2.height / C649420PSn.LIZIZ());
                }
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams2);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.nzx);
        if (view_$_findCachedViewById3 != null) {
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.nzx);
            if (view_$_findCachedViewById4 != null && (layoutParams = view_$_findCachedViewById4.getLayoutParams()) != null) {
                if (C649420PSn.LIZLLL()) {
                    layoutParams.width = (int) (layoutParams.width / C649420PSn.LIZIZ());
                    layoutParams.height = (int) (layoutParams.height / C649420PSn.LIZIZ());
                }
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dx7), new ACListenerS40S0100000_2(this, 346));
        ((TextView) _$_findCachedViewById(R.id.mi9)).addTextChangedListener(new TextWatcherAdapter() { // from class: X.0PeM
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string;
                if (charSequence != null && (string = charSequence.toString()) != null) {
                    KtvFeedbackDialog ktvFeedbackDialog = this.a;
                    ktvFeedbackDialog.itemSubTagOtherEditContext = string;
                    ktvFeedbackDialog.updateFeedBackAndFinishState();
                }
            }
        });
        if (this.isOnlyFeedbackMode) {
            adjustOnlyFeedbackMode();
        } else {
            if (!this.isHiddenFeedbackMode) {
                return;
            }
            adjuestHideFeedInfo();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(32);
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

    private final void initThemeStyle(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nz3);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nz4);
        int i = KtvOrderSongThemeManager.LIZ;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        KtvOrderSongThemeManager.LIZIZ(1, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (textView != null) {
            KtvOrderSongThemeManager.LIZLLL(10, textView);
        }
        if (textView2 != null) {
            KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LIZ, textView2);
        }
        KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LIZLLL, _$_findCachedViewById(R.id.mi9));
        ((TextView) _$_findCachedViewById(R.id.mi9)).setHintTextColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LIZJ));
        ((TextView) _$_findCachedViewById(R.id.mi9)).setTextColor(KtvOrderSongThemeManager.LIZ(10));
    }

    public final void updateTagUI(List<? extends IssueCategory> list) {
        if (list != null) {
            KtvFeedbackComponentView ktvFeedbackComponentView = (KtvFeedbackComponentView) _$_findCachedViewById(R.id.ili);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((IssueCategory) it.next()).getCategory());
            }
            ktvFeedbackComponentView.setData(arrayList);
            if (!this.isOnlyFeedbackMode && this.isHiddenFeedbackMode) {
                _$_findCachedViewById(R.id.gtj).setVisibility(8);
            } else {
                _$_findCachedViewById(R.id.gtj).setVisibility(0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
        boolean z = this.isKsong;
        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
        if (interfaceC651360PZz != null) {
            interfaceC651360PZz.LJIL(z);
        }
        initThemeStyle(view);
    }

    /* renamed from: com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackDialog$initView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<Boolean, String, Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(3, obj, KtvFeedbackDialog.class, "onItemSelected", "onItemSelected(ZLjava/lang/String;I)V", 0);
        }

        public final void invoke(boolean z, String p1, int i) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((KtvFeedbackDialog) this.receiver).onItemSelected(z, p1, i);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Integer num) {
            invoke(bool.booleanValue(), str, num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackDialog$initView$2, reason: invalid class name */
    /* loaded from: classes52.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<Boolean, String, Integer, Unit> {
        public AnonymousClass2(Object obj) {
            super(3, obj, KtvFeedbackDialog.class, "onSubItemSelected", "onSubItemSelected(ZLjava/lang/String;I)V", 0);
        }

        public final void invoke(boolean z, String p1, int i) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            ((KtvFeedbackDialog) this.receiver).onSubItemSelected(z, p1, i);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Integer num) {
            invoke(bool.booleanValue(), str, num.intValue());
            return Unit.INSTANCE;
        }
    }

    public final void onSubItemSelected(boolean z, String str, int i) {
        if (z) {
            this.itemSubSelect = str;
        } else {
            this.itemSubSelect = null;
        }
        updateFeedBackAndFinishState();
    }

    public final void onItemSelected(boolean z, String str, int i) {
        View view_$_findCachedViewById;
        float f;
        NextLiveData<List<IssueCategory>> nextLiveData;
        List<IssueCategory> value;
        IssueCategory issueCategory;
        if (z) {
            if (!Intrinsics.areEqual(str, this.itemSelect)) {
                this.itemSubSelect = null;
                this.itemSubTagOtherEditContext = "";
            }
            this.itemSelect = str;
        } else {
            this.itemSelect = null;
        }
        if (z) {
            KtvMusicFeedbackViewModel ktvMusicFeedbackViewModel = this.viewModel;
            if (ktvMusicFeedbackViewModel != null && (nextLiveData = ktvMusicFeedbackViewModel.LIZLLL) != null && (value = nextLiveData.getValue()) != null && (issueCategory = (IssueCategory) CollectionsKt___CollectionsKt.getOrNull(value, i)) != null) {
                List<String> issues = issueCategory.getIssues();
                if (issues != null && !issues.isEmpty()) {
                    _$_findCachedViewById(R.id.ilv).setVisibility(0);
                    _$_findCachedViewById(R.id.l8x).setVisibility(8);
                    KtvFeedbackComponentView ktvFeedbackComponentView = (KtvFeedbackComponentView) _$_findCachedViewById(R.id.ilv);
                    List<String> issues2 = issueCategory.getIssues();
                    Intrinsics.checkNotNull(issues2);
                    ktvFeedbackComponentView.setData(issues2);
                } else {
                    _$_findCachedViewById(R.id.ilv).setVisibility(8);
                    _$_findCachedViewById(R.id.l8x).setVisibility(0);
                }
            }
        } else {
            _$_findCachedViewById(R.id.ilv).setVisibility(8);
            _$_findCachedViewById(R.id.l8x).setVisibility(8);
        }
        if (this.isOnlyFeedbackMode && (view_$_findCachedViewById = _$_findCachedViewById(R.id._1d4_res_0x7f0ab264)) != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            view_$_findCachedViewById.setAlpha(f);
        }
        updateFeedBackAndFinishState();
    }
}
