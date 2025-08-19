package X;

import X.C0XNL;
import X.C654700PfN;
import X.C656510PiI;
import X.InterfaceC654650PfI;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654700PfN extends AbstractC654630PfG<C656510PiI> {
    public final ViewGroup c;
    public final ViewGroup d;
    public final HSImageView e;
    public final ViewGroup f;
    public final TextView g;
    public final View h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C654700PfN(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwl);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwk);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwm);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwn);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwo);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rwp);
    }

    @Override // X.AbstractC654630PfG
    public final void h2(final int i, C656510PiI c656510PiI) {
        HSImageView hSImageView;
        IMVBaseInfo mvBaseInfo;
        final C656510PiI mvPanel = c656510PiI;
        Intrinsics.checkNotNullParameter(mvPanel, "mvPanel");
        if (mvPanel.LIZIZ) {
            View view = this.h;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        HSImageView hSImageView2 = this.b;
        String coverUrl = null;
        if (hSImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverBg");
            hSImageView2 = null;
        }
        IOrderSingMVInfo iOrderSingMVInfo = mvPanel.LIZ;
        if (iOrderSingMVInfo != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
            coverUrl = mvBaseInfo.getCoverUrl();
        }
        hSImageView2.setImageURI(coverUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interactivesong.panel.InteractiveSongMvPreviewVH$onBind$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ViewEventTracker.onViewClick(view3);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view3);
                } else {
                    OperateMonitor.onClick(view3, InteractiveSongMvPreviewVH$onBind$1.class.getName());
                    LIZ(this, view3);
                }
            }

            public static void LIZ(InteractiveSongMvPreviewVH$onBind$1 interactiveSongMvPreviewVH$onBind$1, View view3) {
                String simpleName;
                C654700PfN c654700PfN = interactiveSongMvPreviewVH$onBind$1.a;
                InterfaceC654650PfI<T> interfaceC654650PfI = c654700PfN.a;
                if (interfaceC654650PfI != 0) {
                    int i2 = i;
                    C656510PiI c656510PiI2 = mvPanel;
                    interfaceC654650PfI.onMvClick(i2, c656510PiI2, c654700PfN, new ALambdaS540S0200000_15(c656510PiI2, c654700PfN, 17));
                }
                mvPanel.LIZIZ = true;
                View view4 = interactiveSongMvPreviewVH$onBind$1.a.h;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(interactiveSongMvPreviewVH$onBind$1.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.interactivesong.pa.InteractiveSongMvPreviewVH$onBind$1", "com_bytedance_android_live_liveinteract_interactivesong_panel_InteractiveSongMvPreviewVH$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        IOrderSingMVInfo iOrderSingMVInfo2 = mvPanel.LIZ;
        if (iOrderSingMVInfo2 != null && iOrderSingMVInfo2.isHighQuality()) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ViewGroup viewGroup2 = this.d;
            if (viewGroup2 != null) {
                viewGroup2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863b9));
            }
            if (mvPanel.LIZ.isLocked() && (hSImageView = this.e) != null) {
                hSImageView.setVisibility(0);
            }
        } else {
            ViewGroup viewGroup3 = this.c;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        int i2 = mvPanel.LIZJ;
        if (i2 == 1) {
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d32));
                return;
            }
            return;
        }
        if (i2 == 2) {
            ViewGroup viewGroup5 = this.f;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
            TextView textView2 = this.g;
            if (textView2 == null) {
                return;
            }
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d31));
            return;
        }
        ViewGroup viewGroup6 = this.f;
        if (viewGroup6 == null) {
            return;
        }
        viewGroup6.setVisibility(8);
    }
}
