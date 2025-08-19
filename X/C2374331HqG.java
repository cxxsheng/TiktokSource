package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;

/* renamed from: X.1HqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374331HqG extends AbstractC2374641Hql {
    public static final C2374331HqG[] b = new C2374331HqG[MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME];
    public static final C2374331HqG c;

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "int";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.l;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        return Integer.toString(this.a);
    }

    static {
        LJIIIIZZ(-1);
        c = LJIIIIZZ(0);
        LJIIIIZZ(1);
        LJIIIIZZ(2);
        LJIIIIZZ(3);
        LJIIIIZZ(4);
        LJIIIIZZ(5);
    }

    public final String toString() {
        int i = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("int{0x");
        sb.append(C2374501HqX.LJ(i));
        sb.append(" / ");
        sb.append(i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2374331HqG(int i) {
        super(i);
    }

    public static C2374331HqG LJIIIIZZ(int i) {
        C2374331HqG[] c2374331HqGArr = b;
        int length = (Integer.MAX_VALUE & i) % c2374331HqGArr.length;
        C2374331HqG c2374331HqG = c2374331HqGArr[length];
        if (c2374331HqG != null && c2374331HqG.a == i) {
            return c2374331HqG;
        }
        C2374331HqG c2374331HqG2 = new C2374331HqG(i);
        c2374331HqGArr[length] = c2374331HqG2;
        return c2374331HqG2;
    }
}
