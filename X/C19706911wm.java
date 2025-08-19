package X;

import X.C19707911ww;
import X.C19713611xr;
import X.InterfaceC19626311jm;
import Y.AConsumerS126S0100000_39;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi;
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
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19706911wm extends WidgetEffect implements C12BW {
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
    public C19706911wm(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        String str;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene2;
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene3;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19708811x5) {
            LJ(this, true, true, ((C19708811x5) action).LIZ, null, 0, 0, 56);
            return;
        }
        if (action instanceof C19708611x3) {
            C19708611x3 c19708611x3 = (C19708611x3) action;
            LJ(this, true, false, c19708611x3.LIZ, 1, c19708611x3.LIZIZ, 0, 34);
            return;
        }
        if (action instanceof C19708911x6) {
            LJ(this, false, false, null, null, 0, ((C19708911x6) action).LIZ, 30);
            return;
        }
        if (action instanceof C19705711wa) {
            C19705711wa c19705711wa = (C19705711wa) action;
            String str2 = c19705711wa.LIZ;
            int i = c19705711wa.LIZIZ;
            long j = c19705711wa.LIZJ;
            long j2 = c19705711wa.LIZLLL;
            int i2 = c19705711wa.LJ;
            long j3 = c19705711wa.LJFF;
            Pair pairUseState = useState(C19676611rt.LIZIZ);
            InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
            Function1 function1 = (Function1) pairUseState.getSecond();
            C19706811wl c19706811wl = (C19706811wl) interfaceC19618411iV.LIZIZ();
            if (c19706811wl == null) {
                return;
            }
            if (str2.length() == 0) {
                str2 = c19706811wl.LIZ;
            }
            if (i < 0) {
                i = -1;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (j < 0) {
                j = -1;
            }
            Long lValueOf = Long.valueOf(j);
            if (j2 < 0) {
                j2 = -1;
            }
            Long lValueOf2 = Long.valueOf(j2);
            if (i2 < 0) {
                i2 = -1;
            }
            Integer numValueOf2 = Integer.valueOf(i2);
            if (j3 < 0) {
                j3 = -1;
            }
            function1.invoke(new C19706811wl(lValueOf, str2, lValueOf2, Long.valueOf(j3), numValueOf, numValueOf2));
            return;
        }
        if (action instanceof C19707511ws) {
            C19708111wy c19708111wy = ((C19707511ws) action).LIZ;
            Pair pairUseState2 = useState(C19706711wk.LIZIZ);
            InterfaceC19618411iV interfaceC19618411iV2 = (InterfaceC19618411iV) pairUseState2.getFirst();
            Function1 function12 = (Function1) pairUseState2.getSecond();
            C19707911ww c19707911ww = (C19707911ww) interfaceC19618411iV2.LIZIZ();
            if (c19707911ww == null) {
                return;
            }
            function12.invoke(C19707911ww.LIZJ(c19707911ww, c19708111wy.LIZJ, c19708111wy.LIZLLL, c19708111wy.LJ, null, c19708111wy.LIZ, null, null, null, 65464));
            return;
        }
        if (action instanceof C19708711x4) {
            C19708711x4 c19708711x4 = (C19708711x4) action;
            LJ(this, true, false, c19708711x4.LIZIZ, 2, c19708711x4.LIZ, 0, 34);
            return;
        }
        if (action instanceof C19707711wu) {
            String str3 = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ;
            if (str3 == null) {
                return;
            }
            C19707711wu c19707711wu = (C19707711wu) action;
            if (c19707711wu.LIZ) {
                strategyMonitorConstants$EventScene3 = StrategyMonitorConstants$EventScene.STRATEGY_TAB_DEFAULT;
            } else {
                strategyMonitorConstants$EventScene3 = StrategyMonitorConstants$EventScene.STRATEGY_TAB_LABEL;
            }
            StrategyMonitor.LJIIIZ(str3, strategyMonitorConstants$EventScene3, c19707711wu.LIZIZ);
            return;
        }
        if (action instanceof C19707611wt) {
            String str4 = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ;
            if (str4 == null) {
                return;
            }
            C19707611wt c19707611wt = (C19707611wt) action;
            if (c19707611wt.LIZ) {
                strategyMonitorConstants$EventScene2 = StrategyMonitorConstants$EventScene.STRATEGY_TAB_DEFAULT;
            } else {
                strategyMonitorConstants$EventScene2 = StrategyMonitorConstants$EventScene.STRATEGY_TAB_LABEL;
            }
            StrategyMonitor.LJFF(str4, strategyMonitorConstants$EventScene2, c19707611wt.LIZIZ);
            return;
        }
        if (!(action instanceof C19708511x2) || (str = ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZ) == null) {
            return;
        }
        C19708511x2 c19708511x2 = (C19708511x2) action;
        if (c19708511x2.LIZ) {
            strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_DEFAULT;
        } else {
            strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_LABEL;
        }
        StrategyMonitor.LJIIJ(str, strategyMonitorConstants$EventScene, c19708511x2.LIZIZ);
    }

    public static void LJ(final C19706911wm c19706911wm, boolean z, boolean z2, String str, Integer num, int i, int i2, int i3) {
        StrategyMonitorConstants$EventScene strategyMonitorConstants$EventScene;
        String str2;
        GameStrategyUIStyle gameStrategyUIStyle;
        Integer numValueOf;
        Integer numValueOf2;
        String str3;
        Integer num2;
        final String str4 = str;
        final Integer num3 = num;
        final int i4 = i;
        final boolean z3 = z2;
        final boolean z4 = z;
        int i5 = 0;
        if ((i3 & 1) != 0) {
            z4 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        if ((i3 & 4) != 0) {
            str4 = "";
        }
        if ((i3 & 8) != 0) {
            num3 = null;
        }
        if ((i3 & 16) != 0) {
            i4 = 0;
        }
        if ((i3 & 32) != 0) {
            i2 = 10;
        }
        c19706911wm.getClass();
        Pair pairUseState = c19706911wm.useState(C19706711wk.LIZIZ);
        InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
        final Function1 function1 = (Function1) pairUseState.getSecond();
        final C19707911ww c19707911ww = (C19707911ww) interfaceC19618411iV.LIZIZ();
        if (c19707911ww != null) {
            C19619511ig c19619511ig = (C19619511ig) c19706911wm.useConstant(C19634211l3.LIZIZ);
            final long jUptimeMillis = SystemClock.uptimeMillis();
            if (z3) {
                strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_DEFAULT;
            } else if (z4) {
                strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_LABEL;
            } else {
                strategyMonitorConstants$EventScene = StrategyMonitorConstants$EventScene.STRATEGY_TAB_LOAD_MORE;
            }
            String str5 = c19619511ig.LIZ;
            if (z4) {
                str2 = str4;
            } else {
                GameFeedTabInfo gameFeedTabInfo = c19707911ww.LJIIIIZZ;
                if (gameFeedTabInfo != null) {
                    str2 = gameFeedTabInfo.a;
                } else {
                    str2 = null;
                }
            }
            final Map mapLIZ = StrategyMonitor.LIZ(strategyMonitorConstants$EventScene, str5, str2, 1);
            if (z4) {
                gameStrategyUIStyle = GameStrategyUIStyle.LOADING;
            } else {
                gameStrategyUIStyle = GameStrategyUIStyle.NORMAL;
            }
            if (num3 != null && num3.intValue() == 1) {
                numValueOf = Integer.valueOf(i4);
            } else {
                numValueOf = c19707911ww.LJIIJJI;
            }
            if (num3 != null && num3.intValue() == 2) {
                numValueOf2 = Integer.valueOf(i4);
            } else {
                numValueOf2 = c19707911ww.LJIIL;
            }
            function1.invoke(C19707911ww.LIZJ(c19707911ww, null, null, null, null, null, gameStrategyUIStyle, numValueOf, numValueOf2, 58367));
            StrategyMonitor.LJII(mapLIZ);
            GamePromoteStrategyApi gamePromoteStrategyApi = (GamePromoteStrategyApi) C12CK.LIZ().LIZIZ(GamePromoteStrategyApi.class);
            String str6 = c19619511ig.LIZ;
            if (z4) {
                str3 = str4;
                num2 = 0;
            } else {
                GameFeedTabInfo gameFeedTabInfo2 = c19707911ww.LJIIIIZZ;
                if (gameFeedTabInfo2 != null) {
                    str3 = gameFeedTabInfo2.a;
                } else {
                    str3 = null;
                }
                num2 = c19707911ww.LIZ;
                i5 = c19707911ww.LIZIZ;
            }
            Observable<C19759412Cn<GetGameFeedResponse>> observableObserveOn = gamePromoteStrategyApi.getGameFeed(str6, str3, num2, i5, Integer.valueOf(i2), 1, 0).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null) {
                final boolean z5 = z4;
                Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<C19759412Cn<GetGameFeedResponse>, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.StrategyTabContentEffect$requestStrategyFeedList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:100:0x017a  */
                    /* JADX WARN: Removed duplicated region for block: B:103:0x0195  */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x0198  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3 A[EDGE_INSN: B:109:0x00e3->B:62:0x00e3 BREAK  A[LOOP:0: B:29:0x0074->B:32:0x0086], PHI: r6
                      0x00e3: PHI (r6v5 int) = (r6v2 int), (r6v7 int) binds: [B:46:0x00b5, B:109:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x012c  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0132  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0137  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x0141  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x0164  */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x016e  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C19759412Cn<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse> r29) {
                        /*
                            Method dump skipped, instructions count: 417
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.StrategyTabContentEffect$requestStrategyFeedList$1.invoke(java.lang.Object):java.lang.Object");
                    }
                }, 76), new AConsumerS126S0100000_39((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.StrategyTabContentEffect$requestStrategyFeedList$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        String xTtLogId;
                        GameStrategyUIStyle gameStrategyUIStyle2;
                        Throwable th2 = th;
                        if (th2 instanceof CustomApiServerException) {
                            CustomApiServerException customApiServerException = (CustomApiServerException) th2;
                            ToastUtil.LIZIZ(customApiServerException.getPrompt(), 0);
                            xTtLogId = customApiServerException.getXTtLogId();
                            Intrinsics.checkNotNullExpressionValue(xTtLogId, "getXTtLogId(...)");
                        } else {
                            xTtLogId = "";
                        }
                        Function1<InterfaceC19626311jm, Unit> function12 = function1;
                        boolean z6 = z5;
                        if (z6) {
                            gameStrategyUIStyle2 = GameStrategyUIStyle.ERROR;
                        } else {
                            gameStrategyUIStyle2 = GameStrategyUIStyle.ERROR_LOAD_MORE;
                        }
                        function12.invoke(C19707911ww.LIZJ(c19707911ww, null, null, null, Boolean.valueOf(z6), null, gameStrategyUIStyle2, null, null, 64495));
                        Intrinsics.checkNotNull(th2);
                        StrategyMonitor.LJI(SystemClock.uptimeMillis() - jUptimeMillis, Integer.valueOf(C19713611xr.LIZ(th2)), C19713611xr.LIZIZ(th2), xTtLogId, mapLIZ);
                        return Unit.INSTANCE;
                    }
                }, 76));
                if (disposableSubscribe != null) {
                    c19706911wm.autoDispose(disposableSubscribe);
                }
            }
        }
    }
}
