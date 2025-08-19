package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1771506py {
    public static final C289860BHp<String> LIZIZ = new C289860BHp<>("shared_long_press_panel", "shared_room_id", "");
    public static final Gson LIZJ = new Gson();
    public static final Type LIZLLL;
    public final Room LIZ;

    static {
        Type type = new TypeToken<ArrayList<Long>>() { // from class: X.06pz
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        LIZLLL = type;
    }

    public C1771506py(Room room) {
        this.LIZ = room;
    }
}
