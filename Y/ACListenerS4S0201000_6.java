package Y;

import X.C0B4X;
import X.C0B5U;
import X.C0BCJ;
import X.C0BD5;
import X.C0BDP;
import X.C0BDQ;
import X.C0BJ1;
import X.C0BOB;
import X.C0BOG;
import X.C0BTH;
import X.C0O3L;
import X.C0XNL;
import X.C1472130oIq;
import X.C197347123a;
import X.C295200Bat;
import X.C301030BkI;
import X.C309360Bxj;
import X.C310470BzW;
import X.C550930LcO;
import X.InterfaceC1162204Zt;
import X.InterfaceC2281811ECy;
import X.InterfaceC290340BJl;
import X.InterfaceC310640Bzn;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.highlight.indicator.LiveDuxCarouselIndicator;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.flowlayout.TagFlowLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.CardItemHolder;
import com.ss.android.ugc.aweme.im.format.rips.personalcard.FormatPersonalCardCellUIV2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS22S0010000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS4S0201000_6 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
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
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$0(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$1(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$10(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$10(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$11(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$11(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$2(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$3(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$4(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$5(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$6(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$7(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$7(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$8(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$8(aCListenerS4S0201000_6, view);
        }
    }

    public static final void onClick$9(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS4S0201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0201000_6.class.getName());
            LIZ$9(aCListenerS4S0201000_6, view);
        }
    }

    public static void LIZ$2(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        if (((LiveDuxCarouselIndicator) aCListenerS4S0201000_6.l0).getDotsClickable() && aCListenerS4S0201000_6.i2 < ((InterfaceC2281811ECy) aCListenerS4S0201000_6.l1).getCount()) {
            ((InterfaceC2281811ECy) aCListenerS4S0201000_6.l1).setCurrentItem(aCListenerS4S0201000_6.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.highlight.ind1.LiveDuxCarouselIndicator$addDot$2", "com_bytedance_android_livesdk_interactivity_api_highlight_indicator_LiveDuxCarouselIndicator$addDot$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        ((TagFlowLayout) aCListenerS4S0201000_6.l0).doSelect((C0O3L) aCListenerS4S0201000_6.l1, aCListenerS4S0201000_6.i2);
        C0B4X tagClickListener = ((TagFlowLayout) aCListenerS4S0201000_6.l0).getTagClickListener();
        if (tagClickListener != null) {
            tagClickListener.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.com2.uik.flowlayout.TagFlowLayout$changeAdapter$1", "com_bytedance_commerce_uikit_flowlayout_TagFlowLayout$changeAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        C0BCJ c0bcj = ((C301030BkI) aCListenerS4S0201000_6.l0).d;
        int i = aCListenerS4S0201000_6.i2;
        RemoteImageView remoteImageViewH2 = ((CardItemHolder) aCListenerS4S0201000_6.l1).h2();
        Intrinsics.checkNotNullExpressionValue(remoteImageViewH2, "<get-cover>(...)");
        c0bcj.LIZ(i, remoteImageViewH2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ly.horizontallist.CardAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_hotspot_lynx_horizontallist_CardAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        if (((C1472130oIq) aCListenerS4S0201000_6.l0).b.isChecked()) {
            InterfaceC290340BJl interfaceC290340BJl = ((ShelfManagementCardListAdapterV2) aCListenerS4S0201000_6.l1).d;
            if (interfaceC290340BJl != null) {
                interfaceC290340BJl.onSelected(aCListenerS4S0201000_6.i2);
            }
        } else {
            InterfaceC290340BJl interfaceC290340BJl2 = ((ShelfManagementCardListAdapterV2) aCListenerS4S0201000_6.l1).d;
            if (interfaceC290340BJl2 != null) {
                interfaceC290340BJl2.LIZ(aCListenerS4S0201000_6.i2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.management.v.ShelfManagementCardListAdapterV2$ShelfManagementCardItemViewHolder$onBindViewHolder$1", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_management_view_ShelfManagementCardListAdapterV2$ShelfManagementCardItemViewHolder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        ((C550930LcO) aCListenerS4S0201000_6.l0).LLLLIL(aCListenerS4S0201000_6.i2);
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C0BJ1) aCListenerS4S0201000_6.l1).itemView, R.id.rm__res_0x7f0a74ac)).setChecked(((C550930LcO) aCListenerS4S0201000_6.l0).h.contains(Integer.valueOf(aCListenerS4S0201000_6.i2)));
        C550930LcO c550930LcO = (C550930LcO) aCListenerS4S0201000_6.l0;
        boolean zIsChecked = ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C0BJ1) aCListenerS4S0201000_6.l1).itemView, R.id.rm__res_0x7f0a74ac)).isChecked();
        c550930LcO.getClass();
        CreativeMonitorExperiment.LJII("select_download_content", new ALambdaS22S0010000_12(zIsChecked, 14));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ui.MultiImageAdapter$onBindViewHolder$1", "com_ss_android_ugc_gamora_editor_image_ui_MultiImageAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        ((C550930LcO) aCListenerS4S0201000_6.l0).LLLLIL(aCListenerS4S0201000_6.i2);
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C0BJ1) aCListenerS4S0201000_6.l1).itemView, R.id.rm__res_0x7f0a74ac)).setChecked(((C550930LcO) aCListenerS4S0201000_6.l0).h.contains(Integer.valueOf(aCListenerS4S0201000_6.i2)));
        C550930LcO c550930LcO = (C550930LcO) aCListenerS4S0201000_6.l0;
        boolean zIsChecked = ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C0BJ1) aCListenerS4S0201000_6.l1).itemView, R.id.rm__res_0x7f0a74ac)).isChecked();
        c550930LcO.getClass();
        CreativeMonitorExperiment.LJII("select_download_content", new ALambdaS22S0010000_12(zIsChecked, 14));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.ui.MultiImageAdapter$onBindViewHolder$2", "com_ss_android_ugc_gamora_editor_image_ui_MultiImageAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        aCListenerS4S0201000_6.getClass();
        String str = ((CGMapJumpEditorTool) aCListenerS4S0201000_6.l0).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadSuccess: ");
        sb.append(((CGMapJumpEditorTool) aCListenerS4S0201000_6.l0).i);
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        if (!((CGMapJumpEditorTool) aCListenerS4S0201000_6.l0).i) {
            Downloader.getInstance((Context) aCListenerS4S0201000_6.l1).cancel(aCListenerS4S0201000_6.i2, true);
            ((CGMapJumpEditorTool) aCListenerS4S0201000_6.l0).i = false;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS4S0201000_6.toString());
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CGMapJumpEditorTool$downloadAndShareVideo$2", "com_bytedance_gamecp_cloudgame_impl_helper_CGMapJumpEditorTool$downloadAndShareVideo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS4S0201000_6 r4, android.view.View r5) {
        /*
            java.lang.Object r1 = r4.l0
            X.0BM7 r1 = (X.C0BM7) r1
            boolean r0 = r1.j
            if (r0 != 0) goto L34
            int r0 = r4.i2
            if (r0 >= 0) goto L20
            java.util.List<java.lang.Integer> r0 = r1.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            java.lang.Object r0 = r4.l0
            X.0BM7 r0 = (X.C0BM7) r0
            int r0 = r0.b
            if (r1 < r0) goto L20
            goto L34
        L20:
            java.lang.Object r0 = r4.l0
            X.0BM7 r0 = (X.C0BM7) r0
            kotlin.jvm.functions.Function2<? super android.view.View, ? super java.lang.String, kotlin.Unit> r1 = r0.k
            if (r1 == 0) goto L34
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.Object r0 = r4.l1
            X.0BM5 r0 = (X.C0BM5) r0
            java.lang.String r0 = r0.e
            r1.invoke(r5, r0)
        L34:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L83
            r2.<init>()     // Catch: java.lang.Exception -> L83
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            if (r5 == 0) goto L66
            goto L68
        L66:
            r0 = 0
            goto L70
        L68:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L83
        L70:
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            r2.append(r3)     // Catch: java.lang.Exception -> L83
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L83
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L83
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L83
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fe.met.up.ImageChooseAdapter$onBindViewHolder$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS4S0201000_6.LIZ$5(Y.ACListenerS4S0201000_6, android.view.View):void");
    }

    public static void LIZ$7(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        LinearLayoutManager linearLayoutManager;
        int i = aCListenerS4S0201000_6.i2;
        C0BDQ c0bdq = (C0BDQ) aCListenerS4S0201000_6.l0;
        int i2 = c0bdq.e;
        String simpleName = null;
        if (i != i2) {
            if (i != i2) {
                c0bdq.e = i;
                c0bdq.notifyItemChanged(i2);
                c0bdq.notifyItemChanged(c0bdq.e);
                C0BDP c0bdp = c0bdq.c;
                if (c0bdp != null) {
                    ((ArrayList) c0bdq.a).get(i);
                    c0bdp.LLZZZZ(i);
                }
            }
            RecyclerView recyclerView = ((FormatPersonalCardCellUIV2) aCListenerS4S0201000_6.l1).tabListView;
            if (recyclerView != null) {
                int i3 = aCListenerS4S0201000_6.i2;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int width = recyclerView.getWidth();
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i3);
                    if (viewFindViewByPosition != null) {
                        linearLayoutManager.scrollToPositionWithOffset(i3, (width - viewFindViewByPosition.getWidth()) / 2);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.personalcard.FormatPersonalCardCellUIV2$PersonalTabAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_im_format_rips_personalcard_FormatPersonalCardCellUIV2$PersonalTabAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        C0BOB c0bob = (C0BOB) aCListenerS4S0201000_6.l0;
        C0BOG c0bog = (C0BOG) aCListenerS4S0201000_6.l1;
        Intrinsics.checkNotNull(c0bog);
        int i = aCListenerS4S0201000_6.i2;
        c0bob.getClass();
        if (c0bog.LJIIL > 0) {
            c0bob.x.LIZIZ(c0bog, SelectSource.OpenVideoSource);
            if (c0bob.x.LIZIZ.size() == c0bob.x.LIZ - 1) {
                c0bob.notifyDataSetChanged();
            } else if (i != -1) {
                c0bob.notifyItemChanged(i);
                Iterator<C0BOG> it = c0bob.x.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0BOG next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    c0bob.notifyItemChanged(next.LJIILIIL);
                }
            } else {
                c0bob.notifyItemChanged(c0bog.LJIILIIL);
            }
        } else if (!c0bob.x.LIZIZ.contains(c0bog)) {
            c0bob.x.LIZ(c0bog, SelectSource.OpenVideoSource);
            c0bob.notifyItemChanged(i);
            if (c0bob.x.LIZIZ.size() == c0bob.x.LIZ) {
                c0bob.notifyDataSetChanged();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.OpenVideoAdapter$bindOpenViewHolder$1", "com_ss_android_ugc_aweme_openplatform_cardmanagement_OpenVideoAdapter$bindOpenViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) {
        String simpleName;
        C0B5U c0b5u = ((C0BD5) aCListenerS4S0201000_6.l0).b;
        if (c0b5u != null) {
            c0b5u.LIZ((C0BOG) aCListenerS4S0201000_6.l1);
        }
        C0BD5 c0bd5 = (C0BD5) aCListenerS4S0201000_6.l0;
        int i = c0bd5.d;
        if (i != aCListenerS4S0201000_6.i2) {
            c0bd5.notifyItemChanged(i);
            ((C0BD5) aCListenerS4S0201000_6.l0).LLLLIL(aCListenerS4S0201000_6.i2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.mix7.OpenVideoMixedAdapter$OpenVideoMixedViewHolder$bind$1", "com_ss_android_ugc_aweme_openplatform_cardmanagement_mixed_OpenVideoMixedAdapter$OpenVideoMixedViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS4S0201000_6 aCListenerS4S0201000_6, View view) throws Resources.NotFoundException {
        String str;
        IRoom value;
        String str2;
        String string;
        VoiceLiveThemeAdapter voiceLiveThemeAdapter = (VoiceLiveThemeAdapter) aCListenerS4S0201000_6.l0;
        List list = CollectionsKt___CollectionsKt.toList(voiceLiveThemeAdapter.f);
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) aCListenerS4S0201000_6.l1;
        int i = aCListenerS4S0201000_6.i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String simpleName = null;
        if (list != null && i >= 0 && i < list.size()) {
            IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) list.get(i);
            int i2 = 0;
            boolean z = false;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (IVoiceLiveThemeKt.isConfig((IVoiceLiveTheme) obj)) {
                    z = true;
                }
                i2 = i3;
            }
            if (iVoiceLiveTheme.getImageType() == -1) {
                InterfaceC310640Bzn interfaceC310640Bzn = voiceLiveThemeAdapter.c;
                if (interfaceC310640Bzn != null) {
                    interfaceC310640Bzn.addTheme();
                }
            } else if (z && !IVoiceLiveThemeKt.isConfig(iVoiceLiveTheme)) {
                Resources resources = voiceLiveThemeAdapter.a.getResources();
                if (resources != null) {
                    string = resources.getString(R.string.__res_0x7f11b13a);
                } else {
                    string = null;
                }
                ToastUtil.centerToast(string);
                InterfaceC310640Bzn interfaceC310640Bzn2 = voiceLiveThemeAdapter.c;
                if (interfaceC310640Bzn2 != null) {
                    interfaceC310640Bzn2.onError(2);
                }
            } else {
                String str3 = voiceLiveThemeAdapter.e;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                linkedHashMap.put("pic_uri", iVoiceLiveTheme.getImageUri());
                linkedHashMap.put("template_id", String.valueOf(iVoiceLiveTheme.getId()));
                linkedHashMap.put("play_mode", C295200Bat.LIZ());
                C310470BzW.LIZJ(linkedHashMap);
                C0BTH.LIZ.getClass();
                C0BTH.LJ(linkedHashMap);
                int formatType = iVoiceLiveTheme.getFormatType();
                String str4 = "";
                if (formatType != 1) {
                    if (formatType != 2) {
                        str = "";
                    } else {
                        str = "dynamic";
                    }
                } else {
                    str = "static";
                }
                linkedHashMap.put("pic_type", str);
                String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
                if (functionType2 != null) {
                    str4 = functionType2;
                }
                linkedHashMap.put("function_type2", str4);
                linkedHashMap.put("template_id", String.valueOf(Long.valueOf(iVoiceLiveTheme.getId())));
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (value != null) {
                    linkedHashMap.put("event_page", "live_take_detail");
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_click", linkedHashMap, IRoom.class);
                } else {
                    int bgType = iVoiceLiveTheme.getBgType();
                    if (bgType != 3 && bgType != 4) {
                        str2 = "voice_live";
                    } else {
                        str2 = "video_live";
                    }
                    linkedHashMap.put("live_type", str2);
                    if (str3 == null) {
                        str3 = "live_take_page";
                    }
                    linkedHashMap.put("event_page", str3);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_click", linkedHashMap, new Object[0]);
                }
                if (voiceLiveThemeAdapter.g == i) {
                    InterfaceC310640Bzn interfaceC310640Bzn3 = voiceLiveThemeAdapter.c;
                    if (interfaceC310640Bzn3 != null) {
                        interfaceC310640Bzn3.onError(4);
                    }
                } else {
                    long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis() / 1000;
                    long startTime = iVoiceLiveTheme.getStartTime();
                    long endTime = iVoiceLiveTheme.getEndTime();
                    if (endTime != 0 && (startTime > jCurrentTimeMillis || endTime <= jCurrentTimeMillis)) {
                        ToastUtil.centerToast("当前主题已过期");
                        InterfaceC310640Bzn interfaceC310640Bzn4 = voiceLiveThemeAdapter.c;
                        if (interfaceC310640Bzn4 != null) {
                            interfaceC310640Bzn4.onError(1);
                        }
                    } else {
                        int adapterPosition = holder.getAdapterPosition();
                        voiceLiveThemeAdapter.g = adapterPosition;
                        InterfaceC310640Bzn interfaceC310640Bzn5 = voiceLiveThemeAdapter.c;
                        if (interfaceC310640Bzn5 != null) {
                            interfaceC310640Bzn5.onThemeSelect(iVoiceLiveTheme, adapterPosition);
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0201000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.the.VoiceLiveThemeAdapter$onBindViewHolder$1", "com_bytedance_android_live_broadcast_dialog_theme_VoiceLiveThemeAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0201000_6(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
