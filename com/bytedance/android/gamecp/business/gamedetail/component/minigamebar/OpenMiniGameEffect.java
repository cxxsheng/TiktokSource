package com.bytedance.android.gamecp.business.gamedetail.component.minigamebar;

import X.AbstractC19782212Lh;
import X.C0QPW;
import X.C0X5B;
import X.C12BW;
import X.C1631580sS1;
import X.C1919160zvr;
import X.C19552811Vb;
import X.C19613911hm;
import X.C19619511ig;
import X.C19627211jv;
import X.C19629911kM;
import X.C19634211l3;
import X.C2493009j3;
import X.InterfaceC19618211iT;
import X.InterfaceC19630111kO;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class OpenMiniGameEffect extends WidgetEffect implements C12BW {
    public static final /* synthetic */ int e = 0;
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
    public OpenMiniGameEffect(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        boolean z;
        Intrinsics.checkNotNullParameter(action, "action");
        boolean z2 = false;
        if (action instanceof C0QPW) {
            C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
            String str = c19619511ig.LJIIJJI;
            if (str.length() == 0) {
                str = c19619511ig.LIZLLL;
            }
            C0QPW c0qpw = (C0QPW) action;
            autoDispose(Companion.LIZIZ(c0qpw.LIZ, c0qpw.LIZIZ, new C19629911kM(c0qpw.LIZIZ, String.valueOf(c19619511ig.LJIIJ), false, c19619511ig.LJ, c19619511ig.LJIIL, str), null, null));
            String str2 = c19619511ig.LJ;
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            LJ("mp_click", c19619511ig.LIZ, c19619511ig.LJJLIL, !z);
        }
        if (action instanceof C19627211jv) {
            C19619511ig c19619511ig2 = (C19619511ig) useConstant(C19634211l3.LIZIZ);
            String str3 = c19619511ig2.LJ;
            if (str3 == null || str3.length() == 0) {
                z2 = true;
            }
            LJ("mp_show", c19619511ig2.LIZ, c19619511ig2.LJJLIL, !z2);
        }
    }

    public static final class Companion {
        public static void LIZ(int i, String str, InterfaceC19630111kO interfaceC19630111kO) {
            if (interfaceC19630111kO != null) {
                interfaceC19630111kO.onFail(i, str);
            }
            if (i != -2) {
                ToastUtil.LIZIZ("加载失败，请稍后再试", 0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("可见性检测失败, errorCode: ");
            sb.append(i);
            sb.append(", errorMsg: ");
            sb.append(str);
            GameCPLogger.LIZJ("MiniGame", StringBuilderCache.release(sb));
        }

        public static Disposable LIZIZ(int i, String gameId, C19629911kM c19629911kM, InterfaceC19630111kO interfaceC19630111kO, Map map) {
            String str;
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str = "";
                        } else {
                            str = "game_handle";
                        }
                    } else {
                        str = "explanation_card";
                    }
                } else {
                    str = "details_page";
                }
            } else {
                str = "in_video_tag";
            }
            if (map == null) {
                map = new LinkedHashMap();
            }
            C1919160zvr c1919160zvr = new C1919160zvr(str, c19629911kM, map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestOpenMiniGame id: ");
            sb.append(gameId);
            sb.append(", ");
            sb.append(i);
            GameCPLogger.LIZJ("MiniGame", StringBuilderCache.release(sb));
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            Observable<AbstractC19782212Lh<C2493009j3>> miniGameLaunchInfo = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).getMiniGameLaunchInfo(i, gameId);
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            Disposable disposableSubscribe = miniGameLaunchInfo.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(c1919160zvr, interfaceC19630111kO, 64), 45), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(interfaceC19630111kO, 158), 45));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            return disposableSubscribe;
        }
    }

    public static void LJ(String str, String str2, String str3, boolean z) {
        String str4;
        Object obj;
        Object obj2;
        String str5;
        Map mapLIZIZ;
        Object obj3;
        Map mapLIZIZ2;
        Object obj4;
        Object obj5 = "";
        if (GameCpTargetUtils.isDouyin() && !z) {
            str4 = "203037";
        } else if (GameCpTargetUtils.isDouyin() && z) {
            str4 = "023013";
        } else if (GameCpTargetUtils.isDylite() && !z) {
            str4 = "103037";
        } else if (!GameCpTargetUtils.isDylite() || !z) {
            str4 = "";
        } else {
            str4 = "103013";
        }
        Map mapLIZIZ3 = C19552811Vb.LIZIZ("PageSourceLog");
        if (mapLIZIZ3 == null || (obj = mapLIZIZ3.get("enter_from_merge")) == null) {
            obj = "";
        }
        Map mapLIZIZ4 = C19552811Vb.LIZIZ("PageSourceLog");
        if (mapLIZIZ4 == null || (obj2 = mapLIZIZ4.get("enter_method")) == null) {
            obj2 = "";
        }
        Map mapLIZIZ5 = C19552811Vb.LIZIZ("PageSourceLog");
        if (mapLIZIZ5 != null && (obj4 = mapLIZIZ5.get("action_type")) != null) {
            obj5 = obj4;
        }
        Map mapLIZIZ6 = C19552811Vb.LIZIZ("LiveAdLog");
        if (mapLIZIZ6 != null) {
            str5 = (String) mapLIZIZ6.get("is_other_channel");
        } else {
            str5 = null;
        }
        if (str5 == null || str5.length() == 0 ? (mapLIZIZ = C19552811Vb.LIZIZ("PageSourceLog")) == null || (obj3 = mapLIZIZ.get("is_other_channel")) == null : (mapLIZIZ2 = C19552811Vb.LIZIZ("LiveAdLog")) == null || (obj3 = mapLIZIZ2.get("is_other_channel")) == null) {
            obj3 = "0";
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mp_id", str2), TuplesKt.to("mp_name", str3), TuplesKt.to("launch_from", "live_play+"), TuplesKt.to("location", "details_page"), TuplesKt.to(Scene.SCENE_SERVICE, str4), TuplesKt.to("game_type", "live_play+"), TuplesKt.to("live_enter_from_merge", obj), TuplesKt.to("live_enter_method", obj2), TuplesKt.to("live_action_type", obj5), TuplesKt.to("is_ad_channel", obj3));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("noLivePrefix");
        sb.append(str);
        C19552811Vb.LJI(StringBuilderCache.release(sb), new String[]{"Room"}, mapMutableMapOf);
    }
}
