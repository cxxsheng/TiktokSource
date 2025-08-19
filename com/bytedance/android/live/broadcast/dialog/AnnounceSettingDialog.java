package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.AnonymousClass1890;
import X.C1408670meU;
import X.C1408850mem;
import X.C1414460mnp;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C189Z;
import X.C18A0;
import X.C18AC;
import X.C212782188r;
import X.C212783188s;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC212643183i;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;

/* loaded from: classes39.dex */
public final class AnnounceSettingDialog extends AnnounceBaseDialog {
    public static final C212782188r Companion = new C212782188r();
    public Long announcementId;
    public final int backIvVisible;
    public OpenAnnounceSettingConfig config;
    public ConstraintLayout deleteBtn;
    public AnonymousClass1890 dialogCallback;
    public EditText editContentView;
    public View expireLayout;
    public TextView expireTime;
    public boolean hasRenderAnnouncementAnim;
    public boolean hasShowMaxInputToast;
    public ImageView iconRedPackageInfo;
    public boolean isChosenDialogOpend;
    public boolean isFromFansGroupEdit;
    public boolean isNewAnnounce;
    public View layoutLiveTime;
    public View layoutRedPackage;
    public View layoutRepeatWeek;
    public View layoutShowSetting;
    public LiveDoubleColorBallAnimationView loadingView;
    public ImageView redPackageArrow;
    public TextView redPackageHint;
    public View redPackageRedDot;
    public View saveSubmitBtn;
    public View saveSubmitLayout;
    public Button submitBtn;
    public View tvSwitch;
    public TextView tvSwitchTip;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int CONTENT_MAX_LENGTH = 40;
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final boolean labelLayoutEnableVisible = true;

    @JvmStatic
    public static final void open(OpenAnnounceSettingConfig openAnnounceSettingConfig) {
        Companion.getClass();
        C212782188r.LIZ(openAnnounceSettingConfig);
    }

