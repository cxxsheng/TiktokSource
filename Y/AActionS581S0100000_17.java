package Y;

import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import io.reactivex.functions.Action;

/* loaded from: classes10.dex */
public class AActionS581S0100000_17 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS581S0100000_17 aActionS581S0100000_17) {
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) aActionS581S0100000_17.l0;
        synchronized (staticImageVideoAutoMusicLoader) {
            staticImageVideoAutoMusicLoader.LIZ = false;
        }
    }

    public static final void run$1(AActionS581S0100000_17 aActionS581S0100000_17) {
        StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) aActionS581S0100000_17.l0;
        synchronized (staticImageVideoAutoMusicLoader) {
            staticImageVideoAutoMusicLoader.LIZ = false;
        }
    }

    public AActionS581S0100000_17(StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader, int i) {
        this.$t = i;
        this.l0 = staticImageVideoAutoMusicLoader;
    }
}
