package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C1578920r55;
import X.C1580910r8I;
import X.C1586350rH4;
import X.C1586370rH6;
import X.C1621630sBy;
import X.C1631590sS2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579360r5n;
import X.InterfaceC1580870r8E;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsChatChannelLinkFloatViewWidget extends RoomRecyclableWidget {
    public View a;
    public HSImageView b;
    public ProgressBar c;
    public View d;
    public boolean e;
    public IChannelLinkService f;
    public IChannelLinkService.ICurrentUserLinkStatus g;
    public Disposable i;
    public CompositeDisposable j;
    public IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel h = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
    public final CompositeDisposable k = new CompositeDisposable();
    public int l = -1;

    public abstract void Bh();

    public abstract boolean Ig();

    public abstract void Jg();

    public abstract C1578920r55 Kg();

    public abstract long Lg();

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void zh();

    public final View th() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expendArrow");
        return null;
    }

    public final View uh() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkContainer");
        return null;
    }

    public final HSImageView vh() {
        HSImageView hSImageView = this.b;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkStatusIv");
        return null;
    }

    public final ProgressBar wh() {
        ProgressBar progressBar = this.c;
        if (progressBar != null) {
            return progressBar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkVolumeView");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        this.e = false;
        this.f = null;
        this.g = null;
        this.l = -1;
        this.h = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        CompositeDisposable compositeDisposable2 = this.k;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
        this.f = null;
    }

    public final void Ah() {
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(4L).map(new AFunctionS464S0100000_32((Function1) AFLambdaS385S0000000_27.get$arr$(4), 23)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 593), 287));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Dh() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelLinkFloatViewWidget.Dh():void");
    }

    public final void xh() {
        boolean zLJIIL;
        IChannelLinkService iChannelLinkService;
        boolean z;
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus = this.g;
        if (iCurrentUserLinkStatus != null) {
            if (iCurrentUserLinkStatus.LIZIZ() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser && (iChannelLinkService = this.f) != null && iChannelLinkService.LJIIJJI(iCurrentUserLinkStatus.getUser().getIdString())) {
                if (iCurrentUserLinkStatus.getSilenceStatus() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                C1580910r8I.LIZLLL(Lg(), "other_tab", z, true);
                String str = "";
                if (iCurrentUserLinkStatus.getSilenceStatus() == 0) {
                    IChannelLinkService iChannelLinkService2 = this.f;
                    if (iChannelLinkService2 != null) {
                        String idString = iCurrentUserLinkStatus.getUser().getIdString();
                        if (idString != null) {
                            str = idString;
                        }
                        iChannelLinkService2.LIZLLL(str, iCurrentUserLinkStatus.getUser().getSecUid(), true);
                        return;
                    }
                    return;
                }
                IChannelLinkService iChannelLinkService3 = this.f;
                if (iChannelLinkService3 == null) {
                    return;
                }
                String idString2 = iCurrentUserLinkStatus.getUser().getIdString();
                if (idString2 != null) {
                    str = idString2;
                }
                iChannelLinkService3.LIZLLL(str, iCurrentUserLinkStatus.getUser().getSecUid(), false);
                return;
            }
            IChannelLinkService iChannelLinkService4 = this.f;
            if (iChannelLinkService4 != null) {
                zLJIIL = iChannelLinkService4.LJIIL();
            } else {
                zLJIIL = false;
            }
            C1580910r8I.LJFF(Lg(), "ball", zLJIIL);
            IChannelLinkService iChannelLinkService5 = this.f;
            if (iChannelLinkService5 != null && iChannelLinkService5.LJIIL()) {
                IChannelLinkService iChannelLinkService6 = this.f;
                if (iChannelLinkService6 != null) {
                    iChannelLinkService6.LJIILIIL(false);
                }
            } else {
                IChannelLinkService iChannelLinkService7 = this.f;
                if (iChannelLinkService7 != null) {
                    iChannelLinkService7.LJIILIIL(true);
                }
            }
            Eh(iCurrentUserLinkStatus, this.h);
        }
    }

    public final void Ch(IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus) {
        if (iCurrentUserLinkStatus.getLinkStatus() == 2) {
            Eh(iCurrentUserLinkStatus, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT);
        } else {
            IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus2 = this.g;
            if (iCurrentUserLinkStatus2 != null && iCurrentUserLinkStatus2.getLinkStatus() == 2) {
                Eh(iCurrentUserLinkStatus, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT);
            }
        }
        this.g = iCurrentUserLinkStatus;
    }

    public final void Fh(List<? extends IChannelLinkService.IOnlineUserLinkerStatus> list) {
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus = this.g;
        if (iCurrentUserLinkStatus != null && iCurrentUserLinkStatus.getLinkStatus() == 2) {
            return;
        }
        this.h = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT;
        for (IChannelLinkService.IOnlineUserLinkerStatus iOnlineUserLinkerStatus : list) {
            if (iOnlineUserLinkerStatus.LIZ().ordinal() > this.h.ordinal()) {
                this.h = iOnlineUserLinkerStatus.LIZ();
            }
        }
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus2 = this.g;
        if (iCurrentUserLinkStatus2 != null) {
            Eh(iCurrentUserLinkStatus2, this.h);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        PropertyOwner propertyOwnerXk;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<C1578920r55> state;
        Observable<C1578920r55> observableOnValueChanged;
        Disposable disposableSubscribe2;
        this.j = new CompositeDisposable();
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIJI(containerView);
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null && (observableOnValueChanged = state.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 591), 287))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.j);
        }
        InterfaceC1580870r8E interfaceC1580870r8ELJI = ChatChannelUtils.LJI(getRoomContext());
        if (interfaceC1580870r8ELJI != null && (propertyOwnerXk = interfaceC1580870r8ELJI.Xk()) != null && (disposableSubscribe = propertyOwnerXk.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 592), 287))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.j);
        }
        Dh();
    }

    public final void Eh(IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Boolean boolValueOf;
        IChannelLinkService iChannelLinkService;
        int i;
        IChannelLinkService iChannelLinkService2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linkStatus: ");
        sb.append(iCurrentUserLinkStatus.getLinkStatus());
        sb.append(", silenceStatus: ");
        sb.append(iCurrentUserLinkStatus.getSilenceStatus());
        sb.append(", isMuteAllRemoteUser: ");
        IChannelLinkService iChannelLinkService3 = this.f;
        if (iChannelLinkService3 != null) {
            boolValueOf = Boolean.valueOf(iChannelLinkService3.LJIIL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.e("LinkFloat", StringBuilderCache.release(sb));
        if (iCurrentUserLinkStatus.getLinkStatus() == 2 && iCurrentUserLinkStatus.getSilenceStatus() == 0) {
            ImageLoader.LIZIZ(vh(), R.drawable.__res_0x7f087106);
            HSImageView hSImageViewVh = vh();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119333));
            LiveAccessibilityHelper.LIZIZ(hSImageViewVh, StringBuilderCache.release(sb2), true);
            HSImageView hSImageViewVh2 = vh();
            if (hSImageViewVh2 != null) {
                hSImageViewVh2.setImportantForAccessibility(1);
            }
            UtilityKotlinExtentionsKt.LJIL(wh());
            wh().setProgress(C1586350rH4.LIZ(iCurrentUserLinkStatus.LIZ()));
            this.l = -1;
            return;
        }
        if (iCurrentUserLinkStatus.getLinkStatus() == 2 && iCurrentUserLinkStatus.getSilenceStatus() != 0) {
            ImageLoader.LIZIZ(vh(), R.drawable.__res_0x7f087105);
            HSImageView hSImageViewVh3 = vh();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
            sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11932f));
            LiveAccessibilityHelper.LIZIZ(hSImageViewVh3, StringBuilderCache.release(sb3), true);
            HSImageView hSImageViewVh4 = vh();
            if (hSImageViewVh4 != null) {
                hSImageViewVh4.setImportantForAccessibility(1);
            }
            UtilityKotlinExtentionsKt.LJIJI(wh());
            this.l = -1;
            return;
        }
        if (iCurrentUserLinkStatus.getLinkStatus() != 2 && (iChannelLinkService2 = this.f) != null && iChannelLinkService2.LJIIL()) {
            ImageLoader.LIZIZ(vh(), R.drawable.__res_0x7f087107);
            HSImageView hSImageViewVh5 = vh();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f119324));
            sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f119332));
            LiveAccessibilityHelper.LIZIZ(hSImageViewVh5, StringBuilderCache.release(sb4), true);
            HSImageView hSImageViewVh6 = vh();
            if (hSImageViewVh6 != null) {
                hSImageViewVh6.setImportantForAccessibility(1);
            }
            UtilityKotlinExtentionsKt.LJIJI(wh());
            this.l = -1;
            return;
        }
        if (iCurrentUserLinkStatus.getLinkStatus() == 2 || (iChannelLinkService = this.f) == null || iChannelLinkService.LJIIL()) {
            return;
        }
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        switch (C1586370rH6.LIZ[volumeLevel.ordinal()]) {
            case 1:
                i = R.drawable.__res_0x7f087108;
                break;
            case 2:
                i = R.drawable.__res_0x7f087109;
                break;
            case 3:
                i = R.drawable.__res_0x7f08710a;
                break;
            case 4:
            case 5:
                i = R.drawable.__res_0x7f08710b;
                break;
            case 6:
                i = R.drawable.__res_0x7f08710c;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (this.l != i) {
            ImageLoader.LIZIZ(vh(), i);
            this.l = i;
        }
        HSImageView hSImageViewVh7 = vh();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f119324));
        sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f119333));
        LiveAccessibilityHelper.LIZIZ(hSImageViewVh7, StringBuilderCache.release(sb5), true);
        HSImageView hSImageViewVh8 = vh();
        if (hSImageViewVh8 != null) {
            hSImageViewVh8.setImportantForAccessibility(1);
        }
        UtilityKotlinExtentionsKt.LJIJI(wh());
    }
}
