package X;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.configcenter.ConfigItem;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0IKO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKO {
    public static final C0IKO LIZJ = new C0IKO();
    public MediaPlayer LIZ;
    public final boolean LIZIZ;

    public C0IKO() {
    }

    public C0IKO(boolean z) {
        this.LIZIZ = z;
    }

    public final void LIZJ(ConfigItem configItem) {
        if (configItem != null && configItem.LIZLLL == 1) {
            LIZ(configItem.LIZJ, configItem.LIZ, configItem.LIZIZ);
        }
    }

    public final void LIZIZ(int i, Map map) {
        if (this.LIZIZ) {
            if (map != null && !map.isEmpty()) {
                int[] iArr = new int[map.size()];
                int[] iArr2 = new int[map.size()];
                int i2 = 0;
                for (ConfigItem configItem : map.values()) {
                    if (configItem.LIZLLL == 1 && ((C0ILT) configItem).LJFF == i) {
                        int i3 = configItem.LIZJ;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        C469380IMb.LIZJ("PlayerConfigExecutor", "unknown value type");
                                    } else {
                                        MediaPlayer mediaPlayer = this.LIZ;
                                        if (mediaPlayer != null) {
                                            mediaPlayer.setStringOption(configItem.LIZ, (String) configItem.LIZIZ);
                                        }
                                    }
                                } else {
                                    MediaPlayer mediaPlayer2 = this.LIZ;
                                    if (mediaPlayer2 != null) {
                                        mediaPlayer2.setFloatOption(configItem.LIZ, ((Float) configItem.LIZIZ).floatValue());
                                    }
                                }
                            } else {
                                MediaPlayer mediaPlayer3 = this.LIZ;
                                if (mediaPlayer3 != null) {
                                    mediaPlayer3.setLongOption(configItem.LIZ, ((Long) configItem.LIZIZ).longValue());
                                }
                            }
                        } else {
                            iArr[i2] = configItem.LIZ;
                            iArr2[i2] = ((Integer) configItem.LIZIZ).intValue();
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    this.LIZ.setIntOptionArray(Arrays.copyOf(iArr, i2), Arrays.copyOf(iArr2, i2));
                    return;
                }
                return;
            }
            return;
        }
        if (map != null && !map.isEmpty()) {
            for (ConfigItem configItem2 : map.values()) {
                if (configItem2.LIZLLL == 1 && ((C0ILT) configItem2).LJFF == i) {
                    LIZ(configItem2.LIZJ, configItem2.LIZ, configItem2.LIZIZ);
                }
            }
        }
    }

    public final void LIZ(int i, int i2, Object obj) {
        MediaPlayer mediaPlayer = this.LIZ;
        if (mediaPlayer == null) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C469380IMb.LIZJ("PlayerConfigExecutor", "unknown value type");
                        return;
                    } else {
                        mediaPlayer.setStringOption(i2, (String) obj);
                        return;
                    }
                }
                mediaPlayer.setFloatOption(i2, ((Float) obj).floatValue());
                return;
            }
            mediaPlayer.setLongOption(i2, ((Long) obj).longValue());
            return;
        }
        mediaPlayer.setIntOption(i2, ((Integer) obj).intValue());
    }
}
