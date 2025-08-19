package Y;

import X.C1430760nE7;
import X.C274750Aj0;
import X.C279570Aqm;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes52.dex */
public class AConsumerS53S0201000_6 implements Consumer {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS53S0201000_6 aConsumerS53S0201000_6, Object obj) {
        ((C279570Aqm) aConsumerS53S0201000_6.l0).LJJJJI(aConsumerS53S0201000_6.i2, (long[]) aConsumerS53S0201000_6.l1);
        ALogger.e("RandomAccessRoomListProvider", (Throwable) obj);
    }

    public static final void accept$1(AConsumerS53S0201000_6 aConsumerS53S0201000_6, Object obj) {
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS53S0201000_6.l0;
        long[] jArr = (long[]) aConsumerS53S0201000_6.l1;
        int i = aConsumerS53S0201000_6.i2;
        Map map = (Map) obj;
        c279570Aqm.getClass();
        boolean z = false;
        for (long j : jArr) {
            Room room = (Room) map.get(String.valueOf(j));
            if (room == null) {
                z = true;
            } else {
                c279570Aqm.LJJJI(room);
                ((HashMap) c279570Aqm.i).put(Long.valueOf(j), room);
                Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                c279570Aqm.LJJJJLI(j, bundleLIZJ);
                c279570Aqm.LJJJJL(j, bundleLIZJ);
                c279570Aqm.LJJJJJL(j, bundleLIZJ);
                if (C274750Aj0.LIZ.getValue().booleanValue() && room.isLiveTypeAudio() && room.voiceLiveTheme != null) {
                    bundleLIZJ.putAll(((IRadioService) ServiceManager.getService(IRadioService.class)).convertVoiceLT2Bundle(room.voiceLiveTheme));
                    c279570Aqm.q.LIZIZ(room.voiceLiveTheme, bundleLIZJ);
                }
                if (((HashMap) c279570Aqm.j).get(Long.valueOf(j)) != null) {
                    ((Bundle) ((HashMap) c279570Aqm.j).get(Long.valueOf(j))).putAll(bundleLIZJ);
                } else {
                    ((HashMap) c279570Aqm.j).put(Long.valueOf(j), bundleLIZJ);
                }
            }
        }
        if (c279570Aqm.f1365O) {
            c279570Aqm.P = false;
        }
        c279570Aqm.LJJJJZ();
        if (z) {
            int i2 = c279570Aqm.o;
            if (i2 > 0) {
                c279570Aqm.o = i2 - 1;
                c279570Aqm.LJJIJ(i);
                return;
            }
            return;
        }
        c279570Aqm.f1366m = false;
    }

    public static final void accept$0(AConsumerS53S0201000_6 aConsumerS53S0201000_6, Object obj) {
        T t2;
        C279570Aqm c279570Aqm = (C279570Aqm) aConsumerS53S0201000_6.l0;
        long[] jArr = (long[]) aConsumerS53S0201000_6.l1;
        int i = aConsumerS53S0201000_6.i2;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c279570Aqm.getClass();
        if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0) {
            Map map = (Map) t2;
            if (c279570Aqm.G && !map.containsKey(Long.valueOf(c279570Aqm.E))) {
                int length = jArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (jArr[i2] == c279570Aqm.E) {
                        Room room = new Room();
                        room.setId(c279570Aqm.E);
                        room.setIdStr(String.valueOf(c279570Aqm.E));
                        map.put(String.valueOf(c279570Aqm.E), room);
                        break;
                    }
                    i2++;
                }
            }
            boolean z = false;
            for (long j : jArr) {
                Room room2 = (Room) map.get(String.valueOf(j));
                if (room2 == null) {
                    if (c279570Aqm.G) {
                        long j2 = c279570Aqm.E;
                        if (j2 != 0 && j2 != j) {
                            c279570Aqm.LJJIZ(j);
                        }
                    } else {
                        z = true;
                    }
                } else if (room2.isFinish() && c279570Aqm.G) {
                    long j3 = c279570Aqm.E;
                    if (j3 != 0 && j3 != j) {
                        c279570Aqm.LJJIZ(j);
                    }
                } else {
                    c279570Aqm.LJJJI(room2);
                    ((HashMap) c279570Aqm.i).put(Long.valueOf(j), room2);
                    Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room2);
                    c279570Aqm.LJJJJLI(j, bundleLIZJ);
                    c279570Aqm.LJJJJL(j, bundleLIZJ);
                    c279570Aqm.LJJJJJL(j, bundleLIZJ);
                    if (C274750Aj0.LIZ.getValue().booleanValue() && room2.isLiveTypeAudio() && room2.voiceLiveTheme != null) {
                        bundleLIZJ.putAll(((IRadioService) ServiceManager.getService(IRadioService.class)).convertVoiceLT2Bundle(room2.voiceLiveTheme));
                        c279570Aqm.q.LIZIZ(room2.voiceLiveTheme, bundleLIZJ);
                    }
                    if (((HashMap) c279570Aqm.j).get(Long.valueOf(j)) != null) {
                        ((Bundle) ((HashMap) c279570Aqm.j).get(Long.valueOf(j))).putAll(bundleLIZJ);
                    } else {
                        ((HashMap) c279570Aqm.j).put(Long.valueOf(j), bundleLIZJ);
                    }
                }
            }
            if (c279570Aqm.f1365O) {
                c279570Aqm.P = false;
            }
            c279570Aqm.LJJJJZ();
            if (z) {
                int i3 = c279570Aqm.o;
                if (i3 > 0) {
                    c279570Aqm.o = i3 - 1;
                    c279570Aqm.LJJIJ(i);
                }
            } else {
                c279570Aqm.f1366m = false;
            }
            c279570Aqm.s = true;
        }
    }

    public AConsumerS53S0201000_6(int i, C279570Aqm c279570Aqm, long[] jArr, int i2) {
        this.$t = i2;
        switch (i2) {
            case 0:
            case 1:
                this.l0 = c279570Aqm;
                this.l1 = jArr;
                this.i2 = i;
                break;
            default:
                this.l0 = c279570Aqm;
                this.i2 = i;
                this.l1 = jArr;
                break;
        }
    }
}
