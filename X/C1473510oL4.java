package X;

import X.C1473560oL9;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.constant.OpenPlatformConstants$ExplainCardTriggerType;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oL4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473510oL4 extends AbstractC1465370o7w implements InterfaceC1473630oLG {
    public final C1473550oL8 a;
    public final C1473520oL5 b;
    public final List<InterfaceC1473590oLC> c;
    public final C1473530oL6 d;
    public long e;
    public final HandlerC1470040oFT f;

    public final void LJI() {
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "onHideExplainCardByUser");
        C1473530oL6 c1473530oL6 = this.d;
        long j = this.e;
        c1473530oL6.LJFF.put(Long.valueOf(j), Long.valueOf(System.currentTimeMillis()));
        long j2 = c1473530oL6.LJ;
        HandlerC1473570oLA handlerC1473570oLA = c1473530oL6.LJI;
        handlerC1473570oLA.sendMessageDelayed(handlerC1473570oLA.obtainMessage(1, Long.valueOf(j)), j2);
    }

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "onDestroy");
        QmiHandler.removeMessages2(this.f, 2);
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1473590oLC) it.next()).onDestroy();
        }
        QmiHandler.removeMessages2(this.d.LJI, 1);
        super.onDestroy();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LJII() {
        long jLIZIZ;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        String json;
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "onStart");
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "initActions");
        List<C0IR0> listLIZ = this.a.LIZ();
        if (listLIZ != null) {
            for (final C0IR0 c0ir0 : listLIZ) {
                String strLIZIZ = c0ir0.LIZIZ();
                switch (strLIZIZ.hashCode()) {
                    case -1120985297:
                        if (strLIZIZ.equals("comment_count")) {
                            ((ArrayList) this.c).add(new C1473650oLI(getOpenPlatformContext(), c0ir0, this, this.b));
                            break;
                        } else {
                            break;
                        }
                    case -121614219:
                        if (strLIZIZ.equals("digg_count")) {
                            ((ArrayList) this.c).add(new C1473660oLJ(getOpenPlatformContext(), c0ir0, this, this.b));
                            break;
                        } else {
                            break;
                        }
                    case 291671226:
                        if (strLIZIZ.equals("stay_duration")) {
                            List<InterfaceC1473590oLC> list = this.c;
                            final OpenPlatformContext openPlatformContext = getOpenPlatformContext();
                            final C1473520oL5 c1473520oL5 = this.b;
                            ((ArrayList) list).add(new AbstractC1473690oLM(openPlatformContext, c0ir0, this, c1473520oL5) { // from class: X.0oLK
                                public long e;
                                public final HandlerC1473680oLL f;

                                @Override // X.InterfaceC1473590oLC
                                public final String type() {
                                    return "stay_duration";
                                }

                                @Override // X.AbstractC1473690oLM, X.InterfaceC1473590oLC
                                public final void onDestroy() {
                                    QmiHandler.removeMessages2(this.f, 1);
                                }

                                @Override // X.InterfaceC1473590oLC
                                public final boolean LIZ() {
                                    if (System.currentTimeMillis() - this.e >= this.b.LIZJ()) {
                                        return true;
                                    }
                                    return false;
                                }

                                @Override // X.InterfaceC1473590oLC
                                public final void init() {
                                    this.e = System.currentTimeMillis();
                                    HandlerC1473680oLL handlerC1473680oLL = this.f;
                                    handlerC1473680oLL.sendMessageDelayed(handlerC1473680oLL.obtainMessage(1), this.b.LIZJ());
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(openPlatformContext, c0ir0, this, c1473520oL5);
                                    Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                                    Intrinsics.checkNotNullParameter(c0ir0, "condition");
                                    Intrinsics.checkNotNullParameter(this, "callback");
                                    Intrinsics.checkNotNullParameter(c1473520oL5, "prefHelper");
                                    this.e = Long.MAX_VALUE;
                                    final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                                    TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0oLL
                                        @Override // android.os.Handler
                                        public final void handleMessage(Message msg) {
                                            try {
                                                StackCarrier.replay(msg);
                                                Intrinsics.checkNotNullParameter(msg, "msg");
                                                if (msg.what == 1) {
                                                    InterfaceC1473630oLG interfaceC1473630oLG = this;
                                                    getClass();
                                                    interfaceC1473630oLG.LIZJ("stay_duration");
                                                }
                                            } finally {
                                                StackCarrier.restore();
                                            }
                                        }
                                    };
                                    QmiHandler.setName2(transmitHandler, "StayDurationAction_<init>_delayHandler");
                                    this.f = (HandlerC1473680oLL) transmitHandler;
                                }
                            });
                            break;
                        } else {
                            break;
                        }
                    case 1657558895:
                        if (strLIZIZ.equals("comment_high_intention")) {
                            ((ArrayList) this.c).add(new C1473640oLH(getOpenPlatformContext(), c0ir0, this, this.b));
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            InterfaceC1473590oLC interfaceC1473590oLC = (InterfaceC1473590oLC) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init action: ");
            sb.append(interfaceC1473590oLC.type());
            C268930AZc.LIZJ("AudienceHighIntentionContextService", StringBuilderCache.release(sb));
            interfaceC1473590oLC.init();
        }
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "clearExpiredPrefRecord");
        C1473540oL7 c1473540oL7LIZIZ = this.a.LIZIZ();
        if (c1473540oL7LIZIZ != null) {
            jLIZIZ = c1473540oL7LIZIZ.LIZIZ();
        } else {
            jLIZIZ = 86400;
        }
        final long j = jLIZIZ * 1000;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Function1<C1473560oL9, Boolean> function1 = new Function1<C1473560oL9, Boolean>() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.intention.AudienceHighIntentionContextService$clearExpiredFreqRecord$expirePredicate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C1473560oL9 c1473560oL9) {
                boolean z;
                C1473560oL9 it2 = c1473560oL9;
                Intrinsics.checkNotNullParameter(it2, "it");
                if (jCurrentTimeMillis - it2.LIZJ() < j) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        C1473520oL5 c1473520oL52 = this.b;
        List<String> recordKeys = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_count_records", "comment_high_intention_records", "digg_count_records", "auto_trigger_count_records", "clue_complete_records"});
        c1473520oL52.getClass();
        Intrinsics.checkNotNullParameter(recordKeys, "recordKeys");
        for (String str : recordKeys) {
            C034O c034oLIZ = c1473520oL52.LIZ(str);
            Map<String, C1473560oL9> mapLIZ = c034oLIZ.LIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C1473560oL9> entry : mapLIZ.entrySet()) {
                if (((Boolean) function1.invoke(entry.getValue())).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            c034oLIZ.LIZIZ(MapsKt__MapsKt.toMutableMap(linkedHashMap));
            try {
                json = GsonHelper.get().toJson(c034oLIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.int35.kv.hig", "clelocrec", "java/lang/Exception", ProfileManager.VERSION);
                json = "";
            }
            c1473520oL52.LIZ.LJIIJ(json, str);
        }
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "observeShelfInfoChanged");
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 948));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1473510oL4(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = C1473580oLB.LIZ.getValue();
        C1473520oL5 c1473520oL5 = new C1473520oL5(openPlatformContext.b);
        this.b = c1473520oL5;
        this.c = new ArrayList();
        this.d = new C1473530oL6(c1473520oL5, this);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0oFT
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                ShelfInfo shelfInfo;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 2) {
                    Object obj = msg.obj;
                    ShelfCardInfo shelfCardInfoLIZ = null;
                    if (obj instanceof ShelfInfo) {
                        shelfInfo = (ShelfInfo) obj;
                    } else {
                        shelfInfo = null;
                    }
                    C1473510oL4 c1473510oL4 = this.r;
                    ShelfCardInfo shelfCardInfoLIZ2 = C1469960oFL.LIZ(shelfInfo);
                    c1473510oL4.getClass();
                    AbstractC1461890o2K.d.getClass();
                    AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
                    if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                        shelfCardInfoLIZ = C1469960oFL.LIZ(value);
                    }
                    if (!Intrinsics.areEqual(shelfCardInfoLIZ2, shelfCardInfoLIZ)) {
                        C268930AZc.LIZJ("AudienceHighIntentionContextService", "delayHideCardAction:shelfInfo was changed!");
                    } else if (!((AudienceExplainCardContextService) c1473510oL4.getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).b) {
                        C268930AZc.LIZJ("AudienceHighIntentionContextService", "delayHideCardAction:explain card has been hided!");
                    } else {
                        ((AudienceExplainCardContextService) c1473510oL4.getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).LJI(false);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AudienceHighIntentionContextService_<init>_delayHandler");
        this.f = (HandlerC1470040oFT) transmitHandler;
    }

    @Override // X.InterfaceC1473630oLG
    public final void LIZJ(String actionType) throws JSONException {
        ShelfCardInfo shelfCardInfoLIZ;
        long jLIZIZ;
        long jLIZJ;
        long jLongValue;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "onConditionStatusChanged");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryActiveExplainCard: action=");
        sb.append(actionType);
        C268930AZc.LIZJ("AudienceHighIntentionContextService", StringBuilderCache.release(sb));
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        if (shelfInfoLIZIZ != null && (shelfCardInfoLIZ = C1469960oFL.LIZ(shelfInfoLIZIZ)) != null && shelfCardInfoLIZ.LJJJ()) {
            C1473560oL9 c1473560oL9LIZIZ = this.b.LIZIZ("clue_complete_records", String.valueOf(this.e));
            if (c1473560oL9LIZIZ != null && c1473560oL9LIZIZ.LIZIZ() == 1) {
                C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: clue complete!");
                return;
            }
            List<InterfaceC1473590oLC> list = this.c;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC1473590oLC interfaceC1473590oLC = (InterfaceC1473590oLC) it.next();
                    if (interfaceC1473590oLC.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("match condition: ");
                        sb2.append(interfaceC1473590oLC.type());
                        C268930AZc.LIZJ("AudienceHighIntentionContextService", StringBuilderCache.release(sb2));
                        C1473530oL6 c1473530oL6 = this.d;
                        long j = this.e;
                        C1473560oL9 c1473560oL9LIZIZ2 = c1473530oL6.LIZ.LIZIZ("auto_trigger_count_records", String.valueOf(j));
                        if (c1473560oL9LIZIZ2 != null) {
                            jLIZIZ = c1473560oL9LIZIZ2.LIZIZ();
                        } else {
                            jLIZIZ = 0;
                        }
                        if (jLIZIZ < c1473530oL6.LIZJ) {
                            if (c1473560oL9LIZIZ2 != null) {
                                jLIZJ = c1473560oL9LIZIZ2.LIZJ();
                            } else {
                                jLIZJ = 0;
                            }
                            if (System.currentTimeMillis() - jLIZJ >= c1473530oL6.LIZLLL) {
                                Long l = (Long) ((LinkedHashMap) c1473530oL6.LJFF).get(Long.valueOf(j));
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (System.currentTimeMillis() - jLongValue >= c1473530oL6.LJ) {
                                    if (C1624460sGX.LIZJ(10)) {
                                        if (((AudienceLynxExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceLynxExplainCardContextService.class)).b) {
                                            C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: explain card is showing!");
                                            return;
                                        }
                                    } else if (((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).b) {
                                        C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: explain card is showing!");
                                        return;
                                    }
                                    C1469760oF1.j.getClass();
                                    C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                                    if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                                        long jLJ = 30;
                                        if (C1624460sGX.LIZJ(10)) {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("triggerType", OpenPlatformConstants$ExplainCardTriggerType.HighIntention.getValue());
                                            C1473540oL7 c1473540oL7LIZIZ = this.a.LIZIZ();
                                            if (c1473540oL7LIZIZ != null) {
                                                jLJ = c1473540oL7LIZIZ.LJ();
                                            }
                                            jSONObject.put("showDuration", jLJ);
                                            AudienceLynxExplainCardContextService.LJI((AudienceLynxExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceLynxExplainCardContextService.class), false, jSONObject, 1);
                                        } else {
                                            AudienceExplainCardContextService.LJIIIZ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class), value, false, true, 2);
                                            C1473540oL7 c1473540oL7LIZIZ2 = this.a.LIZIZ();
                                            if (c1473540oL7LIZIZ2 != null) {
                                                jLJ = c1473540oL7LIZIZ2.LJ();
                                            }
                                            QmiHandler.removeMessages2(this.f, 2);
                                            HandlerC1470040oFT handlerC1470040oFT = this.f;
                                            handlerC1470040oFT.sendMessageDelayed(handlerC1470040oFT.obtainMessage(2, value), jLJ * 1000);
                                        }
                                        C1473530oL6 c1473530oL62 = this.d;
                                        long j2 = this.e;
                                        c1473530oL62.LIZ.LIZJ(1L, "auto_trigger_count_records", String.valueOf(j2));
                                        long j3 = c1473530oL62.LIZLLL;
                                        HandlerC1473570oLA handlerC1473570oLA = c1473530oL62.LJI;
                                        handlerC1473570oLA.sendMessageDelayed(handlerC1473570oLA.obtainMessage(1, Long.valueOf(j2)), j3);
                                        return;
                                    }
                                    C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: shelfInfo is null!");
                                    return;
                                }
                            }
                        }
                        C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: frequency control not matched!");
                        return;
                    }
                }
            }
            C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: conditions not matched!");
            return;
        }
        C268930AZc.LIZJ("AudienceHighIntentionContextService", "tryActiveExplainCard: clue component not access!");
    }
}
