package X;

import com.bytedance.android.format.player.ConvContentPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277631Dyg {
    public static final Map<String, InterfaceC2277611Dye> LIZ = new LinkedHashMap();

    public static InterfaceC2277611Dye LIZ(String playerKey) {
        Intrinsics.checkNotNullParameter(playerKey, "playerKey");
        Map<String, InterfaceC2277611Dye> map = LIZ;
        InterfaceC2277611Dye interfaceC2277611Dye = (InterfaceC2277611Dye) ((LinkedHashMap) map).get(playerKey);
        if (interfaceC2277611Dye != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("borrow with key ");
            sb.append(playerKey);
            C1322350kPG.LIZIZ("Manager", StringBuilderCache.release(sb));
            return new C2277621Dyf(playerKey, interfaceC2277611Dye);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create with key ");
        sb2.append(playerKey);
        C1322350kPG.LIZIZ("Manager", StringBuilderCache.release(sb2));
        C2277691Dym c2277691Dym = new C2277691Dym(new ConvContentPlayer(playerKey));
        map.put(playerKey, c2277691Dym);
        return c2277691Dym;
    }

    public static void LIZIZ(InterfaceC2277611Dye player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (player instanceof C2277621Dyf) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to release ");
            sb.append(((C2277621Dyf) player).LIZIZ);
            C1322350kPG.LIZIZ("Manager", StringBuilderCache.release(sb));
            return;
        }
        if (player instanceof ConvContentPlayer) {
            ConvContentPlayer convContentPlayer = (ConvContentPlayer) player;
            convContentPlayer.LJIIL();
            LIZ.remove(convContentPlayer.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("released with key ");
            sb2.append(convContentPlayer.LIZ);
            C1322350kPG.LIZIZ("Manager", StringBuilderCache.release(sb2));
            return;
        }
        if (player instanceof C2277691Dym) {
            C2277691Dym c2277691Dym = (C2277691Dym) player;
            c2277691Dym.LIZ.LJIIL();
            LIZ.remove(c2277691Dym.LIZ.LIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("released with key ");
            sb3.append(c2277691Dym.LIZ.LIZ);
            C1322350kPG.LIZIZ("Manager", StringBuilderCache.release(sb3));
            return;
        }
        player.pause();
    }
}
