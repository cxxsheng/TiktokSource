package X;

import android.os.Build;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.FuncTag;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.InterceptState;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.broadcastgame.AnchorAction;
import com.bytedance.android.livesdkapi.broadcastgame.ScreenState;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1451310nlG {
    public static final boolean LIZIZ;
    public final Map<FuncTag, Function0<Unit>> LIZ = new LinkedHashMap();

    public void LIZ() {
    }

    public abstract C1451470nlW LIZJ();

    public abstract C1451420nlR LIZLLL();

    public abstract boolean LJ(C1451480nlX c1451480nlX, AnchorAction anchorAction, ScreenState screenState);

    public abstract String LJFF();

    public abstract InterceptState LJI();

    public void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public abstract int LJIIJJI();

    static {
        boolean z;
        Iterator<T> it = AnonymousClass0682.LIZ.getValue().LIZIZ().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1451410nlQ) next).LIZIZ()) {
                if (next != null) {
                    z = true;
                }
            }
        }
        z = false;
        LIZIZ = z;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (Build.VERSION.SDK_INT >= new SettingKey<Integer>() { // from class: X.04Td
        }.getValue().intValue() && !C0QIS.LIZ.getValue().LIZIZ()) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(FuncTag tag, Function0<Unit> func) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(func, "func");
        this.LIZ.put(tag, func);
    }
}