    public final Long getAnnouncementId() {
        return this.announcementId;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    public final OpenAnnounceSettingConfig getConfig() {
        return this.config;
    }

    public final ConstraintLayout getDeleteBtn() {
        return this.deleteBtn;
    }

    public final AnonymousClass1890 getDialogCallback() {
        return this.dialogCallback;
    }

    public final View getExpireLayout() {
        return this.expireLayout;
    }

    public final TextView getExpireTime() {
        return this.expireTime;
    }

    public final ImageView getIconRedPackageInfo() {
        return this.iconRedPackageInfo;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public boolean getLabelLayoutEnableVisible() {
        return this.labelLayoutEnableVisible;
    }

    public final View getLayoutLiveTime() {
        return this.layoutLiveTime;
    }

    public final View getLayoutRedPackage() {
        return this.layoutRedPackage;
    }

    public final View getLayoutRepeatWeek() {
        return this.layoutRepeatWeek;
    }

    public final View getLayoutShowSetting() {
        return this.layoutShowSetting;
    }

    public final LiveDoubleColorBallAnimationView getLoadingView() {
        return this.loadingView;
    }

    public final ImageView getRedPackageArrow() {
        return this.redPackageArrow;
    }

    public final TextView getRedPackageHint() {
        return this.redPackageHint;
    }

    public final View getRedPackageRedDot() {
        return this.redPackageRedDot;
    }

    public final View getSaveSubmitBtn() {
        return this.saveSubmitBtn;
    }

    public final View getSaveSubmitLayout() {
        return this.saveSubmitLayout;
    }

    public final Button getSubmitBtn() {
        return this.submitBtn;
    }

    public final View getTvSwitch() {
        return this.tvSwitch;
    }

    public final TextView getTvSwitchTip() {
        return this.tvSwitchTip;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    public final boolean isFromFansGroupEdit() {
        return this.isFromFansGroupEdit;
    }

    public final boolean isNewAnnounce() {
        return this.isNewAnnounce;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC212786188v announceVM = getAnnounceVM();
        if (announceVM != null) {
            announceVM.cl1();
        }
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        int i;
        if (this.isNewAnnounce) {
            i = R.string.__res_0x7f118e3d;
        } else {
            i = R.string.__res_0x7f118e4b;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final void openAnnounceChooseDialog() {
        C212783188s c212783188s = AnnounceChooseDialog.Companion;
        OpenAnnounceChooseConfig openAnnounceChooseConfig = new OpenAnnounceChooseConfig(getContext(), getEnterFromType(), this.dialogCallback, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT);
        c212783188s.getClass();
        C212783188s.LIZ(openAnnounceChooseConfig);
    }

    private final void renderConfig() {
        OpenAnnounceSettingConfig openAnnounceSettingConfig;
        Map<String, String> map;
        String str;
        if (!C1414460mnp.LIZIZ() || ((openAnnounceSettingConfig = this.config) != null && (map = openAnnounceSettingConfig.LJJ) != null && (str = map.get("hide_lucky_money_item")) != null && Boolean.parseBoolean(str))) {
            this.layoutRedPackage = null;
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void initViewModel() {
        createViewModel();
        observeViewModel();
        if (getAnnounceVM() instanceof AnnounceSettingViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel");
            ((AnnounceSettingViewModel) announceVM).rl1(this.isNewAnnounce, this.announcementId, getEnterFromType());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        Editable text;
        if (getAnnounceVM() instanceof AnnounceSettingViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel");
            EditText editText = this.editContentView;
            if (editText != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            announceVM.el1(new C18A0(String.valueOf(text)));
            return true;
        }
        return super.onBackPressed();
    }

    private final void initContentEdit() {
        InputFilter[] inputFilterArr;
        InputFilter inputFilter = new InputFilter() { // from class: X.189X
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                AnnounceSettingDialog announceSettingDialog = this.a;
                if (i3 == announceSettingDialog.CONTENT_MAX_LENGTH) {
                    if (!announceSettingDialog.hasShowMaxInputToast) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("最多输入");
                        sb.append(this.a.CONTENT_MAX_LENGTH);
                        sb.append("个字符");
                        ToastUtil.centerToast(StringBuilderCache.release(sb));
                    }
                    this.a.hasShowMaxInputToast = true;
                }
                if (charSequence != null) {
                    return new Regex("\n").replace(charSequence, "");
                }
                return null;
            }
        };
        EditText editText = this.editContentView;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcherAdapter() { // from class: X.189c
                @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    ALogger.i("addTextChangedListener11", "afterTextChanged");
                    AbstractC212786188v announceVM = this.a.getAnnounceVM();
                    if (announceVM != null) {
                        announceVM.el1(new C212804189n(editable));
                    }
                }
            });
        }
        EditText editText2 = this.editContentView;
        if (editText2 != null) {
            if (C1408850mem.LIZ.getValue().booleanValue()) {
                inputFilterArr = new C189Z[]{new C189Z(this.CONTENT_MAX_LENGTH, new C18AC() { // from class: X.189b
                    @Override // X.C18AC
                    public final void LIZ() {
                        if (!this.LIZ.hasShowMaxInputToast) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("最多输入");
                            sb.append(this.LIZ.CONTENT_MAX_LENGTH);
                            sb.append("个字符");
                            ToastUtil.centerToast(StringBuilderCache.release(sb));
                        }
                        this.LIZ.hasShowMaxInputToast = true;
                    }
                })};
            } else {
                inputFilterArr = new InputFilter[]{inputFilter, new InputFilter.LengthFilter(this.CONTENT_MAX_LENGTH)};
            }
            editText2.setFilters(inputFilterArr);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        OpenAnnounceSettingConfig openAnnounceSettingConfig = this.config;
        if (openAnnounceSettingConfig != null) {
            Pair pairLIZ = C183P.LIZ(new ALambdaS568S0200000_43(this, openAnnounceSettingConfig, 8));
            setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
            Disposable announceVMDisposable = getAnnounceVMDisposable();
            if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
                announceVMDisposable.dispose();
            }
            setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
            C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
            AnnounceSettingViewModel.L.getClass();
            C183P.LIZLLL(AnnounceSettingViewModel.N, c1627510sLS);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof AnnounceSettingViewModel) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel");
            AnnounceSettingViewModel announceSettingViewModel = (AnnounceSettingViewModel) announceVM;
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.ll1(), new ALambdaS927S0100000_43(this, 64)), announceSettingViewModel.f);
            if (this.layoutRedPackage != null && C1414460mnp.LIZIZ()) {
                RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.pl1(), new ALambdaS927S0100000_43(this, 65)), announceSettingViewModel.f);
            }
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.ml1(), new ALambdaS927S0100000_43(this, 66)), announceSettingViewModel.f);
            C951570alE c951570alE = announceSettingViewModel.s;
            KProperty<?>[] kPropertyArr = AnnounceSettingViewModel.M;
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(announceSettingViewModel, kPropertyArr[7])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 67), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.r.LIZ(announceSettingViewModel, kPropertyArr[6])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS503S0200000_30(announceSettingViewModel, this, 7), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ((InterfaceC1162204Zt) announceSettingViewModel.w.LIZ(announceSettingViewModel, kPropertyArr[11]), new ALambdaS927S0100000_43(this, 68)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.ql1(), new ALambdaS927S0100000_43(this, 69)), announceSettingViewModel.f);
            if (C1408670meU.LIZ.getValue().booleanValue()) {
                RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.nl1(), new ALambdaS927S0100000_43(this, 70)), announceSettingViewModel.f);
            }
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(announceSettingViewModel.ol1(), new ALambdaS927S0100000_43(this, 71)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.l.LIZ(announceSettingViewModel, kPropertyArr[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(announceSettingViewModel, 62), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.f5662m.LIZ(announceSettingViewModel, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(announceSettingViewModel, 63), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.n.LIZ(announceSettingViewModel, kPropertyArr[2])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(announceSettingViewModel, this, 7), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.o.LIZ(announceSettingViewModel, kPropertyArr[3])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS503S0200000_30(announceSettingViewModel, this, 6), 83)), announceSettingViewModel.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) announceSettingViewModel.p.LIZ(announceSettingViewModel, kPropertyArr[4])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(announceSettingViewModel, this, announceSettingViewModel, 3), 83)), announceSettingViewModel.f);
            Disposable disposableSubscribe = announceSettingViewModel.kl1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(announceSettingViewModel, this, 8), 83));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, announceSettingViewModel.f);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Button button;
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        TextView textView;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        TextView textView3;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        initContentEdit();
        View contentView = getContentView();
        Context context = null;
        if (contentView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.ob0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.expireLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View contentView2 = getContentView();
        if (contentView2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.wsb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.saveSubmitBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View contentView3 = getContentView();
        if (contentView3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView3, R.id.odt);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.layoutLiveTime = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View contentView4 = getContentView();
        if (contentView4 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView4, R.id.k1h);
        } else {
            imageView = null;
        }
        this.iconRedPackageInfo = imageView;
        View contentView5 = getContentView();
        if (contentView5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView5, R.id.ofy);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.layoutRepeatWeek = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View contentView6 = getContentView();
        if (contentView6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView6, R.id.ohm);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.layoutShowSetting = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View contentView7 = getContentView();
        if (contentView7 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView7, R.id.uvs);
        } else {
            button = null;
        }
        this.submitBtn = button;
        View contentView8 = getContentView();
        if (contentView8 != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView8, R.id.fup);
        } else {
            constraintLayout = null;
        }
        this.deleteBtn = constraintLayout;
        View contentView9 = getContentView();
        if (contentView9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView9, R.id.wsc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        this.saveSubmitLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View contentView10 = getContentView();
        if (contentView10 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView10, R.id.h3d);
        } else {
            textView = null;
        }
        this.expireTime = textView;
        View contentView11 = getContentView();
        if (contentView11 != null) {
            liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView11, R.id.pwz);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        this.loadingView = liveDoubleColorBallAnimationView;
        View contentView12 = getContentView();
        if (contentView12 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView12, R.id._1ky_res_0x7f0ab377);
        } else {
            textView2 = null;
        }
        this.tvSwitchTip = textView2;
        View contentView13 = getContentView();
        if (contentView13 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView13, R.id.ofs);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        }
        this.layoutRedPackage = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View contentView14 = getContentView();
        if (contentView14 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView14, R.id.k1g);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
        }
        this.redPackageRedDot = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View contentView15 = getContentView();
        if (contentView15 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView15, R.id._24t_res_0x7f0abce5);
        } else {
            textView3 = null;
        }
        this.redPackageHint = textView3;
        View contentView16 = getContentView();
        if (contentView16 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView16, R.id.vrt);
        } else {
            imageView2 = null;
        }
        this.redPackageArrow = imageView2;
        View contentView17 = getContentView();
        if (contentView17 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView17, R.id._1kx_res_0x7f0ab376);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = null;
        }
        this.tvSwitch = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View view = this.expireLayout;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 57));
        }
        View view2 = this.saveSubmitBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 58));
        }
        View view3 = this.layoutLiveTime;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS43S0100000_6(this, 59));
        }
        View view4 = this.layoutRepeatWeek;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS43S0100000_6(this, 60));
        }
        View view5 = this.tvSwitch;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS43S0100000_6(this, 61));
        }
        View view6 = this.layoutShowSetting;
        if (view6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS43S0100000_6(this, 62));
        }
        Button button2 = this.submitBtn;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS43S0100000_6(this, 63));
        }
        ConstraintLayout constraintLayout2 = this.deleteBtn;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout2, new ACListenerS43S0100000_6(this, 64));
        }
        ImageView imageView3 = this.iconRedPackageInfo;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS43S0100000_6(this, 65));
        }
        ImageView backIv = getBackIv();
        if (backIv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIv, new ACListenerS43S0100000_6(this, 55));
        }
        View view7 = this.layoutRedPackage;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS43S0100000_6(this, 56));
        }
        LiveAccessibilityHelper.LIZIZ(this.deleteBtn, "删除", true);
        OpenAnnounceSettingConfig openAnnounceSettingConfig = this.config;
        if (openAnnounceSettingConfig != null) {
            context = openAnnounceSettingConfig.getContext();
        }
        if (context != null && SharedPrefHelper.LIZIZ(context).LJ("live.pref.PREF_ANNOUNCEMENT_RED_PACKET_CLICK_LOG", false)) {
            View view8 = this.redPackageRedDot;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        } else {
            View view9 = this.redPackageRedDot;
            if (view9 != null) {
                view9.setVisibility(0);
            }
        }
        renderConfig();
    }

    public final void setAnnouncementId(Long l) {
        this.announcementId = l;
    }

    public final void setConfig(OpenAnnounceSettingConfig openAnnounceSettingConfig) {
        this.config = openAnnounceSettingConfig;
    }

    public final void setDeleteBtn(ConstraintLayout constraintLayout) {
        this.deleteBtn = constraintLayout;
    }

    public final void setDialogCallback(AnonymousClass1890 anonymousClass1890) {
        this.dialogCallback = anonymousClass1890;
    }

    public final void setExpireLayout(View view) {
        this.expireLayout = view;
    }

    public final void setExpireTime(TextView textView) {
        this.expireTime = textView;
    }

    public final void setFromFansGroupEdit(boolean z) {
        this.isFromFansGroupEdit = z;
    }

    public final void setIconRedPackageInfo(ImageView imageView) {
        this.iconRedPackageInfo = imageView;
    }

    public final void setLayoutLiveTime(View view) {
        this.layoutLiveTime = view;
    }

    public final void setLayoutRedPackage(View view) {
        this.layoutRedPackage = view;
    }

    public final void setLayoutRepeatWeek(View view) {
        this.layoutRepeatWeek = view;
    }

    public final void setLayoutShowSetting(View view) {
        this.layoutShowSetting = view;
    }

    public final void setLoadingView(LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView) {
        this.loadingView = liveDoubleColorBallAnimationView;
    }

    public final void setNewAnnounce(boolean z) {
        this.isNewAnnounce = z;
    }

    public final void setRedPackageArrow(ImageView imageView) {
        this.redPackageArrow = imageView;
    }

    public final void setRedPackageHint(TextView textView) {
        this.redPackageHint = textView;
    }

    public final void setRedPackageRedDot(View view) {
        this.redPackageRedDot = view;
    }

    public final void setSaveSubmitBtn(View view) {
        this.saveSubmitBtn = view;
    }

    public final void setSaveSubmitLayout(View view) {
        this.saveSubmitLayout = view;
    }

    public final void setSubmitBtn(Button button) {
        this.submitBtn = button;
    }

    public final void setTvSwitch(View view) {
        this.tvSwitch = view;
    }

    public final void setTvSwitchTip(TextView textView) {
        this.tvSwitchTip = textView;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d392a, frameLayout, true);
        this.editContentView = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e28);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        LiveBottomSheetDialog liveBottomSheetDialog;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialogOnCreateDialog) != null) {
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0BFd
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    Editable text;
                    AbstractC212786188v announceVM = this.LIZ.getAnnounceVM();
                    if (announceVM != null) {
                        EditText editText = this.LIZ.editContentView;
                        if (editText != null) {
                            text = editText.getText();
                        } else {
                            text = null;
                        }
                        announceVM.el1(new C18A0(String.valueOf(text)));
                    }
                }
            });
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

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }
}
