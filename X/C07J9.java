package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07J9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07J9 extends LiveRecyclableWidget implements C07JF, WeakHandler.IHandler {
    public C07JD a;
    public HybridCard b;
    public final LinkedList<C07JA> c = new LinkedList<>();
    public boolean d;
    public final WeakHandler e;
    public final long f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38eb;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    public final void onEvent(C07JH c07jh) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C07J9() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CommonPopupMessageWidget_<init>_handler");
        this.e = weakHandler;
        this.f = 200L;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C07JD c07jd = this.a;
        Intrinsics.checkNotNull(c07jd);
        c07jd.detachView();
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        HybridCard hybridCard = this.b;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.b = null;
        this.c.clear();
        this.d = false;
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        this.contentView.setVisibility(0);
        this.contentView.setTranslationX(0.0f);
    }

    public final void Ig() {
        InterfaceC1162204Zt<C1542505u8> interfaceC1162204ZtBo1;
        C1542505u8 value;
        this.d = false;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        HybridCard hybridCard = this.b;
        if (hybridCard != null) {
            hybridCard.setVisibility(8);
        }
        View view2 = this.contentView;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view2);
        HybridCard hybridCard2 = this.b;
        if (hybridCard2 != null) {
            hybridCard2.release();
        }
        this.b = null;
        if (this.c.isEmpty()) {
            if (ServiceManager.getService(IGiftServiceExternal.class) != null) {
                ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).toggleVideoGiftView(true);
            }
            RoomContext roomContext = (RoomContext) C183P.LJ(RoomContext.class, Integer.valueOf(this.dataCenter.hashCode()));
            if (roomContext != null && (interfaceC1162204ZtBo1 = roomContext.bo1()) != null && (value = interfaceC1162204ZtBo1.getValue()) != null) {
                value.LIZ = false;
            }
        }
        Jg();
    }

    public final void Jg() {
        Uri uriCreateLynxSchemeByUrl;
        View hybridView;
        if ((!this.c.isEmpty()) && !this.d) {
            C07JA c07jaPoll = this.c.poll();
            Intrinsics.checkNotNullExpressionValue(c07jaPoll, "poll(...)");
            C07JA c07ja = c07jaPoll;
            this.d = true;
            boolean z = c07ja.LIZJ;
            String str = c07ja.LIZ;
            if (!z) {
                uriCreateLynxSchemeByUrl = AnnieHelper.createH5SchemeByUrl(str);
            } else {
                uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(str);
            }
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            HybridCard hybridCard = iBaseBrowserService.getHybridCard(context, uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.067Y
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    InterfaceC1162204Zt<C1542505u8> interfaceC1162204ZtBo1;
                    C1542505u8 value;
                    super.onLoadSuccess(view);
                    C07J9 c07j9 = this.LIZ;
                    if (c07j9.isViewValid() && view != null) {
                        c07j9.contentView.setVisibility(0);
                        view.setVisibility(0);
                        if (ServiceManager.getService(IGiftServiceExternal.class) != null) {
                            ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).toggleVideoGiftView(false);
                        }
                        RoomContext roomContext = (RoomContext) C183P.LJ(RoomContext.class, Integer.valueOf(c07j9.dataCenter.hashCode()));
                        if (roomContext != null && (interfaceC1162204ZtBo1 = roomContext.bo1()) != null && (value = interfaceC1162204ZtBo1.getValue()) != null) {
                            value.LIZ = true;
                        }
                    }
                }
            });
            if (hybridCard != null) {
                hybridCard.registerMethod("close", new BaseStatelessMethod<Object, Object>() { // from class: X.07JB
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(Object params, CallContext context2) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a.Ig();
                        return null;
                    }
                });
                this.b = hybridCard;
                if (hybridCard.hybridType() == IHybridComponent.HybridType.H5) {
                    hybridCard.setBackgroundColor(0);
                    hybridCard.setVisibility(4);
                }
                if (hybridCard.getParent() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard, new FrameLayout.LayoutParams(-1, -1));
                    View view = this.contentView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) view).addView(hybridCard, 0);
                }
            }
            this.contentView.setVisibility(4);
            HybridCard hybridCard2 = this.b;
            if (hybridCard2 != null) {
                hybridCard2.setVisibility(4);
            }
            String strAppendCommonParams = c07ja.LIZ;
            HybridCard hybridCard3 = this.b;
            if (hybridCard3 != null) {
                hybridView = hybridCard3.getHybridView();
            } else {
                hybridView = null;
            }
            if (hybridView instanceof WebView) {
                strAppendCommonParams = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).appendCommonParams(strAppendCommonParams);
            }
            HybridCard hybridCard4 = this.b;
            if (hybridCard4 != null) {
                hybridCard4.load(strAppendCommonParams, null);
            }
            Message messageObtainMessage = this.e.obtainMessage(1);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            QmiHandler.removeCallbacksAndMessages2(this.e, null);
            this.e.sendMessageDelayed(messageObtainMessage, c07ja.LIZIZ * 1000);
        }
    }

    public final void onEvent(C1528905rw c1528905rw) {
        Ig();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = new C07JD();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            Ig();
        }
    }

    public final void onEvent(ToolbarClearScreenEvent toolbarClearScreenEvent) {
        Kg(toolbarClearScreenEvent.LIZ);
    }

    public final void onEvent(ClearScreenEvent clearScreenEvent) {
        Kg(clearScreenEvent.cleared);
    }

    @Override // X.C07JF
    public final void u3(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(getContext(), scheme);
    }

    public final void onEvent(C07JE c07je) {
        String queryParameter = c07je.LIZ.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() > 0) {
            String queryParameter2 = c07je.LIZ.getQueryParameter("duration");
            if (queryParameter2 == null) {
                queryParameter2 = "10";
            }
            this.c.push(new C07JA(queryParameter, Integer.parseInt(queryParameter2), c07je.LIZIZ));
            Jg();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C07JD c07jd = this.a;
        Intrinsics.checkNotNull(c07jd);
        c07jd.attachView(this);
        registerRxBus(C07JE.class, new AConsumerS91S0100000_3(this, 665));
        registerRxBus(ToolbarClearScreenEvent.class, new AConsumerS91S0100000_3(this, 666));
        registerRxBus(ClearScreenEvent.class, new AConsumerS91S0100000_3(this, 667));
        registerRxBus(C1528905rw.class, new AConsumerS91S0100000_3(this, 668));
        this.contentView.setVisibility(4);
    }

    public final void Kg(boolean z) {
        float width = 0.0f;
        if (ClearScreenHelper.LIZLLL()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.contentView.animate();
            if (!z) {
                width = 1.0f;
            }
            viewPropertyAnimatorAnimate.alpha(width).setDuration(this.f).setInterpolator(new C1576205zZ()).start();
            return;
        }
        if (z) {
            width = this.contentView.getWidth();
        }
        this.contentView.animate().x(width).setDuration(this.f).setInterpolator(new C1576205zZ()).start();
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
