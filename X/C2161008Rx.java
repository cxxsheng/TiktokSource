package X;

import Y.ACListenerS42S0100000_4;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.FeedShopCardStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SpuInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2161008Rx {
    public final ViewGroup LIZ;
    public final InterfaceC2154508Pk LIZIZ;
    public final SmartImageView LIZJ;
    public final DmtTextView LIZLLL;
    public final DmtTextView LJ;
    public final DmtTextView LJFF;
    public final DmtTextView LJI;
    public final DmtTextView LJII;
    public final View LJIIIIZZ;
    public SpuInfoStruct LJIIIZ;
    public FeedShopCardStruct LJIIJ;

    public final void LIZ(String str) {
        DmtTextView dmtTextView = this.LJFF;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = this.LJFF;
        if (dmtTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 165);
            sb.append(str);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(DuxUnitExtensionKt.dp2px(11)), 0, 1, 17);
            dmtTextView2.setText(spannableString);
        }
    }

    public C2161008Rx(ViewGroup mRootView, InterfaceC2154508Pk interfaceC2154508Pk) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LIZ = mRootView;
        this.LIZIZ = interfaceC2154508Pk;
        this.LIZJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.nkf);
        this.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._3ag_res_0x7f0abe6c);
        this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._3af_res_0x7f0abe6b);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._2___res_0x7f0abe65);
        this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._3ad_res_0x7f0abe69);
        this.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._3ab_res_0x7f0abe67);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.cmg);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.mlb);
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, mRootView})) {
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.08Pl
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view2);
                        }
                        OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC2154608Pl.class.getName());
                        return LIZ(this, view2);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC2154608Pl viewOnLongClickListenerC2154608Pl, View view2) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC2154608Pl.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.feedshopcard.SpuInfoViewHolder$setClickListener$1$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_feedshopcard_SpuInfoViewHolder$setClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        InterfaceC2154508Pk interfaceC2154508Pk2 = viewOnLongClickListenerC2154608Pl.a.LIZIZ;
                        if (interfaceC2154508Pk2 != null) {
                            interfaceC2154508Pk2.LJJJJI("long_press", null);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 150));
            }
        }
    }
}
