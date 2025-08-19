package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Function4;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308930Bx2 {
    public static boolean LIZIZ;
    public static long LIZJ;
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GUEST_BATTLE;
    public static final C308920Bx1 LIZLLL = new C308920Bx1();

    public static boolean LIZLLL() {
        if (LIZIZ && System.currentTimeMillis() - LIZJ < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return true;
        }
        return false;
    }

    public static void LJFF() {
        ALogger.d("GuestBattleFullLinkMonitor", "clickBtn");
        LIZIZ = true;
        LIZJ = System.currentTimeMillis();
        C308920Bx1 c308920Bx1 = LIZLLL;
        c308920Bx1.LIZ();
        AFLambdaS302S0000000_6 task = AFLambdaS302S0000000_6.get$arr$(116);
        Intrinsics.checkNotNullParameter(task, "task");
        c308920Bx1.LJIJJ.clear();
        RxUtilKt.LIZIZ(Observable.combineLatest(c308920Bx1.LJIIL, c308920Bx1.LJIILIIL, c308920Bx1.LJIILJJIL, c308920Bx1.LJIJI, new Function4() { // from class: X.0LLZ
            @Override // io.reactivex.functions.Function4
            public final Object apply(Object unit, Object unit1, Object unit2, Object unit3) {
                Intrinsics.checkNotNullParameter(unit, "unit");
                Intrinsics.checkNotNullParameter(unit1, "unit1");
                Intrinsics.checkNotNullParameter(unit2, "unit2");
                Intrinsics.checkNotNullParameter(unit3, "unit3");
                return Boolean.TRUE;
            }
        }).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6((Function0) task, (Function0<Unit>) c308920Bx1, (C308920Bx1) 15), 28), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(34), 28)), c308920Bx1.LJIJJ);
        c308920Bx1.LIZ = System.currentTimeMillis();
        c308920Bx1.LJIIJ.onNext(Unit.INSTANCE);
        JSONObject jSONObject = new JSONObject();
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.StartCreateGuestBattle, jSONObject, LIZ, 0, null, false, null, 120);
        String str = String.format("startCreateGuestBattle, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str);
    }

    public static void LJ(String str) throws JSONException {
        LIZLLL.LIZ();
        LIZIZ = false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("failure_reason", str);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.CreateGuestBattlePreCheck, jSONObject, LIZ, 0, null, false, null, 120);
        String str2 = String.format("preCheckCreateGuestBattle, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str2);
    }

    public static void LIZ(IGuestBattleInfo guestBattleInfo) {
        Intrinsics.checkNotNullParameter(guestBattleInfo, "guestBattleInfo");
        if (!LIZLLL() || System.currentTimeMillis() - LIZJ > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        LIZJ(guestBattleInfo, jSONObject);
        if (!C308980Bx7.LIZ.getValue().booleanValue()) {
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.CreateGuestBattleSuccess, jSONObject, LIZ, 0, null, false, null, 120);
        }
        if (LIZLLL()) {
            ALogger.d("GuestBattleFullLinkMonitor", "startGameStateMachineTransition");
            C308920Bx1 c308920Bx1 = LIZLLL;
            c308920Bx1.LJ = System.currentTimeMillis() - c308920Bx1.LIZ;
            c308920Bx1.LJIILJJIL.onNext(Unit.INSTANCE);
        }
        String str = String.format("createGuestBattleSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str);
    }

    public static void LIZJ(IGuestBattleInfo iGuestBattleInfo, JSONObject jSONObject) {
        if (iGuestBattleInfo != null) {
            jSONObject.put("battle_id", iGuestBattleInfo.getBattleId());
            jSONObject.put("battle_status", iGuestBattleInfo.getBattleStatus());
            jSONObject.put("update_time", iGuestBattleInfo.getCurrentTime());
        }
    }

    public static void LIZIZ(int i, String effectId, String effectName, String statusMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("effectId", effectId);
        jSONObject.put("effectName", effectName);
        jSONObject.put("status_code", i);
        jSONObject.put("status_msg", statusMsg);
        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.GuestBattleStickerLoadFinish, jSONObject, LIZ, 0, null, false, null, 120);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishLoadGuestBattleSticker, effectId: ");
        sb.append(effectId);
        sb.append(", effectName: ");
        sb.append(effectName);
        sb.append(", statusCode: ");
        sb.append(i);
        sb.append(", statusMsg: ");
        sb.append(statusMsg);
        ALogger.d("GuestBattleFullLinkMonitor", StringBuilderCache.release(sb));
    }
}
