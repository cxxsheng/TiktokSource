package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol.DefFrequencyControlManager;
import com.ss.android.ugc.aweme.poi.anchor.common.vc.popup.AnchorPopupGuideTrigger;
import com.ss.android.ugc.aweme.poi.anchor.common.vc.popup.PopupViewShowStatus;
import com.ss.android.ugc.aweme.poi.model.FrequencyControlStruct;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207699169e implements AnonymousClass1689<C20774016At>, Handler.Callback {
    public final PoiBaseAnchor<?, ?, ?> a;
    public final C207707169m b;
    public final C169X c;
    public final Function0<Unit> d;
    public final C207698169d e;
    public C20774016At f;
    public float g;
    public boolean h;
    public boolean i;
    public PopupViewShowStatus j;
    public final Lazy k;
    public C16AD l;

    /* renamed from: m, reason: collision with root package name */
    public final DefFrequencyControlManager f4249m;
    public final TransmitHandler n;
    public final C20773516Ao o;
    public final C20773816Ar p;

    @Override // X.AnonymousClass1689
    public final void reset() {
        LIZ();
    }

    public final void LIZ() {
        ALog.i("PopupVC", "clear");
        LIZJ();
        this.j = PopupViewShowStatus.NOT_SHOW;
        this.i = false;
        this.g = -1.0f;
        this.f = null;
        this.h = false;
    }

    public final void LIZJ() {
        ALog.i("PopupVC", "dismiss");
        if (this.j == PopupViewShowStatus.SHOWING) {
            this.j = PopupViewShowStatus.HAS_SHOWED;
        }
        QmiHandler.removeMessages2(this.n, 123);
        C16AD c16ad = this.l;
        if (c16ad != null) {
            c16ad.LIZ();
        }
        this.l = null;
        DuxPopoverLayout view = this.c.getView();
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LJ() {
        Context context;
        if (this.i) {
            return;
        }
        DuxPopoverLayout view = this.c.getView();
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        ALog.i("PopupVC", "trigger show now");
        this.i = true;
        DuxPopoverLayout view2 = this.c.getView();
        if (view2 != null && (context = view2.getContext()) != null) {
            C20773516Ao c20773516Ao = this.o;
            PoiBaseAnchor<?, ?, ?> owner = this.a;
            C20773816Ar c20773816Ar = this.p;
            C207698169d showResultCallback = this.e;
            c20773516Ao.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(showResultCallback, "showResultCallback");
            C16AD c16ad = C16AD.LIZ;
            C16AD.LIZIZ = new WeakReference<>(c20773816Ar);
            C16AD.LIZJ = new WeakReference<>(showResultCallback);
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, owner), AnchorPopupGuideTrigger.LIZ);
            this.l = c16ad;
            return;
        }
        ALog.w("PopupVC", "trigger but context is null");
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        boolean z;
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 123) {
                ALog.i("PopupVC", "at dismiss time now");
                LIZJ();
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.AnonymousClass1689
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C20774016At state) {
        int iIntValue;
        float f;
        Integer num;
        Intrinsics.checkNotNullParameter(state, "state");
        this.f = state;
        if (!state.LIZJ) {
            LIZ();
            return;
        }
        this.j = PopupViewShowStatus.READY_TO_SHOW;
        Aweme aweme = this.b.d;
        if (aweme != null && (num = aweme.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        long j = state.LJII;
        if (j == 0) {
            ALog.i("PopupVC", "need show just when anchor show");
            f = -2.0f;
        } else {
            if (j < 0) {
                ALog.i("PopupVC", "need show when video play complete");
            } else if (iIntValue > 0 && iIntValue > j) {
                f = (j / iIntValue) * 100;
            }
            f = -1.0f;
        }
        this.g = f;
        if (this.h) {
            ALog.i("PopupVC", "hasRequestTrigger before");
            this.h = false;
            LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.16Ao] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.16Ar] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.169d] */
    public C207699169e(PoiBaseAnchor anchor, C207707169m vm, C1222360hnz popupView, Function0 function0) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(popupView, "popupView");
        this.a = anchor;
        this.b = vm;
        this.c = popupView;
        this.d = function0;
        this.e = new C11JH<View>() { // from class: X.169d
            @Override // X.C11JH
            public final View LIZ() {
                C207699169e c207699169e = this.LIZ;
                C20774016At c20774016At = c207699169e.f;
                if (c20774016At == null) {
                    ALog.e("PopupVC", "try show but no state");
                    return null;
                }
                if (!c20774016At.LIZJ) {
                    ALog.e("PopupVC", "try show but state is disable now");
                    return null;
                }
                C169X c169x = c207699169e.c;
                ALog.i("PopupVC", "showView");
                if (!c169x.LIZ(c20774016At)) {
                    return null;
                }
                c207699169e.j = PopupViewShowStatus.SHOWING;
                c207699169e.n.sendEmptyMessageDelayed(123, c20774016At.LJI);
                DefFrequencyControlManager defFrequencyControlManager = c207699169e.f4249m;
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                defFrequencyControlManager.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene_");
                sb.append("poi_pop_up_view_fq");
                sb.append('_');
                sb.append(curUserId);
                String strRelease = StringBuilderCache.release(sb);
                ((Keva) defFrequencyControlManager.LIZ.getValue()).storeInt(strRelease, Math.max(((Keva) defFrequencyControlManager.LIZ.getValue()).getInt(strRelease, -1), 0) + 1);
                Function0<Unit> function02 = c207699169e.d;
                if (function02 != null) {
                    function02.invoke();
                }
                return this.LIZ.c.getView();
            }
        };
        this.g = -1.0f;
        this.j = PopupViewShowStatus.NOT_SHOW;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 448));
        this.f4249m = new DefFrequencyControlManager();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "PopupViewController_<init>_mHandler");
        this.n = transmitHandler;
        this.o = new Object() { // from class: X.16Ao
        };
        this.p = new InterfaceC20773616Ap() { // from class: X.16Ar
            @Override // X.InterfaceC20773616Ap
            public final boolean canShow() {
                C1318760kJT c1318760kJT;
                C207699169e c207699169e = this.LIZ;
                C20774016At c20774016At = c207699169e.f;
                if (c20774016At == null) {
                    ALog.e("PopupVC", "try detect can show but currentState is null");
                    return false;
                }
                if (!c20774016At.LIZJ) {
                    ALog.e("PopupVC", "try detect can show but state is disable now");
                    return false;
                }
                FrequencyControlStruct frequencyControlStruct = c20774016At.LJIIIIZZ;
                if (frequencyControlStruct == null) {
                    ALog.e("PopupVC", "try detect can show but frequencyControl is null");
                    return false;
                }
                DefFrequencyControlManager defFrequencyControlManager = c207699169e.f4249m;
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                C1759410vmC c1759410vmCLIZ = defFrequencyControlManager.LIZ(curUserId, new C1759170vlo(frequencyControlStruct.getType(), frequencyControlStruct.getEntity(), frequencyControlStruct.getShowTimes()));
                if (c1759410vmCLIZ.LIZIZ && c1759410vmCLIZ.LIZ) {
                    VideoItemParams videoItemParams = this.LIZ.a.c;
                    if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                        Object obj = c1318760kJT.get("video_tag_show_or_hide");
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        if (((Boolean) obj).booleanValue()) {
                            ALog.e("PopupVC", "try detect can show but hasTagShow");
                            return false;
                        }
                        DialogShowingManager dialogShowingManager = (DialogShowingManager) this.LIZ.k.getValue();
                        if (dialogShowingManager == null) {
                            ALog.w("PopupVC", "dialogShowManager is null,just ignore user interact");
                        } else if (dialogShowingManager.isCommentPanelShowing(true) || dialogShowingManager.isLongPressLayerShowing(true) || dialogShowingManager.isSharePanelShowing(true)) {
                            ALog.e("PopupVC", "try detect can show but interactWithOther");
                            return false;
                        }
                        ALog.d("PopupVC", "try detect can show and show it now!");
                        return true;
                    }
                    ALog.e("PopupVC", "try detect can show but dataCenter is null can not judge tagShow status");
                    return false;
                }
                ALog.e("PopupVC", "try detect can show but frequencyControl refuse it");
                return false;
            }
        };
    }
}
