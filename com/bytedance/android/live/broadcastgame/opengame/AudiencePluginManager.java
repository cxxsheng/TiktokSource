package com.bytedance.android.live.broadcastgame.opengame;

import X.C0AGM;
import X.C1458540nwv;
import X.C1460720o0R;
import X.C1464590o6g;
import X.C1465030o7O;
import X.C1465130o7Y;
import X.C1465310o7q;
import X.C1465640o8N;
import X.C1465830o8g;
import X.C1465840o8h;
import X.C1465850o8i;
import X.C1465880o8l;
import X.C1465890o8m;
import X.C1466030o90;
import X.C1466090o96;
import X.C1929207aJ;
import X.C1929307aK;
import X.C1931207ad;
import X.C1951107dq;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C297850BfA;
import X.C442650HHg;
import X.C670390QBe;
import X.C828130WTw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1390105Pk;
import X.InterfaceC1465010o7M;
import X.InterfaceC1485280oe3;
import Y.ACListenerS61S1200000_30;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.debug.OpenPlatformBaseDebugger;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.runtime.AudiencePluginRuntime;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes25.dex */
public final class AudiencePluginManager extends LiveBasePluginManager {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile C1465850o8i f5714m;
    public C1465830o8g n;
    public boolean o;
    public final C1465840o8h p;
    public boolean q;
    public C1465830o8g r;
    public Long s;

