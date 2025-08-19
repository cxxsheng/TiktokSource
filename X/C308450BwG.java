package X;

import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.NestedScrollingChild;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightTitleLayout;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308450BwG {
    public final InterfaceC306620BtJ LIZ;
    public final Context LIZIZ;
    public final DataCenter LIZJ;
    public C308460BwH LIZLLL;

    public final void LIZ(C308470BwI initInfo) {
        NestedScrollingChild nestedScrollingChild;
        Intrinsics.checkNotNullParameter(initInfo, "initInfo");
        LinkMicRecyclerView linkMicRecyclerView = null;
        C659270Pmk c659270Pmk = initInfo.LIZJ;
        if (c659270Pmk != null) {
            nestedScrollingChild = c659270Pmk.LIZ;
        } else {
            nestedScrollingChild = null;
        }
        if (nestedScrollingChild instanceof LinkMicRecyclerView) {
            linkMicRecyclerView = (LinkMicRecyclerView) nestedScrollingChild;
        }
        ViewGroup viewGroup = initInfo.LIZIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        System.currentTimeMillis();
        VerticalNitaInflate.LIZ(R.layout.__res_0x7f0d4025, this.LIZIZ, viewGroup, "MultiLinkDynamicTeamFightView", true);
        InterfaceC306620BtJ interfaceC306620BtJ = this.LIZ;
        ViewParent parent = initInfo.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.LIZLLL = new C308460BwH(interfaceC306620BtJ, linkMicRecyclerView, (ViewGroup) parent, this.LIZJ);
    }

    public final void LIZIZ(C308360Bw7 lastInfo) {
        Intrinsics.checkNotNullParameter(lastInfo, "lastInfo");
        C308460BwH c308460BwH = this.LIZLLL;
        if (c308460BwH != null) {
            ILinkMicTeamFightInfo teamFightInfo = lastInfo.LIZ;
            int i = lastInfo.LIZIZ;
            int i2 = lastInfo.LIZJ;
            int i3 = lastInfo.LIZLLL;
            Intrinsics.checkNotNullParameter(teamFightInfo, "teamFightInfo");
            if (!C308510BwM.LJI(teamFightInfo)) {
                String dressId = teamFightInfo.getDressId();
                if (dressId == null) {
                    dressId = "";
                }
                c308460BwH.q = dressId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStatusChange enterFrom:");
                sb.append(i);
                sb.append(" preStatus:");
                sb.append(i2);
                sb.append(", status:");
                sb.append(i3);
                ALogger.w("DynamicTeamFightViewManager", StringBuilderCache.release(sb));
                if (i == 1 && i2 != 1 && i2 != 2 && i2 != 3 && (i3 == 1 || i3 == 2 || i3 == 3)) {
                    MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtilsLIZ = C307960BvT.LIZ();
                    if (multiSceneEnterRoomStatisticsUtilsLIZ != null) {
                        multiSceneEnterRoomStatisticsUtilsLIZ.LJIIJJI(null);
                    }
                    C2238731Cd2.LIZ(c308460BwH.i, AFLambdaS302S0000000_6.get$arr$(146));
                }
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    return;
                                }
                            } else {
                                c308460BwH.LIZJ(teamFightInfo, "TO->PUNISHING");
                                c308460BwH.h.setVisibility(0);
                                c308460BwH.h.LJIIJ(teamFightInfo, true);
                                long punishStartTime = (teamFightInfo.getPunishStartTime() + teamFightInfo.getPunishDuration()) - (TimeUtil.LIZJ() / 1000);
                                c308460BwH.f1425m = punishStartTime;
                                c308460BwH.i.setPenalState(punishStartTime);
                                c308460BwH.LIZ();
                                ObservableCompat observableCompat = ObservableCompat.LIZ;
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                observableCompat.getClass();
                                c308460BwH.p = ObservableCompat.LIZJ(1L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c308460BwH, 336), 158));
                                return;
                            }
                        } else {
                            c308460BwH.LIZJ(teamFightInfo, "TO->PLAYING");
                            c308460BwH.h.LJI();
                            c308460BwH.h.LJIIJ(teamFightInfo, false);
                            c308460BwH.LIZ();
                            long startTime = (teamFightInfo.getStartTime() + teamFightInfo.getDuration()) - (TimeUtil.LIZJ() / 1000);
                            c308460BwH.f1425m = startTime;
                            c308460BwH.i.setFightingState(startTime);
                            ObservableCompat observableCompat2 = ObservableCompat.LIZ;
                            TimeUnit timeUnit2 = TimeUnit.SECONDS;
                            observableCompat2.getClass();
                            c308460BwH.o = ObservableCompat.LIZJ(1L, timeUnit2).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c308460BwH, 335), 158));
                            c308460BwH.h.setVisibility(0);
                            return;
                        }
                    } else {
                        c308460BwH.LIZJ(teamFightInfo, "TO->PREPARING");
                        c308460BwH.LIZ();
                        if (c308460BwH.a.a4()) {
                            if ((c308460BwH.k || C306670BtO.LIZIZ()) && ILinkMicTeamFightInfoKt.canStartFight(teamFightInfo)) {
                                TeamFightTitleLayout teamFightTitleLayout = c308460BwH.i;
                                if (!teamFightTitleLayout.a) {
                                    teamFightTitleLayout.a = true;
                                    if (teamFightTitleLayout.b) {
                                        UtilityKotlinExtentionsKt.LJIJI(teamFightTitleLayout.c);
                                        UtilityKotlinExtentionsKt.LJIJI(teamFightTitleLayout.d);
                                        UtilityKotlinExtentionsKt.LJIJI(teamFightTitleLayout.e);
                                        UtilityKotlinExtentionsKt.LJIL(teamFightTitleLayout.f);
                                        UtilityKotlinExtentionsKt.LJIL(teamFightTitleLayout.g);
                                        teamFightTitleLayout.g.setBackgroundResource(R.drawable.__res_0x7f085f98);
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("current can start fight: ");
                                sb2.append(teamFightInfo);
                                ALogger.w("DynamicTeamFightViewManager", StringBuilderCache.release(sb2));
                            } else {
                                c308460BwH.i.LIZ();
                            }
                        }
                        c308460BwH.h.LJI();
                        c308460BwH.h.setVisibility(8);
                        if (i2 != 0) {
                            return;
                        }
                        ALogger.w("DynamicTeamFightViewManager", "首次创建团战:上报createFightSuccess");
                        int i4 = C308960Bx5.LIZ;
                        String str = String.format("createFightSuccess, isOperator: %s", Arrays.copyOf(new Object[]{Boolean.FALSE}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        ALogger.d("TeamFightFullLinkMonitor", str);
                        return;
                    }
                }
                c308460BwH.LIZIZ("state-reset");
            }
        }
    }

    public C308450BwG(InterfaceC306620BtJ widget, Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = widget;
        this.LIZIZ = context;
        this.LIZJ = dataCenter;
    }
}
