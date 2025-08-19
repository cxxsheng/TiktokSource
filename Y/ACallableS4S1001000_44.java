package Y;

import X.C2259821DQj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bridge.IMusicDependService;
import com.ss.android.ugc.aweme.familiar.utils.SocialTimeStatisticsUtil;
import com.ss.android.ugc.aweme.music.dependencies.MusicDependServiceImpl;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes40.dex */
public class ACallableS4S1001000_44 implements Callable {
    public final int $t;
    public int i1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS4S1001000_44 aCallableS4S1001000_44) {
        SocialTimeStatisticsUtil socialTimeStatisticsUtil = SocialTimeStatisticsUtil.LIZ;
        String str = aCallableS4S1001000_44.s0;
        int i = aCallableS4S1001000_44.i1;
        socialTimeStatisticsUtil.getClass();
        SocialTimeStatisticsUtil.LIZ(str, i);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS4S1001000_44 aCallableS4S1001000_44) {
        IMusicDependService iMusicDependServiceLIZJ;
        AVMusicWaveBean aVMusicWaveBeanLIZIZ;
        String str = aCallableS4S1001000_44.s0;
        if (str != null && str.length() != 0) {
            HashMap<String, AVMusicWaveBean> map = C2259821DQj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aCallableS4S1001000_44.s0);
            sb.append('-');
            sb.append(aCallableS4S1001000_44.i1);
            if (map.get(StringBuilderCache.release(sb)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(aCallableS4S1001000_44.s0);
                sb2.append('-');
                sb2.append(aCallableS4S1001000_44.i1);
                aVMusicWaveBeanLIZIZ = C2259821DQj.LIZ(map.get(StringBuilderCache.release(sb2)));
            } else {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDependService.class, false);
                if (serviceFromMap != null) {
                    iMusicDependServiceLIZJ = (IMusicDependService) serviceFromMap;
                } else {
                    iMusicDependServiceLIZJ = MusicDependServiceImpl.LIZJ();
                }
                aVMusicWaveBeanLIZIZ = iMusicDependServiceLIZJ.LIZIZ(aCallableS4S1001000_44.i1, aCallableS4S1001000_44.s0);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(aCallableS4S1001000_44.s0);
            sb3.append('-');
            sb3.append(aCallableS4S1001000_44.i1);
            map.put(StringBuilderCache.release(sb3), C2259821DQj.LIZ(aVMusicWaveBeanLIZIZ));
            return aVMusicWaveBeanLIZIZ;
        }
        return null;
    }

    public ACallableS4S1001000_44(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
