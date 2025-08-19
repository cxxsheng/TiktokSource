package X;

import X.C19705411wX;
import X.C19705511wY;
import X.C19759412Cn;
import X.InterfaceC19626311jm;
import Y.AConsumerS126S0100000_39;
import android.os.SystemClock;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitorConstants$EventScene;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0300100_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19705411wX extends WidgetEffect implements C12BW {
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
    public C19705411wX(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        String str;
        int i;
        int i2;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(action, "action");
        int i3 = 1;
        if (action instanceof C19705811wb) {
            C19705811wb c19705811wb = (C19705811wb) action;
            int i4 = c19705811wb.LIZJ;
            C19705911wc c19705911wc = C19705911wc.LIZIZ;
            Pair pairUseState = useState(c19705911wc);
            InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
            Function1 function1 = (Function1) pairUseState.getSecond();
            C19705511wY c19705511wY = (C19705511wY) interfaceC19618411iV.LIZIZ();
            if (c19705511wY != null) {
                function1.invoke(C19705511wY.LIZJ(c19705511wY, null, Integer.valueOf(i4), 15));
            }
            final String str2 = c19705811wb.LIZ;
            String str3 = c19705811wb.LIZIZ;
            Pair pairUseState2 = useState(c19705911wc);
            InterfaceC19618411iV interfaceC19618411iV2 = (InterfaceC19618411iV) pairUseState2.getFirst();
            final Function1 function12 = (Function1) pairUseState2.getSecond();
            final C19705511wY c19705511wY2 = (C19705511wY) interfaceC19618411iV2.LIZIZ();
            if (c19705511wY2 != null) {
                C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
                final long jUptimeMillis = SystemClock.uptimeMillis();
                StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.DETAIL_TAB_LABEL;
                String str4 = c19619511ig.LIZ;
                if (Intrinsics.areEqual(str3, "choicenessContent")) {
                    i = 5;
                } else {
                    i = 1;
                }
                final Map mapLIZ = StrategyMonitor.LIZ(strategyMonitorConstants$EventScene, str4, str2, Integer.valueOf(i));
                StrategyMonitor.LJII(mapLIZ);
                GamePromoteStrategyApi gamePromoteStrategyApi = (GamePromoteStrategyApi) C12CK.LIZ().LIZIZ(GamePromoteStrategyApi.class);
                String str5 = c19619511ig.LIZ;
                if (Intrinsics.areEqual(str3, "choicenessContent")) {
                    i2 = 10;
                } else {
                    i2 = 2;
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (Intrinsics.areEqual(str3, "choicenessContent")) {
                    i3 = 5;
                }
                Observable<C19759412Cn<GetGameFeedResponse>> observableObserveOn = gamePromoteStrategyApi.getGameFeed(str5, str2, 0, 0, numValueOf, Integer.valueOf(i3), 0).observeOn(AndroidSchedulers.mainThread());
                if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<GetGameFeedResponse>, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.GameDetailTabStrategyContentEffect$requestStrategyFeedListByTabId$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C19759412Cn<GetGameFeedResponse> c19759412Cn) {
                        int size;
                        GameStrategyUIStyle gameStrategyUIStyle;
                        List<GameFeedTabInfo> list;
                        C19759412Cn<GetGameFeedResponse> c19759412Cn2 = c19759412Cn;
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        List<GameFeedItem> list2 = c19759412Cn2.LIZIZ.a;
                        int iIntValue = 0;
                        if (list2 != null) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        String logId = c19759412Cn2.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(logId, "logId");
                        StrategyMonitor.LJIIIIZZ(size, logId, jUptimeMillis2, mapLIZ);
                        Function1<InterfaceC19626311jm, Unit> function13 = function12;
                        List arrayList = c19759412Cn2.LIZIZ.a;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List<GameFeedTabInfo> list3 = c19705511wY2.LIZIZ;
                        if (list3 == null) {
                            list3 = c19759412Cn2.LIZIZ.e;
                        }
                        List<GameFeedItem> list4 = c19759412Cn2.LIZIZ.a;
                        if (list4 != null && list4.size() != 0 && (list = c19759412Cn2.LIZIZ.e) != null && list.size() != 0) {
                            gameStrategyUIStyle = GameStrategyUIStyle.NORMAL;
                        } else {
                            gameStrategyUIStyle = GameStrategyUIStyle.EMPTY;
                        }
                        String str6 = str2;
                        Integer num = c19705511wY2.LJ;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            C19705411wX c19705411wX = this;
                            List<GameFeedTabInfo> list5 = c19759412Cn2.LIZIZ.e;
                            c19705411wX.getClass();
                            if (list5 != null && !list5.isEmpty()) {
                                int size2 = list5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size2) {
                                        break;
                                    }
                                    if (Intrinsics.areEqual(list5.get(i5).c, Boolean.TRUE)) {
                                        iIntValue = i5;
                                        break;
                                    }
                                    i5++;
                                }
                            }
                        }
                        function13.invoke(new C19705511wY((List<GameFeedItem>) arrayList, list3, gameStrategyUIStyle, str6, Integer.valueOf(iIntValue)));
                        return Unit.INSTANCE;
                    }
                }, 74), new AConsumerS126S0100000_39((Function1) new ALambdaS25S0300100_39(jUptimeMillis, (long) mapLIZ, (Map<String, String>) function12, (Function1<? super InterfaceC19626311jm, Unit>) c19705511wY2, (C19705511wY) 1), 74))) != null) {
                    autoDispose(disposableSubscribe);
                    return;
                }
                return;
            }
            return;
        }
        if (action instanceof C674020QPd) {
            String str6 = ((C674020QPd) action).LIZ;
            Intrinsics.checkNotNullParameter(str6, "<set-?>");
            C19705111wU.LJFF = str6;
            this.c.Yk1(C19625611jf.LIZ(), new C19666211qD("tab_strategy"));
            return;
        }
        if (action instanceof C19705711wa) {
            C19705711wa c19705711wa = (C19705711wa) action;
            String str7 = c19705711wa.LIZ;
            int i5 = c19705711wa.LIZIZ;
            long j = c19705711wa.LIZJ;
            long j2 = c19705711wa.LIZLLL;
            int i6 = c19705711wa.LJ;
            long j3 = c19705711wa.LJFF;
            Pair pairUseState3 = useState(C19676611rt.LIZIZ);
            InterfaceC19618411iV interfaceC19618411iV3 = (InterfaceC19618411iV) pairUseState3.getFirst();
            Function1 function13 = (Function1) pairUseState3.getSecond();
            C19706811wl c19706811wl = (C19706811wl) interfaceC19618411iV3.LIZIZ();
            if (c19706811wl == null) {
                return;
            }
            if (str7.length() == 0) {
                str7 = c19706811wl.LIZ;
            }
            if (i5 < 0) {
                i5 = -1;
            }
            Integer numValueOf2 = Integer.valueOf(i5);
            if (j < 0) {
                j = -1;
            }
            Long lValueOf = Long.valueOf(j);
            if (j2 < 0) {
                j2 = -1;
            }
            Long lValueOf2 = Long.valueOf(j2);
            if (i6 < 0) {
                i6 = -1;
            }
            Integer numValueOf3 = Integer.valueOf(i6);
            if (j3 < 0) {
                j3 = -1;
            }
            function13.invoke(new C19706811wl(lValueOf, str7, lValueOf2, Long.valueOf(j3), numValueOf2, numValueOf3));
            return;
        }
        if (action instanceof C19706111we) {
            String str8 = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ;
            if (str8 == null) {
                return;
            }
            StrategyMonitor.LJFF(str8, StrategyMonitorConstants$EventScene.DETAIL_TAB_LABEL, ((C19706111we) action).LIZ);
            return;
        }
        if (action instanceof C19706311wg) {
            String str9 = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ;
            if (str9 == null) {
                return;
            }
            StrategyMonitor.LJIIJ(str9, StrategyMonitorConstants$EventScene.DETAIL_TAB_LABEL, ((C19706311wg) action).LIZ);
            return;
        }
        if (!(action instanceof C19706211wf) || (str = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ) == null) {
            return;
        }
        StrategyMonitor.LJIIIZ(str, StrategyMonitorConstants$EventScene.DETAIL_TAB_LABEL, ((C19706211wf) action).LIZ);
    }
}
