package X;

import android.ss.com.vboost.CapabilityScheduler;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640010sfc {
    public C1640010sfc() throws JSONException {
        CapabilityScheduler.registerApplication(C1621630sBy.LJI());
    }

    public static void LIZ(final EffectMessage effectMessage) {
        if (effectMessage != null) {
            LIZIZ(effectMessage.d, new InterfaceC1640040sff() { // from class: X.0sfe
                @Override // X.InterfaceC1640040sff
                public final void LIZIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC1640040sff
                public final void LIZ() {
                    long roomId;
                    C1640740sgn c1640740sgn = C1640740sgn.LIZ;
                    EffectMessage effectMessage2 = effectMessage;
                    long j = effectMessage2.l;
                    long j2 = effectMessage2.b;
                    IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
                    if (iRoomLJIIIIZZ != null) {
                        roomId = iRoomLJIIIIZZ.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    C1640740sgn.LJIJJ(jSONObject, "asset_id", Long.valueOf(j2));
                    C1640740sgn.LJIJJ(jSONObject, "gift_id", Long.valueOf(j));
                    C1640740sgn.LJIJJ(jSONObject, "room_id", Long.valueOf(roomId));
                    C1640740sgn.LJIILJJIL(c1640740sgn, C1640780sgr.LIZ("ttlive_gift_vibrate_show_status"), jSONObject, 0);
                }
            });
        }
    }

    public static void LIZIZ(String str, InterfaceC1640040sff interfaceC1640040sff) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        String str2;
        String str3;
        String str4;
        Object objLJFF;
        if (str == null) {
            interfaceC1640040sff.LIZIZ(new Throwable("resourcePath is null"));
        }
        if (!C1641980sin.LJII() && !((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).isAudienceLinkEngineOn()) {
            if (C1646440spz.LJIIIZ().LIZJ()) {
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
                } else {
                    objLJFF = null;
                }
                GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
                if (giftRoomEffectSwitchService != null && !giftRoomEffectSwitchService.LIZ()) {
                    return;
                }
            } else {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162204ZtHl1 = giftContextLIZIZ.hl1()) != null && !interfaceC1162204ZtHl1.getValue().booleanValue()) {
                    return;
                }
            }
            String strLIZ = C443490HKm.LIZ(str);
            if (new File(strLIZ).exists()) {
                String strLIZJ = C443490HKm.LIZJ(strLIZ);
                if (!TextUtils.isEmpty(strLIZJ)) {
                    try {
                        C1640320sg7 c1640320sg7 = (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
                        if (c1640320sg7 != null) {
                            int i = C1621630sBy.LJI().getResources().getConfiguration().orientation;
                            if (i != 1) {
                                if (i == 2) {
                                    if (PadConfigUtils.LIZJ()) {
                                        C2354491GzM c2354491GzM = c1640320sg7.LIZ;
                                        if (c2354491GzM != null && (str4 = c2354491GzM.LJIIJJI) != null) {
                                            String strLIZIZ = C443490HKm.LIZIZ(str, str4);
                                            if (new File(strLIZIZ).exists()) {
                                                interfaceC1640040sff.LIZ();
                                                CapabilityScheduler.requestVibrateCapability(3, 0.0f, 0.0f, 0.0f, strLIZIZ);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    C2354491GzM c2354491GzM2 = c1640320sg7.LIZIZ;
                                    if (c2354491GzM2 != null && (str3 = c2354491GzM2.LJIIJJI) != null) {
                                        String strLIZIZ2 = C443490HKm.LIZIZ(str, str3);
                                        if (new File(strLIZIZ2).exists()) {
                                            interfaceC1640040sff.LIZ();
                                            CapabilityScheduler.requestVibrateCapability(3, 0.0f, 0.0f, 0.0f, strLIZIZ2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            C2354491GzM c2354491GzM3 = c1640320sg7.LIZ;
                            if (c2354491GzM3 != null && (str2 = c2354491GzM3.LJIIJJI) != null) {
                                String strLIZIZ3 = C443490HKm.LIZIZ(str, str2);
                                if (new File(strLIZIZ3).exists()) {
                                    interfaceC1640040sff.LIZ();
                                    CapabilityScheduler.requestVibrateCapability(3, 0.0f, 0.0f, 0.0f, strLIZIZ3);
                                }
                            }
                        }
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.vib.gif45", "st", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        C21223317um.LIZIZ("GiftVibrateController", "load resource error", e);
                        interfaceC1640040sff.LIZIZ(new Throwable(e.getMessage()));
                    }
                }
            }
        }
    }
}
