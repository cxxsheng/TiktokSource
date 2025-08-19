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
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveAnnieXWidget;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveDialog;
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

/* renamed from: X.0sa0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1636530sa0 extends LiveRecyclableWidget implements InterfaceC1636590sa6, OnMessageListener {
    public LiveInteractiveAnnieXHelper b;
    public IMessageManager e;
    public InterfaceC1636660saD f;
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

    public LiveInteractiveAnnieXHelper Ig() {
        return new LiveInteractiveAnnieXHelper(isScreenPortrait(), this.dataCenter, this.context, this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() throws JSONException {
        super.onPause();
        C1636640saB.LIZ("on pause");
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.b;
        if (liveInteractiveAnnieXHelper != null) {
            liveInteractiveAnnieXHelper.LJIIL(false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() throws JSONException {
        super.onResume();
        C1636640saB.LIZ("on resume");
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.b;
        if (liveInteractiveAnnieXHelper != null) {
            liveInteractiveAnnieXHelper.LJIIL(true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        Lg(false);
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.b;
        if (liveInteractiveAnnieXHelper != null) {
            liveInteractiveAnnieXHelper.LJIILJJIL(false);
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = this.b;
            C1922307Yc c1922307Yc = liveInteractiveAnnieXHelper2.j;
            if (c1922307Yc != null) {
                c1922307Yc.detachView();
            }
            liveInteractiveAnnieXHelper2.o.clear();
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
            LiveInteractiveUtils.LIZLLL(iMessage, new AObjectS199S0200000_32(this, iMessage, 3), new AObjectS199S0200000_32(this, iMessage, 4), new AObjectS199S0200000_32(this, iMessage, 5));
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
        if (!(this instanceof EpisodeInteractiveAnnieXWidget)) {
            Kg(null, "ugc Live room");
        }
        EpisodeInteractiveContext episodeInteractiveContext = (EpisodeInteractiveContext) AnonymousClass0701.LJIJI(this.dataCenter, this).LIZ();
        if (episodeInteractiveContext != null) {
            value = episodeInteractiveContext.al1().getValue();
        }
        AnonymousClass0701.LJIIIIZZ().LJJI(this.dataCenter, iRoom, value, this, new AObjectS323S0100000_32(this, 15), new AObjectS323S0100000_32(this, 16), new AObjectS511S0100000_32(this, 5));
        Lg(true);
        if (Jg() == 1) {
            this.contentView.setVisibility(8);
        }
        this.f = new InterfaceC1636660saD() { // from class: X.0sa8
            @Override // X.InterfaceC1636660saD
            public final void onDegrade() {
                LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.LIZ.b;
                if (liveInteractiveAnnieXHelper != null) {
                    liveInteractiveAnnieXHelper.LJIILJJIL(false);
                    C1636640saB.LIZ("liveRefinedDegrade: set gone cuzz of auth interactiveComponent hide");
                }
            }
        };
        DataCenter dataCenter = this.dataCenter;
        C07GC.B2.getClass();
        Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_interactive_component");
        if (propertyDB != null && (disposableSubscribe = propertyDB.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 343))) != null) {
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
            Lg(false);
            this.c.set(true);
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelperIg = Ig();
            this.b = liveInteractiveAnnieXHelperIg;
            liveInteractiveAnnieXHelperIg.LJIIJJI(this.d);
            ViewModel viewModelLIZ2 = null;
            this.d = null;
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = this.b;
            int iJg = Jg();
            C1922307Yc c1922307YcLIZLLL = liveInteractiveAnnieXHelper.LIZLLL();
            liveInteractiveAnnieXHelper.j = c1922307YcLIZLLL;
            if (c1922307YcLIZLLL != null) {
                c1922307YcLIZLLL.attachView(liveInteractiveAnnieXHelper);
            }
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(liveInteractiveAnnieXHelper.b, null);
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
            liveInteractiveAnnieXHelper.k = interfaceC1478290oSm;
            liveInteractiveAnnieXHelper.f = iJg;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initHelper[");
            sb.append(liveInteractiveAnnieXHelper.hashCode());
            sb.append("],type = ");
            sb.append(iJg);
            C1636640saB.LIZ(StringBuilderCache.release(sb));
            if (C1696306dq.LIZ() != null && C1696306dq.LIZ().LJIILJJIL(this) != null) {
                InterfaceC1647906Qo<C1485580oeX> interfaceC1647906QoLJIILJJIL = C1696306dq.LIZ().LJIILJJIL(this);
                LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = this.b;
                Objects.requireNonNull(liveInteractiveAnnieXHelper2);
                interfaceC1647906QoLJIILJJIL.LIZ(new AConsumerS119S0100000_32(liveInteractiveAnnieXHelper2, 347));
            }
            View view2 = this.contentView;
            if (view2 != null) {
                LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper3 = this.b;
                if (liveInteractiveAnnieXHelper3.f == 0) {
                    c1051903xC = view2;
                } else {
                    c1051903xC = new C1051903xC(liveInteractiveAnnieXHelper3.c);
                }
                liveInteractiveAnnieXHelper3.l = c1051903xC;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initContentView[");
                sb2.append(liveInteractiveAnnieXHelper3.hashCode());
                sb2.append("],showType=");
                sb2.append(liveInteractiveAnnieXHelper3.f);
                sb2.append(", this.contentView:");
                sb2.append(liveInteractiveAnnieXHelper3.l);
                sb2.append(", contentView from param:");
                sb2.append(view2);
                C1636640saB.LIZ(StringBuilderCache.release(sb2));
                if (liveInteractiveAnnieXHelper3.f == 1) {
                    Context context = liveInteractiveAnnieXHelper3.c;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    EpisodeInteractiveDialog episodeInteractiveDialog = new EpisodeInteractiveDialog((FragmentActivity) context, liveInteractiveAnnieXHelper3.b, LiveInteractiveUtils.LIZIZ(), LiveInteractiveUtils.LIZ());
                    liveInteractiveAnnieXHelper3.f6618m = episodeInteractiveDialog;
                    episodeInteractiveDialog.setHybridRootView(liveInteractiveAnnieXHelper3.l);
                }
                View view3 = liveInteractiveAnnieXHelper3.l;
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
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setHybridComponent[");
                sb3.append(liveInteractiveAnnieXHelper3.hashCode());
                sb3.append("]; height=");
                sb3.append(marginLayoutParams.height);
                sb3.append(", width=");
                sb3.append(marginLayoutParams.width);
                sb3.append(", view=");
                sb3.append(view2.hashCode());
                C1636640saB.LIZ(StringBuilderCache.release(sb3));
                View view4 = liveInteractiveAnnieXHelper3.l;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(liveInteractiveAnnieXHelper3.b, null);
                if (c07jvLJIJI2 != null) {
                    viewModelLIZ2 = c07jvLJIJI2.LIZ();
                }
                if ((viewModelLIZ2 instanceof EpisodeInteractiveContext) && (episodeInteractiveContext = (EpisodeInteractiveContext) viewModelLIZ2) != null && (interfaceC1162204ZtZk1 = episodeInteractiveContext.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(liveInteractiveAnnieXHelper3.d.y0())) != null) {
                    interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(liveInteractiveAnnieXHelper3, 737), 337));
                }
                liveInteractiveAnnieXHelper3.e.setValue(Boolean.TRUE);
            }
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper4 = this.b;
            boolean z = this instanceof EpisodeInteractiveAnnieXWidget;
            liveInteractiveAnnieXHelper4.getClass();
            if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ()) {
                liveInteractiveAnnieXHelper4.n = AnonymousClass0701.LJIIIIZZ().LIZLLL(z, liveInteractiveAnnieXHelper4.b, new ALambdaS863S0100000_32(liveInteractiveAnnieXHelper4, 270), new ALambdaS863S0100000_32(liveInteractiveAnnieXHelper4, 271));
                if (AnonymousClass0701.LJIIIIZZ().LJIIIIZZ() && (view = liveInteractiveAnnieXHelper4.l) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
            }
            this.b.LJIILJJIL(false);
            LiveInteractiveUtils.LIZLLL(iMessage, new AObjectS323S0100000_32(this, 10), new AObjectS323S0100000_32(this, 12), new AObjectS323S0100000_32(this, 13));
        }
    }
}
