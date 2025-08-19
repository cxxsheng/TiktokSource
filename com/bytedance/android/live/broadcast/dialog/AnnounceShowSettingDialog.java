package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.C09B5;
import X.C0USR;
import X.C1488420oj7;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C189F;
import X.C189H;
import X.C212779188o;
import X.C212780188p;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1621510sBm;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS125S0100000_38;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupAdapter;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class AnnounceShowSettingDialog extends AnnounceBaseDialog {
    public static final C212779188o Companion = new C212779188o();
    public static final String TAG = "AnnounceShowSettingDialog";
    public View autoPublishLayout;
    public final int backIvVisible;
    public LiveSwitchButton fansClubNotifySwitch;
    public View fansGroup;
    public TextView fansGroupChooseCount;
    public RecyclerView fansGroupList;
    public TextView fansGroupRemindTime;
    public LiveSwitchButton highLightSwitch;
    public View layoutPersonPageSetting;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int closeButtonVisible = 8;
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final Drawable background = C1621630sBy.LJIIJJI(R.color.__res_0x7f061c7f);
    public boolean firstShow = true;
    public final Lazy mFanGroupAdapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(NitaOptAB.OPEN_ALL));
    public final List<Long> fanGroupMentionTimeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{10L, 20L, 30L, 40L, 60L, 90L, 120L});

    @JvmStatic
    public static final void open(C212780188p c212780188p) {
        Companion.getClass();
        C212779188o.LIZ(c212780188p);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        return "展示设置";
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
    public Drawable getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    public final boolean getFirstShow() {
        return this.firstShow;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final AnnouncementFanGroupAdapter getMFanGroupAdapter() {
        return (AnnouncementFanGroupAdapter) this.mFanGroupAdapter$delegate.getValue();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof C1488420oj7) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceShowSettingViewModel");
            C1488420oj7 c1488420oj7 = (C1488420oj7) announceVM;
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ(c1488420oj7.jl1(), new ALambdaS927S0100000_43(this, 72)), c1488420oj7.f);
            C951570alE c951570alE = c1488420oj7.l;
            KProperty<?>[] kPropertyArr = C1488420oj7.p;
            RxUtilKt.LIZIZ(DataContextExtensionKt.LIZ((InterfaceC1162204Zt) c951570alE.LIZ(c1488420oj7, kPropertyArr[1]), new ALambdaS890S0100000_6(this, 20)), c1488420oj7.f);
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c1488420oj7.f3397m.LIZ(c1488420oj7, kPropertyArr[2])).onEvent().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 6), 3)), c1488420oj7.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initFansGroupNotifyClick() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog.initFansGroupNotifyClick():void");
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveSwitchButton liveSwitchButton;
        LiveSwitchButton liveSwitchButton2;
        TextView textView;
        RecyclerView recyclerView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AnnouncementInfo value;
        C09B5<AnnouncementInfo> c09b5;
        View contentView = getContentView();
        List<AnnouncementFanGroupInfo> list = null;
        if (contentView != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.ba0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.autoPublishLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View contentView2 = getContentView();
        if (contentView2 != null) {
            liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView2, R.id.baz);
        } else {
            liveSwitchButton = null;
        }
        this.highLightSwitch = liveSwitchButton;
        View contentView3 = getContentView();
        if (contentView3 != null) {
            liveSwitchButton2 = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView3, R.id.ch3);
        } else {
            liveSwitchButton2 = null;
        }
        this.fansClubNotifySwitch = liveSwitchButton2;
        View contentView4 = getContentView();
        if (contentView4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView4, R.id._1_q_res_0x7f0ab7ae);
        } else {
            textView = null;
        }
        this.fansGroupRemindTime = textView;
        View contentView5 = getContentView();
        if (contentView5 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView5, R.id.wng);
        } else {
            recyclerView = null;
        }
        this.fansGroupList = recyclerView;
        View contentView6 = getContentView();
        if (contentView6 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView6, R.id._1_p_res_0x7f0ab7ad);
        } else {
            textView2 = null;
        }
        this.fansGroupChooseCount = textView2;
        View contentView7 = getContentView();
        if (contentView7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView7, R.id.ob7);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.fansGroup = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.autoPublishLayout;
        if (view != null) {
            view.setVisibility(8);
        }
        LiveSwitchButton liveSwitchButton3 = this.highLightSwitch;
        if (liveSwitchButton3 != null) {
            liveSwitchButton3.setEnableDrag(false);
        }
        LiveSwitchButton liveSwitchButton4 = this.fansClubNotifySwitch;
        if (liveSwitchButton4 != null) {
            liveSwitchButton4.setEnableDrag(false);
        }
        ImageView backIv = getBackIv();
        if (backIv != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backIv, new ACListenerS43S0100000_6(this, 66));
        }
        LiveSwitchButton liveSwitchButton5 = this.highLightSwitch;
        if (liveSwitchButton5 != null) {
            liveSwitchButton5.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0BFp
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton6, boolean z) {
                    AbstractC212786188v announceVM = this.a.getAnnounceVM();
                    if (announceVM != null) {
                        announceVM.el1(new C289330BFo(z));
                    }
                }
            });
        }
        AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(getContext());
        if (announcementDataSourceLIZJ != null && (c09b5 = announcementDataSourceLIZJ.b) != null) {
            value = c09b5.getValue();
        } else {
            value = null;
        }
        AnnouncementFanGroupAdapter mFanGroupAdapter = getMFanGroupAdapter();
        if (value != null) {
            list = value.allFanGroupList;
        }
        mFanGroupAdapter.setData(list);
        setFanGroupMentionTime(value);
        initFansGroupNotifyClick();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        boolean z;
        AnnouncementInfo value;
        int size;
        String str;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value2;
        List<Long> list;
        C09B5<AnnouncementInfo> c09b52;
        C09B5<AnnouncementInfo> c09b53;
        AnnouncementInfo value3;
        Integer num;
        Pair pairLIZ = C183P.LIZ(new ALambdaS869S0100000_38(this, 4));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        Integer num2 = null;
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        C1488420oj7.o.getClass();
        C183P.LIZLLL(C1488420oj7.q, c1627510sLS);
        if (getAnnounceVM() instanceof C1488420oj7) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceShowSettingViewModel");
            C1488420oj7 c1488420oj7 = (C1488420oj7) announceVM;
            InterfaceC1162204Zt<C0USR> interfaceC1162204ZtJl1 = c1488420oj7.jl1();
            C0USR value4 = c1488420oj7.jl1().getValue();
            AnnouncementDataSource announcementDataSource = c1488420oj7.h;
            if (announcementDataSource != null && (c09b53 = announcementDataSource.b) != null && (value3 = c09b53.getValue()) != null && (num = value3.autoPublishSwitch) != null && num.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            value4.getClass();
            interfaceC1162204ZtJl1.setValue(new C0USR(z));
            AnnouncementDataSource announcementDataSource2 = c1488420oj7.h;
            if (announcementDataSource2 != null && (c09b52 = announcementDataSource2.b) != null) {
                value = c09b52.getValue();
            } else {
                value = null;
            }
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c1488420oj7.l.LIZ(c1488420oj7, C1488420oj7.p[1]);
            AnnouncementDataSource announcementDataSource3 = c1488420oj7.h;
            if (announcementDataSource3 != null && (c09b5 = announcementDataSource3.b) != null && (value2 = c09b5.getValue()) != null && (list = value2.checkedGroupIdList) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            interfaceC1162304Zu.setValue(Integer.valueOf(size));
            HashMap map = new HashMap();
            if (value != null && value.groupSwitch) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map.put("is_fans_group_remind", str);
            if (value != null) {
                num2 = value.autoPublishSwitch;
            }
            map.put("is_auto_live", String.valueOf(num2));
            map.put("enter_from_merge", C189H.LIZ(Integer.valueOf(c1488420oj7.i)));
            map.put("enter_from", C189H.LIZ(Integer.valueOf(c1488420oj7.i)));
            C189F.LJI("livesdk_live_announce_advance_setting_show", map);
        }
    }

    public final void setFirstShow(boolean z) {
        this.firstShow = z;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d392c, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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

    public final void setFanGroupMentionTime(AnnouncementInfo announcementInfo) {
        TextView textView;
        TextView textView2 = this.fansGroupRemindTime;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118faf));
        }
        if (announcementInfo != null && announcementInfo.groupRemindTime.longValue() > 0 && (textView = this.fansGroupRemindTime) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开播前");
            sb.append(announcementInfo.groupRemindTime);
            sb.append("分钟");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setFansGroupVisibility(int i) {
        _$_findCachedViewById(R.id.f_u).setVisibility(i);
        _$_findCachedViewById(R.id.ob__res_0x7f0a601a).setVisibility(i);
        _$_findCachedViewById(R.id.d_p_res_0x7f0a2033).setVisibility(i);
        _$_findCachedViewById(R.id.ob_).setVisibility(i);
    }
}
