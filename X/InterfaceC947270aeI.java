package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.salamander.endlive.LogClass;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0aeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC947270aeI {
    void LIZIZ(String str);

    void LIZJ(String str, Context context);

    void LIZLLL(long j, String str, boolean z, Function0 function0);

    void LJ(String str, Map<String, String> map, ArrayList<LogClass> arrayList, Object obj);

    void LJFF(Room room, Map<String, String> map);

    boolean LJI(Room room);

    void LJII(Context context);

    void LJIIIIZZ(Map<String, String> map);

    String LJIIIZ(C947240aeF c947240aeF);

    void LJIIJ(String str, Map<String, String> map, ArrayList<LogClass> arrayList, Object obj);

    void LJIIJJI(Map<String, String> map);

    void LJIIL(String str, String str2, Room room, Function0<Unit> function0, Context context);

    void LJIILIIL(int i, User user, Map map, ArrayList arrayList, Context context);
}
