package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Guw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435030Guw {
    public final Map<Integer, Integer> LIZ = new ConcurrentHashMap();
    public final Map<Integer, Long> LIZIZ = new ConcurrentHashMap();
    public final Map<Integer, Float> LIZJ = new ConcurrentHashMap();
    public final Map<Integer, String> LIZLLL = new ConcurrentHashMap();

    public final void LIZ(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return;
        }
        try {
            for (Map.Entry entry : ((ConcurrentHashMap) this.LIZ).entrySet()) {
                mediaPlayer.setIntOption(((Integer) entry.getKey()).intValue(), ((Integer) entry.getValue()).intValue());
            }
            for (Map.Entry entry2 : ((ConcurrentHashMap) this.LIZIZ).entrySet()) {
                mediaPlayer.setLongOption(((Integer) entry2.getKey()).intValue(), ((Long) entry2.getValue()).longValue());
            }
            for (Map.Entry entry3 : ((ConcurrentHashMap) this.LIZJ).entrySet()) {
                mediaPlayer.setFloatOption(((Integer) entry3.getKey()).intValue(), ((Float) entry3.getValue()).floatValue());
            }
            for (Map.Entry entry4 : ((ConcurrentHashMap) this.LIZLLL).entrySet()) {
                mediaPlayer.setStringOption(((Integer) entry4.getKey()).intValue(), (String) entry4.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.con24.opt19", "app1", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("OptionHolder", e.getMessage());
        }
    }

    public final void LIZJ(int i, int i2) {
        ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final int LIZIZ(int i, int i2) {
        if (((ConcurrentHashMap) this.LIZ).containsKey(Integer.valueOf(i))) {
            Integer num = (Integer) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
            if (num != null) {
                return num.intValue();
            }
        }
        return i2;
    }
}