    /* renamed from: t, reason: collision with root package name */
    public LiveLoadingDialog f5715t;
    public final List<Class> u;
    public boolean v;
    public String w;
    public Map<String, String> x;
    public final AudiencePluginManager$liveLifeCycle$1 y;

    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1465420o81
    public final void onStop() {
        LJJ("on stop");
        super.onStop();
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1464760o6x
    public final void onDestroy() {
        super.onDestroy();
        C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.y);
        if (NewCommonSlotOpt.LIZIZ()) {
            Lazy lazy = ToolbarComponentCheckManager.LIZ;
            ToolbarComponentCheckManager.LJI(this.c, C1931207ad.LJ);
        }
        C670390QBe.LIZ = false;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1464760o6x
    public final void LJIIJJI(String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual("sei", "sei")) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS206S1100000_30(this, params, 40));
        }
    }

    @Override // X.InterfaceC1465420o81
    public final void onStartFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1465310o7q.LJ("AudiencePluginManager", "start plugin failed ", ", errorCode: ", -1, ", errorMsg: ", errorMsg);
        this.g = null;
        this.f = null;
    }

    public final void LJIJI(C1465830o8g entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive magic box message, status: ");
        sb.append(entrance.LJIIZILJ);
        C1465310o7q.LJFF("AudiencePluginManager", StringBuilderCache.release(sb));
        if (entrance.LJIIZILJ == 1) {
            this.r = entrance;
            this.c.lambda$put$1("data_anchor_current_game_id", Long.valueOf(entrance.LJFF));
            if (this.f5714m == null && Intrinsics.areEqual(entrance.LJJ, Boolean.TRUE)) {
                LJIL(entrance);
                return;
            }
            return;
        }
        String str = null;
        this.r = null;
        this.c.lambda$put$1("data_anchor_current_game_id", null);
        String str2 = entrance.LIZ;
        C1465850o8i c1465850o8i = this.f5714m;
        if (c1465850o8i != null) {
            str = c1465850o8i.LIZ;
        }
        if (!Intrinsics.areEqual(str2, str)) {
            return;
        }
        LJJ("receive anchor exit game event");
    }

    public final void LJJ(String str) {
        String str2;
        String str3;
        if (this.f5714m == null) {
            return;
        }
        C1465310o7q.LJFF("AudiencePluginManager", "stop plugin, reason: ", str);
        LJIJJ(false);
        Long l = this.s;
        if (l != null) {
            long jLongValue = l.longValue();
            Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
            OpenGameApi openGameApi = (OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class);
            Long lValueOf = Long.valueOf(jLongValue);
            C1465850o8i c1465850o8i = this.f5714m;
            if (c1465850o8i != null) {
                str3 = c1465850o8i.LIZ;
            } else {
                str3 = null;
            }
            Disposable disposableSubscribe = openGameApi.sendAudienceStop(lValueOf, str3).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(100), 231), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(101), 231));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            LIZ(disposableSubscribe);
        }
        Map<String, String> map = this.p.LIZIZ;
        C1465850o8i c1465850o8i2 = this.f5714m;
        if (c1465850o8i2 != null) {
            str2 = c1465850o8i2.LIZ;
        } else {
            str2 = null;
        }
        map.remove(str2);
        this.f5714m = null;
        this.l = false;
        this.o = true;
        LIZIZ(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(X.C1465830o8g r30) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager.LJIL(X.0o8g):void");
    }

    public final void LJIJJ(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        boolean z3;
        String str4;
        Long lValueOf;
        String str5;
        Long lLIZLLL;
        String currentUserIdStr;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String currentUserIdStr2;
        Object obj6;
        Object obj7;
        String strValueOf;
        String str6;
        Long lValueOf2;
        String str7;
        Object obj8;
        Object obj9;
        Object obj10;
        InterfaceC1162704Zy<C828130WTw> interfaceC1162704ZyLl1;
        C828130WTw value;
        C1464590o6g pluginInfo;
        C1465850o8i c1465850o8i = this.f5714m;
        if (c1465850o8i != null) {
            str = c1465850o8i.LIZ;
        } else {
            str = null;
        }
        C1465830o8g c1465830o8g = this.r;
        if (c1465830o8g != null) {
            str2 = c1465830o8g.LIZ;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, str2);
        Map<String, String> map = this.p.LIZIZ;
        C1465850o8i c1465850o8i2 = this.f5714m;
        if (c1465850o8i2 != null) {
            str3 = c1465850o8i2.LIZ;
        } else {
            str3 = null;
        }
        Object obj11 = ((LinkedHashMap) map).get(str3);
        InterfaceC1465010o7M interfaceC1465010o7M = this.f;
        if ((interfaceC1465010o7M != null && (pluginInfo = interfaceC1465010o7M.getPluginInfo()) != null && pluginInfo.LJIIJJI) || Intrinsics.areEqual(obj11, "collection")) {
            z2 = true;
        } else {
            z2 = false;
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null && (interfaceC1162704ZyLl1 = c1929207aJLIZ.ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null && value.LIZ) {
            z3 = true;
        } else {
            z3 = false;
        }
        String str8 = ProfileManager.VERSION;
        String str9 = "on";
        Object obj12 = "more";
        if (z) {
            C1465850o8i c1465850o8i3 = this.f5714m;
            if (c1465850o8i3 != null) {
                str6 = c1465850o8i3.LJ;
            } else {
                str6 = null;
            }
            C1465850o8i c1465850o8i4 = this.f5714m;
            if (c1465850o8i4 != null) {
                lValueOf2 = Long.valueOf(c1465850o8i4.LIZIZ);
            } else {
                lValueOf2 = null;
            }
            C1465850o8i c1465850o8i5 = this.f5714m;
            if (c1465850o8i5 == null || (str7 = c1465850o8i5.LIZ) == null) {
                str7 = "";
            }
            C1465840o8h c1465840o8h = this.p;
            String userCertType = c1465840o8h.LIZLLL;
            boolean z4 = c1465840o8h.LJ;
            Intrinsics.checkNotNullParameter(userCertType, "userCertType");
            Pair[] pairArr = new Pair[13];
            pairArr[0] = TuplesKt.to("game_name", String.valueOf(str6));
            pairArr[1] = TuplesKt.to("game_id", String.valueOf(lValueOf2));
            pairArr[2] = TuplesKt.to("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            pairArr[3] = TuplesKt.to("game_app_id", str7);
            if (obj11 == null) {
                obj11 = "more";
            }
            pairArr[4] = TuplesKt.to("source_type", obj11);
            pairArr[5] = TuplesKt.to("user_type", "user");
            if (!C670390QBe.LIZ) {
                obj8 = "0";
            } else {
                obj8 = ProfileManager.VERSION;
            }
            pairArr[6] = TuplesKt.to("share_screen_when_started", obj8);
            if (!zAreEqual) {
                obj9 = "0";
            } else {
                obj9 = ProfileManager.VERSION;
            }
            pairArr[7] = TuplesKt.to("if_started_by_anchor", obj9);
            if (!z2) {
                obj10 = "0";
            } else {
                obj10 = ProfileManager.VERSION;
            }
            pairArr[8] = TuplesKt.to("if_in_collection", obj10);
            if (!z3) {
                str9 = "off";
            }
            pairArr[9] = TuplesKt.to("ad_status", str9);
            pairArr[10] = TuplesKt.to("certification", userCertType);
            if (!z4) {
                str8 = "0";
            }
            pairArr[11] = TuplesKt.to("if_started_after_certification", str8);
            pairArr[12] = TuplesKt.to("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.put("room_live_type", String.valueOf(C1951107dq.LIZ()));
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_start", mapMutableMapOf, C274780Aj3.class, Room.class, C1465640o8N.class);
            this.p.LIZJ = System.currentTimeMillis();
            return;
        }
        if (!this.q) {
            return;
        }
        C1465850o8i c1465850o8i6 = this.f5714m;
        if (c1465850o8i6 != null) {
            str4 = c1465850o8i6.LJ;
        } else {
            str4 = null;
        }
        C1465850o8i c1465850o8i7 = this.f5714m;
        if (c1465850o8i7 != null) {
            lValueOf = Long.valueOf(c1465850o8i7.LIZIZ);
        } else {
            lValueOf = null;
        }
        C1465850o8i c1465850o8i8 = this.f5714m;
        if (c1465850o8i8 == null || (str5 = c1465850o8i8.LIZ) == null) {
            str5 = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p.LIZJ;
        InterfaceC1465010o7M interfaceC1465010o7M2 = this.f;
        if (interfaceC1465010o7M2 != null) {
            lLIZLLL = interfaceC1465010o7M2.LIZLLL();
        } else {
            lLIZLLL = null;
        }
        String strLIZ = this.p.LIZ();
        Pair[] pairArr2 = new Pair[10];
        pairArr2[0] = TuplesKt.to("game_name", String.valueOf(str4));
        pairArr2[1] = TuplesKt.to("game_id", String.valueOf(lValueOf));
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        pairArr2[2] = TuplesKt.to("user_id", currentUserIdStr);
        pairArr2[3] = TuplesKt.to("game_app_id", str5);
        pairArr2[4] = TuplesKt.to("user_type", "user");
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr2[5] = TuplesKt.to("if_started_by_anchor", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr2[6] = TuplesKt.to("if_in_collection", obj2);
        if (!C670390QBe.LIZ) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        pairArr2[7] = TuplesKt.to("share_screen_when_started", obj3);
        if (obj11 == null) {
            obj4 = "more";
        } else {
            obj4 = obj11;
        }
        pairArr2[8] = TuplesKt.to("source_type", obj4);
        if (z3) {
            obj5 = "on";
        } else {
            obj5 = "off";
        }
        pairArr2[9] = TuplesKt.to("ad_status", obj5);
        Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
        mapMutableMapOf2.put("game_category", strLIZ);
        mapMutableMapOf2.put("miniplugin_live_scene_type", String.valueOf(C1951107dq.LIZ()));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_end", mapMutableMapOf2, C274780Aj3.class, Room.class);
        Pair[] pairArr3 = new Pair[13];
        pairArr3[0] = TuplesKt.to("game_name", str4);
        pairArr3[1] = TuplesKt.to("game_id", String.valueOf(lValueOf));
        InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User2 != null) {
            currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr();
        } else {
            currentUserIdStr2 = null;
        }
        pairArr3[2] = TuplesKt.to("user_id", currentUserIdStr2);
        pairArr3[3] = TuplesKt.to("game_app_id", str5);
        pairArr3[4] = TuplesKt.to("user_type", "user");
        pairArr3[5] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
        if (!zAreEqual) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        pairArr3[6] = TuplesKt.to("if_started_by_anchor", obj6);
        if (!z2) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        pairArr3[7] = TuplesKt.to("if_in_collection", obj7);
        if (!C670390QBe.LIZ) {
            str8 = "0";
        }
        pairArr3[8] = TuplesKt.to("share_screen_when_started", str8);
        if (obj11 != null) {
            obj12 = obj11;
        }
        pairArr3[9] = TuplesKt.to("source_type", obj12);
        if (lLIZLLL == null || (strValueOf = lLIZLLL.toString()) == null) {
            strValueOf = String.valueOf(jCurrentTimeMillis);
        }
        pairArr3[10] = TuplesKt.to("valid_duration", strValueOf);
        if (!z3) {
            str9 = "off";
        }
        pairArr3[11] = TuplesKt.to("ad_status", str9);
        pairArr3[12] = TuplesKt.to("source", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource());
        Map<String, String> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
        mapMutableMapOf3.put("game_category", strLIZ);
        C2359291HGy.LIZLLL().sendLog("livesdk_game_duration", mapMutableMapOf3, C274780Aj3.class, Room.class);
    }

    public final void LJIJJLI(String str, Map<String, String> map) {
        super.LIZLLL(str, map);
        if (!this.q) {
            LJIJJ(true);
        }
        this.p.LJ = false;
        this.q = true;
    }

    public final void LJIIZILJ(final C1465830o8g c1465830o8g, String str) {
        String str2;
        String str3;
        PluginContext context;
        C1465850o8i c1465850o8i = this.f5714m;
        Context context2 = null;
        if (c1465850o8i != null && (str2 = c1465850o8i.LIZ) != null && str2.length() != 0) {
            C1465850o8i c1465850o8i2 = this.f5714m;
            if (c1465850o8i2 != null) {
                str3 = c1465850o8i2.LIZ;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str3, c1465830o8g.LIZ) && this.q) {
                InterfaceC1465010o7M interfaceC1465010o7M = this.f;
                if (interfaceC1465010o7M != null && (context = interfaceC1465010o7M.getContext()) != null) {
                    context2 = context.getContext();
                }
                LiveDialog.Builder builder = new LiveDialog.Builder(context2, 7);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJ = false;
                c297850BfA.LJIIJJI = false;
                c297850BfA.LIZJ = "确认要切换吗?";
                c297850BfA.LIZLLL = "进行中的功能将会自动结束";
                builder.LIZJ(0, "确认", new ACListenerS61S1200000_30(this, c1465830o8g, str, 1));
                builder.LIZJ(1, "取消", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager$askSwitchGameIfNeed$2

                    /* renamed from: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager$askSwitchGameIfNeed$2$1, reason: invalid class name */
                    /* loaded from: classes7.dex */
                    public /* synthetic */ class AnonymousClass1 extends PropertyReference1Impl {
                        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                        public AnonymousClass1() {
                            super(JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1);
                        }

                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return obj.getClass();
                        }
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        Long lValueOf;
                        dialogInterface.dismiss();
                        C1460720o0R c1460720o0R = C1460720o0R.LIZ;
                        C1465850o8i c1465850o8i3 = this.a.f5714m;
                        String str4 = null;
                        if (c1465850o8i3 != null) {
                            lValueOf = Long.valueOf(c1465850o8i3.LIZIZ);
                        } else {
                            lValueOf = null;
                        }
                        C1465850o8i c1465850o8i4 = this.a.f5714m;
                        if (c1465850o8i4 != null) {
                            str4 = c1465850o8i4.LJ;
                        }
                        c1460720o0R.LIZJ(lValueOf, str4, Long.valueOf(c1465830o8g.LJFF), c1465830o8g.LJIIIIZZ, true);
                    }
                });
                builder.LJII();
                return;
            }
        }
        LJIJ(this, c1465830o8g, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1464760o6x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.String r13, final java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager.LIZLLL(java.lang.String, java.util.Map):void");
    }

    public static final void LJIJ(AudiencePluginManager audiencePluginManager, C1465830o8g c1465830o8g, String str) {
        C1464590o6g pluginInfo;
        boolean z;
        audiencePluginManager.LJJ("user switch");
        audiencePluginManager.LJIL(c1465830o8g);
        InterfaceC1465010o7M interfaceC1465010o7M = audiencePluginManager.f;
        if (interfaceC1465010o7M != null && (pluginInfo = interfaceC1465010o7M.getPluginInfo()) != null) {
            if (c1465830o8g.LJIJJ == 3) {
                z = true;
            } else {
                z = false;
            }
            pluginInfo.LJIIL = z;
        }
        String str2 = c1465830o8g.LIZ;
        if (str == null) {
            str = "";
        }
        audiencePluginManager.LIZLLL(str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("location", str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x01f9  */
    @Override // X.InterfaceC1464760o6x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.String r39, java.util.Map<java.lang.String, java.lang.String> r40, X.C1465860o8j r41) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager.LJ(java.lang.String, java.util.Map, X.0o8j):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Application$ActivityLifecycleCallbacks, com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager$liveLifeCycle$1] */
    public AudiencePluginManager(Context context, DataCenter dataCenter, long j, ViewGroup containerView) {
        PluginType pluginType;
        C0AGM c0agm;
        Map<String, String> map;
        String str;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        super(context, dataCenter, j, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        C1466030o90 c1466030o90 = new C1466030o90();
        this.o = true;
        this.p = new C1465840o8h(this);
        this.u = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity();
        this.w = "";
        ?? r1 = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.android.live.broadcastgame.opengame.AudiencePluginManager$liveLifeCycle$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                AudiencePluginManager audiencePluginManager = this.a;
                if (audiencePluginManager.v) {
                    List<Class> list = audiencePluginManager.u;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getAllLiveAty$p(...)");
                    for (Object obj : list) {
                        if (((Class) obj).isInstance(activity)) {
                            if (obj != null) {
                                UtilityKotlinExtentionsKt.LJIIZILJ(500L, false, false, new ALambdaS861S0100000_30(this.a, 333));
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        };
        this.y = r1;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        Object obj = dataCenter.get("data_room", (String) null);
        if (iMessageManager != null && obj != null) {
            c1466030o90.LIZJ(InterfaceC1390105Pk.class, new C1466090o96(iMessageManager, j, false, dataCenter));
            c1466030o90.LIZJ(C1465880o8l.class, new C1465890o8m(iMessageManager));
            Observable observableLJI = c1466030o90.LJI(C1465880o8l.class);
            if (observableLJI != null && (observableSubscribeOn = observableLJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), 231), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(47), 231))) != null) {
                LIZ(disposableSubscribe);
            }
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OqN
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 515), 231), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(99), 231));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            LIZ(disposableSubscribe2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room roomLJIILJJIL = LJIILJJIL();
        if (roomLJIILJJIL != null && (c0agm = roomLJIILJJIL.interactOpenExtra) != null && (map = c0agm.LIZ) != null && (str = map.get("app_kind")) != null && Long.parseLong(str) == 8) {
            pluginType = PluginType.MINI_APP;
        } else {
            pluginType = PluginType.LYNX;
        }
        if (pluginType == PluginType.LYNX) {
            this.i.LIZ(pluginType, this.b, this.c, this.e, this, linkedHashMap);
        }
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(r1);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager
    public final InterfaceC1465010o7M LJIILIIL(Context context, long j, DataCenter dataCenter, C1465030o7O gameIMManager, PluginType pluginType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        C1465130o7Y c1465130o7Y = this.i;
        OpenPlatformBaseDebugger openPlatformBaseDebugger = null;
        if (c1465130o7Y != null && c1465130o7Y.LIZ) {
            openPlatformBaseDebugger = c1465130o7Y.LIZIZ;
        }
        return new AudiencePluginRuntime(context, j, dataCenter, gameIMManager, openPlatformBaseDebugger);
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.LiveBasePluginManager, X.InterfaceC1464760o6x
    public final void LJIIIZ(long j, String appId, String schema, Map<String, ? extends Object> params, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIIIZ(j, appId, schema, params, z, z2);
        this.q = false;
    }
}
