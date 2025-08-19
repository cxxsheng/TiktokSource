package com.bytedance.android.livesdk.chatroom.vs.video;

import X.C04YA;
import X.C06ZH;
import X.C06ZK;
import X.C06ZL;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1756906nc;
import X.C187O;
import X.C442650HHg;
import X.InterfaceC1750906me;
import Y.ACListenerS41S0100000_3;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.ReplayVideoPlayerView;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.paid.PaidPrivilegeItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.context.VideoContext;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes34.dex */
public final class MultiVideoFragment extends C04YA implements C06ZL {
    public static final /* synthetic */ int z = 0;
    public PaidPrivilegeItem c;
    public RecyclableWidgetManager d;
    public View g;
    public LinearLayout h;
    public FrameLayout j;
    public FrameLayout k;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public View f6392m;
    public View n;
    public View o;
    public View p;
    public DataCenter q;
    public boolean r;
    public int s;
    public InterfaceC1750906me x;
    public final VideoPlayerWidget y;
    public Map<Widget, Integer> e = new LinkedHashMap();
    public Map<Widget, Integer> f = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final int f6393t = ScreenUtils.getPortraitWidth();
    public final int u = ScreenUtils.getPortraitHeight();
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 302));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 303));

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/vs/video/MultiVideoFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiVideoFragment";
    }

    @Override // X.C06ZL
    public final SharedPreferences SO() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "simple_video_progress_history", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final int wV() {
        DataCenter dataCenter = this.q;
        if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            return RangesKt___RangesKt.coerceAtMost((this.f6393t * 16) / 9, this.u);
        }
        return this.f6393t;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        xV();
        for (Map.Entry<Widget, Integer> entry : this.f.entrySet()) {
            RecyclableWidgetManager recyclableWidgetManager = this.d;
            if (recyclableWidgetManager != null) {
                recyclableWidgetManager.unload(entry.getKey());
            }
        }
        InterfaceC1750906me interfaceC1750906me = this.x;
        if (interfaceC1750906me != null) {
            interfaceC1750906me.release();
        }
        this.x = null;
    }

    public final void xV() {
        for (Map.Entry<Widget, Integer> entry : this.e.entrySet()) {
            RecyclableWidgetManager recyclableWidgetManager = this.d;
            if (recyclableWidgetManager != null) {
                recyclableWidgetManager.unload(entry.getKey());
            }
        }
    }

    public final void zV() {
        xV();
        for (Map.Entry<Widget, Integer> entry : this.e.entrySet()) {
            Widget key = entry.getKey();
            Integer value = entry.getValue();
            if (value != null) {
                int iIntValue = value.intValue();
                RecyclableWidgetManager recyclableWidgetManager = this.d;
                if (recyclableWidgetManager != null) {
                    recyclableWidgetManager.load(iIntValue, key);
                }
            } else {
                RecyclableWidgetManager recyclableWidgetManager2 = this.d;
                if (recyclableWidgetManager2 != null) {
                    recyclableWidgetManager2.load(key);
                }
            }
        }
    }

    public MultiVideoFragment() {
        ReplayVideoPlayerView videoPlayerView;
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ();
        if (iReplayExternalVideoServiceLJIIIZ != null) {
            videoPlayerView = iReplayExternalVideoServiceLJIIIZ.getVideoPlayerView();
        } else {
            videoPlayerView = null;
        }
        this.x = videoPlayerView;
        this.y = new VideoPlayerWidget(videoPlayerView, this);
    }

    @Override // X.C06ZL
    public final List<View> lx() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ArrayList arrayList = new ArrayList();
        View view = this.g;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4g__res_0x7f0ac5cd)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        }
        View view2 = this.g;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2j)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        View view3 = this.g;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hrh)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        View view4 = this.g;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4cx_res_0x7f0ac51e)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view5 = this.g;
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4kg_res_0x7f0ac64f)) != null) {
            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            arrayList.add(linearLayout);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV() {
        /*
            r7 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r7.q
            r6 = 0
            r4 = 0
            if (r2 == 0) goto La7
            r1 = 1
            r0 = 1
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.isPortrait(r2, r0)
            if (r0 != 0) goto La7
        Le:
            r5 = 1119092736(0x42b40000, float:90.0)
            r0 = 1103101952(0x41c00000, float:24.0)
            if (r1 != 0) goto L59
            android.widget.LinearLayout r2 = r7.h
            r3 = -1
            if (r2 == 0) goto L48
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.<init>(r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L48
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto L48
            r0 = 1110441984(0x42300000, float:44.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.topMargin = r0
            r0 = 1098907648(0x41800000, float:16.0)
            int r1 = X.C1621630sBy.LIZJ(r0)
            r0 = 1112014848(0x42480000, float:50.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r2.setPadding(r1, r4, r0, r4)
        L48:
            android.widget.FrameLayout r2 = r7.j
            if (r2 == 0) goto L58
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            int r0 = X.C1621630sBy.LIZJ(r5)
            r1.<init>(r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
        L58:
            return
        L59:
            android.widget.LinearLayout r3 = r7.h
            if (r3 == 0) goto L8d
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            int r1 = r7.wV()
            int r0 = X.C1621630sBy.LIZJ(r0)
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L78
            r6 = r1
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
        L78:
            r2 = 1092616192(0x41200000, float:10.0)
            if (r6 == 0) goto L82
            int r0 = X.C1621630sBy.LIZJ(r2)
            r6.topMargin = r0
        L82:
            int r1 = X.C1621630sBy.LIZJ(r2)
            int r0 = X.C1621630sBy.LIZJ(r2)
            r3.setPadding(r1, r4, r0, r4)
        L8d:
            android.widget.FrameLayout r3 = r7.j
            if (r3 == 0) goto L58
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            int r1 = r7.wV()
            int r0 = X.C1621630sBy.LIZJ(r5)
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
            r0 = 49
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIIZ(r3, r0)
            return
        La7:
            r1 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.video.MultiVideoFragment.vV():void");
    }

    public final void uV() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        if (this.r) {
            ConstraintLayout constraintLayout = this.l;
            if (constraintLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new FrameLayout.LayoutParams(-1, C1621630sBy.LIZJ(36.0f)));
                LayoutParamExtensionsKt.LJIIIZ(constraintLayout, 80);
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams4.bottomMargin = C1621630sBy.LIZJ(46.0f);
                }
            }
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, C1621630sBy.LIZJ(90.0f)));
                LayoutParamExtensionsKt.LJIIIZ(frameLayout, 80);
            }
            View view = this.o;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        } else {
            DataCenter dataCenter = this.q;
            boolean z2 = false;
            if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                z2 = true;
            }
            if (!z2) {
                ConstraintLayout constraintLayout2 = this.l;
                if (constraintLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, new FrameLayout.LayoutParams(wV(), C1621630sBy.LIZJ(36.0f)));
                    LayoutParamExtensionsKt.LJIIIZ(constraintLayout2, 81);
                    ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams3.bottomMargin = C1621630sBy.LIZJ(12.0f);
                    }
                }
                FrameLayout frameLayout2 = this.k;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new FrameLayout.LayoutParams(wV(), C1621630sBy.LIZJ(90.0f)));
                    LayoutParamExtensionsKt.LJIIIZ(frameLayout2, 81);
                }
                View view2 = this.o;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
            } else {
                ConstraintLayout constraintLayout3 = this.l;
                if (constraintLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout3, new FrameLayout.LayoutParams(wV(), C1621630sBy.LIZJ(36.0f)));
                    LayoutParamExtensionsKt.LJIIIZ(constraintLayout3, 80);
                    ViewGroup.LayoutParams layoutParams3 = constraintLayout3.getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams2.bottomMargin = C1621630sBy.LIZJ(12.0f);
                    }
                }
                FrameLayout frameLayout3 = this.k;
                if (frameLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, new FrameLayout.LayoutParams(wV(), C1621630sBy.LIZJ(90.0f)));
                    LayoutParamExtensionsKt.LJIIIZ(frameLayout3, 17);
                    ViewGroup.LayoutParams layoutParams4 = frameLayout3.getLayoutParams();
                    if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                        marginLayoutParams.topMargin = (this.s - C1621630sBy.LIZJ(90.0f)) / 2;
                    }
                }
                View view3 = this.o;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view3);
                }
            }
        }
        ValueAnimator valueAnimator = (ValueAnimator) this.v.getValue();
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) this.w.getValue();
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    @Override // X.C06ZL
    public final void Q9(int i) {
        xV();
        Window window = null;
        if (i == 0) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            }
            C1505605oB.LIZJ(window);
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                window = activity2.getWindow();
            }
            C1505605oB.LIZ(window);
            C1505605oB.LIZLLL(getActivity());
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity3, i);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        super.onCreate(bundle);
        PaidPrivilegeItem paidPrivilegeItem = this.c;
        if ((paidPrivilegeItem == null || !paidPrivilegeItem.getNeedHistoryStart()) && (editorEdit = SO().edit()) != null && (editorClear = editorEdit.clear()) != null) {
            editorClear.apply();
        }
        if (this.q == null) {
            this.q = DataCenter.create(ViewModelProviders.of(this), this);
        }
        DataCenter dataCenter = this.q;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_is_portrait", Boolean.valueOf(!OrientationUtils.isUIPhysicalLandscape()));
        }
        DataCenter dataCenter2 = this.q;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("paid_privilege_item", this.c);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updatePortrait(true ^ OrientationUtils.isUIPhysicalLandscape());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        DataCenter dataCenter;
        boolean z2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        boolean z3 = true;
        if (newConfig.orientation == 1) {
            VideoContext videoContext = VideoContext.getVideoContext(getContext());
            if (videoContext != null) {
                videoContext.exitFullScreen();
            }
        } else {
            VideoContext videoContext2 = VideoContext.getVideoContext(getContext());
            if (videoContext2 != null) {
                videoContext2.enterFullScreen();
            }
        }
        DataCenter dataCenter2 = this.q;
        if (dataCenter2 != null) {
            if (newConfig.orientation == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            dataCenter2.lambda$put$1("data_is_portrait", Boolean.valueOf(z2));
        }
        InterfaceC1750906me interfaceC1750906me = this.x;
        if (interfaceC1750906me != null && interfaceC1750906me.isPlaying() && (dataCenter = this.q) != null) {
            dataCenter.lambda$put$1("video_start_play_ts", Long.valueOf(System.currentTimeMillis()));
        }
        VideoPlayerWidget videoPlayerWidget = this.y;
        videoPlayerWidget.Kg(videoPlayerWidget.i, videoPlayerWidget.j);
        ((ObjectAnimator) this.v.getValue()).start();
        vV();
        zV();
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            if (newConfig.orientation != 1) {
                z3 = false;
            }
            iLinkServiceExternal.updatePortrait(z3);
        }
    }

    @Override // X.C06ZL
    public final void Zy(int i, int i2) {
        boolean z2;
        DataCenter dataCenter;
        this.s = i2;
        if (i <= i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r != z2) {
            this.r = z2;
            if (z2 && (dataCenter = this.q) != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                Q9(1);
            }
            ValueAnimator valueAnimator = (ValueAnimator) this.w.getValue();
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) this.v.getValue();
            if (objectAnimator != null) {
                objectAnimator.start();
            }
            vV();
        } else {
            FrameLayout frameLayout = this.k;
            if (frameLayout != null && frameLayout.getVisibility() == 8) {
                uV();
            }
        }
        this.r = z2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        FrameLayout frameLayout2;
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fac, viewGroup, false);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0vj_res_0x7f0aaeda);
        } else {
            frameLayout = null;
        }
        this.j = frameLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xof);
        } else {
            linearLayout = null;
        }
        this.h = linearLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4cp_res_0x7f0ac516);
        } else {
            frameLayout2 = null;
        }
        this.k = frameLayout2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4cv_res_0x7f0ac51c);
        } else {
            constraintLayout = null;
        }
        this.l = constraintLayout;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rpl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f6392m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u2j);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h1u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hrg);
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, BalanceExecutionNormalLow.ID));
        }
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, this.g);
        this.d = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.c = C187O.LIZJ();
        RecyclableWidgetManager recyclableWidgetManager = this.d;
        if (recyclableWidgetManager != null) {
            recyclableWidgetManager.setDataCenter(this.q);
        }
        this.e = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(new LiveRecyclableWidget() { // from class: X.06ZN
            public PaidPrivilegeItem a;
            public TextView b;

            @Override // com.bytedance.ies.sdk.widgets.Widget
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d3fad;
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onUnload() {
                TextView textView = this.b;
                if (textView != null) {
                    textView.setText("");
                }
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onInit(Object[] objArr) {
                PaidPrivilegeItem paidPrivilegeItem;
                this.b = (TextView) findViewById(R.id.rpm);
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    paidPrivilegeItem = (PaidPrivilegeItem) dataCenter.get("paid_privilege_item", (String) new PaidPrivilegeItem());
                } else {
                    paidPrivilegeItem = null;
                }
                this.a = paidPrivilegeItem;
            }

            @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
            public final void onLoad(Object[] objArr) {
                String description;
                String title;
                DataCenter dataCenter = this.dataCenter;
                String title2 = null;
                if (dataCenter != null && !DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                    TextView textView = this.b;
                    if (textView != null) {
                        PaidPrivilegeItem paidPrivilegeItem = this.a;
                        if (paidPrivilegeItem != null) {
                            description = paidPrivilegeItem.getDescription();
                        } else {
                            description = null;
                        }
                        if (TextUtils.isEmpty(description)) {
                            PaidPrivilegeItem paidPrivilegeItem2 = this.a;
                            if (paidPrivilegeItem2 != null) {
                                title2 = paidPrivilegeItem2.getTitle();
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            PaidPrivilegeItem paidPrivilegeItem3 = this.a;
                            if (paidPrivilegeItem3 != null) {
                                title = paidPrivilegeItem3.getTitle();
                            } else {
                                title = null;
                            }
                            sb.append(title);
                            sb.append(" | ");
                            PaidPrivilegeItem paidPrivilegeItem4 = this.a;
                            if (paidPrivilegeItem4 != null) {
                                title2 = paidPrivilegeItem4.getDescription();
                            }
                            sb.append(title2);
                            title2 = StringBuilderCache.release(sb);
                        }
                        textView.setText(title2);
                    }
                    TextView textView2 = this.b;
                    if (textView2 != null) {
                        textView2.setGravity(16);
                        return;
                    }
                    return;
                }
                TextView textView3 = this.b;
                if (textView3 != null) {
                    PaidPrivilegeItem paidPrivilegeItem5 = this.a;
                    if (paidPrivilegeItem5 != null) {
                        title2 = paidPrivilegeItem5.getTitle();
                    }
                    textView3.setText(title2);
                }
                TextView textView4 = this.b;
                if (textView4 == null) {
                    return;
                }
                textView4.setGravity(17);
            }
        }, Integer.valueOf(R.id.rpn)), TuplesKt.to(new VideoProgressAreaWidget(), Integer.valueOf(R.id.u2j)), TuplesKt.to(new C06ZH(), Integer.valueOf(R.id._4g__res_0x7f0ac5cd)), TuplesKt.to(new C06ZK(this), Integer.valueOf(R.id.hrg)), TuplesKt.to(new VideoPlayControlVisibilityWidget(this), Integer.valueOf(R.id.th7)));
        Map<Widget, Integer> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(this.y, Integer.valueOf(R.id.rpl)));
        this.f = mapMutableMapOf;
        for (Map.Entry<Widget, Integer> entry : mapMutableMapOf.entrySet()) {
            Widget key = entry.getKey();
            Integer value = entry.getValue();
            if (value != null) {
                int iIntValue = value.intValue();
                RecyclableWidgetManager recyclableWidgetManager2 = this.d;
                if (recyclableWidgetManager2 != null) {
                    recyclableWidgetManager2.load(iIntValue, key);
                }
            } else {
                RecyclableWidgetManager recyclableWidgetManager3 = this.d;
                if (recyclableWidgetManager3 != null) {
                    recyclableWidgetManager3.load(key);
                }
            }
        }
        zV();
        return this.g;
    }
}
