package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveFeedType;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0a0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC922680a0d {
    public long LIZ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Bundle LJII;
    public String LJIIIZ;
    public long[] LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;
    public LiveFeedType LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public final Map<String, String> LIZJ = new LinkedHashMap();
    public final int LJIIIIZZ = -1;
    public final RoomParamsProduceManager LJIIJ = new RoomParamsProduceManager();
    public final Set<EntranceTag> LJIILJJIL = new LinkedHashSet();

    public abstract Bundle LIZ(Bundle bundle);

    public abstract String LIZIZ();
}
