package com.bytedance.android.livesdk.announcement;

import X.C06SV;
import X.C1460660o0L;
import X.C1487890oiG;
import X.C1488190oik;
import X.C1488220oin;
import X.C1566205xx;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1488180oij;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@Deprecated(message = "使用AnnouncementSettingDialog 本来要开实验结果又不开了我去")
/* loaded from: classes25.dex */
public final class AnnouncementSettingDialog extends LiveDialogFragment {
    public static final C1488220oin Companion = new Object() { // from class: X.0oin
    };
    public final int CONTENT_MAX_LENGTH;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean backToSettingPage;
    public InterfaceC1488180oij closeCallback;
    public boolean lightTheme;
    public String liveType;
    public String requestPage;
    public final Lazy themeInfo$delegate;
    public AnnouncementViewModel viewModel;

    public final boolean getBackToSettingPage() {
        return this.backToSettingPage;
    }

    public final InterfaceC1488180oij getCloseCallback() {
        return this.closeCallback;
    }

    public final boolean getLightTheme() {
        return this.lightTheme;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final C1488190oik getThemeInfo() {
        return (C1488190oik) this.themeInfo$delegate.getValue();
    }

    public AnnouncementSettingDialog() {
        setNoTitleAndCancelOutside(true);
        this.liveType = "";
        this.themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 646));
        this.requestPage = "";
        this.CONTENT_MAX_LENGTH = 40;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        AnnouncementViewModel announcementViewModel;
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        NextLiveData<AnnouncementInfo> nextLiveData2;
        AnnouncementInfo value2;
        super.dismiss();
        AnnouncementViewModel announcementViewModel2 = this.viewModel;
        boolean z = true;
        if ((announcementViewModel2 == null || (nextLiveData2 = announcementViewModel2.f6226m) == null || (value2 = nextLiveData2.getValue()) == null || !value2.editTime) && ((announcementViewModel = this.viewModel) == null || (nextLiveData = announcementViewModel.f6226m) == null || (value = nextLiveData.getValue()) == null || !value.editContent)) {
            z = false;
        }
        if (this.backToSettingPage && z) {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).openPreviewSettingDialog(getContext());
        }
        InterfaceC1488180oij interfaceC1488180oij = this.closeCallback;
        if (interfaceC1488180oij != null) {
            interfaceC1488180oij.close();
        }
    }

    private final void initView() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.qda);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 224));
        }
        ((TextView) _$_findCachedViewById(R.id.qb_)).addTextChangedListener(new TextWatcherAdapter() { // from class: X.0oie
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strValueOf;
                if (editable == null) {
                    return;
                }
                int length = this.a.CONTENT_MAX_LENGTH - editable.length();
                if (length <= 10) {
                    UtilityKotlinExtentionsKt.LJIL(this.a._$_findCachedViewById(R.id.qdj));
                    TextView textView = (TextView) this.a._$_findCachedViewById(R.id.qdj);
                    if (length <= 0) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(length);
                    }
                    textView.setText(strValueOf);
                } else {
                    ((TextView) this.a._$_findCachedViewById(R.id.qdj)).setText("");
                    UtilityKotlinExtentionsKt.LJIJJ(this.a._$_findCachedViewById(R.id.qdj));
                }
                AnnouncementViewModel announcementViewModel = this.a.viewModel;
                if (announcementViewModel != null) {
                    announcementViewModel.hl1(editable.toString());
                }
                AnnouncementViewModel announcementViewModel2 = this.a.viewModel;
                if (announcementViewModel2 != null) {
                    announcementViewModel2.Zk1();
                }
            }
        });
        InputFilter inputFilter = new InputFilter() { // from class: X.0oim
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (i3 == this.a.CONTENT_MAX_LENGTH) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("最多输入");
                    sb.append(this.a.CONTENT_MAX_LENGTH);
                    sb.append("个字符");
                    ToastUtil.centerToast(StringBuilderCache.release(sb));
                }
                if (charSequence != null) {
                    return new Regex("\n").replace(charSequence, "");
                }
                return null;
            }
        };
        TextView textView = (TextView) _$_findCachedViewById(R.id.qb_);
        if (textView != null) {
            textView.setFilters(new InputFilter[]{inputFilter, new InputFilter.LengthFilter(this.CONTENT_MAX_LENGTH)});
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(_$_findCachedViewById(R.id.qb_).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BrK
            public boolean a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Dialog dialog = this.b.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Rect());
                    if (r0.bottom < viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() * 0.75d) {
                        if (this.a) {
                            return;
                        }
                        this.a = true;
                        ALogger.d("announcement", "announce setting dialog open keyboard");
                        AnnouncementSettingDialog announcementSettingDialog = this.b;
                        C1487900oiH.LIZJ(announcementSettingDialog.requestPage, announcementSettingDialog.getLiveType());
                        return;
                    }
                    this.a = false;
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qc2), new ACListenerS43S0100000_6(this, 225));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qdl), new ACListenerS40S0100000_2(this, 524));
        _$_findCachedViewById(R.id.qco).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id.qdc)).setTextColor(getThemeInfo().LIZIZ);
        ((TextView) _$_findCachedViewById(R.id.qdp)).setTextColor(getThemeInfo().LIZJ);
        ((TextView) _$_findCachedViewById(R.id.qdb)).setTextColor(getThemeInfo().LIZLLL);
        ((TextView) _$_findCachedViewById(R.id.qda)).setTextColor(getThemeInfo().LJ);
        ((TextView) _$_findCachedViewById(R.id.qc__res_0x7f0a6cda)).setTextColor(getThemeInfo().LJFF);
        ((TextView) _$_findCachedViewById(R.id.qb_)).setTextColor(getThemeInfo().LJI);
        _$_findCachedViewById(R.id.qdl).setBackground(getThemeInfo().LJII);
        ((TextView) _$_findCachedViewById(R.id.qdl)).setTextColor(getThemeInfo().LJIIIIZZ);
        _$_findCachedViewById(R.id.qc_).setBackgroundColor(getThemeInfo().LJIIIZ);
        _$_findCachedViewById(R.id.qc__res_0x7f0a6cdc).setBackgroundColor(getThemeInfo().LJIIIZ);
        _$_findCachedViewById(R.id.qb_).setBackground(getThemeInfo().LJIIJJI);
        Drawable drawable = getThemeInfo().LJIIL;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ((AppCompatTextView) _$_findCachedViewById(R.id.qda)).setCompoundDrawables(null, null, drawable, null);
        ((TextView) _$_findCachedViewById(R.id.qda)).setCompoundDrawablePadding(C1621630sBy.LIZJ(8.0f));
        _$_findCachedViewById(R.id.qc9).setBackgroundColor(getThemeInfo().LJIILIIL);
        Drawable drawable2 = getThemeInfo().LJIIZILJ;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        ((TextView) _$_findCachedViewById(R.id.qc2)).setCompoundDrawables(drawable2, null, null, null);
        ((TextView) _$_findCachedViewById(R.id.qc2)).setTextColor(getThemeInfo().LJIILLIIL);
        Drawable drawable3 = getThemeInfo().LJIILL;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        ((TextView) _$_findCachedViewById(R.id.qc9)).setCompoundDrawables(drawable3, null, null, null);
        ((TextView) _$_findCachedViewById(R.id.qc9)).setTextColor(getThemeInfo().LJIILJJIL);
    }

    public final void setBackToSettingPage(boolean z) {
        this.backToSettingPage = z;
    }

    public final void setCloseCallback(InterfaceC1488180oij interfaceC1488180oij) {
        this.closeCallback = interfaceC1488180oij;
    }

    public final void setLightTheme(boolean z) {
        this.lightTheme = z;
    }

    public final void setLiveType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveType = str;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
        setShouldUseNewPanel(true);
    }

    public final void refreshSubmitBtnStatus(boolean z) {
        if (z) {
            _$_findCachedViewById(R.id.qdl).setAlpha(1.0f);
        } else {
            _$_findCachedViewById(R.id.qdl).setAlpha(0.5f);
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, C06SV.LIZIZ(getContext()));
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setBackgroundDrawable(new ColorDrawable(0));
            C1487890oiG c1487890oiG = IAnnouncementService.Companion;
            String requestPage = this.requestPage;
            c1487890oiG.getClass();
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            if (!C1487890oiG.LIZIZ.contains(requestPage)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
                window.setDimAmount(0.5f);
            }
        }
    }

    public final void renderAnnouncementInfo(AnnouncementInfo announcementInfo) {
        boolean z;
        if (announcementInfo == null) {
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.qb_)).setText(announcementInfo.content);
        try {
            ((EditText) _$_findCachedViewById(R.id.qb_)).setSelection(((EditText) _$_findCachedViewById(R.id.qb_)).getText().length());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.ann84", "renann2i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String tip = announcementInfo.tip;
        Intrinsics.checkNotNullExpressionValue(tip, "tip");
        if (tip.length() > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(announcementInfo.tip);
            String tipUrl = announcementInfo.tipUrl;
            Intrinsics.checkNotNullExpressionValue(tipUrl, "tipUrl");
            if (tipUrl.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(announcementInfo.urlDesc);
                String strRelease = StringBuilderCache.release(sb);
                int length = spannableStringBuilder.length();
                int length2 = strRelease.length() + length;
                spannableStringBuilder.append((CharSequence) strRelease);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0oil
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(this.a.getThemeInfo().LJIIJ);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        if (this.a.getContext() != null) {
                            C15FL c15fl = AnnouncementInstructionDialog.Companion;
                            Context context = this.a.getContext();
                            Intrinsics.checkNotNull(context);
                            boolean lightTheme = this.a.getLightTheme();
                            c15fl.getClass();
                            C15FL.LIZ(context, lightTheme);
                        }
                    }
                }, length, length2, 34);
                ((TextView) _$_findCachedViewById(R.id.qdp)).setMovementMethod(LinkMovementMethod.getInstance());
            }
            ((TextView) _$_findCachedViewById(R.id.qdp)).setText(spannableStringBuilder);
        }
        if (announcementInfo.reachMaxUpdateLimit) {
            _$_findCachedViewById(R.id.qb_).setFocusable(false);
            _$_findCachedViewById(R.id.qb_).setFocusableInTouchMode(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qb_), new View.OnClickListener() { // from class: X.04kE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1226304kE.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1226304kE viewOnClickListenerC1226304kE, View view) {
                    String simpleName;
                    viewOnClickListenerC1226304kE.getClass();
                    ToastUtil.centerToast("已达今日修改次数上限");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1226304kE.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ann3.AnnouncementSettingDialog$renderAnnouncementInfo$1", "com_bytedance_android_livesdk_announcement_AnnouncementSettingDialog$renderAnnouncementInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qc2));
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qdj));
        }
        int i = announcementInfo.auditStatus;
        if (i != 1) {
            if (i != 2) {
                UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qc9));
                return;
            } else {
                UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.qc9));
                ((TextView) _$_findCachedViewById(R.id.qc9)).setText("直播公告审核不通过");
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.qc9));
        ((TextView) _$_findCachedViewById(R.id.qc9)).setText("直播公告审核中");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ALogger.d("announcement", "announce setting dialog view create");
        initView();
        AnnouncementViewModel announcementViewModelLIZ = C1460660o0L.LIZ(getActivity());
        if (announcementViewModelLIZ != null) {
            String str = this.requestPage;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            announcementViewModelLIZ.d = str;
            String str2 = this.liveType;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            announcementViewModelLIZ.f = str2;
            AnnouncementViewModel.al1(announcementViewModelLIZ);
            announcementViewModelLIZ.f6226m.observe(this, new AObjectS167S0100000_30(this, 71));
            announcementViewModelLIZ.n.observe(this, new AObjectS167S0100000_30(this, 72));
            announcementViewModelLIZ.o.observe(this, new AObjectS167S0100000_30(this, 73));
            announcementViewModelLIZ.p.observe(this, new AObjectS167S0100000_30(this, 74));
            announcementViewModelLIZ.q.observe(this, new AObjectS167S0100000_30(this, 75));
            announcementViewModelLIZ.r.observe(this, new AObjectS167S0100000_30(this, 76));
        } else {
            announcementViewModelLIZ = null;
        }
        this.viewModel = announcementViewModelLIZ;
        String requestPage = this.requestPage;
        String liveType = this.liveType;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        map.put("request_page", requestPage);
        if (liveType.length() > 0) {
            map.put("live_type", liveType);
        }
        map.put("enter_from_merge", "");
        map.put("enter_from", "");
        map.put("choose_video_cnt", String.valueOf((Object) 0));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_setting_all_show", map, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3928, viewGroup, false);
    }

    @JvmStatic
    public static final void open(Context context, boolean z, String requestPage, String liveType, boolean z2, InterfaceC1488180oij interfaceC1488180oij) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        if (context != null && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog") instanceof AnnouncementSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (!dialogFragment.isAdded()) {
                    dialogFragment.showNow(supportFragmentManager, "AnnouncementCreateDialog");
                    return;
                }
                return;
            }
            AnnouncementSettingDialog announcementSettingDialog = new AnnouncementSettingDialog();
            announcementSettingDialog.setLightTheme(z);
            announcementSettingDialog.requestPage = requestPage;
            announcementSettingDialog.setLiveType(liveType);
            announcementSettingDialog.setBackToSettingPage(z2);
            announcementSettingDialog.setCloseCallback(interfaceC1488180oij);
            announcementSettingDialog.showNow(supportFragmentManager, "AnnouncementCreateDialog");
        }
    }
}
