package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.eventcard.WindowPageCardBridge$call$1;
import com.bytedance.android.window.shop.eventcard.WindowPageCardBridge$makeJsBridgeMap$1;
import com.bytedance.android.window.shop.eventcard.WindowPageCardBridge$makeJsBridgeMap$2;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.0Npp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610220Npp extends View implements LifecycleEventObserver {
    public final ViewGroup a;
    public final ECWindowViewModel b;
    public final C610230Npq c;
    public final ECLynxCard d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.eve18.LynxEventCard", "com_bytedance_android_window_shop_eventcard_LynxEventCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZ(AbstractC281970Aue event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C610230Npq c610230Npq = this.c;
        ECLynxCard card = this.d;
        event.getClass();
        String eventName = event.LIZ;
        Map<String, Object> eventParams = event.LIZ();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        C610250Nps c610250Nps = new C610250Nps(String.valueOf(C610250Nps.LIZLLL.getAndIncrement()), eventName, eventParams);
        c610230Npq.getClass();
        Intrinsics.checkNotNullParameter(card, "card");
        return c610230Npq.LIZJ.LIZIZ(card, c610250Nps, new WindowPageCardBridge$call$1(c610230Npq.LIZIZ));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Map<Lifecycle.Event, AbstractC281970Aue> map = C281910AuY.LIZ;
        AbstractC281970Aue abstractC281970Aue = (AbstractC281970Aue) ((LinkedHashMap) C281910AuY.LIZ).get(event);
        if (abstractC281970Aue != null) {
            LIZ(abstractC281970Aue);
        }
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            Iterator<InterfaceC610270Npu> it = this.c.LIZLLL.values().iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            this.d.release();
        }
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C610230Npq c610230Npq = this.c;
        final InterfaceC449801iH[] interfaceC449801iHArr = new InterfaceC449801iH[2];
        interfaceC449801iHArr[0] = this.b.b;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : this.b.getBaseParams().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                linkedHashMap.put(key, value);
            }
        }
        Object passThroughParam = this.b.i.getPassThroughParam("pass_through_api");
        if (passThroughParam == null) {
            passThroughParam = "";
        }
        linkedHashMap.put("pass_through_api", passThroughParam);
        linkedHashMap.put("seven_split", Boolean.valueOf(this.b.il1()));
        interfaceC449801iHArr[1] = new InterfaceC449801iH(linkedHashMap) { // from class: X.01iF
            public final Map<String, Object> LIZ;

            {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                this.LIZ = linkedHashMap2;
                linkedHashMap2.putAll(linkedHashMap);
            }

            @Override // X.InterfaceC449801iH
            public final Object LIZ(String key2) {
                Intrinsics.checkNotNullParameter(key2, "key");
                return ((LinkedHashMap) this.LIZ).get(key2);
            }
        };
        c610230Npq.getClass();
        c610230Npq.LIZLLL.put(4, new InterfaceC610270Npu(interfaceC449801iHArr) { // from class: X.01iJ
            public final C449901iI LIZ;

            @Override // X.InterfaceC610270Npu
            public final void release() {
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC449801iHArr, "providers");
                this.LIZ = new C449901iI(ArraysKt___ArraysKt.toList(interfaceC449801iHArr));
            }

            @Override // X.InterfaceC610270Npu
            public final Map<String, Object> LIZ(int i, Map<String, ? extends Object> params) {
                List<String> list;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params.get("query_keys");
                if ((obj instanceof List) && (list = (List) obj) != null) {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!(it.next() instanceof String)) {
                                return MapsKt__MapsKt.emptyMap();
                            }
                        }
                    }
                    C449901iI c449901iI = this.LIZ;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (String str : list) {
                        Object objLIZ = c449901iI.LIZ(str);
                        if (objLIZ != null) {
                            linkedHashMap2.put(str, objLIZ);
                        }
                    }
                    return linkedHashMap2;
                }
                return MapsKt__MapsKt.emptyMap();
            }
        });
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, schema, this.a);
        builder.timeoutThreshold(PageSessionHandleDelay.DEFAULT);
        C610230Npq c610230Npq2 = this.c;
        c610230Npq2.getClass();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C0N4T[]{new C0N4T(c610230Npq2, new WindowPageCardBridge$makeJsBridgeMap$1(c610230Npq2), "ecom.window.page_event.event", false), new C0N4T(c610230Npq2, new WindowPageCardBridge$makeJsBridgeMap$2(c610230Npq2), "ecom.window.page_event.async_event", true)});
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap2.put(((C0N4T) obj).b, obj);
        }
        builder.ecBridgeMap(linkedHashMap2);
        builder.ecGlobalProps(C606130NjE.LIZIZ(this.b, null, null));
        this.d.load(builder.build());
        this.d.onShow();
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C610220Npp(Context context, ViewGroup viewGroup, ECWindowViewModel shopViewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(shopViewModel, "shopViewModel");
        this.a = viewGroup;
        this.b = shopViewModel;
        this.c = new C610230Npq(shopViewModel);
        this.d = new ECLynxCard();
    }
}
