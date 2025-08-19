package com.bytedance.android.gamecp.hybrid_impl.jsb;

import X.AbstractC1411290mii;
import X.C19646411n1;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CreateGameRoomMethod extends AbstractC1411290mii<C19646411n1, CreateGameRoomResultModel> {
    public String a;
    public String b;
    public String c;
    public boolean d;
    public String e = "";
    public String f;

    public final void LJIIIZ(Context context) {
        if (context != null) {
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(this, context, 39));
        }
    }

    public final void LJIIIIZZ(Context context, View view) {
        InterfaceC19606011gV interfaceC19606011gV;
        String jumpGameDetailId = this.a;
        if (((jumpGameDetailId != null && jumpGameDetailId.length() != 0) || ((interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) != null && (jumpGameDetailId = interfaceC19606011gV.getJumpGameDetailId()) != null)) && jumpGameDetailId.length() != 0) {
            Bundle bundle = new Bundle();
            bundle.putString("game_id", this.a);
            bundle.putString("room_id", this.b);
            bundle.putString("promoter_id", this.c);
            HashMap map = new HashMap();
            map.put("previous_page", "play_start_page");
            map.put("previous_module", CollectionsKt__CollectionsKt.mutableListOf("create_room"));
            if (view != null) {
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJFF(view, map);
            }
            bundle.putSerializable("track_previous_route", map);
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.LLLLLZL(context, bundle, Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0PE1] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) {
        String jumpGameDetailId;
        String string;
        boolean zBooleanValue;
        C19646411n1 params = (C19646411n1) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        String ownerUserId = null;
        if (interfaceC19606011gV != null) {
            jumpGameDetailId = interfaceC19606011gV.getJumpGameDetailId();
        } else {
            jumpGameDetailId = null;
        }
        this.a = jumpGameDetailId;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        String str = "";
        if (roomLIZJ == null || (string = Long.valueOf(roomLIZJ.getId()).toString()) == null) {
            string = "";
        }
        this.b = string;
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null) {
            ownerUserId = roomLIZJ2.getOwnerUserId();
        }
        this.c = String.valueOf(ownerUserId);
        String strLJ = params.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        this.e = strLJ;
        List<String> listLIZLLL = params.LIZLLL();
        Boolean boolLJI = params.LJI();
        if (boolLJI != null) {
            zBooleanValue = boolLJI.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.d = zBooleanValue;
        this.f = params.LIZ();
        if (listLIZLLL == null || listLIZLLL.isEmpty()) {
            String strLIZJ = params.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            listLIZLLL = CollectionsKt__CollectionsJVMKt.listOf(strLIZJ);
        }
        String strLIZJ2 = params.LIZJ();
        OpenMobileGameUtil.GameStatus gameStatusLIZIZ = OpenMobileGameUtil.GameStatus.GAME_STATUS_UNINSTALL;
        if (new SettingKey<Boolean>() { // from class: X.0FqS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            String strLJFF = params.LJFF();
            Context context = callContext.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gameStatusLIZIZ = OpenMobileGameUtil.LIZIZ(context, "", strLJFF);
            strLIZJ2 = "";
        } else {
            Iterator<String> it = listLIZLLL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (!StringsKt__StringsKt.isBlank(next)) {
                    String strLJFF2 = params.LJFF();
                    Context context2 = callContext.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    gameStatusLIZIZ = OpenMobileGameUtil.LIZIZ(context2, next, strLJFF2);
                    if (gameStatusLIZIZ == OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED) {
                        strLIZJ2 = next;
                        break;
                    }
                }
            }
        }
        CreateGameRoomResultModel createGameRoomResultModel = new CreateGameRoomResultModel();
        createGameRoomResultModel.LIZ(CreateGameRoomResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PE1

            @SerializedName("handleResult")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r1.LIZ(Integer.valueOf(gameStatusLIZIZ.getValue()));
        createGameRoomResultModel.LIZIZ(r1);
        finishWithResult(createGameRoomResultModel);
        if (!Intrinsics.areEqual(params.LIZIZ(), Boolean.TRUE)) {
            String strLJFF3 = params.LJFF();
            if (strLJFF3 == null) {
                strLJFF3 = "";
            }
            if (strLIZJ2 != null) {
                str = strLIZJ2;
            }
            OpenMobileGameUtil.LIZLLL(strLJFF3, str, gameStatusLIZIZ, 3, null, new ALambdaS923S0100000_39(this, 338));
        }
    }

    public final void LJIIJ(Context context, String str, String str2, List<String> list, boolean z, String str3, String str4, Function1<? super Boolean, Unit> function1) {
        OpenMobileGameUtil.GameStatus gameStatusLIZIZ;
        String str5 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str2;
        this.b = str3;
        this.c = str4;
        this.d = true;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        String str6 = "";
        if (list.isEmpty()) {
            OpenMobileGameUtil.GameStatus gameStatusLIZIZ2 = OpenMobileGameUtil.LIZIZ(context, "", str5);
            if (str5 != null) {
                str6 = str5;
            }
            OpenMobileGameUtil.LIZLLL(str6, "", gameStatusLIZIZ2, 3, new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 9), new ALambdaS512S0200000_39(this, (CreateGameRoomMethod) function1, (Function1<? super Boolean, Unit>) BuildConfig.VERSION_CODE));
            return;
        }
        for (String str7 : list) {
            if ((!StringsKt__StringsKt.isBlank(str7)) && (gameStatusLIZIZ = OpenMobileGameUtil.LIZIZ(context, str7, str5)) == OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED) {
                if (str5 == null) {
                    str5 = "";
                }
                if (str7 != null) {
                    str6 = str7;
                }
                OpenMobileGameUtil.LIZLLL(str5, str6, gameStatusLIZIZ, 3, new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 10), new ALambdaS512S0200000_39(this, (CreateGameRoomMethod) function1, (Function1<? super Boolean, Unit>) 122));
                return;
            }
        }
        OpenMobileGameUtil.LIZLLL("", "", OpenMobileGameUtil.GameStatus.GAME_STATUS_CONSIDER_OPEN_FAIL, 3, new ALambdaS832S0100000_1(function1, (Function1<? super Boolean, Unit>) 11), new ALambdaS512S0200000_39(this, (CreateGameRoomMethod) function1, (Function1<? super Boolean, Unit>) 123));
    }
}
