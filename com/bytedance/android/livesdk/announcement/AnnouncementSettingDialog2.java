package com.bytedance.android.livesdk.announcement;

import X.C06A6;
import X.C071K;
import X.C0WEG;
import X.C0WEI;
import X.C0WEJ;
import X.C0WW3;
import X.C0XNL;
import X.C1263404qD;
import X.C1408850mem;
import X.C1460660o0L;
import X.C1460690o0O;
import X.C1487890oiG;
import X.C1488020oiT;
import X.C1488240oip;
import X.C1488260oir;
import X.C1566205xx;
import X.C1621630sBy;
import X.C182W;
import X.C1872707Fa;
import X.C189Z;
import X.C18AC;
import X.C21244117y8;
import X.C2359291HGy;
import X.InterfaceC1461790o2A;
import X.InterfaceC1488050oiW;
import X.InterfaceC1621510sBm;
import X.InterfaceC1774330wAG;
import X.InterfaceC1818706xa;
import X.InterfaceC21230217vt;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS167S0100000_30;
import Y.AObjectS85S0200000_30;
import android.app.Activity;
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
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog;
import com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupAdapter;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.MaxHeightScrollView;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AnnouncementSettingDialog2 extends LiveDialogFragment {
    public static final C1488240oip Companion = new C1488240oip();
    public final int CONTENT_MAX_LENGTH;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean backToSettingPage;
    public CalendarManager calendarManager;
    public InterfaceC1488050oiW closeCallback;
    public boolean enableFanGroupMention;
    public boolean enablePublishVideo;
    public String enterFrom;
    public final List<Long> fanGroupMentionTimeList;
    public boolean hasRenderAnnouncementAnim;
    public boolean hasShowMaxInputToast;
    public boolean hitStickerRefactorExperiment;
    public boolean isFullScreen;
    public boolean lightTheme;
    public String liveType;
    public final String logTag;
    public final Lazy mFanGroupAdapter$delegate;
    public boolean mIsFranGroupActionAreaShow;
    public Map<String, String> previewExtraLog;
    public String requestPage;
    public final Lazy themeInfo$delegate;
    public AnnouncementViewModel viewModel;

    @JvmStatic
    public static final void open(Context context, boolean z, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, InterfaceC1488050oiW interfaceC1488050oiW) {
        Companion.getClass();
        C1488240oip.LIZ(context, z, str, str2, str3, z2, z3, z4, z5, interfaceC1488050oiW);
    }

    @JvmStatic
    public static final void openInPreview(Context context, boolean z, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, Map<String, String> map, InterfaceC1488050oiW interfaceC1488050oiW) {
        Companion.getClass();
        C1488240oip.LIZJ(context, z, str, str2, str3, z2, z3, z4, z5, map, interfaceC1488050oiW);
    }

    public final boolean getBackToSettingPage() {
        return this.backToSettingPage;
    }

    public final CalendarManager getCalendarManager() {
        return this.calendarManager;
    }

    public final InterfaceC1488050oiW getCloseCallback() {
        return this.closeCallback;
    }

    public final boolean getEnableFanGroupMention() {
        return this.enableFanGroupMention;
    }

    public final boolean getEnablePublishVideo() {
        return this.enablePublishVideo;
    }

    public final boolean getLightTheme() {
        return this.lightTheme;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getLogTag() {
        return this.logTag;
    }

    public final Map<String, String> getPreviewExtraLog() {
        return this.previewExtraLog;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final AnnouncementFanGroupAdapter getMFanGroupAdapter() {
        return (AnnouncementFanGroupAdapter) this.mFanGroupAdapter$delegate.getValue();
    }

    public final C1488260oir getThemeInfo() {
        return (C1488260oir) this.themeInfo$delegate.getValue();
    }

    public final Drawable getSubmitBtnBackground() {
        if (isEnableSavePublishVideo()) {
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086097);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            return drawableLJIIJJI;
        }
        return getThemeInfo().LJJ;
    }

    public final int getSubmitBtnTextColor() {
        int i;
        if (isEnableSavePublishVideo()) {
            i = R.color.__res_0x7f062304;
        } else {
            i = R.color.__res_0x7f06230f;
        }
        return C1621630sBy.LJ(i);
    }

    public final boolean isEnableSavePublishVideo() {
        if (this.enablePublishVideo && new SSettingKey<Boolean>() { // from class: X.0OoP
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && this.hitStickerRefactorExperiment) {
            return true;
        }
        return false;
    }

    public final boolean isPublishVideoBan() {
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        AnnouncementViewModel announcementViewModel = this.viewModel;
        if (announcementViewModel == null || (nextLiveData = announcementViewModel.f6226m) == null || (value = nextLiveData.getValue()) == null || !value.stickerBan) {
            return false;
        }
        return true;
    }

    public final void linkCalendar() {
        Activity currentActivity;
        CalendarManager calendarManager = this.calendarManager;
        if (calendarManager != null && ContextCompat.checkSelfPermission(calendarManager.LIZ, "android.permission.READ_CALENDAR") == 0 && ContextCompat.checkSelfPermission(calendarManager.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
            AnnouncementViewModel announcementViewModel = this.viewModel;
            if (announcementViewModel != null) {
                announcementViewModel.jl1(this.calendarManager);
                return;
            }
            return;
        }
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp == null || (currentActivity = iHostApp.getCurrentActivity()) == null) {
            return;
        }
        requestCalendarAndInsert(currentActivity);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        super.dismiss();
        AnnouncementViewModel announcementViewModel = this.viewModel;
        boolean z = false;
        if (announcementViewModel != null && (nextLiveData = announcementViewModel.f6226m) != null && (value = nextLiveData.getValue()) != null && (value.editContent || value.editFanGroupRemindTime || value.editFanGroupList || value.editVideoBind)) {
            z = true;
        }
        if (this.backToSettingPage && z && !C1488020oiT.LIZ.getValue().booleanValue()) {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).openPreviewSettingDialog(getContext());
        }
        InterfaceC1488050oiW interfaceC1488050oiW = this.closeCallback;
        if (interfaceC1488050oiW != null) {
            interfaceC1488050oiW.onDismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        NextLiveData<Boolean> nextLiveData;
        AnnouncementViewModel announcementViewModel = this.viewModel;
        if (announcementViewModel == null || (nextLiveData = announcementViewModel.q) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = "不保存";
        c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.0oiz
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                this.LIZIZ.dismiss();
            }
        };
        C1263404qD c1263404qD2 = new C1263404qD();
        c1263404qD2.LIZIZ = "保存并返回";
        c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0oiX
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                AnnouncementViewModel announcementViewModel2 = this.LIZIZ.viewModel;
                if (announcementViewModel2 != null) {
                    AnnouncementViewModel.dl1(announcementViewModel2, 1, false, false, null, 30);
                }
            }
        };
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        C1872707Fa c1872707Fa = new C1872707Fa(context);
        c1872707Fa.LIZJ = "公告信息是否要保存";
        c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
        c1872707Fa.LIZ();
        return true;
    }

    public AnnouncementSettingDialog2() {
        boolean zIsHitStickerRefactorExperiment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnouncementCreateDialog2[");
        sb.append(Companion.hashCode());
        sb.append(']');
        this.logTag = StringBuilderCache.release(sb);
        this.liveType = "";
        this.previewExtraLog = new LinkedHashMap();
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            zIsHitStickerRefactorExperiment = iHostBusiness.isHitStickerRefactorExperiment();
        } else {
            zIsHitStickerRefactorExperiment = false;
        }
        this.hitStickerRefactorExperiment = zIsHitStickerRefactorExperiment;
        this.themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 648));
        this.requestPage = "";
        this.enterFrom = "";
        this.CONTENT_MAX_LENGTH = 40;
        this.mFanGroupAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 647));
        this.fanGroupMentionTimeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{10L, 20L, 30L, 40L, 60L, 90L, 120L});
    }

    private final void adjustFullScreenStyle() {
        if (this.isFullScreen) {
            C1488260oir themeInfo = getThemeInfo();
            Drawable drawable = getThemeInfo().LIZIZ;
            themeInfo.getClass();
            Intrinsics.checkNotNullParameter(drawable, "<set-?>");
            themeInfo.LIZ = drawable;
            LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.qcn), -1);
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id._08z_res_0x7f0ab0f7).getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToBottom = R.id.azx;
                layoutParams2.bottomToBottom = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id._08z_res_0x7f0ab0f7), layoutParams);
            }
            ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.azx).getLayoutParams();
            if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams3).bottomToTop = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.azx), layoutParams3);
            }
            ((MaxHeightScrollView) _$_findCachedViewById(R.id.azx)).setMaxHeight(-1);
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.qce));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qce), new ACListenerS40S0100000_2(this, 525));
            setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0oj0
                @Override // X.InterfaceC1461790o2A
                public final /* synthetic */ boolean LIZ(int i) {
                    return true;
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    return true;
                }
            });
            return;
        }
        LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.qcn), -2);
        UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qce));
    }

    private final void initView() {
        boolean z;
        C0WEI c0wei;
        ViewTreeObserver viewTreeObserver;
        InputFilter[] inputFilterArr;
        adjustFullScreenStyle();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("p6-webcast.douyinpic.com");
        sb.append("/obj/live-android//ttlive_announcement_highlight_hint_img.png");
        String strRelease = StringBuilderCache.release(sb);
        Boolean value = C1460690o0O.LIZ.getValue();
        if (value != null && value.booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append("p6-webcast.douyinpic.com");
            sb2.append("/obj/live-android//ttlive_announcement_highlight_hint_img_new.png");
            strRelease = StringBuilderCache.release(sb2);
        }
        ImageUtil.LJ((ImageView) _$_findCachedViewById(R.id.mkl), new ImageModel("", CollectionsKt__CollectionsKt.arrayListOf(strRelease)), 0);
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.qb9);
        if (liveSwitchButton != null) {
            liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0oix
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z2) {
                    NextLiveData<Boolean> nextLiveData;
                    AnnouncementViewModel announcementViewModel = this.a.viewModel;
                    if (announcementViewModel != null && (nextLiveData = announcementViewModel.w) != null) {
                        nextLiveData.setValue(Boolean.valueOf(z2));
                    }
                }
            });
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.qda);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 226));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.qc0);
        if (view_$_findCachedViewById2 != null) {
            Boolean value2 = new SSettingKey<Boolean>() { // from class: X.04Xv
                {
                    Boolean bool = Boolean.FALSE;
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById2, value2.booleanValue());
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.qde);
        if (textView != null) {
            textView.setText("        ");
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.qde);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS67S0100000_30(this, 48));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.qb_);
        if (textView2 != null) {
            textView2.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0oif
                @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String strValueOf;
                    if (editable == null) {
                        return;
                    }
                    int length = this.a.CONTENT_MAX_LENGTH - editable.length();
                    if (length <= 10) {
                        View view_$_findCachedViewById4 = this.a._$_findCachedViewById(R.id.qdj);
                        if (view_$_findCachedViewById4 != null) {
                            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
                        }
                        TextView textView3 = (TextView) this.a._$_findCachedViewById(R.id.qdj);
                        if (textView3 != null) {
                            if (length <= 0) {
                                strValueOf = "0";
                            } else {
                                strValueOf = String.valueOf(length);
                            }
                            textView3.setText(strValueOf);
                        }
                    } else {
                        TextView textView4 = (TextView) this.a._$_findCachedViewById(R.id.qdj);
                        if (textView4 != null) {
                            textView4.setText("");
                        }
                        View view_$_findCachedViewById5 = this.a._$_findCachedViewById(R.id.qdj);
                        if (view_$_findCachedViewById5 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById5);
                        }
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
        }
        InputFilter inputFilter = new InputFilter() { // from class: X.0ois
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                AnnouncementSettingDialog2 announcementSettingDialog2 = this.a;
                if (i3 == announcementSettingDialog2.CONTENT_MAX_LENGTH) {
                    if (!announcementSettingDialog2.hasShowMaxInputToast) {
                        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                        Context context = announcementSettingDialog2.getContext();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("最多输入");
                        sb3.append(this.a.CONTENT_MAX_LENGTH);
                        sb3.append("个字符");
                        UIToastUtil.showTextToast$default(uIToastUtil, context, StringBuilderCache.release(sb3), 0, false, false, 28, (Object) null);
                    }
                    this.a.hasShowMaxInputToast = true;
                }
                if (charSequence != null) {
                    return new Regex("\n").replace(charSequence, "");
                }
                return null;
            }
        };
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.qb_);
        if (textView3 != null) {
            if (C1408850mem.LIZ.getValue().booleanValue()) {
                inputFilterArr = new C189Z[]{new C189Z(this.CONTENT_MAX_LENGTH, new C18AC() { // from class: X.0oiu
                    @Override // X.C18AC
                    public final void LIZ() {
                        AnnouncementSettingDialog2 announcementSettingDialog2 = this.LIZ;
                        if (!announcementSettingDialog2.hasShowMaxInputToast) {
                            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                            Context context = announcementSettingDialog2.getContext();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("最多输入");
                            sb3.append(this.LIZ.CONTENT_MAX_LENGTH);
                            sb3.append("个字符");
                            UIToastUtil.showTextToast$default(uIToastUtil, context, StringBuilderCache.release(sb3), 0, false, false, 28, (Object) null);
                        }
                        this.LIZ.hasShowMaxInputToast = true;
                    }
                })};
            } else {
                inputFilterArr = new InputFilter[]{inputFilter, new InputFilter.LengthFilter(this.CONTENT_MAX_LENGTH)};
            }
            textView3.setFilters(inputFilterArr);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.qb_);
        if (view_$_findCachedViewById4 != null && (viewTreeObserver = view_$_findCachedViewById4.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BrL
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
                            AnnouncementSettingDialog2 announcementSettingDialog2 = this.b;
                            C1487900oiH.LIZJ(announcementSettingDialog2.requestPage, announcementSettingDialog2.getLiveType());
                            return;
                        }
                        this.a = false;
                    }
                }
            });
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.qc2);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, new ACListenerS43S0100000_6(this, 227));
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.qdl);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, new ACListenerS40S0100000_2(this, 527));
        }
        if (this.enableFanGroupMention) {
            ALogger.d(this.logTag, "enableFanGroupMention: show fan group action");
            LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) _$_findCachedViewById(R.id.ch3);
            if (liveSwitchButton2 != null) {
                liveSwitchButton2.setToggleEventInterceptor(new InterfaceC21230217vt() { // from class: X.0oig
                    @Override // X.InterfaceC21230217vt
                    public final Boolean LIZ(boolean z2) {
                        NextLiveData<AnnouncementInfo> nextLiveData;
                        AnnouncementInfo value3;
                        NextLiveData<AnnouncementInfo> nextLiveData2;
                        AnnouncementInfo value4;
                        NextLiveData<AnnouncementInfo> nextLiveData3;
                        AnnouncementInfo value5;
                        List<AnnouncementFanGroupInfo> list;
                        AnnouncementViewModel announcementViewModel = this.LIZ.viewModel;
                        boolean zAreEqual = false;
                        if (announcementViewModel != null && (nextLiveData3 = announcementViewModel.f6226m) != null && (value5 = nextLiveData3.getValue()) != null && (list = value5.allFanGroupList) != null && list.isEmpty()) {
                            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                            Context context = this.LIZ.getContext();
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fa5);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            UIToastUtil.showTextToast$default(uIToastUtil, context, strLJJIII, 0, false, false, 28, (Object) null);
                            return Boolean.TRUE;
                        }
                        this.LIZ.setMIsFranGroupActionAreaShow(z2);
                        AnnouncementViewModel announcementViewModel2 = this.LIZ.viewModel;
                        if (announcementViewModel2 != null && (nextLiveData2 = announcementViewModel2.f6226m) != null && (value4 = nextLiveData2.getValue()) != null) {
                            value4.groupSwitch = z2;
                        }
                        AnnouncementViewModel announcementViewModel3 = this.LIZ.viewModel;
                        if (announcementViewModel3 != null && (nextLiveData = announcementViewModel3.f6226m) != null && (value3 = nextLiveData.getValue()) != null) {
                            AnnouncementViewModel announcementViewModel4 = this.LIZ.viewModel;
                            if (announcementViewModel4 != null) {
                                zAreEqual = Intrinsics.areEqual(Boolean.valueOf(z2), announcementViewModel4.i);
                            }
                            value3.editFanGroupSwitch = !zAreEqual;
                        }
                        AnnouncementViewModel announcementViewModel5 = this.LIZ.viewModel;
                        if (announcementViewModel5 != null) {
                            announcementViewModel5.Zk1();
                        }
                        return Boolean.FALSE;
                    }
                });
            }
            C0WEJ c0wej = new C0WEJ();
            c0wej.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118fa4);
            c0wej.LIZIZ = "取消";
            c0wej.LIZJ = "保存";
            c0wej.LIZLLL = new C0WEG() { // from class: X.0oio
                @Override // X.C0WEG
                public final void LIZJ(List<Integer> selectedIndex) {
                    Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
                }

                @Override // X.C0WEG
                public final void LIZLLL(List selectedIndex) {
                    Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
                }

                @Override // X.C0WEG
                public final void LIZ(List<Integer> selectedIndex) {
                    Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
                    AnnouncementViewModel announcementViewModel = this.LIZ.viewModel;
                    if (announcementViewModel != null) {
                        announcementViewModel.Zk1();
                    }
                }

                @Override // X.C0WEG
                public final void LIZIZ(List<Integer> selectedIndex) {
                    AnnouncementInfo value3;
                    NextLiveData<AnnouncementInfo> nextLiveData;
                    Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
                    try {
                        long jLongValue = this.LIZ.fanGroupMentionTimeList.get(selectedIndex.get(0).intValue()).longValue();
                        ALogger.d(this.LIZ.getLogTag(), "fanGroupTime picker:pick " + jLongValue);
                        AnnouncementViewModel announcementViewModel = this.LIZ.viewModel;
                        if (announcementViewModel != null && jLongValue > 0) {
                            AnnouncementInfo value4 = announcementViewModel.f6226m.getValue();
                            if (value4 != null) {
                                value4.groupRemindTime = Long.valueOf(jLongValue);
                            }
                            AnnouncementInfo value5 = announcementViewModel.f6226m.getValue();
                            if (value5 != null) {
                                value5.editFanGroupRemindTime = true;
                            }
                        }
                        AnnouncementSettingDialog2 announcementSettingDialog2 = this.LIZ;
                        AnnouncementViewModel announcementViewModel2 = announcementSettingDialog2.viewModel;
                        if (announcementViewModel2 != null && (nextLiveData = announcementViewModel2.f6226m) != null) {
                            value3 = nextLiveData.getValue();
                        } else {
                            value3 = null;
                        }
                        announcementSettingDialog2.setFanGroupMentionTime(value3);
                        AnnouncementViewModel announcementViewModel3 = this.LIZ.viewModel;
                        if (announcementViewModel3 != null) {
                            announcementViewModel3.Zk1();
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_livenoticetimesave_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("notice_time", String.valueOf(jLongValue))), new Object[0]);
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AnnouncementSettingDialog2$initView$pickerOptions$1$1", "onRightAction", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        ALogger.e(this.LIZ.getLogTag(), "fanGroupTime picker,error :" + e);
                    }
                }
            };
            List<Long> list = this.fanGroupMentionTimeList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("开播前 ");
                sb3.append(jLongValue);
                sb3.append(" 分钟");
                arrayList.add(StringBuilderCache.release(sb3));
            }
            c0wej.LJ = CollectionsKt__CollectionsJVMKt.listOf(arrayList);
            if (!this.isFullScreen && !this.lightTheme) {
                z = true;
            } else {
                z = false;
            }
            c0wej.LJFF = z;
            Context context = getContext();
            if (context != null) {
                c0wei = new C0WEI(context, c0wej);
            } else {
                c0wei = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qdh), new ACListenerS16S0200000_2(this, c0wei, 98));
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wng);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                recyclerView.setAdapter(getMFanGroupAdapter());
                AnnouncementFanGroupAdapter mFanGroupAdapter = getMFanGroupAdapter();
                ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 1027);
                mFanGroupAdapter.getClass();
                mFanGroupAdapter.d = aLambdaS914S0100000_30;
                AnnouncementFanGroupAdapter mFanGroupAdapter2 = getMFanGroupAdapter();
                ALambdaS914S0100000_30 aLambdaS914S0100000_302 = new ALambdaS914S0100000_30(this, 1028);
                mFanGroupAdapter2.getClass();
                mFanGroupAdapter2.e = aLambdaS914S0100000_302;
            }
        } else {
            ALogger.d(this.logTag, "disableFanGroupMention: hide fan group action");
            setMIsFranGroupActionAreaShow(false);
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.ob__res_0x7f0a601c));
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.ba0);
        if (view_$_findCachedViewById7 != null) {
            Boolean value3 = C06A6.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById7, value3.booleanValue());
        }
        _$_findCachedViewById(R.id.qco).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id.qdc)).setTextColor(getThemeInfo().LIZJ);
        ((TextView) _$_findCachedViewById(R.id.qdp)).setTextColor(getThemeInfo().LIZLLL);
        ((TextView) _$_findCachedViewById(R.id._1oo_res_0x7f0ab411)).setTextColor(getThemeInfo().LIZLLL);
        ((TextView) _$_findCachedViewById(R.id._1op_res_0x7f0ab412)).setTextColor(getThemeInfo().LIZLLL);
        ((TextView) _$_findCachedViewById(R.id.qdr)).setTextColor(getThemeInfo().LJ);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.qb9)).setSwitchBackgroundColor(getThemeInfo().LJIJJLI);
        ((TextView) _$_findCachedViewById(R.id.qdb)).setTextColor(getThemeInfo().LJ);
        ((TextView) _$_findCachedViewById(R.id.qda)).setTextColor(getThemeInfo().LJI);
        ((TextView) _$_findCachedViewById(R.id.qc__res_0x7f0a6cda)).setTextColor(getThemeInfo().LJII);
        ((TextView) _$_findCachedViewById(R.id.qb_)).setTextColor(getThemeInfo().LJIIIIZZ);
        ((TextView) _$_findCachedViewById(R.id.qdd)).setTextColor(getThemeInfo().LJ);
        ((TextView) _$_findCachedViewById(R.id.qde)).setTextColor(getThemeInfo().LJI);
        ((TextView) _$_findCachedViewById(R.id.qc__res_0x7f0a6cdd)).setTextColor(getThemeInfo().LJ);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.ch3)).setSwitchBackgroundColor(getThemeInfo().LJIJJLI);
        ((TextView) _$_findCachedViewById(R.id.qdi)).setTextColor(getThemeInfo().LJFF);
        ((TextView) _$_findCachedViewById(R.id.qdh)).setTextColor(getThemeInfo().LJI);
        ((TextView) _$_findCachedViewById(R.id.ba1)).setTextColor(getThemeInfo().LJ);
        ((LiveSwitchButton) _$_findCachedViewById(R.id.baz)).setSwitchBackgroundColor(getThemeInfo().LJIJJLI);
        _$_findCachedViewById(R.id.qdl).setBackground(getThemeInfo().LJIIIZ);
        ((TextView) _$_findCachedViewById(R.id.qdl)).setTextColor(getThemeInfo().LJIIJ);
        if (isEnableSavePublishVideo()) {
            _$_findCachedViewById(R.id.qdq).setBackground(getThemeInfo().LJIIIZ);
            ((TextView) _$_findCachedViewById(R.id.qdq)).setTextColor(getThemeInfo().LJIIJ);
            _$_findCachedViewById(R.id.qdl).setBackground(getSubmitBtnBackground());
            ((TextView) _$_findCachedViewById(R.id.qdl)).setTextColor(getSubmitBtnTextColor());
        }
        _$_findCachedViewById(R.id.qc_).setBackgroundColor(getThemeInfo().LJIIJJI);
        _$_findCachedViewById(R.id.qc__res_0x7f0a6cdc).setBackgroundColor(getThemeInfo().LJIIJJI);
        _$_findCachedViewById(R.id.qb_).setBackground(getThemeInfo().LJIILJJIL);
        _$_findCachedViewById(R.id.ob__res_0x7f0a601a).setBackground(getThemeInfo().LJIILIIL);
        Drawable drawable = getThemeInfo().LJIILL;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ((AppCompatTextView) _$_findCachedViewById(R.id.qda)).setCompoundDrawables(null, null, drawable, null);
        ((TextView) _$_findCachedViewById(R.id.qda)).setCompoundDrawablePadding(C1621630sBy.LIZJ(8.0f));
        ((AppCompatTextView) _$_findCachedViewById(R.id.qdh)).setCompoundDrawables(null, null, drawable, null);
        ((TextView) _$_findCachedViewById(R.id.qdh)).setCompoundDrawablePadding(C1621630sBy.LIZJ(8.0f));
        ((AppCompatTextView) _$_findCachedViewById(R.id.qde)).setCompoundDrawables(null, null, drawable, null);
        ((TextView) _$_findCachedViewById(R.id.qde)).setCompoundDrawablePadding(C1621630sBy.LIZJ(8.0f));
        _$_findCachedViewById(R.id.qc9).setBackgroundColor(getThemeInfo().LJIILLIIL);
        Drawable drawable2 = getThemeInfo().LJIJJ;
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        ((TextView) _$_findCachedViewById(R.id.qc2)).setCompoundDrawables(drawable2, null, null, null);
        ((TextView) _$_findCachedViewById(R.id.qc2)).setTextColor(getThemeInfo().LJIJI);
        Drawable drawable3 = getThemeInfo().LJIJ;
        drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
        ((TextView) _$_findCachedViewById(R.id.qc9)).setCompoundDrawables(drawable3, null, null, null);
        ((TextView) _$_findCachedViewById(R.id.qc9)).setTextColor(getThemeInfo().LJIIZILJ);
        ((ImageView) _$_findCachedViewById(R.id.qce)).setImageDrawable(getThemeInfo().LJJI);
    }

    public final void setBackToSettingPage(boolean z) {
        this.backToSettingPage = z;
    }

    public final void setCalendarManager(CalendarManager calendarManager) {
        this.calendarManager = calendarManager;
    }

    public final void setCloseCallback(InterfaceC1488050oiW interfaceC1488050oiW) {
        this.closeCallback = interfaceC1488050oiW;
    }

    public final void setEnableFanGroupMention(boolean z) {
        this.enableFanGroupMention = z;
    }

    public final void setEnablePublishVideo(boolean z) {
        this.enablePublishVideo = z;
    }

    public final void setFullScreen(boolean z) {
        this.isFullScreen = z;
    }

    public final void setLightTheme(boolean z) {
        this.lightTheme = z;
    }

    public final void setLiveType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveType = str;
    }

    public final void setPreviewExtraLog(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.previewExtraLog = map;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("AnnouncementCreateDialog_full_screen", this.isFullScreen);
        outState.putBoolean("AnnouncementCreateDialog_light_theme", this.lightTheme);
    }

    public final void setMIsFranGroupActionAreaShow(final boolean z) {
        this.mIsFranGroupActionAreaShow = z;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ob__res_0x7f0a601a);
        if (view_$_findCachedViewById != null) {
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0oiy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.ob__res_0x7f0a601a);
                    if (view_$_findCachedViewById2 != null) {
                        UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById2, z);
                    }
                }
            });
        }
    }

    private final void requestCalendarAndInsert(Activity activity) {
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0oiw
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                ToastUtil.centerToast(R.string.__res_0x7f118fab);
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                AnnouncementSettingDialog2 announcementSettingDialog2 = this.LIZ;
                AnnouncementViewModel announcementViewModel = announcementSettingDialog2.viewModel;
                if (announcementViewModel != null) {
                    announcementViewModel.jl1(announcementSettingDialog2.getCalendarManager());
                }
            }
        }, null, TokenCert.Companion.with("bpea-live_announcement_request_calendar"), "android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR");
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r5) {
        /*
            r4 = this;
            android.content.Context r3 = r4.getContext()
            if (r3 == 0) goto L32
            boolean r0 = r4.isFullScreen
            if (r0 == 0) goto L25
            java.lang.String r1 = r4.logTag
            java.lang.String r0 = "onCreateDialog:fullScreen"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            android.app.Dialog r2 = new android.app.Dialog
            int r0 = r4.getTheme()
            r2.<init>(r3, r0)
        L1a:
            android.view.Window r1 = r2.getWindow()
            if (r1 == 0) goto L24
            r0 = 1
            r1.requestFeature(r0)
        L24:
            return r2
        L25:
            java.lang.String r1 = r4.logTag
            java.lang.String r0 = "onCreateDialog:halfScreen"
            com.bytedance.android.live.core.log.ALogger.d(r1, r0)
            android.app.Dialog r2 = super.onCreateDialog(r5)
            if (r2 != 0) goto L1a
        L32:
            android.app.Dialog r2 = super.onCreateDialog(r5)
            if (r2 == 0) goto L24
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int iLJIL = -1;
            attributes.width = -1;
            if (!this.isFullScreen) {
                iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            }
            attributes.height = iLJIL;
            window.setAttributes(attributes);
            window.setSoftInputMode(32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(bundle);
        if (bundle != null) {
            this.isFullScreen = bundle.getBoolean("AnnouncementCreateDialog_full_screen", this.isFullScreen);
            this.lightTheme = bundle.getBoolean("AnnouncementCreateDialog_light_theme", this.lightTheme);
            String str = this.logTag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get fullscreen:");
            sb.append(this.isFullScreen);
            sb.append(",lightTheme:");
            sb.append(this.lightTheme);
            sb.append(" from savedInstanceState");
            ALogger.w(str, StringBuilderCache.release(sb));
        }
        if (this.isFullScreen) {
            setStyle(1, R.style.__res_0x7f120bbd);
        } else {
            setStyle(1, R.style.__res_0x7f120bb7);
        }
        setShouldUseNewPanel(true);
    }

    public final void setFanGroupMentionTime(AnnouncementInfo announcementInfo) {
        ((TextView) _$_findCachedViewById(R.id.qdh)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f118faf));
        if (announcementInfo != null && announcementInfo.groupRemindTime.longValue() > 0) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.qdh);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开播前");
            sb.append(announcementInfo.groupRemindTime);
            sb.append("分钟");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    private final void checkAndRenderFallBackState(AnnouncementInfo announcementInfo) {
        boolean z;
        NextLiveData<Boolean> nextLiveData;
        if (announcementInfo == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (announcementInfo.auditStatus == 1) {
            AnnouncementViewModel announcementViewModel = this.viewModel;
            if (announcementViewModel != null && (nextLiveData = announcementViewModel.w) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            objectRef.element = "公告审核中，请勿重复提交";
            z = true;
        } else {
            z = false;
        }
        if (announcementInfo.available.booleanValue() && announcementInfo.bannedStatus != 1) {
            if (!z) {
                return;
            }
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R.id.qc9);
            if (textView != null) {
                textView.setText("直播公告不可用");
            }
            objectRef.element = "功能暂被停用";
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.qc9);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
        }
        UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qb0));
        UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.qb8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.qb8), new ACListenerS16S0200000_2(objectRef, this, 97));
        String str = this.logTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announcement dialog fallback auditStatus:");
        sb.append(announcementInfo.auditStatus);
        sb.append(",available:");
        sb.append(announcementInfo.available);
        sb.append(",bannedStatus:");
        sb.append(announcementInfo.bannedStatus);
        ALogger.e(str, StringBuilderCache.release(sb));
    }

    public final void renderAnnouncementInfo(AnnouncementInfo announcementInfo) {
        CharSequence text;
        boolean z;
        Boolean bool;
        Boolean boolValueOf;
        NextLiveData<AnnouncementInfo> nextLiveData;
        AnnouncementInfo value;
        List<Long> list;
        NextLiveData<AnnouncementInfo> nextLiveData2;
        AnnouncementInfo value2;
        NextLiveData<AnnouncementInfo> nextLiveData3;
        AnnouncementInfo value3;
        NextLiveData<AnnouncementInfo> nextLiveData4;
        AnnouncementInfo value4;
        TextView textView;
        String strLJJIIJ;
        NextLiveData<Boolean> nextLiveData5;
        NextLiveData<C182W> nextLiveData6;
        NextLiveData<Boolean> nextLiveData7;
        boolean z2;
        NextLiveData<Boolean> nextLiveData8;
        NextLiveData<C182W> nextLiveData9;
        if (announcementInfo == null) {
            return;
        }
        C182W c182wGenerateDateInfo = announcementInfo.generateDateInfo(announcementInfo.scheduledTimeText);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.qb_);
        if (textView2 != null) {
            textView2.setText(announcementInfo.content);
        }
        ((TextView) _$_findCachedViewById(R.id.qb0)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f118f91, Integer.valueOf(announcementInfo.maxEditContentTime)));
        try {
            EditText editText = (EditText) _$_findCachedViewById(R.id.qb_);
            if (editText != null) {
                editText.setSelection(((EditText) _$_findCachedViewById(R.id.qb_)).getText().length());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.ann54", "renann2i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C06A6 c06a6 = C06A6.LIZ;
        if (c06a6.getValue().booleanValue()) {
            Context context = getContext();
            if (context == null || (text = context.getText(R.string.__res_0x7f118e45)) == null) {
                text = "";
            }
        } else {
            text = announcementInfo.tip;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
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
            Object obj = new ClickableSpan() { // from class: X.0oiq
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(this.a.getThemeInfo().LJIIL);
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (this.a.getContext() != null) {
                        C15FL c15fl = AnnouncementInstructionDialog.Companion;
                        Context context2 = this.a.getContext();
                        Intrinsics.checkNotNull(context2);
                        boolean lightTheme = this.a.getLightTheme();
                        c15fl.getClass();
                        C15FL.LIZ(context2, lightTheme);
                        C2359291HGy.LIZLLL().sendLog("livesdk_livenoticecheck_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("check_type", "sample")), new Object[0]);
                    }
                }
            };
            if (!c06a6.getValue().booleanValue()) {
                spannableStringBuilder.append("\r\n");
                spannableStringBuilder.append(C1621630sBy.LJJIII(R.string.__res_0x7f118f92));
            }
            spannableStringBuilder.setSpan(obj, length, length2, 34);
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.qdp);
            if (textView3 != null) {
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.qdp);
        if (textView4 != null) {
            textView4.setText(spannableStringBuilder);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R.id._1oo_res_0x7f0ab411);
        if (textView5 != null) {
            textView5.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView6 = (TextView) _$_findCachedViewById(R.id._1op_res_0x7f0ab412);
        if (textView6 != null) {
            textView6.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (c06a6.getValue().booleanValue()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._1oo_res_0x7f0ab411);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.mkl);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id._1op_res_0x7f0ab412);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(0);
            }
        } else {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._1oo_res_0x7f0ab411);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.mkl);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._1op_res_0x7f0ab412);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
        }
        if (announcementInfo.reachMaxUpdateLimit) {
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.qb_);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setFocusable(false);
            }
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.qb_);
            if (view_$_findCachedViewById6 != null) {
                view_$_findCachedViewById6.setFocusableInTouchMode(false);
            }
            View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.qb_);
            if (view_$_findCachedViewById7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, new ACListenerS40S0100000_2(this, 526));
            }
            View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.qc2);
            if (view_$_findCachedViewById8 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById8);
            }
            View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.qdj);
            if (view_$_findCachedViewById9 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById9);
            }
        }
        int i = announcementInfo.auditStatus;
        Integer numValueOf = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    AnnouncementViewModel announcementViewModel = this.viewModel;
                    if (announcementViewModel != null && (nextLiveData9 = announcementViewModel.o) != null) {
                        nextLiveData9.postValue(c182wGenerateDateInfo);
                    }
                    AnnouncementViewModel announcementViewModel2 = this.viewModel;
                    if (announcementViewModel2 != null && (nextLiveData8 = announcementViewModel2.w) != null) {
                        nextLiveData8.setValue(announcementInfo.switchStatus);
                    }
                    if (announcementInfo.scheduledDate == 0 && announcementInfo.scheduledWeekDays.isEmpty()) {
                        announcementInfo.autoPublishSwitch = 1;
                    }
                    LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.baz);
                    if (liveSwitchButton != null) {
                        Integer num = announcementInfo.autoPublishSwitch;
                        if (num != null && num.intValue() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        liveSwitchButton.setChecked(z2);
                    }
                    View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.qc9);
                    if (view_$_findCachedViewById10 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById10);
                    }
                } else {
                    ((EditText) _$_findCachedViewById(R.id.qb_)).getText().clear();
                    AnnouncementViewModel announcementViewModel3 = this.viewModel;
                    if (announcementViewModel3 != null && (nextLiveData7 = announcementViewModel3.w) != null) {
                        nextLiveData7.setValue(Boolean.FALSE);
                    }
                    c182wGenerateDateInfo.LIZ = null;
                    c182wGenerateDateInfo.LIZJ = "";
                    AnnouncementViewModel announcementViewModel4 = this.viewModel;
                    if (announcementViewModel4 != null && (nextLiveData6 = announcementViewModel4.o) != null) {
                        nextLiveData6.postValue(c182wGenerateDateInfo);
                    }
                    announcementInfo.autoPublishSwitch = 1;
                    LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) _$_findCachedViewById(R.id.baz);
                    if (liveSwitchButton2 != null) {
                        liveSwitchButton2.setChecked(true);
                    }
                    ALogger.w(this.logTag, "clear announce content:outDated");
                }
            } else {
                View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.qc9);
                if (view_$_findCachedViewById11 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById11);
                }
                UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qb0));
                TextView textView7 = (TextView) _$_findCachedViewById(R.id.qc9);
                if (textView7 != null) {
                    textView7.setText("直播公告审核不通过");
                }
                ((EditText) _$_findCachedViewById(R.id.qb_)).getText().clear();
                AnnouncementViewModel announcementViewModel5 = this.viewModel;
                if (announcementViewModel5 != null && (nextLiveData5 = announcementViewModel5.w) != null) {
                    nextLiveData5.setValue(Boolean.FALSE);
                }
                ALogger.w(this.logTag, "clear announce content:not passed");
            }
        } else {
            View view_$_findCachedViewById12 = _$_findCachedViewById(R.id.qc9);
            if (view_$_findCachedViewById12 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById12);
            }
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.qb0));
            TextView textView8 = (TextView) _$_findCachedViewById(R.id.qc9);
            if (textView8 != null) {
                textView8.setText("直播公告审核中");
            }
        }
        LiveSwitchButton liveSwitchButton3 = (LiveSwitchButton) _$_findCachedViewById(R.id.baz);
        if (liveSwitchButton3 != null) {
            liveSwitchButton3.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0oia
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton4, boolean z3) {
                    Integer num2;
                    int i2;
                    AnnouncementSettingDialog2 announcementSettingDialog2 = this.a;
                    AnnouncementViewModel announcementViewModel6 = announcementSettingDialog2.viewModel;
                    if (announcementViewModel6 != null) {
                        AnnouncementInfo value5 = announcementViewModel6.f6226m.getValue();
                        if (value5 != null) {
                            if (z3) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            value5.autoPublishSwitch = i2;
                        }
                        AnnouncementInfo value6 = announcementViewModel6.f6226m.getValue();
                        if (value6 != null) {
                            AnnouncementInfo value7 = announcementViewModel6.f6226m.getValue();
                            Integer num3 = null;
                            if (value7 != null) {
                                num2 = value7.autoPublishSwitch;
                            } else {
                                num2 = null;
                            }
                            AnnouncementViewModel announcementViewModel7 = announcementSettingDialog2.viewModel;
                            if (announcementViewModel7 != null) {
                                num3 = announcementViewModel7.k;
                            }
                            value6.editAutoPublishSwitch = !Intrinsics.areEqual(num2, num3);
                        }
                        announcementViewModel6.Zk1();
                    }
                    if (z3) {
                        ToastUtil.centerToast(R.string.__res_0x7f118e2c);
                    }
                }
            });
        }
        if (this.enableFanGroupMention) {
            LiveSwitchButton liveSwitchButton4 = (LiveSwitchButton) _$_findCachedViewById(R.id.ch3);
            if (liveSwitchButton4 != null) {
                liveSwitchButton4.setEnableDrag(false);
            }
            LiveSwitchButton liveSwitchButton5 = (LiveSwitchButton) _$_findCachedViewById(R.id.ch3);
            if (liveSwitchButton5 != null) {
                liveSwitchButton5.setChecked(announcementInfo.groupSwitch);
            }
            setMIsFranGroupActionAreaShow(announcementInfo.groupSwitch);
        }
        announcementInfo.generateAllGroupIdList();
        getMFanGroupAdapter().setData(announcementInfo.allFanGroupList);
        setFanGroupMentionTime(announcementInfo);
        checkAndRenderFallBackState(announcementInfo);
        AnnouncementViewModel announcementViewModel6 = this.viewModel;
        if (announcementViewModel6 != null && (nextLiveData4 = announcementViewModel6.f6226m) != null && (value4 = nextLiveData4.getValue()) != null && (textView = (TextView) _$_findCachedViewById(R.id.qde)) != null) {
            if (value4.selectedVideoItemIds.size() <= 0) {
                strLJJIIJ = "        ";
            } else {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f118fb4, Integer.valueOf(value4.selectedVideoItemIds.size()));
            }
            textView.setText(strLJJIIJ);
        }
        String requestPage = this.requestPage;
        String liveType = this.liveType;
        AnnouncementViewModel announcementViewModel7 = this.viewModel;
        if (announcementViewModel7 != null && (nextLiveData3 = announcementViewModel7.f6226m) != null && (value3 = nextLiveData3.getValue()) != null) {
            bool = value3.switchStatus;
        } else {
            bool = null;
        }
        AnnouncementViewModel announcementViewModel8 = this.viewModel;
        if (announcementViewModel8 != null && (nextLiveData2 = announcementViewModel8.f6226m) != null && (value2 = nextLiveData2.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value2.groupSwitch);
        } else {
            boolValueOf = null;
        }
        String enterFrom = this.enterFrom;
        AnnouncementViewModel announcementViewModel9 = this.viewModel;
        if (announcementViewModel9 != null && (nextLiveData = announcementViewModel9.f6226m) != null && (value = nextLiveData.getValue()) != null && (list = value.videoItemIds) != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        Map<String, String> previewExtraLog = this.previewExtraLog;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previewExtraLog, "previewExtraLog");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        HashMap map = new HashMap();
        map.put("anchor_id", currentUserIdStr);
        map.put("request_page", requestPage);
        if (liveType.length() > 0) {
            map.put("live_type", liveType);
        }
        if (bool != null) {
            map.put("notice_status", String.valueOf(bool.booleanValue() ? 1 : 0));
        }
        if (boolValueOf != null) {
            map.put("fangroup_status", String.valueOf(boolValueOf.booleanValue() ? 1 : 0));
        }
        map.put("enter_from_merge", enterFrom);
        map.put("enter_from", enterFrom);
        map.put("choose_video_cnt", String.valueOf(numValueOf));
        map.putAll(previewExtraLog);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_setting_all_show", map, new Object[0]);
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
            String str2 = this.enterFrom;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            announcementViewModelLIZ.e = str2;
            String str3 = this.liveType;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            announcementViewModelLIZ.f = str3;
            announcementViewModelLIZ.s.observe(this, new AObjectS167S0100000_30(this, 80));
            announcementViewModelLIZ.f6227t.observe(this, new AObjectS167S0100000_30(this, 81));
            announcementViewModelLIZ.w.observe(this, new AObjectS167S0100000_30(this, 82));
            announcementViewModelLIZ.f6226m.observe(this, new AObjectS167S0100000_30(this, 83));
            announcementViewModelLIZ.n.observe(this, new AObjectS167S0100000_30(this, 84));
            announcementViewModelLIZ.o.observe(this, new AObjectS167S0100000_30(this, 77));
            announcementViewModelLIZ.p.observe(this, new AObjectS167S0100000_30(this, 78));
            announcementViewModelLIZ.q.observe(this, new AObjectS85S0200000_30(this, announcementViewModelLIZ, 2));
            if (isEnableSavePublishVideo()) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.qdq);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                }
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.qdq);
                if (view_$_findCachedViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2$onViewCreated$1$9
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, AnnouncementSettingDialog2$onViewCreated$1$9.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(AnnouncementSettingDialog2$onViewCreated$1$9 announcementSettingDialog2$onViewCreated$1$9, View view2) {
                            String simpleName;
                            String strLJJIII;
                            NextLiveData<AnnouncementInfo> nextLiveData;
                            AnnouncementInfo value;
                            if (announcementSettingDialog2$onViewCreated$1$9.a.isPublishVideoBan()) {
                                UIToastUtil uIToastUtil = UIToastUtil.LIZ;
                                Context context = announcementSettingDialog2$onViewCreated$1$9.a.getContext();
                                AnnouncementViewModel announcementViewModel = announcementSettingDialog2$onViewCreated$1$9.a.viewModel;
                                if (announcementViewModel == null || (nextLiveData = announcementViewModel.f6226m) == null || (value = nextLiveData.getValue()) == null || (strLJJIII = value.stickerBanToast) == null) {
                                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fbc);
                                }
                                Intrinsics.checkNotNull(strLJJIII);
                                UIToastUtil.showTextToast$default(uIToastUtil, context, strLJJIII, 0, false, false, 28, (Object) null);
                            } else {
                                AnnouncementSettingDialog2 announcementSettingDialog2 = announcementSettingDialog2$onViewCreated$1$9.a;
                                AnnouncementViewModel announcementViewModel2 = announcementSettingDialog2.viewModel;
                                if (announcementViewModel2 != null) {
                                    AnnouncementViewModel.dl1(announcementViewModel2, 2, false, true, new ALambdaS914S0100000_30(announcementSettingDialog2, 1029), 6);
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(announcementSettingDialog2$onViewCreated$1$9.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AnnouncementSettingDialog2$onViewCreated$1$9", "com_bytedance_android_livesdk_announcement_AnnouncementSettingDialog2$onViewCreated$1$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
            announcementViewModelLIZ.r.observe(this, new AObjectS167S0100000_30(this, 79));
            AnnouncementViewModel.al1(announcementViewModelLIZ);
        } else {
            announcementViewModelLIZ = null;
        }
        this.viewModel = announcementViewModelLIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        CalendarManager calendarManager;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            calendarManager = new CalendarManager(context);
        } else {
            calendarManager = null;
        }
        this.calendarManager = calendarManager;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3929, viewGroup, false);
    }
}
