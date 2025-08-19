package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UL extends BasePaidScene {
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_PRIVILEGE_MSG_BOARD;
    }

    public final C2556109tE LJJIJIL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext == null || (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) == null || (value = interfaceC1162204ZtLIZIZ.getValue()) == null || (episodeExtraInfo = value.episodeExtra) == null || (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) == null) {
            return null;
        }
        return privilegeInfo.get(String.valueOf(PaidSceneEnum.PAID_PRIVILEGE_MSG_BOARD.getPaidLiveTypeInt()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIIZ(AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        C909620ZfZ c909620ZfZ;
        Object obj;
        C909610ZfY c909610ZfY;
        PaidLivePingV2Response paidLivePingV2Response;
        C2556109tE c2556109tELJJIJIL;
        Intrinsics.checkNotNullParameter(transition, "transition");
        super.LJJIIZ(transition);
        Object obj2 = null;
        if ((transition instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) transition) != null) {
            STATE state = c909610ZfY.LIZJ;
            if ((state instanceof PaidSceneState.Undelivery) || (state instanceof PaidSceneState.Delivery)) {
                C909610ZfY c909610ZfY2 = (C909610ZfY) transition;
                int i = 1;
                if (((PaidSceneState) c909610ZfY2.LIZ).hasFullRight()) {
                    C2556109tE c2556109tELJJIJIL2 = LJJIJIL();
                    if (c2556109tELJJIJIL2 != null) {
                        C2513809mP c2513809mP = c2556109tELJJIJIL2.d;
                        if (c2513809mP != null) {
                            c2513809mP.b = 1;
                            c2513809mP.c = 1;
                        }
                        LJJ("refreshDataToOutSide already full watch right !");
                        return;
                    }
                    return;
                }
                C07VM c07vm = (C07VM) c909610ZfY2.LIZIZ;
                if (c07vm instanceof C1912607Uj) {
                    paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
                } else if (!(c07vm instanceof C1912507Ui)) {
                    return;
                } else {
                    paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
                }
                if (paidLivePingV2Response == null || (c2556109tELJJIJIL = LJJIJIL()) == null) {
                    return;
                }
                if (paidLivePingV2Response.c != 2) {
                    i = 0;
                }
                C2513809mP c2513809mP2 = c2556109tELJJIJIL.d;
                if (c2513809mP2 != null) {
                    c2513809mP2.b = i;
                    c2513809mP2.c = paidLivePingV2Response.f;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshDataToOutSide! delivery : ");
                sb.append(paidLivePingV2Response.f);
                sb.append(" , viewRight: ");
                sb.append(i);
                LJJ(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (transition instanceof C909620ZfZ) {
            c909620ZfZ = (C909620ZfZ) transition;
        } else {
            c909620ZfZ = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onStateTransition, InValid transition from: ");
        if (c909620ZfZ != null) {
            obj = c909620ZfZ.LIZ;
        } else {
            obj = null;
        }
        sb2.append(obj);
        sb2.append(",event: ");
        if (c909620ZfZ != null) {
            obj2 = c909620ZfZ.LIZIZ;
        }
        sb2.append(obj2);
        LJJ(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJL(IRoom iRoom) {
        InterfaceC1893907Ne interfaceC1893907Ne;
        Long lValueOf;
        C2513809mP c2513809mP;
        String string;
        InterfaceC1530005s7 interfaceC1530005s7;
        if (LJJIJIL() != null) {
            C07UR.LIZJ(this.g, new C1913607Ut());
            Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(this.a);
            if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_PRIVILEGE_MSG_BOARD)) != null) {
                ScopeManager.LIZ.getClass();
                interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, PrivilegeAuthenticationAbility.class);
            } else {
                interfaceC1893907Ne = null;
            }
            PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne;
            if (paidRoomAuthenticationAbility != null) {
                C07UZ c07uz = new C07UZ();
                C2556109tE c2556109tELJJIJIL = LJJIJIL();
                if (c2556109tELJJIJIL == null || (string = Long.valueOf(c2556109tELJJIJIL.a).toString()) == null) {
                    string = "0";
                }
                c07uz.LIZIZ = string;
                c07uz.LIZ = this.g;
                paidRoomAuthenticationAbility.BN0(c07uz, null);
                u20(C07UX.class, paidRoomAuthenticationAbility);
            }
            C2556109tE c2556109tELJJIJIL2 = LJJIJIL();
            if (c2556109tELJJIJIL2 != null && (c2513809mP = c2556109tELJJIJIL2.d) != null && c2513809mP.b == 0) {
                return;
            }
            C07UR c07ur = this.g;
            C2556109tE c2556109tELJJIJIL3 = LJJIJIL();
            if (c2556109tELJJIJIL3 != null) {
                lValueOf = Long.valueOf(c2556109tELJJIJIL3.a);
            } else {
                lValueOf = null;
            }
            C07UR.LIZJ(c07ur, new C1912507Ui(String.valueOf(lValueOf), null));
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }
}
