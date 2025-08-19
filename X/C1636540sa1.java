package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS199S0200000_32;
import Y.AObjectS323S0100000_32;
import Y.AObjectS511S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.interactive.EpisodeInteractiveContext;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveWidget;
import com.bytedance.android.livesdk.interactivity.interactive.utils.LiveInteractiveUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomAuthStatus;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0sa1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1636540sa1 extends LiveRecyclableWidget implements InterfaceC1636590sa6, OnMessageListener {
    public LiveInteractiveHelper b;
    public IMessageManager e;
    public InterfaceC1636650saC f;
    public final CompositeDisposable a = new CompositeDisposable();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public IBannerInfo d = null;

    public int Jg() {
        return 0;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f0e;
    }

    @Override // X.InterfaceC1636590sa6
    public final String getTag() {
        return "VSInteractionWidget";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1636590sa6
    public final boolean isVisible() {
        return this.isViewValid;
    }

    @Override // X.InterfaceC1636590sa6
    public final LifecycleRegistry k1() {
        return this.lifecycleRegistry;
    }

    @Override // X.InterfaceC1636590sa6
    public final <T> InterfaceC1631180sRN<T> y0() {
        return autoDispose();
    }

    @Override // X.InterfaceC1636590sa6
    public final void Ae() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationX(0.0f);
    }

    public LiveInteractiveHelper Ig() {
        return new LiveInteractiveHelper(isScreenPortrait(), this.dataCenter, this.context, this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() throws JSONException {
        super.onPause();
        C1636640saB.LIZ("on pause");
        LiveInteractiveHelper liveInteractiveHelper = this.b;
        if (liveInteractiveHelper != null) {
            liveInteractiveHelper.LJIIL(false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() throws JSONException {
        super.onResume();
        C1636640saB.LIZ("on resume");
        LiveInteractiveHelper liveInteractiveHelper = this.b;
        if (liveInteractiveHelper != null) {
            liveInteractiveHelper.LJIIL(true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        Lg(false);
        LiveInteractiveHelper liveInteractiveHelper = this.b;
        if (liveInteractiveHelper != null) {
            liveInteractiveHelper.LJIILJJIL(false);
            LiveInteractiveHelper liveInteractiveHelper2 = this.b;
            C1922307Yc c1922307Yc = liveInteractiveHelper2.h;
            if (c1922307Yc != null) {
                c1922307Yc.detachView();
            }
            liveInteractiveHelper2.f6619m.clear();
            this.b.release();
            this.c.set(false);
        }
        this.a.clear();
    }

    public final void Lg(boolean z) {
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.e = iMessageManager;
        if (iMessageManager != null) {
            if (z) {
                VSMessageType vSMessageType = VSMessageType.INSTANCE;
                iMessageManager.addMessageListener(C1712206gP.LIZ(vSMessageType.getACTIVITY_INTERACTIVE_MESSAGE()), this);
                this.e.addMessageListener(C1712206gP.LIZ(vSMessageType.getVS_INTERACTIVE_MESSAGE()), this);
                this.e.addMessageListener(C1712206gP.LIZ(vSMessageType.getIN_ROOM_BANNER_MESSAGE()), this);
                return;
            }
            VSMessageType vSMessageType2 = VSMessageType.INSTANCE;
            iMessageManager.removeMessageListener(C1712206gP.LIZ(vSMessageType2.getACTIVITY_INTERACTIVE_MESSAGE()), this);
            this.e.removeMessageListener(C1712206gP.LIZ(vSMessageType2.getVS_INTERACTIVE_MESSAGE()), this);
            this.e.removeMessageListener(C1712206gP.LIZ(vSMessageType2.getIN_ROOM_BANNER_MESSAGE()), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if ((AnonymousClass0701.LJIJI(this.dataCenter, this).LJIJI() instanceof IRoom) && AnonymousClass0701.LJIJI(this.dataCenter, this).LJIJI().getRoomAuthStatus() != null && !((VSRoomAuthStatus) AnonymousClass0701.LJIJI(this.dataCenter, this).LJIJI().getRoomAuthStatus().castToOrNull(VSRoomAuthStatus.class)).isEnableEpisodeInteractive()) {
            C1636640saB.LIZ("abandon Interact Message cuzz of auth.interactiveComponent is hidden");
        } else {
            LiveInteractiveUtils.LIZLLL(iMessage, new AObjectS199S0200000_32(this, iMessage, 6), new AObjectS199S0200000_32(this, iMessage, 7), new AObjectS199S0200000_32(this, iMessage, 8));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        Disposable disposableSubscribe;
        C1615840s2d value = null;
        IRoom iRoom = (IRoom) this.dataCenter.get("data_room", (String) null);
        if (iRoom == null) {
            ALogger.e("VSInteractionWidget", "room is null");
            return;
        }
        if (!(this instanceof EpisodeInteractiveWidget)) {
            Kg(null, "ugc Live room");
        }
        EpisodeInteractiveContext episodeInteractiveContext = (EpisodeInteractiveContext) AnonymousClass0701.LJIJI(this.dataCenter, this).LIZ();
        if (episodeInteractiveContext != null) {
            value = episodeInteractiveContext.al1().getValue();
        }
        AnonymousClass0701.LJIIIIZZ().LJJI(this.dataCenter, iRoom, value, this, new AObjectS323S0100000_32(this, 11), new AObjectS323S0100000_32(this, 14), new AObjectS511S0100000_32(this, 4));
        Lg(true);
        if (Jg() == 1) {
            this.contentView.setVisibility(8);
        }
        this.f = new InterfaceC1636650saC() { // from class: X.0sa7
            @Override // X.InterfaceC1636650saC
            public final void onDegrade() {
                LiveInteractiveHelper liveInteractiveHelper = this.LIZ.b;
                if (liveInteractiveHelper != null) {
                    liveInteractiveHelper.LJIILJJIL(false);
                    C1636640saB.LIZ("liveRefinedDegrade: set gone cuzz of auth interactiveComponent hide");
                }
            }
        };
        DataCenter dataCenter = this.dataCenter;
        C07GC.B2.getClass();
        Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_interactive_component");
        if (propertyDB != null && (disposableSubscribe = propertyDB.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 342))) != null) {
            this.a.add(disposableSubscribe);
        }
    }

    public final void Kg(IMessage iMessage, String str) {
        ViewModel viewModelLIZ;
        InterfaceC1478290oSm<String, String> interfaceC1478290oSm;
        View view;
        View c1051903xC;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        EpisodeInteractiveContext episodeInteractiveContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        EpisodeInteractiveContext episodeInteractiveContext2;
        InterfaceC1702506eq interfaceC1702506eq;
        if (!this.c.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initInteractiveHelper enterFrom:");
            sb.append(str);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            Lg(false);
            this.c.set(true);
            LiveInteractiveHelper liveInteractiveHelperIg = Ig();
            this.b = liveInteractiveHelperIg;
            liveInteractiveHelperIg.LJIIJJI(this.d);
            ViewModel viewModelLIZ2 = null;
            this.d = null;
            LiveInteractiveHelper liveInteractiveHelper = this.b;
            int iJg = Jg();
            C1922307Yc c1922307YcLIZLLL = liveInteractiveHelper.LIZLLL();
            liveInteractiveHelper.h = c1922307YcLIZLLL;
            if (c1922307YcLIZLLL != null) {
                c1922307YcLIZLLL.attachView(liveInteractiveHelper);
            }
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(liveInteractiveHelper.b, null);
            if (c07jvLJIJI != null) {
                viewModelLIZ = c07jvLJIJI.LIZ();
            } else {
                viewModelLIZ = null;
            }
            if ((viewModelLIZ instanceof EpisodeInteractiveContext) && (episodeInteractiveContext2 = (EpisodeInteractiveContext) viewModelLIZ) != null && (interfaceC1702506eq = (InterfaceC1702506eq) episodeInteractiveContext2.b.LIZ(episodeInteractiveContext2, EpisodeInteractiveContext.j[0])) != null) {
                interfaceC1478290oSm = (InterfaceC1478290oSm) interfaceC1702506eq.getValue();
            } else {
                interfaceC1478290oSm = null;
            }
            liveInteractiveHelper.i = interfaceC1478290oSm;
            liveInteractiveHelper.f = iJg;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initHelper[");
            sb2.append(liveInteractiveHelper.hashCode());
            sb2.append("],type = ");
            sb2.append(iJg);
            C1636640saB.LIZ(StringBuilderCache.release(sb2));
            if (C1696306dq.LIZ() != null && C1696306dq.LIZ().LJIILJJIL(this) != null) {
                InterfaceC1647906Qo<C1485580oeX> interfaceC1647906QoLJIILJJIL = C1696306dq.LIZ().LJIILJJIL(this);
                LiveInteractiveHelper liveInteractiveHelper2 = this.b;
                Objects.requireNonNull(liveInteractiveHelper2);
                interfaceC1647906QoLJIILJJIL.LIZ(new AConsumerS119S0100000_32(liveInteractiveHelper2, 346));
            }
            View view2 = this.contentView;
            if (view2 != null) {
                LiveInteractiveHelper liveInteractiveHelper3 = this.b;
                if (liveInteractiveHelper3.f == 0) {
                    c1051903xC = view2;
                } else {
                    c1051903xC = new C1051903xC(liveInteractiveHelper3.c);
                }
                liveInteractiveHelper3.j = c1051903xC;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("initContentView[");
                sb3.append(liveInteractiveHelper3.hashCode());
                sb3.append("],showType=");
                sb3.append(liveInteractiveHelper3.f);
                sb3.append(", this.contentView:");
                sb3.append(liveInteractiveHelper3.j);
                sb3.append(", contentView from param:");
                sb3.append(view2);
                C1636640saB.LIZ(StringBuilderCache.release(sb3));
                if (liveInteractiveHelper3.f == 1) {
                    Context context = liveInteractiveHelper3.c;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    EpisodeInteractiveDialog episodeInteractiveDialog = new EpisodeInteractiveDialog((FragmentActivity) context, liveInteractiveHelper3.b, LiveInteractiveUtils.LIZIZ(), LiveInteractiveUtils.LIZ());
                    liveInteractiveHelper3.k = episodeInteractiveDialog;
                    episodeInteractiveDialog.setHybridRootView(liveInteractiveHelper3.j);
                }
                View view3 = liveInteractiveHelper3.j;
                if (view3 != null) {
                    layoutParams = view3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(LiveInteractiveUtils.LIZIZ(), LiveInteractiveUtils.LIZ());
                }
                marginLayoutParams.height = LiveInteractiveUtils.LIZ();
                marginLayoutParams.width = LiveInteractiveUtils.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setHybridComponent[");
                sb4.append(liveInteractiveHelper3.hashCode());
                sb4.append("]; height=");
                sb4.append(marginLayoutParams.height);
                sb4.append(", width=");
                sb4.append(marginLayoutParams.width);
                sb4.append(", view=");
                sb4.append(view2.hashCode());
                C1636640saB.LIZ(StringBuilderCache.release(sb4));
                View view4 = liveInteractiveHelper3.j;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(liveInteractiveHelper3.b, null);
                if (c07jvLJIJI2 != null) {
                    viewModelLIZ2 = c07jvLJIJI2.LIZ();
                }
                if ((viewModelLIZ2 instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ2) != null && (interfaceC1162204ZtZk1 = episodeInteractiveContext.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(liveInteractiveHelper3.d.y0())) != null) {
                    interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(liveInteractiveHelper3, 739), 338));
                }
                liveInteractiveHelper3.e.setValue(Boolean.TRUE);
            }
            LiveInteractiveHelper liveInteractiveHelper4 = this.b;
            boolean z = this instanceof EpisodeInteractiveWidget;
            liveInteractiveHelper4.getClass();
            if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                liveInteractiveHelper4.l = AnonymousClass0701.LJIIIIZZ().LIZLLL(z, liveInteractiveHelper4.b, new ALambdaS863S0100000_32(liveInteractiveHelper4, 272), new ALambdaS863S0100000_32(liveInteractiveHelper4, 273));
                if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ() && (view = liveInteractiveHelper4.j) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
            }
            this.b.LJIILJJIL(false);
            LiveInteractiveUtils.LIZLLL(iMessage, new AObjectS323S0100000_32(this, 17), new AObjectS323S0100000_32(this, 18), new AObjectS323S0100000_32(this, 19));
        }
    }
}
