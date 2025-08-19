package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0aeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC947260aeH {
    void LIZ(Function0<Unit> function0);

    boolean LIZIZ(LiveEndInfo liveEndInfo, String str, int i);

    void LIZJ(Function0<Unit> function0);

    void LIZLLL(Function1<? super Boolean, Unit> function1);

    C947000adr LJ();

    void LJFF(long j, Function0<Unit> function0, Function0<Unit> function02);

    void LJI(long j, Function0<Unit> function0, Function0<Unit> function02);

    void LJII(Function0<Unit> function0);

    void LJIIIIZZ(String str, Room room, User user, Function1<? super Boolean, Unit> function1);

    void LJIIIZ(Function1<? super String, Unit> function1);

    void LJIIJ(Context context, Map map, Map map2);

    C947520aeh LJIIJJI(Room room);

    void LJIIL(Function0<Unit> function0);

    int LJIILIIL();

    ArrayList<String> LJIILJJIL(ArrayList<String> arrayList);

    void LJIILL(Function1<? super Boolean, Unit> function1);

    void LJIILLIIL(Room room, LiveEndInfo liveEndInfo, Integer num, Boolean bool);

    void LJIIZILJ(Function1<? super C947200aeB, Unit> function1);

    void LJIJ(String str, Room room, Function1<? super Boolean, Unit> function1, Function1<? super String, Unit> function12);

    void LJIJI(Function1<? super Long, Unit> function1);

    void LJIJJ(Function1<? super Boolean, Unit> function1);

    boolean LJIJJLI(Object obj);

    void LJIL(Room room, long j, boolean z, Function1 function1);

    void LJJ();
}
