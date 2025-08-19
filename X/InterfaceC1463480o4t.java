package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.broadcastgame.api.model.RoomInteractPanelData;
import io.reactivex.Observable;
import java.util.LinkedList;
import kotlin.Unit;

/* renamed from: X.0o4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1463480o4t {
    LinkedList<String> LIZ();

    void LIZIZ(String str);

    Observable<C12M5<RoomInteractPanelData>> LIZJ(long j, String str);

    void LIZLLL();

    Observable<InteractEntranceResponseV2> LJ(long j, String str);

    Observable<Unit> LJFF(InteractEntranceResponseV2 interactEntranceResponseV2, String str);

    Observable LJI(int i, long j, Long l, String str);

    Observable LJII(int i, String str, long j, String str2, long j2, int i2, String str3);

    Observable LJIIIIZZ(int i, long j, Long l, String str);

    Observable LJIIIZ(int i, String str, String str2, long j, long j2, int i2);
}
