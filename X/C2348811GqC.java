package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.AudioRecordLogSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348811GqC {
    public final Random LIZ = new Random();
    public long LIZIZ;

    public final void LJ(int i, String str) {
        LJFF(this, i, str, 4);
    }

    public static int LIZ(List list) {
        if (list == null) {
            return 3;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return 2;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Float f = (Float) it.next();
            if (f != null && !Intrinsics.areEqual(f, 0.0f)) {
                return 1;
            }
        }
        return 0;
    }

    public final void LJI(long j, String errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Lazy lazy = AudioRecordLogSetting.LIZIZ;
        if (((C2348821GqD) lazy.getValue()).LIZ() && this.LIZ.nextFloat() <= ((C2348821GqD) lazy.getValue()).LIZLLL()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(10, "result_type");
            c1849320y7D.LJI(Boolean.TRUE, "is_asr");
            c1849320y7D.LJJIFFI("error_info", errorInfo);
            c1849320y7D.LJIJJLI(j, "time_cost");
            C1866710yZG.LJFF("im_audio_record_process", c1849320y7D.builder());
        }
    }

    public final void LIZIZ(Integer num, List list, Long l) {
        Lazy lazy = AudioRecordLogSetting.LIZIZ;
        if (((C2348821GqD) lazy.getValue()).LIZJ() && this.LIZ.nextFloat() <= ((C2348821GqD) lazy.getValue()).LJ()) {
            LIZLLL(4, l, Integer.valueOf(LIZ(list)), new Pair(num, null));
        }
    }

    public final void LIZJ(List list, Long l, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio record, type=");
        sb.append(i);
        sb.append(",startTime=");
        sb.append(this.LIZIZ);
        IMLog.i(StringBuilderCache.release(sb));
        Lazy lazy = AudioRecordLogSetting.LIZIZ;
        if (((C2348821GqD) lazy.getValue()).LIZJ() && this.LIZ.nextFloat() <= ((C2348821GqD) lazy.getValue()).LJ()) {
            LIZLLL(i, l, Integer.valueOf(LIZ(list)), null);
        }
    }

    public static void LIZLLL(int i, Long l, Integer num, Pair pair) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "result_type");
        c1849320y7D.LJI(l, "duration");
        if (pair != null) {
            c1849320y7D.LJI(pair.getFirst(), "error_what");
            c1849320y7D.LJI(pair.getSecond(), "error_extra");
        }
        if (num != null) {
            c1849320y7D.LJIL(num.intValue(), "volume_valid");
        }
        C1866710yZG.LJFF("im_audio_record_process", c1849320y7D.builder());
    }

    public static void LJFF(C2348811GqC c2348811GqC, int i, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        c2348811GqC.getClass();
        Lazy lazy = AudioRecordLogSetting.LIZIZ;
        if (((C2348821GqD) lazy.getValue()).LIZ() && c2348811GqC.LIZ.nextFloat() <= ((C2348821GqD) lazy.getValue()).LIZIZ()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i, "result_type");
            c1849320y7D.LJI(Boolean.TRUE, "is_asr");
            if (str != null) {
                c1849320y7D.LJJIFFI("error_info", str);
            }
            C1866710yZG.LJFF("im_audio_record_process", c1849320y7D.builder());
        }
    }
}
