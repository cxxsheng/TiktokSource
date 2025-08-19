package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import X.AbstractC1627620sLd;
import X.AbstractC212611182c;
import X.C1462330o32;
import X.C1591780rPp;
import X.C1627370sLE;
import X.C1627510sLS;
import X.C1627520sLT;
import X.C1627530sLU;
import X.C1627630sLe;
import X.C1689206ch;
import X.C1752906my;
import X.C265150AKo;
import X.InterfaceC1047703wW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1613830rzO;
import X.InterfaceC1627390sLG;
import X.InterfaceC1628000sMF;
import X.InterfaceC1702406ep;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermState;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dynamic.IDynamicExternalService;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ITempShortTermManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsShortTermIndicatorWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1628000sMF<List<? extends C1627370sLE>> {
    public C1627530sLU b;
    public InterfaceC1627390sLG c;
    public AbstractC1627620sLd e;
    public int g;
    public int h;
    public long i;
    public final boolean j;
    public final boolean k;
    public final /* synthetic */ C1462330o32 a = new C1462330o32();
    public final Queue<AbstractC1627620sLd> d = new LinkedList();
    public List<C1627370sLE> f = CollectionsKt__CollectionsKt.emptyList();

    public abstract String getTag();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract List<Rect> th(List<? extends View> list);

    public abstract void uh(List<C1627370sLE> list, List<C1627370sLE> list2);

    public abstract void wh(int i, int i2, View view);

    public abstract void xh(AbstractC1627620sLd abstractC1627620sLd, Function0<Unit> function0);

    public final C1627530sLU Lg() {
        C1627530sLU c1627530sLU = this.b;
        if (c1627530sLU != null) {
            return c1627530sLU;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconLayout");
        return null;
    }

    public final void Jg() {
        AbstractC1627620sLd abstractC1627620sLd;
        if (this.e != null || (abstractC1627620sLd = (AbstractC1627620sLd) ((LinkedList) this.d).poll()) == null) {
            return;
        }
        this.e = abstractC1627620sLd;
        Kg(abstractC1627620sLd, new ALambdaS863S0100000_32(this, 81));
    }

    public AbsShortTermIndicatorWidget() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oks
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.j = value.booleanValue();
        Boolean value2 = LiveInfraSettingKeys.LIVE_ENABLE_ENHANCED_SHORT_TERM_OPT_STRATEGY.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.k = value2.booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.LIZIZ.clear();
        this.a.LIZ.clear();
        if (LiveInfraSettingKeys.LIVE_ENABLE_SHORT_TERM_LISTENER.getValue().booleanValue()) {
            Lg().LIZJ = null;
        }
    }

    public final void Ig(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1462330o32 c1462330o32 = this.a;
        c1462330o32.getClass();
        c1462330o32.LIZ.add(disposable);
    }

    public final void vh(View view) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i = layoutParams.width;
        } else {
            i = this.g;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            i2 = layoutParams2.height;
        } else {
            i2 = this.g;
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.contentView.getWidth(), Integer.MIN_VALUE), 0, i), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(this.contentView.getHeight(), Integer.MIN_VALUE), 0, i2));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.x_1_res_0x7f0a9e9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = new C1627530sLU((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hqr));
        this.g = (int) C1752906my.LIZ(this.context, 36.0f);
        this.h = (int) C1752906my.LIZ(this.context, 6.0f);
        if (this instanceof C1627520sLT) {
            LayoutParamExtensionsKt.LJIIIZ(Lg().LIZ, 8388613);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1628000sMF
    public final void render(List<? extends C1627370sLE> list) {
        ITempShortTermManager iTempShortTermManagerGY;
        List<? extends C1627370sLE> data = list;
        Intrinsics.checkNotNullParameter(data, "data");
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        String tag = getTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("render: data=");
        sb.append(data);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LIZ(tag, strRelease);
        this.a.LIZIZ.clear();
        uh(this.f, data);
        InterfaceC1627390sLG interfaceC1627390sLG = this.c;
        if (interfaceC1627390sLG != null && (iTempShortTermManagerGY = interfaceC1627390sLG.gY()) != null) {
            iTempShortTermManagerGY.LIZ();
        }
        this.f = data;
        Jg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        Object value;
        InterfaceC1627390sLG interfaceC1627390sLG;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLLLII;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        ITempShortTermManager iTempShortTermManagerGY;
        ShortTermIndicatorConfig shortTermIndicatorConfig;
        InterfaceC1627390sLG interfaceC1627390sLG2;
        InterfaceC1702406ep<? extends Object> interfaceC1702406epLJIJJLI;
        ((LinkedList) this.d).add(new C1627630sLe(500L));
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS == null) {
            return;
        }
        Map<Integer, C265150AKo> map = null;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIJJLI = interfaceC1613830rzOLIZJ.LJIJJLI()) != null) {
            value = interfaceC1702406epLJIJJLI.getValue();
        } else {
            value = null;
        }
        if (value instanceof InterfaceC1627390sLG) {
            interfaceC1627390sLG = (InterfaceC1627390sLG) value;
        } else {
            interfaceC1627390sLG = null;
        }
        this.c = interfaceC1627390sLG;
        if (((Long) this.dataCenter.get("data_preview_coupon_id", (String) 0L)).longValue() > 0 && (interfaceC1627390sLG2 = this.c) != null) {
            interfaceC1627390sLG2.NG0(ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId);
        }
        if (C1591780rPp.LIZ.getValue().booleanValue()) {
            IRoom iRoom = (IRoom) this.dataCenter.get("data_room", (String) null);
            InterfaceC1627390sLG interfaceC1627390sLG3 = this.c;
            if (interfaceC1627390sLG3 != null) {
                if (iRoom != null && (shortTermIndicatorConfig = iRoom.getShortTermIndicatorConfig()) != null) {
                    map = shortTermIndicatorConfig.LIZIZ;
                }
                interfaceC1627390sLG3.fl0(map);
            }
        }
        InterfaceC1627390sLG interfaceC1627390sLG4 = this.c;
        if (interfaceC1627390sLG4 != null && (iTempShortTermManagerGY = interfaceC1627390sLG4.gY()) != null) {
            iTempShortTermManagerGY.LIZLLL();
        }
        InterfaceC1627390sLG interfaceC1627390sLG5 = this.c;
        if (interfaceC1627390sLG5 != null) {
            Intrinsics.checkNotNull(interfaceC1627390sLG5);
            Disposable disposableWu = interfaceC1627390sLG5.Wu(interfaceC1627390sLG5, this);
            if (disposableWu != null) {
                Ig(disposableWu);
            }
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS);
        if (interfaceC1613830rzOLIZLLL != null && (interfaceC1162204ZtLLLII = interfaceC1613830rzOLIZLLL.LLLII()) != null && (observableOnValueChanged = interfaceC1162204ZtLLLII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 162), 113))) != null) {
            Ig(disposableSubscribe);
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(this, 13));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        Ig(disposableLIZ);
        if (LiveInfraSettingKeys.LIVE_ENABLE_SHORT_TERM_LISTENER.getValue().booleanValue()) {
            Lg().LIZJ = new InterfaceC1047703wW() { // from class: X.0sLh
                @Override // X.InterfaceC1047703wW
                public final void LIZ(int i, Rect rect) {
                    Intrinsics.checkNotNullParameter(rect, "rect");
                    Context context = this.LIZ.context;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    IDynamicExternalService iDynamicExternalService = (IDynamicExternalService) ServiceManager.getService(IDynamicExternalService.class);
                    if (iDynamicExternalService != null) {
                        iDynamicExternalService.liveLocalLifeSetShortTermState(fragmentActivity, new ShortTermState(i, rect));
                    }
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d4 A[LOOP:4: B:147:0x02ce->B:149:0x02d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x037a A[LOOP:6: B:177:0x0374->B:179:0x037a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03be A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0418 A[LOOP:8: B:206:0x0412->B:208:0x0418, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x045e  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.ies.sdk.widgets.Widget] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List<X.0sLE>] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg(X.AbstractC1627620sLd r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget.Kg(X.0sLd, kotlin.jvm.functions.Function0):void");
    }
}
