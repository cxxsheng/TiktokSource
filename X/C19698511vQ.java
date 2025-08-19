package X;

import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.livesdkapi.depend.IntroduceShowType;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19698511vQ {
    public final Room LIZ;
    public final C19699211vX LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final String LJ;
    public final ILiveRoomControllerProvider.ProviderSource LJFF;
    public final String LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public final CardAnimationControllerPreView LJIIIZ;
    public final CompositeDisposable LJIIJ;

    public static void LIZJ(Map map) {
        InterfaceC1162204Zt<Map<String, C09YQ>> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<Map<String, C09YQ>> interfaceC1162204ZtDl12;
        Map<String, C09YQ> value;
        if (!map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C19650511ng c19650511ng = RoomContext.g1;
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
            if (roomContextLIZIZ != null && (interfaceC1162204ZtDl12 = roomContextLIZIZ.dl1()) != null && (value = interfaceC1162204ZtDl12.getValue()) != null) {
                linkedHashMap.putAll(value);
            }
            linkedHashMap.putAll(map);
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ("", "", "DEFAULT");
            if (roomContextLIZIZ2 != null && (interfaceC1162204ZtDl1 = roomContextLIZIZ2.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(linkedHashMap);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.ugc.live.sdk.message.data.IMessage r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19698511vQ.LIZ(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public static void LIZIZ(GameIntroduceCardItem gameIntroduceCardItem, String str) {
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            HashMap map = new HashMap();
            map.put("status", str);
            map.put("from", "android");
            map.put("show_type", IntroduceShowType.MANUAL.getType());
            map.put("introduce_type", String.valueOf(gameIntroduceCardItem.e));
            interfaceC19606011gV.reportFullLinkEvent(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19698511vQ(Room room, C19699211vX c19699211vX, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, String roomId) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = room;
        this.LIZIZ = c19699211vX;
        this.LIZJ = function1;
        this.LIZLLL = function0;
        this.LJ = uniqueKey;
        this.LJFF = source;
        this.LJI = roomId;
        this.LJII = -1;
        this.LJIIIZ = C19693111uY.LIZ.LIZ(this.LJI, this.LJ, this.LJFF);
        this.LJIIJ = new CompositeDisposable();
    }
}
