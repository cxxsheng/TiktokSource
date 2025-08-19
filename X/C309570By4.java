package X;

import Y.ACListenerS258S0000000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0By4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309570By4 extends C310000Byl implements InterfaceC909140Zen, InterfaceC309540By1, Observer<KVData> {
    public boolean A;
    public final boolean B;
    public SeiAppData E;
    public DataCenter F;
    public View H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public LottieAnimationView f1426J;
    public final LifecycleOwner K;
    public Disposable M;
    public Disposable N;
    public final FragmentActivity b;
    public final FrameLayout c;
    public View d;
    public TextView e;

    /* renamed from: m, reason: collision with root package name */
    public SurfaceView f1428m;
    public InteractAudienceGuestWindow n;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> o;
    public final int p;
    public final int q;
    public final int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f1429t;
    public int u;
    public int v;
    public int w;
    public final C309530By0 x;
    public final LiveSeiHelper y;
    public final IRoom z;
    public boolean a = true;
    public List<InteractAudienceGuestWindow> f = new ArrayList();
    public final List<C294510BZm> g = new ArrayList();
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public C1042803vj k = null;
    public View.OnClickListener l = null;
    public boolean C = false;
    public boolean D = true;
    public int G = 0;
    public final List<String> L = new ArrayList();

    /* renamed from: O, reason: collision with root package name */
    public final Map<String, C309580By5> f1427O = new HashMap();
    public final C309600By7 P = new InterfaceC1698806eF<Integer>() { // from class: X.0By7
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) {
            Integer num2 = num;
            C309570By4 c309570By4 = this.a;
            if (c309570By4.f1426J != null && c309570By4.I != null) {
                if (num2.intValue() == 1) {
                    long j = C0Q6W.LIZIZ().interactIcWaitingId;
                    C309570By4 c309570By42 = this.a;
                    C1485170ods.LIZ(j, c309570By42.f1426J, c309570By42.K);
                    this.a.I.setText(C1621630sBy.LJI().getText(R.string.__res_0x7f118f27));
                    LiveAccessibilityHelper.LIZIZ(this.a.H, C1621630sBy.LJJIII(R.string.__res_0x7f118f27), true);
                    return;
                }
                C309570By4 c309570By43 = this.a;
                c309570By43.f1426J.clearAnimation();
                c309570By43.f1426J.setBackgroundResource(0);
                c309570By43.f1426J.setImageResource(R.drawable.__res_0x7f0868b8);
                c309570By43.f1426J.setAlpha(1.0f);
                this.a.I.setText(C1621630sBy.LJI().getText(R.string.__res_0x7f11a1ca));
                LiveAccessibilityHelper.LIZIZ(this.a.H, C1621630sBy.LJJIII(R.string.__res_0x7f11a1ca), true);
            }
        }
    };
    public final AObjectS146S0100000_6 Q = new AObjectS146S0100000_6(this, 11);
    public final ViewOnLayoutChangeListenerC309590By6 R = new View.OnLayoutChangeListener() { // from class: X.0By6
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            C309570By4 c309570By4;
            SeiAppData seiAppData;
            if (i4 != i8 && (seiAppData = (c309570By4 = this.a).E) != null) {
                c309570By4.onSeiUpdated(seiAppData);
            }
        }
    };

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIJJI(String str, String str2, boolean z) {
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIILL(String str, long j, String str2, ILinkMicQuickInteract iLinkMicQuickInteract) {
    }

    public final boolean LJIJJ() {
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && interfaceC1591810rPsLJIIJ.jb() && !this.C) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        Iterator<InteractAudienceGuestWindow> it = this.f.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, it.next());
        }
        LJIL(null);
        this.f.clear();
        ((HashMap) this.f1427O).clear();
    }

    public final int LJIJ() {
        int iMax = 0;
        for (InteractAudienceGuestWindow interactAudienceGuestWindow : this.f) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) interactAudienceGuestWindow.getLayoutParams();
            if (layoutParams != null) {
                int i = layoutParams.rightMargin;
                if (i == 0 && layoutParams.leftMargin != 0) {
                    iMax = Math.max(iMax, UIUtils.getScreenWidth(interactAudienceGuestWindow.getContext()) - layoutParams.leftMargin);
                } else {
                    iMax = Math.max(iMax, layoutParams.width + i);
                }
            }
        }
        return iMax;
    }

    public final int LJIJI() {
        int iLJJII = 0;
        if (this.s == 0 || this.f1429t == 0) {
            return 0;
        }
        int width = (this.c.getWidth() - ((C1621630sBy.LJIL() * this.s) / this.f1429t)) / 2;
        if (DigHoleScreenUtil.LIZIZ(this.c.getContext(), this.C, false)) {
            iLJJII = C1621630sBy.LJJII() / 2;
        }
        return (-iLJJII) + width;
    }

    public final void LJJIIJ() {
        if (Lists.isEmpty(this.f) && Lists.isEmpty(this.g) && !this.i) {
            C0C6Z.LIZ("window view change:false , width0");
            this.F.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
            return;
        }
        int iLJIJ = LJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window view change:true , width");
        sb.append(iLJIJ);
        C0C6Z.LIZ(StringBuilderCache.release(sb));
        this.F.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(true, iLJIJ));
    }

    public final void LJII() {
        this.A = false;
        this.c.removeOnLayoutChangeListener(this.R);
        C0C7H.LJIIJ().LJIIIZ(this.P);
        C309530By0 c309530By0 = this.x;
        c309530By0.b.B(c309530By0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        RxBus.LIZJ().LIZ(new LiveInRoomVideoChangeEvent(false, 0));
        this.F.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
        this.F.removeObserver("data_audio_chat_support_send_gift_to_linker", this.Q);
        this.F.removeObserver("data_intimate_chat_support_send_gift_to_linker", this.Q);
        this.F.removeObserver("data_support_send_gift_to_official_channel_host", this.Q);
        this.F.removeObserver("data_interact_audience_video_translation", this.Q);
        this.G = 0;
        this.F.removeObserver(this);
        C297740Bez.e.getClass();
        C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
        if (c297740BezLIZ != null) {
            ((InterfaceC1162304Zu) c297740BezLIZ.c.LIZ(c297740BezLIZ, C297740Bez.f[1])).setValue(null);
        }
        Disposable disposable = this.M;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.N;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ((HashMap) this.f1427O).clear();
    }

    public final void LIZIZ() {
        C1042803vj c1042803vj;
        C309580By5 c309580By5;
        float fLJIL;
        float f;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLIZLLL;
        int iDip2Px;
        int iDip2Px2;
        boolean z;
        C1042803vj c1042803vj2;
        int size = ((ArrayList) this.f).size();
        boolean z2 = this.B;
        int i = 8388693;
        if (!z2 && !(z = this.C)) {
            int iLJFF = LJFF(z2, z);
            int iDip2Px3 = ((int) UIUtils.dip2Px(this.b, 14.0f)) + LJIJI();
            if (LJIJJ()) {
                iDip2Px3 = C1621630sBy.LIZJ(56.0f);
            }
            for (int i2 = 0; i2 < size; i2++) {
                View view = (View) ((ArrayList) this.f).get(i2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams.gravity = 83;
                int i3 = this.r;
                int i4 = this.q;
                layoutParams.bottomMargin = ((i3 + i4) * i2) + iLJFF;
                layoutParams.leftMargin = iDip2Px3;
                layoutParams.width = this.p;
                layoutParams.height = i4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (size >= 1) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((View) ((ArrayList) this.f).get(size - 1)).getLayoutParams();
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.H.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.gravity = 83;
                    layoutParams3.bottomMargin = layoutParams2.bottomMargin + this.v + layoutParams2.height;
                    layoutParams3.leftMargin = layoutParams2.leftMargin;
                    layoutParams3.width = this.q - this.w;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.H, layoutParams3);
                }
            } else if (size == 0 && (c1042803vj2 = this.k) != null) {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) c1042803vj2.getLayoutParams();
                layoutParams4.gravity = 8388691;
                layoutParams4.bottomMargin = iLJFF;
                layoutParams4.leftMargin = iDip2Px3;
                layoutParams4.width = this.p;
                layoutParams4.height = this.q;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams4);
            }
        } else {
            int iLJFF2 = LJFF(z2, this.C);
            int iDip2Px4 = (int) UIUtils.dip2Px(this.b, 12.0f);
            if (((ArrayList) this.f).size() == 2 && (iLinkPlayerInfoBridgeLIZLLL = ((InteractAudienceGuestWindow) ((ArrayList) this.f).get(1)).getPresenter().LIZLLL()) != null && iLinkPlayerInfoBridgeLIZLLL.isHost()) {
                ((ArrayList) this.f).add(0, ((ArrayList) this.f).remove(1));
            }
            for (int i5 = 0; i5 < size; i5++) {
                InteractAudienceGuestWindow interactAudienceGuestWindow = (InteractAudienceGuestWindow) ((ArrayList) this.f).get(i5);
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) interactAudienceGuestWindow.getLayoutParams();
                layoutParams5.gravity = 85;
                int i6 = this.r;
                int i7 = this.q;
                layoutParams5.bottomMargin = ((i6 + i7) * i5) + iLJFF2;
                layoutParams5.rightMargin = iDip2Px4;
                layoutParams5.width = this.p;
                layoutParams5.height = i7;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interactAudienceGuestWindow, layoutParams5);
                if (interactAudienceGuestWindow.getPresenter() != null && (c309580By5 = (C309580By5) ((HashMap) this.f1427O).get(interactAudienceGuestWindow.getPresenter().LIZJ())) != null) {
                    ILayerControl.ILayer iLayer = c309580By5.LIZIZ;
                    C1989507k2 c1989507k2 = c309580By5.LIZ;
                    if (c1989507k2 != null && iLayer != null) {
                        DataCenter dataCenter = this.F;
                        Boolean bool = Boolean.FALSE;
                        boolean zBooleanValue = ((Boolean) ((Pair) dataCenter.get("data_broadcast_stream_size_adjusted", (String) Pair.create(bool, bool))).second).booleanValue();
                        float fLJIL2 = C1621630sBy.LJIL() * 1.0f;
                        float fLJIL3 = (C1621630sBy.LJIL() - (C1621630sBy.LIZJ(8.0f) * 2)) - C1621630sBy.LIZJ(36.0f);
                        float fLJJI = (float) (c1989507k2.LIZIZ - ((this.p * 1.0f) / C1621630sBy.LJJI()));
                        if (zBooleanValue) {
                            fLJIL = 1.0f;
                        } else {
                            fLJIL = (fLJIL3 * 1.0f) / C1621630sBy.LJIL();
                        }
                        if (i5 != 0) {
                            float f2 = this.p + (this.r * i5);
                            if (zBooleanValue) {
                                f = fLJIL3;
                            } else {
                                f = fLJIL2;
                            }
                            fLJIL -= f2 / f;
                        }
                        float f3 = this.p * 1.0f;
                        if (zBooleanValue) {
                            fLJIL2 = fLJIL3;
                        }
                        VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                        videoMixerDescription.setLeft(fLJJI);
                        videoMixerDescription.setTop(fLJIL - (f3 / fLJIL2));
                        videoMixerDescription.setRight((float) c1989507k2.LIZIZ);
                        videoMixerDescription.setBottom(fLJIL);
                        videoMixerDescription.setzOrder(100);
                        videoMixerDescription.setVisibility(true);
                        videoMixerDescription.setMode(2);
                        VideoMixer.VideoMixerDescription layerDescription = iLayer.getLayerDescription();
                        if (layerDescription.left != videoMixerDescription.left || layerDescription.right != videoMixerDescription.right || layerDescription.top != videoMixerDescription.top || layerDescription.bottom != videoMixerDescription.bottom || layerDescription.isVisible() != videoMixerDescription.isVisible() || layerDescription.getMode() != videoMixerDescription.getMode() || layerDescription.zOrder != videoMixerDescription.zOrder) {
                            iLayer.updateDescription(videoMixerDescription);
                        }
                    }
                }
            }
            int iMin = Math.min(2 - ((ArrayList) this.f).size(), ((ArrayList) this.g).size());
            if (this.B && C295830Bbu.LIZ()) {
                for (int i8 = 0; i8 < ((ArrayList) this.g).size(); i8++) {
                    C294510BZm c294510BZm = (C294510BZm) ((ArrayList) this.g).get(i8);
                    if (i8 < iMin) {
                        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) c294510BZm.getLayoutParams();
                        if (layoutParams6 == null) {
                            layoutParams6 = new FrameLayout.LayoutParams(this.p, this.q);
                        }
                        layoutParams6.gravity = 8388693;
                        int i9 = this.r;
                        int i10 = this.q;
                        layoutParams6.bottomMargin = ((i8 + size) * (i9 + i10)) + iLJFF2;
                        layoutParams6.rightMargin = iDip2Px4;
                        layoutParams6.width = this.p;
                        layoutParams6.height = i10;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c294510BZm, layoutParams6);
                        int i11 = -this.p;
                        if (!c294510BZm.c) {
                            ValueAnimator duration = ValueAnimator.ofInt(i11, iDip2Px4).setDuration(300L);
                            duration.addUpdateListener(new AUListenerS189S0100000_1((Object) c294510BZm, 30));
                            duration.setInterpolator(new C1604450rkG(0.25f, 0.1f, 0.25f, 0.1f));
                            duration.start();
                            c294510BZm.c = true;
                        }
                    } else {
                        ViewParent parent = c294510BZm.getParent();
                        FrameLayout frameLayout = this.c;
                        if (parent == frameLayout) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c294510BZm);
                        }
                    }
                }
                if (iMin >= 0 && iMin < ((ArrayList) this.g).size()) {
                    for (int i12 = iMin; i12 < ((ArrayList) this.g).size(); i12++) {
                        ((ArrayList) this.g).remove(i12);
                    }
                }
            }
            if (size >= 1) {
                FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ((View) ((ArrayList) this.f).get(size - 1)).getLayoutParams();
                FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) this.H.getLayoutParams();
                if (layoutParams8 != null) {
                    layoutParams8.gravity = 85;
                    layoutParams8.bottomMargin = layoutParams7.bottomMargin + this.v + layoutParams7.height;
                    layoutParams8.rightMargin = layoutParams7.rightMargin;
                    layoutParams8.width = this.q - this.w;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.H, layoutParams8);
                }
            } else if (size == 0 && iMin == 0 && (c1042803vj = this.k) != null) {
                FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) c1042803vj.getLayoutParams();
                layoutParams9.gravity = 8388693;
                layoutParams9.bottomMargin = iLJFF2;
                layoutParams9.rightMargin = iDip2Px4;
                layoutParams9.width = this.p;
                layoutParams9.height = this.q;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams9);
            }
        }
        if (Lists.isEmpty(this.f) && Lists.isEmpty(this.g) && !this.i) {
            iDip2Px = 0;
            this.F.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
        } else {
            iDip2Px = 0;
            this.F.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(true, LJIJ()));
        }
        if (C309360Bxj.LJIIJ() instanceof InterfaceC1591810rPs) {
            if (!this.B && !this.C) {
                iDip2Px2 = ((int) UIUtils.dip2Px(this.b, 14.0f)) + LJIJI();
                if (LJIJJ()) {
                    iDip2Px2 = C1621630sBy.LIZJ(56.0f);
                }
                i = 8388691;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.b, 12.0f);
                iDip2Px2 = 0;
            }
            int iLJFF3 = LJFF(this.B, this.C);
            C297740Bez.e.getClass();
            C297740Bez c297740BezLIZ = C297750Bf0.LIZ();
            if (c297740BezLIZ != null) {
                ((InterfaceC1162304Zu) c297740BezLIZ.c.LIZ(c297740BezLIZ, C297740Bez.f[1])).setValue(new C293020BTt(iDip2Px2, iDip2Px, iLJFF3, i));
            }
        }
    }

    public final void LJJI(InteractAudienceGuestWindow interactAudienceGuestWindow) {
        if (interactAudienceGuestWindow == this.n) {
            this.n = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, interactAudienceGuestWindow);
        this.f.remove(interactAudienceGuestWindow);
        LIZIZ();
        LJJIIJ();
    }

    public final void LJJIII(boolean z) {
        if (z == this.D) {
            return;
        }
        this.D = z;
        LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, this.f1428m);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, this.H);
        this.s = 0;
        this.f1429t = 0;
    }

    public final void LIZ(InteractAudienceGuestWindow interactAudienceGuestWindow) {
        DataCenter dataCenter = this.F;
        if (dataCenter != null) {
            interactAudienceGuestWindow.setIsOpenSendGift(((Boolean) dataCenter.get("data_intimate_chat_support_send_gift_to_linker", (String) Boolean.FALSE)).booleanValue());
        }
        this.c.addView(interactAudienceGuestWindow);
        ((ArrayList) this.f).add(interactAudienceGuestWindow);
    }

    public final void LJIL(String str) {
        Map map = (Map) this.F.get("cmd_interact_link_window_change", (String) new HashMap());
        if (str == null) {
            map.clear();
        } else {
            IBaseUser iBaseUserO = this.o.O(str);
            if (iBaseUserO != null) {
                map.remove(iBaseUserO.getIdString());
            }
        }
        this.F.lambda$put$1("cmd_interact_link_window_change", map);
    }

    public final void LJJIFFI(DataCenter dataCenter) {
        this.F = dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_intimate_chat_support_send_gift_to_linker", this.Q);
            this.F.observe("data_support_send_gift_to_official_channel_host", this.Q);
            this.F.observe("data_interact_audience_video_translation", this.Q);
            this.C = ((Boolean) this.F.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        }
    }

    public final InteractAudienceGuestWindow LJI(final String str) {
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(str)) {
            return null;
        }
        C309530By0 c309530By0 = this.x;
        final ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = c309530By0.b.z("", str);
        if (iLinkPlayerInfoBridgeZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryOnlineList get null ");
            sb.append("");
            sb.append(" ");
            sb.append(str);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            c309530By0.b.L(false);
        }
        AbstractC309520Bxz abstractC309520BxzLIZ = c309530By0.LIZ("", str);
        if (abstractC309520BxzLIZ == null) {
            final IRoom iRoom = c309530By0.a;
            abstractC309520BxzLIZ = new AbstractC309520Bxz(iRoom, str, iLinkPlayerInfoBridgeZ) { // from class: X.0Bxx
                public final IRoom LIZIZ;
                public String LIZJ;
                public String LIZLLL;
                public ILinkPlayerInfoBridge LJ;
                public long LJFF;
                public long LJI;

                @Override // X.C309550By2
                public final void LIZIZ() {
                    this.LIZ = null;
                }

                @Override // X.AbstractC309520Bxz
                public final String LIZJ() {
                    return this.LIZLLL;
                }

                @Override // X.AbstractC309520Bxz
                public final ILinkPlayerInfoBridge LIZLLL() {
                    return this.LJ;
                }

                @Override // X.AbstractC309520Bxz
                public final String LJFF() {
                    return this.LIZJ;
                }

                @Override // X.AbstractC309520Bxz
                public final IBaseUser LJ() {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LJ;
                    if (iLinkPlayerInfoBridge != null) {
                        return iLinkPlayerInfoBridge.getUser();
                    }
                    return null;
                }

                @Override // X.AbstractC309520Bxz
                public final boolean LJI() {
                    if (TextUtils.isEmpty(this.LIZJ) && Objects.equals(this.LIZJ, ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        return true;
                    }
                    return false;
                }

                @Override // X.AbstractC309520Bxz
                public final void LJII(long j) {
                    this.LJI = j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C309550By2
                public final void LIZ(InterfaceC292790BSw interfaceC292790BSw) {
                    this.LIZ = interfaceC292790BSw;
                    LJIIJJI(true);
                }

                @Override // X.AbstractC309520Bxz
                public final void LJIIIZ(int i) {
                    boolean z;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LJ;
                    if (iLinkPlayerInfoBridge != null) {
                        iLinkPlayerInfoBridge.setInteractingState(i);
                    }
                    T t2 = this.LIZ;
                    if (t2 != 0) {
                        InterfaceC309510Bxy interfaceC309510Bxy = (InterfaceC309510Bxy) t2;
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC309510Bxy.LLLILZLLLI(z);
                    }
                }

                @Override // X.AbstractC309520Bxz
                public final void LJIIIIZZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.LJ;
                    if (iLinkPlayerInfoBridge2 != null) {
                        iLinkPlayerInfoBridge2.update(iLinkPlayerInfoBridge);
                    } else {
                        this.LJ = iLinkPlayerInfoBridge;
                    }
                    if (iLinkPlayerInfoBridge != null) {
                        this.LJFF = iLinkPlayerInfoBridge.getFanTicket();
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = this.LJ;
                    if (iLinkPlayerInfoBridge3 != null) {
                        this.LIZLLL = iLinkPlayerInfoBridge3.getInteractId();
                        if (this.LJ.getUser() != null) {
                            this.LIZJ = this.LJ.getUser().getIdString();
                        }
                    }
                    LJIIJJI(false);
                }

                public final void LJIIJJI(boolean z) {
                    T t2 = this.LIZ;
                    if (t2 == 0) {
                        return;
                    }
                    if (this.LJ == null) {
                        ((InterfaceC309510Bxy) t2).setVisibility(false);
                        return;
                    }
                    ((InterfaceC309510Bxy) t2).setVisibility(true);
                    if (this.LJ.getUser() != null) {
                        ((InterfaceC309510Bxy) this.LIZ).IM(this.LJ);
                    }
                    LJIIJ(this.LJ.getFanTicket(), this.LJ.getFanTicketDisplayStr());
                    if (z && this.LJI != 0 && ((Boolean) C0Q6W.I3.getValue(null, C0Q6W.LIZ[473])).booleanValue()) {
                        ((InterfaceC309510Bxy) this.LIZ).NC(this.LJ.getExpectLeaveTime(), this.LJ.getExpectLeaveTime() - this.LJI);
                    } else {
                        ((InterfaceC309510Bxy) this.LIZ).NC(this.LJ.getExpectLeaveTime(), C294890BaO.LJIIL(this.LJ));
                    }
                }

                @Override // X.AbstractC309520Bxz
                public final void LJIIJ(long j, String str2) {
                    if (j < this.LJFF) {
                        return;
                    }
                    this.LJFF = j;
                    T t2 = this.LIZ;
                    if (t2 != 0) {
                        ((InterfaceC309510Bxy) t2).c1(str2);
                    }
                    if (LJI()) {
                        C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
                        long j2 = this.LJFF;
                        if (j2 > c0c7hLJIIJ.LIZLLL) {
                            c0c7hLJIIJ.LIZLLL = j2;
                        }
                    }
                }

                {
                    this.LIZIZ = iRoom;
                    this.LIZJ = "";
                    this.LIZLLL = str;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LJ;
                    if (iLinkPlayerInfoBridge != null) {
                        iLinkPlayerInfoBridge.update(iLinkPlayerInfoBridgeZ);
                    } else {
                        this.LJ = iLinkPlayerInfoBridgeZ;
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = this.LJ;
                    if (iLinkPlayerInfoBridge2 != null) {
                        this.LIZLLL = iLinkPlayerInfoBridge2.getInteractId();
                        if (this.LJ.getUser() != null) {
                            this.LIZJ = this.LJ.getUser().getIdString();
                        }
                    }
                }
            };
            ((ArrayList) c309530By0.d).add(abstractC309520BxzLIZ);
        } else {
            abstractC309520BxzLIZ.LJIIIIZZ(iLinkPlayerInfoBridgeZ);
        }
        return new InteractAudienceGuestWindow(this.b, abstractC309520BxzLIZ, this.F);
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
        if (this.D) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
            Iterator<InteractAudienceGuestWindow> it = this.f.iterator();
            while (true) {
                if (it.hasNext()) {
                    InteractAudienceGuestWindow next = it.next();
                    if (TextUtils.equals(iLinkPlayerInfoBridge.getInteractId(), next.getPresenter().LIZJ())) {
                        next.getPresenter().LJIIIIZZ(iLinkPlayerInfoBridge);
                        arrayList.add(next);
                        this.f.remove(next);
                        break;
                    }
                }
            }
        }
        arrayList.addAll(this.f);
        this.f = arrayList;
        LIZIZ();
        LJJIIJ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null && kVData.getData() != null && TextUtils.equals(kVData.getKey(), "data_link_state")) {
            int iIntValue = ((Integer) kVData.getData(0)).intValue();
            if (C270180Abd.LIZ(iIntValue, 4) || C270180Abd.LIZ(iIntValue, 64)) {
                Iterator it = ((ArrayList) this.g).iterator();
                while (it.hasNext()) {
                    C294510BZm c294510BZm = (C294510BZm) it.next();
                    ViewParent parent = c294510BZm.getParent();
                    FrameLayout frameLayout = this.c;
                    if (parent == frameLayout) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c294510BZm);
                        if (c294510BZm.getUser() != null) {
                            C295190Bas.LJFF(c294510BZm.getUser().getIdString(), "pk");
                        }
                    }
                }
                ((ArrayList) this.g).clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.03vj, android.view.View] */
    public final void LIZLLL(boolean z) {
        boolean z2;
        boolean z3;
        String str;
        List<InteractAudienceGuestWindow> list = this.f;
        if (list != null && !((ArrayList) list).isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        List<C294510BZm> list2 = this.g;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.a && z2 && z3 && this.h && !this.j) {
            if (!this.i) {
                if (this.k == null) {
                    final Context context = this.c.getContext();
                    ?? r2 = new FrameLayout(context) { // from class: X.03vj
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c6c, this);
                        }

                        @Override // android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.InteractEmptyGuestWindow", "com_bytedance_android_live_liveinteract_interact_audience_InteractEmptyGuestWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    this.k = r2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, new ACListenerS43S0100000_6(this, 112));
                    this.c.addView(this.k);
                    this.i = true;
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    HashMap map = new HashMap();
                    map.put("function_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentFunctionType());
                    if (interfaceC1591810rPsLJIIJ != null) {
                        if (this.B) {
                            str = "anchor";
                        } else if (((Integer) C0C7H.LJIIJ().LIZIZ).intValue() != 0) {
                            str = "guest";
                        } else {
                            str = "user";
                        }
                        map.put("user_type", str);
                    }
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_rechargeable_seat_show", map, IRoom.class);
                }
            } else {
                return;
            }
        } else {
            if (!this.i) {
                return;
            }
            C1042803vj c1042803vj = this.k;
            if (c1042803vj != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, c1042803vj);
                this.k = null;
                this.i = false;
            }
        }
        if (z) {
            LIZIZ();
        }
    }

    public final void LJJII(boolean z) {
        RxBus.LIZJ().LIZ(new LiveInRoomVideoChangeEvent(true, LJIJ()));
        this.D = z;
        this.A = true;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.c.getContext()), R.layout.__res_0x7f0d426e, this.c, false);
        this.e = textView;
        textView.setVisibility(4);
        this.c.addView(this.e);
        C309530By0 c309530By0 = this.x;
        c309530By0.b.K(c309530By0);
        C0C7H.LJIIJ().LJI(this.P);
        LJJIIJ();
        this.c.addOnLayoutChangeListener(this.R);
        this.G = 0;
        this.w = (int) UIUtils.dip2Px(this.c.getContext(), 1.0f);
        this.u = (int) UIUtils.dip2Px(this.c.getContext(), 8.0f);
        this.v = (int) UIUtils.dip2Px(this.c.getContext(), 32.0f);
        View viewInflate = View.inflate(this.c.getContext(), R.layout.__res_0x7f0d4334, null);
        this.H = viewInflate;
        this.f1426J = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a2d);
        this.I = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.H, R.id.a2s);
        LiveAccessibilityHelper.LIZIZ(this.H, C1621630sBy.LJJIII(R.string.__res_0x7f11a1ca), true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.H, new ACListenerS258S0000000_2(2));
        this.F.observeForever("data_link_state", this);
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        this.M = ObservableCompat.LIZ(0L, 1L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 71));
        this.j = ((Boolean) this.F.get("data_interact_audience_video_translation", (String) Boolean.FALSE)).booleanValue();
        LIZLLL(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0307  */
    @Override // X.InterfaceC909140Zen
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r30) {
        /*
            Method dump skipped, instructions count: 1297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309570By4.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    @Override // X.InterfaceC909140Zen
    public final boolean Pd(int i, int i2) {
        if (this.D && i == 1) {
            return true;
        }
        return false;
    }

    public final int LJFF(boolean z, boolean z2) {
        float fDip2Px;
        if (!z && !z2) {
            fDip2Px = UIUtils.dip2Px(this.b, 60.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(this.b, 52.0f);
        }
        return (int) fDip2Px;
    }

    public final InteractAudienceGuestWindow LJIIIZ(String str, String str2) {
        for (InteractAudienceGuestWindow interactAudienceGuestWindow : this.f) {
            if (str != null && str.equals(interactAudienceGuestWindow.getPresenter().LJFF())) {
                return interactAudienceGuestWindow;
            }
            if (!TextUtils.isEmpty(str2) && TextUtils.equals(interactAudienceGuestWindow.getPresenter().LIZJ(), str2)) {
                return interactAudienceGuestWindow;
            }
        }
        return null;
    }

    public final void LJIJJLI(String str, InteractAudienceGuestWindow interactAudienceGuestWindow) {
        String idString;
        IBaseUser iBaseUserO = this.o.O(str);
        Map map = (Map) this.F.get("cmd_interact_link_window_change", (String) new HashMap());
        if (iBaseUserO == null) {
            idString = "";
        } else {
            idString = iBaseUserO.getIdString();
        }
        map.put(idString, interactAudienceGuestWindow);
        this.F.lambda$put$1("cmd_interact_link_window_change", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
    @Override // X.C310000Byl, X.C0CAI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            boolean r0 = r10.D
            if (r0 != 0) goto Lf8
            boolean r0 = r10.A
            if (r0 == 0) goto Lf8
            com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWindow r3 = r10.LJIIIZ(r11, r12)
            if (r3 != 0) goto Lf
            return
        Lf:
            java.util.Map<java.lang.String, X.0By5> r0 = r10.f1427O
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.remove(r12)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r10.z
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getBaseOwner()
            java.lang.String r1 = r0.getIdString()
            X.0Bxz r0 = r3.getPresenter()
            r4 = 0
            r5 = 1
            r8 = 0
            if (r0 == 0) goto Lf1
            X.0Bxz r0 = r3.getPresenter()
            java.lang.String r0 = r0.LJFF()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lf1
            X.0Bxz r0 = r3.getPresenter()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r6 = r0.LIZLLL()
            if (r6 == 0) goto Lf1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getUser()
            if (r0 == 0) goto Lf1
            java.util.List<java.lang.String> r1 = r10.L
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getUser()
            java.lang.String r0 = r0.getIdString()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lc6
            java.util.List<java.lang.String> r0 = r10.L
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
        L61:
            long r6 = r6.getPaidCount()
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 <= 0) goto Lf1
            boolean r0 = r10.B
            if (r0 == 0) goto Lf1
            com.bytedance.android.live.core.widget.HSImageView r1 = r3.i
            if (r1 == 0) goto L78
            int r0 = r3.getVisibility()
            r1.setVisibility(r0)
        L78:
            com.bytedance.android.live.core.widget.HSImageView r5 = r3.i
            X.0Bxz r0 = r3.a
            if (r0 == 0) goto Lc4
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.LJ()
            if (r0 == 0) goto Lc4
            com.bytedance.android.live.api.IImageModel r2 = r0.getAvatarMedium()
        L88:
            com.bytedance.android.livesdk.utils.LiveBlurProcessor r1 = new com.bytedance.android.livesdk.utils.LiveBlurProcessor
            r0 = 15
            r1.<init>(r0)
            com.bytedance.android.live.core.utils.ImageLoader.LJIIIZ(r5, r2, r1)
            android.view.View r0 = r3.h
            if (r0 == 0) goto L99
            r0.setVisibility(r4)
        L99:
            android.widget.TextView r1 = r3.j
            if (r1 == 0) goto La4
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r1.setText(r0)
        La4:
            r1 = 3
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r1 = io.reactivex.Observable.timer(r1, r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            Y.AConsumerS272S0200000_6 r1 = new Y.AConsumerS272S0200000_6
            r0 = 4
            r1.<init>(r10, r3, r0)
            io.reactivex.disposables.Disposable r0 = r2.subscribe(r1)
            r10.N = r0
        Lc0:
            r10.LJIL(r12)
            return
        Lc4:
            r2 = 0
            goto L88
        Lc6:
            boolean r0 = r6.isAnonymous()
            if (r0 == 0) goto Ld7
            r0 = 2131861959(0x7f11a1c7, float:1.9357806E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L61
        Ld7:
            androidx.fragment.app.FragmentActivity r2 = r10.b
            java.lang.Object[] r1 = new java.lang.Object[r5]
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getUser()
            java.lang.String r0 = r0.getNickName()
            r1[r4] = r0
            r0 = 2131862061(0x7f11a22d, float:1.9358012E38)
            java.lang.String r0 = r2.getString(r0, r1)
            X.C1478810oTc.LIZIZ(r2, r0)
            goto L61
        Lf1:
            r10.LJJI(r3)
            r10.LIZLLL(r5)
            goto Lc0
        Lf8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309570By4.LJIIIIZZ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    @Override // X.C310000Byl, X.C0CAI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(java.util.List<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r6, long r7, com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser r9) {
        /*
            r5 = this;
            boolean r0 = r5.B
            if (r0 != 0) goto L16
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            boolean r0 = r0.isTalkRoomAdmin()
            if (r0 == 0) goto L25
        L16:
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r6)
            java.lang.String r4 = ""
            java.lang.String r3 = "data_interact_number_dot_show"
            if (r0 == 0) goto L26
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.F
            r0.lambda$put$1(r3, r4)
        L25:
            return
        L26:
            boolean r0 = r5.B
            if (r0 == 0) goto L60
            X.0Bdo r0 = X.InterfaceC295540BbR.S3
            r0.getClass()
            X.0BbR r0 = X.C297010Bdo.LIZ()
            if (r0 == 0) goto L7c
            X.0BbR r0 = X.C297010Bdo.LIZ()
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserCenter()
            java.util.List r0 = r0.C()
            int r2 = r0.size()
        L45:
            r1 = 99
            if (r2 > r1) goto L4e
            int r0 = X.C294890BaO.LIZ()
            int r2 = r2 + r0
        L4e:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            if (r2 <= r1) goto L5d
            java.lang.String r0 = "99+"
        L56:
            r4 = r0
        L57:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.F
            r0.lambda$put$1(r3, r4)
            return
        L5d:
            if (r2 > 0) goto L56
            goto L57
        L60:
            X.0BZa r0 = X.C0BZN.R3
            r0.getClass()
            X.0BZN r0 = X.C294390BZa.LIZ()
            if (r0 == 0) goto L7c
            X.0BZN r0 = X.C294390BZa.LIZ()
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserCenter()
            java.util.List r0 = r0.C()
            int r2 = r0.size()
            goto L45
        L7c:
            r2 = 0
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309570By4.LJIIZILJ(java.util.List, long, com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser):void");
    }

    public final void LJJ(View view, String str, int i, int i2) {
        FrameLayout.LayoutParams layoutParams;
        int iLJJII;
        int i3;
        int iLIZLLL;
        if (!this.D && this.A) {
            if (TextUtils.equals(str, C0C58.LJIIL().LJ)) {
                this.s = i;
                this.f1429t = i2;
                if (this.C) {
                    if ((i2 >= i && !this.z.isThirdParty()) || (this.z.isThirdParty() && this.z.getStreamUrlExtraSafely().getHeightFlex() >= this.z.getStreamUrlExtraSafely().getWidthFlex())) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else {
                        int iLJJI = C1621630sBy.LJJI();
                        layoutParams = new FrameLayout.LayoutParams(iLJJI, (i2 * iLJJI) / i);
                        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                        if (interfaceC1591810rPsLJIIJ != null) {
                            iLIZLLL = interfaceC1591810rPsLJIIJ.Db().getValue().LIZLLL();
                        } else {
                            iLIZLLL = 0;
                        }
                        layoutParams.topMargin = iLIZLLL;
                    }
                } else {
                    int measuredWidth = this.c.getMeasuredWidth();
                    int measuredHeight = this.c.getMeasuredHeight();
                    if (measuredHeight != 0 && measuredWidth != 0 && i != 0 && i2 != 0) {
                        layoutParams = new FrameLayout.LayoutParams((measuredHeight * i) / i2, -1);
                        layoutParams.gravity = 1;
                        if (LJIJJ()) {
                            i3 = 0;
                        } else {
                            if (DigHoleScreenUtil.LIZIZ(this.c.getContext(), this.C, false)) {
                                iLJJII = C1621630sBy.LJJII() / 2;
                            } else {
                                iLJJII = 0;
                            }
                            i3 = -iLJJII;
                        }
                        layoutParams.leftMargin = i3;
                    } else {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, this.f1428m);
                if (view instanceof SurfaceView) {
                    SurfaceView surfaceView = (SurfaceView) view;
                    this.f1428m = surfaceView;
                    surfaceView.setZOrderMediaOverlay(false);
                }
                this.f1428m.setVisibility(0);
                this.c.addView(this.f1428m, 0);
                this.d = LayoutInflater.from(this.c.getContext()).inflate(R.layout.__res_0x7f0d37b0, (ViewGroup) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, new FrameLayout.LayoutParams(-1, -1));
                this.c.addView(this.d);
                this.d.setVisibility(8);
                return;
            }
            InteractAudienceGuestWindow interactAudienceGuestWindowLJIIIZ = LJIIIZ("", str);
            if (interactAudienceGuestWindowLJIIIZ != null) {
                LJIL(str);
                LJJI(interactAudienceGuestWindowLJIIIZ);
            }
            InteractAudienceGuestWindow interactAudienceGuestWindowLJI = LJI(str);
            if (interactAudienceGuestWindowLJI == null) {
                return;
            }
            if (!this.B && TextUtils.equals(str, C0C58.LJIIL().LJFF)) {
                this.n = interactAudienceGuestWindowLJI;
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(this.p, this.q));
                if (view instanceof SurfaceView) {
                    ((SurfaceView) view).setZOrderMediaOverlay(true);
                }
                interactAudienceGuestWindowLJI.LIZ(view);
            }
            IBaseUser iBaseUserO = this.o.O(str);
            Iterator it = ((ArrayList) this.g).iterator();
            while (it.hasNext()) {
                C294510BZm c294510BZm = (C294510BZm) it.next();
                if (iBaseUserO != null && c294510BZm.getUser() != null && c294510BZm.getUser().getIdString().equals(iBaseUserO.getIdString())) {
                    it.remove();
                    c294510BZm.LIZIZ();
                }
            }
            LJIJJLI(str, interactAudienceGuestWindowLJI);
            LIZ(interactAudienceGuestWindowLJI);
            if (this.B && C295830Bbu.LIZ()) {
                interactAudienceGuestWindowLJI.LIZJ();
            }
            LJIIJ(this.o.getOnlineUserList());
            LIZLLL(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0By7] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0By6] */
    public C309570By4(IRoom iRoom, boolean z, FrameLayout frameLayout, LinkUserInfoCenterV2 linkUserInfoCenterV2, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner) {
        this.b = fragmentActivity;
        this.z = iRoom;
        this.B = z;
        this.c = frameLayout;
        this.o = linkUserInfoCenterV2;
        linkUserInfoCenterV2.K(this);
        this.y = new LiveSeiHelper(this);
        this.K = lifecycleOwner;
        this.x = new C309530By0(iRoom, linkUserInfoCenterV2, this);
        Resources resources = fragmentActivity.getResources();
        this.p = resources.getDimensionPixelSize(R.dimen.__res_0x7f070c27);
        this.q = resources.getDimensionPixelSize(R.dimen.__res_0x7f070c26);
        this.r = (int) UIUtils.dip2Px(fragmentActivity, 4.0f);
    }
}
