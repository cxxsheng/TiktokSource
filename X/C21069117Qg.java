package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rank.RankScope;
import com.bytedance.android.livesdk.rank.jsbridge.OpenMountedMiniAppResultModel;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21069117Qg implements C06W1, C07VH {
    public final RankScope a;
    public final InterfaceC1605870rmY b;
    public final InterfaceC1642330sjM c;
    public final IRoom d;
    public final DataCenter e;
    public final CompositeDisposable f;
    public final C1358290lLE g;

    @Override // X.C06W1
    public final C1358290lLE HO() {
        return this.g;
    }

    @Override // X.C06W1
    public final Class<? extends Widget> l21() {
        return C1641060shJ.class;
    }

    @Override // X.C06W1
    public final Class<? extends Widget> yn() {
        return C1684406bv.class;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
    }

    @Override // X.C06W1
    public final boolean enableHourRank() {
        ReadOnlyProperty readOnlyProperty = C0QED.LIZJ;
        KProperty<?>[] kPropertyArr = C0QED.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[1])).booleanValue() && ((String) C0QED.LIZLLL.getValue(null, kPropertyArr[2])).length() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b.LIZJ(this.a, C06W1.class);
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        final DataCenter dataCenter = this.e;
        final InterfaceC1642330sjM interfaceC1642330sjM = this.c;
        RxUtilKt.LIZIZ(c17ai.qk(new InterfaceC1417900mtN(dataCenter, interfaceC1642330sjM) { // from class: X.0obS
            public final DataCenter a;
            public final InterfaceC1642330sjM b;

            @Override // X.InterfaceC1417910mtO
            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417910mtO
            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("dailyrankGotoLive", new BaseStatelessMethod<C930240aCp, Object>(this.a) { // from class: X.0aCo
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(C930240aCp c930240aCp, CallContext callContext) {
                        C930240aCp c930240aCp2 = c930240aCp;
                        C1295704vQ.LIZ(callContext.getContext());
                        String str = c930240aCp2.LIZ;
                        String userId = c930240aCp2.LIZJ;
                        String rank = c930240aCp2.LIZIZ;
                        long[] jArr = c930240aCp2.LIZLLL;
                        long j = c930240aCp2.LJ;
                        JsonObject jsonObject = c930240aCp2.LJI;
                        Intrinsics.checkNotNullParameter(userId, "userId");
                        Intrinsics.checkNotNullParameter(rank, "rank");
                        Bundle bundle = new Bundle();
                        bundle.putString("source", str);
                        bundle.putString("enter_from", "live_detail");
                        bundle.putString("source", str);
                        bundle.putString("anchor_id", userId);
                        bundle.putString("enter_from_merge", "live_detail");
                        bundle.putString("enter_method", str);
                        bundle.putString("starlight_rank", rank);
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("live.intent.extra.ENTER_LIVE_SOURCE_V1", str);
                        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
                        bundle.putString("anchor_id", userId);
                        bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
                        if (jsonObject != null) {
                            bundle.putString("live.intent.extra.LIVE_JUMP_EXTRA", jsonObject.toString());
                        }
                        bundle.putInt("back_source", 3);
                        ((C17O1) C658270Pl8.LIZ(C17O1.class)).KO0();
                        C285720B1r c285720B1r = new C285720B1r(j, "live_detail", bundle);
                        c285720B1r.LJIIIIZZ = "sourceJumpToOtherRankService";
                        RxBus.LIZJ().LIZ(c285720B1r);
                        return null;
                    }
                }), TuplesKt.to("openCart", new C1485960of9(this.a)), TuplesKt.to("hasCart", new C07HP(this.a)), TuplesKt.to("openMountedMiniApp", new BaseStatelessMethod<C1410920mi7, OpenMountedMiniAppResultModel>(this.b) { // from class: X.0obR
                    public final InterfaceC1642330sjM a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
                    public final PermissionGroup getPermissionGroup() {
                        return PermissionGroup.PROTECTED;
                    }

                    {
                        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
                        this.a = roomDataService;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final OpenMountedMiniAppResultModel invoke(C1410920mi7 c1410920mi7, CallContext context) {
                        String str;
                        String str2;
                        Map<String, String> map;
                        String str3;
                        Map<String, String> map2;
                        Map<String, String> map3;
                        C1410920mi7 params = c1410920mi7;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        IRoom iRoomK6 = this.a.k6();
                        InterfaceC1464650o6m interfaceC1464650o6m = (InterfaceC1464650o6m) C658270Pl8.LIZ(InterfaceC1464650o6m.class);
                        Context context2 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strLIZ = params.LIZ();
                        String str4 = "";
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        Pair[] pairArr = new Pair[7];
                        pairArr[0] = TuplesKt.to("launch_from", "live");
                        String strLIZ2 = params.LIZ();
                        if (strLIZ2 == null) {
                            strLIZ2 = "";
                        }
                        pairArr[1] = TuplesKt.to("location", strLIZ2);
                        pairArr[2] = TuplesKt.to("live_room_id", iRoomK6.getIdStr());
                        pairArr[3] = TuplesKt.to("request_id", iRoomK6.getRequestId());
                        InterfaceC20878216gD interfaceC20878216gD = (InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class);
                        LogCommon logCommon = LogCommon.PAGE_SOURCE_LOG;
                        C17N9 c17n9LJLJJLL = interfaceC20878216gD.LJLJJLL(logCommon);
                        if (c17n9LJLJJLL == null || (map3 = c17n9LJLJJLL.getMap()) == null || (str = map3.get("enter_from_merge")) == null) {
                            str = "";
                        }
                        pairArr[4] = TuplesKt.to("enter_from_merge", str);
                        C17N9 c17n9LJLJJLL2 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(logCommon);
                        if (c17n9LJLJJLL2 == null || (map2 = c17n9LJLJJLL2.getMap()) == null || (str2 = map2.get("enter_method")) == null) {
                            str2 = "";
                        }
                        pairArr[5] = TuplesKt.to("enter_method", str2);
                        C17N9 c17n9LJLJJLL3 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(logCommon);
                        if (c17n9LJLJJLL3 != null && (map = c17n9LJLJJLL3.getMap()) != null && (str3 = map.get("action_type")) != null) {
                            str4 = str3;
                        }
                        pairArr[6] = TuplesKt.to("action_type", str4);
                        if (interfaceC1464650o6m.openMiniApp(context2, strLIZ, MapsKt__MapsKt.mutableMapOf(pairArr))) {
                            return OpenMountedMiniAppResultModel.LIZIZ;
                        }
                        return OpenMountedMiniAppResultModel.LIZJ;
                    }
                }));
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Intrinsics.checkNotNullParameter(interfaceC1642330sjM, "roomDataService");
                this.a = dataCenter;
                this.b = interfaceC1642330sjM;
            }
        }), this.f);
    }

    @Override // X.C06W1
    public final void nB0(Context context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            C1637010sam c1637010sam = ParticipateSettingDialog.Companion;
            InterfaceC1642330sjM roomDataService = this.c;
            c1637010sam.getClass();
            Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
            ParticipateSettingDialog participateSettingDialog = new ParticipateSettingDialog();
            participateSettingDialog.roomDataService = roomDataService;
            participateSettingDialog.show(supportFragmentManager, "AnchorParticipateRankSettingDialog");
        }
    }

    @Override // X.C06W1
    public final void rD0(boolean z, boolean z2) {
        this.g.b.onNext(TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    public C21069117Qg(RankScope myScope, InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = myScope;
        this.b = inst;
        this.c = roomDataService;
        this.d = roomDataService.k6();
        this.e = roomDataService.getDataCenter();
        this.f = new CompositeDisposable();
        this.g = new C1358290lLE();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r14
      0x0032: PHI (r14v3 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:10:0x0030, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0234 A[Catch: UnsupportedOperationException -> 0x0311, PHI: r6
      0x0234: PHI (r6v7 java.lang.String) = (r6v3 java.lang.String), (r6v8 java.lang.String) binds: [B:70:0x0232, B:64:0x0224] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {UnsupportedOperationException -> 0x0311, blocks: (B:50:0x01d2, B:52:0x01dc, B:54:0x01e2, B:56:0x01f8, B:58:0x01fe, B:59:0x0206, B:61:0x021a, B:63:0x0220, B:71:0x0234, B:74:0x023b, B:76:0x024d, B:77:0x0255, B:80:0x027b, B:82:0x02a1, B:83:0x02a6, B:85:0x02bc, B:86:0x02c1, B:88:0x02f9, B:89:0x02ff), top: B:94:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023a A[PHI: r6
      0x023a: PHI (r6v6 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String) binds: [B:70:0x0232, B:72:0x0238] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C06W1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sY(android.content.Context r24, final int r25, com.bytedance.android.livesdkapi.depend.model.live.IRoom r26, java.lang.String r27, long r28, android.content.DialogInterface.OnDismissListener r30, final kotlin.jvm.functions.Function1 r31) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21069117Qg.sY(android.content.Context, int, com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.lang.String, long, android.content.DialogInterface$OnDismissListener, kotlin.jvm.functions.Function1):void");
    }
}
