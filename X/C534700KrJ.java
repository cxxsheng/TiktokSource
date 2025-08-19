package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

/* renamed from: X.0KrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534700KrJ {
    public static final long[] LIZ = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};
    public static final String[] LIZIZ = {"", "正", "二", "三", "四", "五", "六", "七", "八", "九", "十", "冬", "腊"};
    public static final String[] LIZJ = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
    public static final String[] LIZLLL = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};

    static {
        new SimpleDateFormat("yyyy年M月d日 EEEEE");
    }

    public static int LIZLLL(int i) {
        long j = LIZ[i - 1900];
        if (((int) (15 & j)) != 0) {
            if ((j & 65536) != 0) {
                return 30;
            }
            return 29;
        }
        return 0;
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        int i2 = i - 4;
        sb.append(LIZJ[i2 % 10]);
        sb.append(LIZLLL[i2 % 12]);
        sb.append((char) 24180);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(int i) {
        String str;
        if (i == 10) {
            return "初十";
        }
        if (i == 20) {
            return "二十";
        }
        if (i == 30) {
            return "三十";
        }
        int i2 = i / 10;
        if (i2 == 0) {
            str = "初";
        } else {
            str = "";
            if (i2 == 1) {
                str = "十";
            } else if (i2 == 2) {
                str = "廿";
            } else if (i2 == 3) {
                str = "三";
            }
        }
        switch (i % 10) {
            case 1:
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append((char) 19968);
                return StringBuilderCache.release(sb);
            case 2:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append((char) 20108);
                return StringBuilderCache.release(sb2);
            case 3:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append((char) 19977);
                return StringBuilderCache.release(sb3);
            case 4:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append((char) 22235);
                return StringBuilderCache.release(sb4);
            case 5:
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append((char) 20116);
                return StringBuilderCache.release(sb5);
            case 6:
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str);
                sb6.append((char) 20845);
                return StringBuilderCache.release(sb6);
            case 7:
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(str);
                sb7.append((char) 19971);
                return StringBuilderCache.release(sb7);
            case 8:
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(str);
                sb8.append((char) 20843);
                return StringBuilderCache.release(sb8);
            case 9:
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(str);
                sb9.append((char) 20061);
                return StringBuilderCache.release(sb9);
            default:
                return str;
        }
    }

    public static long[] LIZ(int i, int i2, int i3) {
        long[] jArr;
        long[] jArr2 = new long[7];
        int i4 = 1900;
        char c = 0;
        long time = (new GregorianCalendar(i, i2 - 1, i3).getTime().getTime() - new GregorianCalendar(1900, 0, 31).getTime().getTime()) / 86400000;
        jArr2[5] = 40 + time;
        jArr2[4] = 14;
        int iLIZLLL = 0;
        while (true) {
            jArr = LIZ;
            if (i4 >= 2100 || time <= 0) {
                break;
            }
            int i5 = 348;
            int i6 = 32768;
            do {
                if ((i6 & jArr[i4 - 1900]) != 0) {
                    i5++;
                }
                i6 >>= 1;
            } while (i6 > 8);
            iLIZLLL = i5 + LIZLLL(i4);
            time -= iLIZLLL;
            jArr2[4] = jArr2[4] + 12;
            i4++;
        }
        if (time < 0) {
            time += iLIZLLL;
            i4--;
            jArr2[4] = jArr2[4] - 12;
        }
        jArr2[0] = i4;
        jArr2[3] = i4 - 1864;
        int i7 = (int) (jArr[i4 - 1900] & 15);
        jArr2[6] = 0;
        int i8 = 1;
        while (i8 < 13 && time > 0) {
            if (i7 > 0 && i8 == i7 + 1 && jArr2[6] == 0) {
                i8--;
                jArr2[6] = 1;
                iLIZLLL = LIZLLL((int) jArr2[c]);
            } else if ((jArr[((int) jArr2[c]) - 1900] & (LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP >> i8)) == 0) {
                iLIZLLL = 29;
            } else {
                iLIZLLL = 30;
            }
            if (jArr2[6] == 1 && i8 == i7 + 1) {
                jArr2[6] = 0;
            }
            time -= iLIZLLL;
            if (jArr2[6] == 0) {
                jArr2[4] = jArr2[4] + 1;
            }
            i8++;
            c = 0;
        }
        if (time == 0) {
            if (i7 > 0 && i8 == i7 + 1) {
                if (jArr2[6] == 1) {
                    jArr2[6] = 0;
                } else {
                    jArr2[6] = 1;
                    i8--;
                    jArr2[4] = jArr2[4] - 1;
                }
            }
        } else if (time < 0) {
            time += iLIZLLL;
            i8--;
            jArr2[4] = jArr2[4] - 1;
        }
        jArr2[1] = i8;
        jArr2[2] = time + 1;
        return jArr2;
    }
}
