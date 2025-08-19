package Y;

import X.AbstractC747590TEc;
import X.C04AA;
import X.C0TEX;
import X.C0XNL;
import X.C1386110m46;
import X.C1386130m48;
import X.C287540B8r;
import X.C556170Lkq;
import X.C746740TAv;
import X.C747060TCb;
import X.C747570TEa;
import X.C747580TEb;
import X.C747720TEp;
import X.C747760TEt;
import X.InterfaceC747050TCa;
import X.InterfaceC747680TEl;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingHolderType;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AnchorsSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.videosync.utils.VideoSyncEventHelper;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ACListenerS19S0300000_18 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS19S0300000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0300000_18.class.getName());
            LIZ$0(aCListenerS19S0300000_18, view);
        }
    }

    public static final void onClick$1(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS19S0300000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0300000_18.class.getName());
            LIZ$1(aCListenerS19S0300000_18, view);
        }
    }

    public static final void onClick$2(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS19S0300000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0300000_18.class.getName());
            LIZ$2(aCListenerS19S0300000_18, view);
        }
    }

    public static final void onClick$3(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS19S0300000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0300000_18.class.getName());
            LIZ$3(aCListenerS19S0300000_18, view);
        }
    }

    public static final void onClick$4(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS19S0300000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS19S0300000_18.class.getName());
            LIZ$4(aCListenerS19S0300000_18, view);
        }
    }

    public static void LIZ$0(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        Context baseContext;
        FragmentActivity fragmentActivity;
        ContextWrapper contextWrapper;
        Function0<Unit> function0 = ((C746740TAv) aCListenerS19S0300000_18.l0).LJI;
        String simpleName = null;
        if (function0 != null) {
            Intrinsics.checkNotNull(function0);
            function0.invoke();
        } else if (((C747060TCb) aCListenerS19S0300000_18.l1).c == PublishSettingHolderType.SAVE_LOCAL_HOLDER.ordinal() && !TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ() && !CreativePermissionManager.LJFF(9, ((C747060TCb) aCListenerS19S0300000_18.l1).d.getContext())) {
            C747060TCb c747060TCb = (C747060TCb) aCListenerS19S0300000_18.l1;
            C746740TAv c746740TAv = (C746740TAv) aCListenerS19S0300000_18.l0;
            InterfaceC747050TCa interfaceC747050TCa = (InterfaceC747050TCa) aCListenerS19S0300000_18.l2;
            Context context = c747060TCb.itemView.getContext();
            if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if ((baseContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) baseContext) != null) {
                Lazy lazy = RecordPermissionMob.LIZ;
                RecordPermissionMob.LIZLLL(Boolean.FALSE);
                CreativePermissionManager.LJJII(fragmentActivity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new ALambdaS241S0300000_18(interfaceC747050TCa, c747060TCb, c746740TAv, 36), AFLambdaS375S0000000_18.get$arr$(97), new ALambdaS491S0200000_18(fragmentActivity, interfaceC747050TCa, 58));
            }
        } else {
            ((C747060TCb) aCListenerS19S0300000_18.l1).j2((C746740TAv) aCListenerS19S0300000_18.l0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0300000_18.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.SimpleAnchorViewHolder$bind$1", "com_ss_android_ugc_aweme_shortvideo_ui_SimpleAnchorViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        String string;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String simpleName;
        AbstractC747590TEc abstractC747590TEc = ((C0TEX) aCListenerS19S0300000_18.l0).LIZLLL;
        if (abstractC747590TEc instanceof C747570TEa) {
            string = ((BasePublishSwitchSettingItem) aCListenerS19S0300000_18.l1).LIZIZ.getActivity().getString(((C747570TEa) ((C0TEX) aCListenerS19S0300000_18.l0).LIZLLL).LIZ);
        } else if (abstractC747590TEc instanceof C747580TEb) {
            string = ((C747580TEb) abstractC747590TEc).LIZ;
        } else if (abstractC747590TEc == null) {
            string = "";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNull(string);
        BasePublishSwitchSettingItem basePublishSwitchSettingItem = (BasePublishSwitchSettingItem) aCListenerS19S0300000_18.l1;
        RemoteImageView remoteImageView = (RemoteImageView) aCListenerS19S0300000_18.l2;
        FragmentActivity activity = basePublishSwitchSettingItem.LIZIZ.getActivity();
        C1386130m48 c1386130m48 = new C1386130m48();
        c1386130m48.LIZ.LJFF = true;
        int i = -1;
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
        }
        c1386130m48.LIZ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        c1386130m48.LIZ.LJIIL = string;
        if (TiktokSkinHelper.isNightMode()) {
            i = ViewCompat.MEASURED_STATE_MASK;
        }
        c1386130m48.LIZIZ(i);
        int i2 = -((int) C556170Lkq.LIZIZ(10));
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LJII = i2;
        c1386110m46.LJIIIIZZ = 0.0f;
        c1386110m46.LJ = true;
        c1386110m46.LJIJI = true;
        c1386110m46.LJIIZILJ = false;
        c1386110m46.LJJII = false;
        CreativeStylePopoverFactory.LIZ(activity, 1672, c1386130m48).LJIILIIL(remoteImageView, 48, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0300000_18.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.ba.BasePublishSwitchSettingItem$onCreateView$1$1$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_base_BasePublishSwitchSettingItem$onCreateView$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        String simpleName;
        aCListenerS19S0300000_18.getClass();
        VideoSyncEventHelper videoSyncEventHelper = VideoSyncEventHelper.LIZ;
        PublishData publishData = ((VideoSyncSettingItemV2) aCListenerS19S0300000_18.l0).LIZ;
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        VideoSyncEventHelper.LIZJ(videoSyncEventHelper, "video_synchro_tips_click", publishData);
        ((VideoSyncSettingItemV2) aCListenerS19S0300000_18.l0).LJJIIJ((View) aCListenerS19S0300000_18.l1, (C747720TEp) aCListenerS19S0300000_18.l2, "tips");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0300000_18.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.VideoSyncSettingItemV2$onDataChangedForSyncToToutiaoTips$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_VideoSyncSettingItemV2$onDataChangedForSyncToToutiaoTips$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        String simpleName;
        ((C04AA) aCListenerS19S0300000_18.l0).setVisibility(8);
        ((AnchorsSettingItem) aCListenerS19S0300000_18.l1).LJJIII().getHideTCPoiLayerView().setValue(Boolean.TRUE);
        InterfaceC747680TEl interfaceC747680TEl = (InterfaceC747680TEl) ((AnchorsSettingItem) aCListenerS19S0300000_18.l1).LJIILLIIL.getValue();
        if (interfaceC747680TEl != null) {
            interfaceC747680TEl.ZX();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with((FragmentActivity) aCListenerS19S0300000_18.l2);
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2, Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AnchorsSettingItem) aCListenerS19S0300000_18.l1).LIZIZ.getActivity(), R.color.__res_0x7f061bd2)) / 255.0f);
        immersionBarWith.init();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0300000_18.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.AnchorsSettingItem$showReadPacketLayers$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_AnchorsSettingItem$showReadPacketLayers$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS19S0300000_18 aCListenerS19S0300000_18, View view) {
        boolean z;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS19S0300000_18.l0)) {
            C287540B8r c287540B8r = ((C747760TEt) aCListenerS19S0300000_18.l1).LIZIZ;
            boolean z2 = !c287540B8r.LIZ;
            c287540B8r.LIZ = z2;
            ((DmtSettingSwitch) aCListenerS19S0300000_18.l2).setChecked(z2);
            VideoSyncEventHelper videoSyncEventHelper = VideoSyncEventHelper.LIZ;
            C747760TEt c747760TEt = (C747760TEt) aCListenerS19S0300000_18.l1;
            VideoSyncEventHelper.LIZ(c747760TEt.LIZJ, "", c747760TEt.LIZIZ.LIZ);
            C747760TEt c747760TEt2 = (C747760TEt) aCListenerS19S0300000_18.l1;
            if (c747760TEt2.LIZIZ.LIZ) {
                String string = ((DmtSettingSwitch) aCListenerS19S0300000_18.l2).getContext().getString(R.string.__res_0x7f118cbc);
                Intrinsics.checkNotNull(string);
                if (string.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Boolean.valueOf(z).booleanValue()) {
                    string = null;
                }
                if (string == null) {
                    string = ((DmtSettingSwitch) aCListenerS19S0300000_18.l2).getContext().getString(R.string.__res_0x7f118cbc);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                String string2 = ((DmtSettingSwitch) aCListenerS19S0300000_18.l2).getContext().getString(R.string.__res_0x7f118cbb);
                Intrinsics.checkNotNull(string2);
                if (string2.length() <= 0) {
                    string2 = ((DmtSettingSwitch) aCListenerS19S0300000_18.l2).getContext().getString(R.string.__res_0x7f118cbb);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                C747760TEt.LIZIZ(c747760TEt2, string, string2, null, new ALambdaS849S0100000_18((C747760TEt) aCListenerS19S0300000_18.l1, 305), 4);
                PublishData publishData = ((C747760TEt) aCListenerS19S0300000_18.l1).LIZJ;
                Intrinsics.checkNotNullParameter(publishData, "publishData");
                VideoSyncEventHelper.LIZJ(videoSyncEventHelper, "video_synchro_remember_last_choice_toast_show", publishData);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS19S0300000_18.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid175.ui.VideoSyncPanelView$initView$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_videosync_ui_VideoSyncPanelView$initView$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS19S0300000_18(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ACListenerS19S0300000_18(VideoSyncSettingItemV2 videoSyncSettingItemV2, View view, DisplayPosition displayPosition, int i, C747720TEp c747720TEp, int i2) {
        this.$t = i2;
        this.l0 = videoSyncSettingItemV2;
        this.l1 = view;
        this.l2 = c747720TEp;
    }
}
