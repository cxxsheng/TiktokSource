package com.bytedance.android.live.broadcast.widget;

import X.C07NN;
import X.C0C7G;
import X.C1438240nQB;
import X.C1441520nVT;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C929640aBr;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import X.ViewOnClickListenerC945140aar;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewPaidLiveInfoWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final FrameLayout p;
    public final FrameLayout q;
    public final Lazy r = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 303));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5690t = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 302));
    public TextView u;
    public HSImageView v;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, w[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewPaidLiveInfoWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewPaidLiveInfoWidget[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Jg().bl1(new ALambdaS914S0100000_30(this, 429));
        zh().Vl1().LIZ(new ALambdaS914S0100000_30(this, 430));
        StartLiveViewModel startLiveViewModelZh = zh();
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) startLiveViewModelZh.v4.LIZ(startLiveViewModelZh, StartLiveViewModel.B4[95])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 431), 198));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = zh().dm1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 432), 198));
        if (disposableSubscribe2 != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
    }

    public final void Ch(boolean z) {
        PreviewStatusInfo value = Jg().dl1().getValue();
        value.setHasPaidLiveTicket(z);
        Jg().dl1().setValue(value);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        boolean z = true;
        if (C1441520nVT.LIZJ().booleanValue()) {
            if (C1441520nVT.LIZ(liveMode)) {
                if (zh().Fl1().getValue().intValue() == 0) {
                    z = false;
                }
                FrameLayout frameLayout = this.p;
                if (frameLayout != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(frameLayout, z);
                }
                FrameLayout frameLayout2 = this.q;
                if (frameLayout2 != null) {
                    UtilityKotlinExtentionsKt.LJJIFFI(frameLayout2, z);
                    return;
                }
                return;
            }
            FrameLayout frameLayout3 = this.p;
            if (frameLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout3);
            }
            FrameLayout frameLayout4 = this.q;
            if (frameLayout4 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
            return;
        }
        if (C07NN.LIZLLL(this.dataCenter).LIZJ().LJFF(liveMode)) {
            if (zh().Fl1().getValue().intValue() == 0) {
                z = false;
            }
            FrameLayout frameLayout5 = this.p;
            if (frameLayout5 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(frameLayout5, z);
            }
            FrameLayout frameLayout6 = this.q;
            if (frameLayout6 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(frameLayout6, z);
            return;
        }
        FrameLayout frameLayout7 = this.p;
        if (frameLayout7 != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout7);
        }
        FrameLayout frameLayout8 = this.q;
        if (frameLayout8 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(frameLayout8);
    }

    public final void Ah(C1438240nQB c1438240nQB) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        boolean z;
        if (c1438240nQB.LIZIZ == 1) {
            FrameLayout frameLayout = this.p;
            if (frameLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout);
            }
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout2);
            }
            Bh(c1438240nQB, false);
            StartLiveViewModel startLiveViewModelZh = zh();
            startLiveViewModelZh.Fl1().setValue(1);
            startLiveViewModelZh.am1().setValue(Long.valueOf(c1438240nQB.LJI));
            startLiveViewModelZh.bm1().setValue(c1438240nQB.LJII);
            startLiveViewModelZh.El1().setValue(Integer.valueOf(c1438240nQB.LJIILJJIL));
            startLiveViewModelZh.Yl1().setValue(c1438240nQB.LJIIJJI);
            startLiveViewModelZh.Zl1().setValue(Boolean.valueOf(c1438240nQB.LJIIIIZZ));
            startLiveViewModelZh.Cl1().setValue(Integer.valueOf(c1438240nQB.LJIIL));
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1 = startLiveViewModelZh.Rl1();
            int i = c1438240nQB.LJIILIIL;
            if (i == 0 || i == 1) {
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null && currentUser.getSecret() == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
            }
            interfaceC1162204ZtRl1.setValue(Integer.valueOf(i));
            if (c1438240nQB.LIZJ == 1) {
                z = true;
            } else {
                z = false;
            }
            Ch(z);
            if (!TextUtils.isEmpty(c1438240nQB.LJIIIZ)) {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.context, c1438240nQB.LJIIIZ, 0, true, false, 20, (Object) null);
            } else {
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.context, R.string.__res_0x7f11a988, 0, true, false, 20, (Object) null);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_activity_related_toast_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", "direct_shoot"), TuplesKt.to("live_type", C0C7G.LIZ(Jg().gl1().getValue())), TuplesKt.to("ticket_id", String.valueOf(c1438240nQB.LJI)), TuplesKt.to("ticket_name", c1438240nQB.LJFF)), new Object[0]);
        } else {
            FrameLayout frameLayout3 = this.p;
            if (frameLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout3);
            }
            FrameLayout frameLayout4 = this.q;
            if (frameLayout4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
            }
            StartLiveViewModel startLiveViewModelZh2 = zh();
            startLiveViewModelZh2.Fl1().setValue(0);
            C951570alE c951570alE = startLiveViewModelZh2.n4;
            KProperty<?>[] kPropertyArr = StartLiveViewModel.B4;
            ((InterfaceC1162304Zu) c951570alE.LIZ(startLiveViewModelZh2, kPropertyArr[87])).setValue(null);
            startLiveViewModelZh2.Dl1().setValue("");
            int i2 = c1438240nQB.LIZIZ;
            if (i2 == 2) {
                startLiveViewModelZh2.am1().setValue(Long.valueOf(c1438240nQB.LJI));
                startLiveViewModelZh2.bm1().setValue(c1438240nQB.LJII);
                startLiveViewModelZh2.Yl1().setValue(c1438240nQB.LJIIJJI);
                startLiveViewModelZh2.El1().setValue(Integer.valueOf(c1438240nQB.LJIILJJIL));
                Ch(true);
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.context, R.string.__res_0x7f1194be, 0, true, false, 20, (Object) null);
            } else if (i2 == 3) {
                startLiveViewModelZh2.am1().setValue(0L);
                startLiveViewModelZh2.Yl1().setValue("");
                ((InterfaceC1162304Zu) startLiveViewModelZh2.b4.LIZ(startLiveViewModelZh2, kPropertyArr[83])).setValue(-1L);
                Ch(false);
            } else {
                startLiveViewModelZh2.am1().setValue(0L);
                startLiveViewModelZh2.Yl1().setValue("");
                Ch(false);
            }
            startLiveViewModelZh2.El1().setValue(Integer.valueOf(c1438240nQB.LJIILJJIL));
            startLiveViewModelZh2.Zl1().setValue(null);
            startLiveViewModelZh2.Cl1().setValue(0);
        }
        Map<String, ? extends Object> map = c1438240nQB.LIZ;
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
            }
            Map map2 = MapsKt__MapsKt.toMap(arrayList);
            if (map2 != null) {
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_ANCHOR_TICKET_INFO_UPDATE, map2, null, null, null, 28, null);
            }
        }
    }

    public PreviewPaidLiveInfoWidget(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.p = frameLayout;
        this.q = frameLayout2;
    }

    public final void Bh(C1438240nQB c1438240nQB, boolean z) {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (z && c1438240nQB.LJI != zh().am1().getValue().longValue()) {
            return;
        }
        String strLJJIIJ = c1438240nQB.LJFF;
        ImageModel imageModelGenBy = ImageModel.genBy(c1438240nQB.LIZLLL);
        if (c1438240nQB.LIZIZ == 1) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUser = interfaceC1485280oe3User.getCurrentUser();
            } else {
                currentUser = null;
            }
            if (c1438240nQB.LJIIJ == 4 && currentUser != null) {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a989, currentUser.getNickName());
                Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                IImageModel avatarThumb = currentUser.getAvatarThumb();
                if (avatarThumb == null || (imageModelGenBy = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, avatarThumb)) == null) {
                    imageModelGenBy = new ImageModel();
                }
            } else {
                imageModelGenBy.setUri(c1438240nQB.LJ);
            }
            ((TextView) this.s.getValue()).setText(strLJJIIJ);
            HSImageView hSImageView = this.v;
            if (hSImageView != null) {
                ImageUtil.loadImageWithRadius(hSImageView, imageModelGenBy, 0, 4);
            }
            int i = c1438240nQB.LJIIJ;
            if (i != 3) {
                if (i != 4) {
                    TextView textView = this.u;
                    if (textView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView);
                    }
                } else {
                    TextView textView2 = this.u;
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ab86));
                    }
                    TextView textView3 = this.u;
                    if (textView3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(textView3);
                    }
                }
            } else {
                TextView textView4 = this.u;
                if (textView4 != null) {
                    textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ab85));
                }
                TextView textView5 = this.u;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView5);
                }
            }
            if (z) {
                int i2 = c1438240nQB.LJIIJ;
                StartLiveViewModel startLiveViewModelZh = zh();
                if (i2 != ((Number) ((InterfaceC1162304Zu) startLiveViewModelZh.P2.LIZ(startLiveViewModelZh, StartLiveViewModel.B4[74])).getValue()).intValue() && !TextUtils.isEmpty(c1438240nQB.LJIIIZ)) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.context, c1438240nQB.LJIIIZ, 0, true, false, 20, (Object) null);
                }
            }
            StartLiveViewModel startLiveViewModelZh2 = zh();
            startLiveViewModelZh2.Fl1().setValue(1);
            C951570alE c951570alE = startLiveViewModelZh2.P2;
            KProperty<?>[] kPropertyArr = StartLiveViewModel.B4;
            ((InterfaceC1162304Zu) c951570alE.LIZ(startLiveViewModelZh2, kPropertyArr[74])).setValue(Integer.valueOf(c1438240nQB.LJIIJ));
            ((InterfaceC1162304Zu) startLiveViewModelZh2.n4.LIZ(startLiveViewModelZh2, kPropertyArr[87])).setValue(ViewOnClickListenerC945140aar.LJ(imageModelGenBy));
            startLiveViewModelZh2.Dl1().setValue(strLJJIIJ);
            startLiveViewModelZh2.Cl1().setValue(Integer.valueOf(c1438240nQB.LJIIL));
        }
    }
}
