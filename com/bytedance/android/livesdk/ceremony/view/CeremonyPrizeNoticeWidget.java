package com.bytedance.android.livesdk.ceremony.view;

import X.C1566805y3;
import X.C1626720sKB;
import X.C1626780sKH;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702506eq;
import Y.AObjectS169S0100000_32;
import android.animation.ObjectAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CeremonyPrizeNoticeWidget extends RoomRecyclableWidget {
    public CeremonyViewModel a;
    public C1626780sKH e;
    public C1626780sKH f;
    public Disposable g;
    public ObjectAnimator h;
    public boolean i;
    public ObjectAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectAnimator f6245m;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 77));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 75));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 76));
    public final ArrayList<C1626720sKB> j = new ArrayList<>();
    public final ArrayList<C1626720sKB> k = new ArrayList<>();
    public final CompositeDisposable n = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38c9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ImageView Jg() {
        return (ImageView) this.d.getValue();
    }

    public final void uh() {
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.h;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
        }
        this.h = null;
        ObjectAnimator objectAnimator3 = this.l;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        ObjectAnimator objectAnimator4 = this.l;
        if (objectAnimator4 != null) {
            objectAnimator4.removeAllListeners();
        }
        this.l = null;
        ObjectAnimator objectAnimator5 = this.f6245m;
        if (objectAnimator5 != null) {
            objectAnimator5.cancel();
        }
        ObjectAnimator objectAnimator6 = this.f6245m;
        if (objectAnimator6 != null) {
            objectAnimator6.removeAllListeners();
        }
        this.f6245m = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CeremonyViewModel ceremonyViewModel = this.a;
        if (ceremonyViewModel != null) {
            ceremonyViewModel.f6246m.setValue(null);
            ceremonyViewModel.k.clear();
            ceremonyViewModel.l.setValue(null);
            ceremonyViewModel.n = null;
        }
        this.i = false;
        uh();
        C1626780sKH c1626780sKH = this.e;
        if (c1626780sKH != null) {
            c1626780sKH.LIZ();
        }
        this.e = null;
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        this.j.clear();
        C1626780sKH c1626780sKH2 = this.f;
        if (c1626780sKH2 != null) {
            c1626780sKH2.LIZ();
        }
        this.f = null;
        this.k.clear();
        this.n.clear();
    }

    public final void Lg(C1626720sKB c1626720sKB) {
        if (c1626720sKB == null) {
            return;
        }
        if (this.i) {
            this.k.add(c1626720sKB);
            CollectionsKt__MutableCollectionsJVMKt.sort(this.k);
            return;
        }
        C1626780sKH c1626780sKH = this.f;
        if (c1626780sKH != null) {
            FrameLayout frameLayout = (FrameLayout) this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(frameLayout, "<get-bottomVideoView>(...)");
            th(c1626780sKH, frameLayout, c1626720sKB, false, c1626720sKB.e);
        }
    }

    public final void Ig(boolean z) {
        C1626780sKH c1626780sKH;
        C1626720sKB c1626720sKB;
        if (z) {
            CeremonyViewModel ceremonyViewModel = this.a;
            if (ceremonyViewModel != null) {
                while (ceremonyViewModel.k.peek() != null) {
                    C1626720sKB c1626720sKBPeek = ceremonyViewModel.k.peek();
                    Intrinsics.checkNotNull(c1626720sKBPeek);
                    if (c1626720sKBPeek.e <= 0) {
                        break;
                    }
                    C1626720sKB c1626720sKBPeek2 = ceremonyViewModel.k.peek();
                    Intrinsics.checkNotNull(c1626720sKBPeek2);
                    if (c1626720sKBPeek2.e >= TimeUtil.LIZJ() / 1000) {
                        break;
                    }
                    C1626720sKB c1626720sKBPeek3 = ceremonyViewModel.k.peek();
                    Intrinsics.checkNotNull(c1626720sKBPeek3);
                    if (!ceremonyViewModel.cl1(c1626720sKBPeek3.k)) {
                        break;
                    } else {
                        ceremonyViewModel.k.poll();
                    }
                }
                C1626720sKB c1626720sKBPoll = ceremonyViewModel.k.poll();
                ceremonyViewModel.f6246m.setValue(c1626720sKBPoll);
                if (c1626720sKBPoll != null && c1626720sKBPoll.e > TimeUtil.LIZJ() / 1000) {
                    ceremonyViewModel.n = c1626720sKBPoll;
                }
                if (ceremonyViewModel.k.isEmpty() && c1626720sKBPoll == null && (c1626720sKB = ceremonyViewModel.n) != null) {
                    if (c1626720sKB.e > TimeUtil.LIZJ() / 1000) {
                        ceremonyViewModel.el1(c1626720sKB);
                    } else {
                        ceremonyViewModel.n = null;
                    }
                }
                ceremonyViewModel.l.setValue(ceremonyViewModel.k.peek());
            }
            CeremonyViewModel ceremonyViewModel2 = this.a;
            if ((ceremonyViewModel2 == null || ceremonyViewModel2.f6246m.getValue() == null) && (c1626780sKH = this.e) != null) {
                c1626780sKH.LIZ();
                return;
            }
            return;
        }
        this.i = false;
        if (this.k.isEmpty()) {
            C1626780sKH c1626780sKH2 = this.f;
            if (c1626780sKH2 != null) {
                c1626780sKH2.LIZ();
                return;
            }
            return;
        }
        Lg(this.k.remove(0));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ViewModel viewModel;
        CeremonyViewModel ceremonyViewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        NextLiveData<C1626720sKB> nextLiveData;
        NextLiveData<C1626720sKB> nextLiveData2;
        NextLiveData<C1626720sKB> nextLiveData3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter = this.dataCenter;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null && (((interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) || (((interfaceC1162204ZtAl1 = vSDataContextLIZIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) || ((interfaceC1162204ZtBl1 = vSDataContextLIZIZ.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue())))) {
            ceremonyViewModel = (CeremonyViewModel) ((InterfaceC1702506eq) vSDataContextLIZIZ.i.LIZ(vSDataContextLIZIZ, VSDataContext.n[10])).getValue();
        } else {
            RoomContext roomContext = getRoomContext();
            if (roomContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContext.o3.LIZ(roomContext, MiddlewareRoomContext.z8[71])) != null) {
                viewModel = (ViewModel) interfaceC1702506eq.getValue();
            } else {
                viewModel = null;
            }
            ceremonyViewModel = (CeremonyViewModel) viewModel;
        }
        this.a = ceremonyViewModel;
        if (ceremonyViewModel != null) {
            ceremonyViewModel.bl1();
        }
        this.e = new C1626780sKH();
        this.f = new C1626780sKH();
        CeremonyViewModel ceremonyViewModel2 = this.a;
        if (ceremonyViewModel2 != null && (nextLiveData3 = ceremonyViewModel2.c) != null) {
            nextLiveData3.observe(this, new AObjectS169S0100000_32(this, 4));
        }
        CeremonyViewModel ceremonyViewModel3 = this.a;
        if (ceremonyViewModel3 != null && (nextLiveData2 = ceremonyViewModel3.f6246m) != null) {
            nextLiveData2.observe(this, new AObjectS169S0100000_32(this, 5), true);
        }
        CeremonyViewModel ceremonyViewModel4 = this.a;
        if (ceremonyViewModel4 != null && (nextLiveData = ceremonyViewModel4.l) != null) {
            nextLiveData.observe(this, new AObjectS169S0100000_32(this, 6), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean Kg(X.C1626720sKB r11, X.C1626720sKB r12) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget.Kg(X.0sKB, X.0sKB):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0373 A[PHI: r1 r6 r16
      0x0373: PHI (r1v91 com.bytedance.android.livesdkapi.depend.model.live.Room) = 
      (r1v121 com.bytedance.android.livesdkapi.depend.model.live.Room)
      (r1v124 com.bytedance.android.livesdkapi.depend.model.live.Room)
     binds: [B:41:0x00e5, B:39:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x0373: PHI (r6v7 java.lang.String) = (r6v10 java.lang.String), (r6v11 java.lang.String) binds: [B:41:0x00e5, B:39:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x0373: PHI (r16v3 long) = (r16v5 long), (r16v6 long) binds: [B:41:0x00e5, B:39:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(X.C1626780sKH r35, android.widget.FrameLayout r36, X.C1626720sKB r37, boolean r38, long r39) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget.th(X.0sKH, android.widget.FrameLayout, X.0sKB, boolean, long):void");
    }
}
