package com.bytedance.android.gamecp.business.gamedetail.component.minigameplay;

import X.AbstractC19782212Lh;
import X.C0PKS;
import X.C0WPS;
import X.C12CK;
import X.C1631580sS1;
import X.C19613911hm;
import X.C1EWE;
import X.C2499309k4;
import X.C2535109pq;
import X.C826450WNk;
import X.C826460WNl;
import X.InterfaceC544290LGe;
import Y.ACListenerS260S0200000_39;
import Y.ACListenerS533S0100000_4;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS127S0201000_39;
import kotlin.jvm.internal.ALambdaS160S1100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class MiniGamePlayLauncher {
    public static final MiniGamePlayLauncher LIZ = new MiniGamePlayLauncher();

    public static FlowableCreate LIZ(final String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId ");
        sb.append(appId);
        C1EWE.LIZIZ(4, "MiniGamePlayLauncher", StringBuilderCache.release(sb));
        FlowableCreate flowableCreateLJI = Flowable.LJI(new InterfaceC544290LGe() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher$checkMiniGamePlayVisible$1
            @Override // X.InterfaceC544290LGe
            public final void LIZ(FlowableEmitter<Pair<Boolean, String>> emitter) {
                long jLongValue;
                String ownerUserId;
                Long roomId;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Lazy lazy = LiveBroadcastBaseClient.LIZ;
                GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(appId);
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                long jLongValue2 = 0;
                if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null) {
                    jLongValue = roomId.longValue();
                } else {
                    jLongValue = 0;
                }
                Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ2 == null || (ownerUserId = roomLIZJ2.getOwnerUserId()) == null) {
                    ownerUserId = "";
                }
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ownerUserId);
                if (longOrNull != null) {
                    jLongValue2 = longOrNull.longValue();
                }
                Observable<AbstractC19782212Lh<C2499309k4>> observableCheckMiniGamePlayVisible = gamePromoteApi.checkMiniGamePlayVisible(listListOf, jLongValue, jLongValue2, 0);
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                observableCheckMiniGamePlayVisible.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS160S1100000_35(appId, (String) emitter, (FlowableEmitter<Pair<Boolean, String>>) 0), 46), new AConsumerS126S0100000_39((Function1) new ALambdaS919S0100000_35(emitter, (FlowableEmitter<Pair<Boolean, String>>) 88), 46));
            }
        }, BackpressureStrategy.BUFFER);
        Intrinsics.checkNotNullExpressionValue(flowableCreateLJI, "create(...)");
        return flowableCreateLJI;
    }

    public final void LIZJ(Context ctx, C2535109pq launchData) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        String str = launchData.a;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            String str2 = launchData.a;
            if (str2 == null) {
                return;
            }
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("game_id", launchData.d);
            pairArr[1] = TuplesKt.to("game_name", launchData.b);
            pairArr[2] = TuplesKt.to(Constants.APP_ID, launchData.e);
            pairArr[3] = TuplesKt.to("game_type", Integer.valueOf(launchData.g));
            pairArr[4] = TuplesKt.to("icon", launchData.c);
            pairArr[5] = TuplesKt.to("version", launchData.f);
            List<Long> list = launchData.k;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
                }
            } else {
                arrayList = null;
            }
            pairArr[6] = TuplesKt.to("support_live_scene", arrayList);
            pairArr[7] = TuplesKt.to(MiPushMessage.KEY_EXTRA, launchData.i);
            pairArr[8] = TuplesKt.to("launch_from", "game_promote");
            LIZLLL(ctx, str2, MapsKt__MapsKt.mapOf(pairArr), null, null);
            return;
        }
        ToastUtil.LIZIZ("暂不支持立即玩", 0);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, android.app.Dialog, com.bytedance.android.gamecp.common.ui.LiveDialog] */
    public static boolean LIZIZ(Context context, int i, Function0 function0) {
        if (!C0WPS.LIZ()) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is no isPortrait check: ");
        sb.append(i);
        GameCPLogger.LIZJ("MiniGamePlay", StringBuilderCache.release(sb));
        if (i <= 0) {
            return false;
        }
        ALambdaS127S0201000_39 aLambdaS127S0201000_39 = new ALambdaS127S0201000_39(context, (Context) i, (int) function0, (Function0<Unit>) 4);
        if (i < 3) {
            aLambdaS127S0201000_39.invoke();
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C826460WNl c826460WNl = new C826460WNl(context, 5);
        c826460WNl.LIZ.LIZJ = "是否切换竖屏";
        c826460WNl.LJ(UtilityKotlinExtentionsKt.LIZIZ(4));
        c826460WNl.LIZ.LIZLLL = "开启游戏需要切换至竖屏，是否继续？";
        c826460WNl.LIZJ(1, "取消", new ACListenerS533S0100000_4(objectRef, 0));
        c826460WNl.LIZJ(0, "切换竖屏", new ACListenerS260S0200000_39(aLambdaS127S0201000_39, objectRef, 1));
        C826450WNk c826450WNk = c826460WNl.LIZ;
        c826450WNk.LJI = true;
        c826450WNk.LJII = true;
        c826460WNl.LIZLLL(0);
        ?? LIZ2 = c826460WNl.LIZ();
        objectRef.element = LIZ2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LIZ2);
        return false;
    }

    public static void LIZLLL(final Context ctx, final String schema, final Map launchData, final Function0 function0, final Function0 function02) {
        final String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Object obj = launchData.get(Constants.APP_ID);
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (!StringsKt__StringsKt.isBlank(schema) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            LIZ(str).subscribe(new AConsumerS126S0100000_39((Function1) new Function1<Pair<? extends Boolean, ? extends String>, Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher$openMiniGamePlay$ignore$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Boolean, ? extends String> pair) {
                    String ownerUserId;
                    Pair<? extends Boolean, ? extends String> pair2 = pair;
                    if (pair2.getFirst().booleanValue()) {
                        Function0<Unit> function03 = function0;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        final Context context = ctx;
                        final String str2 = schema;
                        final Map<String, Object> map = launchData;
                        if (MiniGamePlayLauncher.LIZIZ(context, 3, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher$openMiniGamePlay$ignore$1$canOpen$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                MiniGamePlayLauncher.LIZLLL(context, str2, map, null, null);
                                return Unit.INSTANCE;
                            }
                        })) {
                            String gameId = str;
                            Intrinsics.checkNotNullParameter(gameId, "gameId");
                            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Long roomId = null;
                            if (roomLIZJ != null) {
                                ownerUserId = roomLIZJ.getOwnerUserId();
                            } else {
                                ownerUserId = null;
                            }
                            linkedHashMap.put("anchor_id", ownerUserId);
                            if (roomLIZJ != null) {
                                roomId = roomLIZJ.getRoomId();
                            }
                            linkedHashMap.put("room_id", String.valueOf(roomId));
                            linkedHashMap.put("game_id", gameId);
                            linkedHashMap.put("upload_type", "3");
                            String realNickName = HostProxy.getHostService().getUserService().user().getCurrentUser().getRealNickName();
                            if (realNickName == null) {
                                realNickName = "";
                            }
                            linkedHashMap.put("user_nick_name", realNickName);
                            linkedHashMap.put(Scene.SCENE_SERVICE, "0");
                            linkedHashMap.put("biz_type", "0");
                            Observable<AbstractC19782212Lh<Object>> observableLogDownloadAction = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).logDownloadAction(linkedHashMap);
                            if (observableLogDownloadAction != null) {
                                observableLogDownloadAction.subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(119), 46), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(120), 46));
                            }
                            C0PKS liveMiniGamePlayService = HostProxy.getHostService().getLiveService().getLiveMiniGamePlayService();
                            if (liveMiniGamePlayService != null) {
                                liveMiniGamePlayService.LIZ(schema, launchData);
                            }
                        }
                    } else {
                        Function0<Unit> function04 = function02;
                        if (function04 != null) {
                            function04.invoke();
                        }
                        ToastUtil.LIZIZ(pair2.getSecond(), 0);
                    }
                    return Unit.INSTANCE;
                }
            }, 46), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(function02, (Function0<Unit>) 159), 46));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        sb.append(schema);
        sb.append(" appId: ");
        sb.append(str);
        GameCPLogger.LIZJ("MiniGamePlayLauncher", StringBuilderCache.release(sb));
        ToastUtil.LIZIZ("暂不支持立即玩", 0);
    }
}
