package X;

import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import Y.AFunctionS471S0100000_39;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi;
import com.bytedance.android.gamecp.business.gamedetail.base.ComponentCriteria;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.11lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19635111lC extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19635111lC(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.bytedance.ies.sve_core.WidgetEffect] */
    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        final C19635111lC c19635111lC;
        String str;
        String str2;
        String str3;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19635811lJ) {
            ComponentCriteria componentCriteria = new ComponentCriteria();
            C19635811lJ c19635811lJ = (C19635811lJ) action;
            componentCriteria.id = c19635811lJ.LIZ;
            componentCriteria.offset = Integer.valueOf(c19635811lJ.LIZIZ);
            componentCriteria.size = Integer.valueOf(c19635811lJ.LIZJ);
            List<C19658011ot> list = c19635811lJ.LIZLLL;
            ArrayList arrayList = new ArrayList();
            ?? it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C19658011ot) it.next()).LIZ();
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
            componentCriteria.tabList = arrayList;
            final boolean z = c19635811lJ.LJ;
            Long longOrNull = null;
            try {
                it = this;
                it.c.useState(C19633211kt.LIZ(), null, new C19636311lO(null, null));
                c19635111lC = it;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.lay2.col8.com164", "re", "java/lang/Exception", ProfileManager.VERSION);
                c19635111lC = it;
            }
            C19619511ig c19619511ig = (C19619511ig) c19635111lC.useConstant(C19634211l3.LIZIZ);
            String str4 = c19619511ig.LJJIJ;
            if (str4 != null) {
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str4, "custom_page_net_begin", "custom_page_net_duration", true);
                FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str4, "custom_page_real_net_begin", "custom_page_real_net_duration", true);
            }
            int i = c19619511ig.LJIIJ;
            String str5 = "";
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            str = "";
                        } else {
                            str = "official_saas";
                        }
                    } else {
                        str = "official";
                    }
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
            } else {
                str = "live";
            }
            int iIntValue = 0;
            if (c19619511ig.LJIIJJI.length() > 0) {
                str2 = c19619511ig.LJIIJJI;
            } else {
                String str6 = c19619511ig.LIZLLL;
                if (str6 == null || str6.length() <= 0) {
                    str2 = "";
                } else {
                    str2 = c19619511ig.LIZLLL;
                }
            }
            String str7 = c19619511ig.LJJJJLI;
            if (str7.length() > 0 && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
                iIntValue = intOrNull.intValue();
            }
            Lazy lazy = GameApkMd5Manager.LIZ;
            Pair pairLIZLLL = GameApkMd5Manager.LIZLLL(c19619511ig.LIZ, "ComponentRequestEffect.request");
            if (pairLIZLLL != null && (str3 = (String) pairLIZLLL.getFirst()) != null) {
                str5 = str3;
            }
            c19619511ig.LJJLL = str5;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" localApkMd5: ");
            sb.append(str5);
            sb.append(" gameId:");
            sb.append(c19619511ig.LIZ);
            GameCPLogger.LIZ("ComponentRequestEffect", StringBuilderCache.release(sb));
            AudienceGamePromoteDetailApi audienceGamePromoteDetailApi = (AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class);
            String str8 = c19619511ig.LIZ;
            String str9 = c19619511ig.LJ;
            String str10 = c19619511ig.LJIIL;
            if (str10 != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str10);
            }
            Observable<R> map = audienceGamePromoteDetailApi.fetchGamePromoteDetail(str8, str, str2, str9, longOrNull, c19619511ig.LIZIZ, c19619511ig.LJJJJJL, Integer.valueOf(iIntValue), c19619511ig.LJJJJL, null, null, c19619511ig.LJIJJ, Integer.valueOf(c19619511ig.LJIJJLI), c19619511ig.LJIL, c19619511ig.LJJII, componentCriteria, c19619511ig.LJJIIZ, c19619511ig.LJJJ, null, null, str5).map(new AFunctionS471S0100000_39((Function1) new ALambdaS923S0100000_39(c19619511ig, 145), 5));
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            Disposable disposableSubscribe = map.compose(new C1631580sS1()).doOnSubscribe(new AConsumerS126S0100000_39((Function1) new Function1<Disposable, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ComponentRequestEffect$request$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Disposable disposable) {
                    this.this$0.LJ(!z, false);
                    return Unit.INSTANCE;
                }
            }, 42)).doFinally(new Action() { // from class: X.11lb
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(c19619511ig, c19635111lC, 59), 42), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(c19619511ig, c19635111lC, 60), 42));
            if (disposableSubscribe != null) {
                c19635111lC.autoDispose(disposableSubscribe);
            }
        }
    }

    public final void LJ(boolean z, boolean z2) {
        try {
            ((Function1) useState(C19633211kt.LIZ()).getSecond()).invoke(new C19636311lO(Boolean.valueOf(z), Boolean.valueOf(z2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.lay2.col8.com164", "hloasta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
