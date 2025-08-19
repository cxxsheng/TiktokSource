package X;

import android.content.SharedPreferences;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

/* renamed from: X.0I5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464990I5e implements InterfaceC464760I4h {
    public final /* synthetic */ C465100I5p LIZ;
    public final /* synthetic */ InterfaceC465140I5t LIZIZ;
    public final /* synthetic */ SimpleDateFormat LIZJ;
    public final /* synthetic */ AbstractC465070I5m LIZLLL;

    public final void LIZ() {
        if (this.LIZLLL.LJFF()) {
            AbstractC465070I5m abstractC465070I5m = this.LIZLLL;
            C464880I4t c464880I4tLIZ = abstractC465070I5m.LJ.LIZ();
            if (c464880I4tLIZ.LJI <= 0) {
                c464880I4tLIZ.LJI = 3;
            }
            int i = c464880I4tLIZ.LJI;
            C464880I4t c464880I4tLIZ2 = abstractC465070I5m.LJ.LIZ();
            if (c464880I4tLIZ2.LJII <= 0) {
                c464880I4tLIZ2.LJII = 60000L;
            }
            long j = c464880I4tLIZ2.LJII;
            long[] jArr = new long[i];
            for (int i2 = 0; i2 < i; i2++) {
                jArr[i2] = (long) (j * Math.pow(2.0d, i2));
            }
            if (C0HQY.LJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(abstractC465070I5m.LIZIZ());
                sb.append("重试参数# ");
                sb.append(Arrays.toString(jArr));
                C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
            }
            AbstractC465070I5m abstractC465070I5m2 = this.LIZLLL;
            int i3 = abstractC465070I5m2.LIZIZ;
            abstractC465070I5m2.LIZIZ = i3 + 1;
            int i4 = i3 % i;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZLLL.LIZIZ());
            sb2.append("允许重试，重试次数=");
            sb2.append(this.LIZLLL.LIZIZ);
            C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb2));
            C465100I5p c465100I5p = this.LIZ;
            c465100I5p.LIZLLL = i4;
            c465100I5p.LIZJ = jArr[i4];
            c465100I5p.LJ = WorkerStatusEnum.ERROR_RETRY;
            if (this.LIZLLL.LIZIZ > i) {
                c465100I5p.LIZ = false;
                c465100I5p.LIZLLL = i;
                c465100I5p.LJ = WorkerStatusEnum.ERROR_RETRY_COUNT_UPPER_LIMIT;
            }
            ((C464970I5c) this.LIZIZ).LIZ(c465100I5p);
            return;
        }
        if (this.LIZLLL.LIZJ() != null) {
            C465100I5p c465100I5p2 = this.LIZ;
            c465100I5p2.LIZ = false;
            c465100I5p2.LJ = this.LIZLLL.LIZJ();
            ((C464970I5c) this.LIZIZ).LIZ(this.LIZ);
            return;
        }
        C465100I5p c465100I5p3 = this.LIZ;
        c465100I5p3.LIZ = false;
        c465100I5p3.LJ = WorkerStatusEnum.NO_RETRY;
        ((C464970I5c) this.LIZIZ).LIZ(c465100I5p3);
    }

    public final void LIZIZ() {
        C465100I5p c465100I5p = this.LIZ;
        AbstractC465070I5m abstractC465070I5m = this.LIZLLL;
        c465100I5p.LIZLLL = abstractC465070I5m.LIZIZ;
        c465100I5p.LIZ = true;
        c465100I5p.LIZIZ = abstractC465070I5m.LIZ();
        this.LIZ.LJ = WorkerStatusEnum.SUCCESS;
        this.LIZLLL.LIZ = Long.valueOf(System.currentTimeMillis());
        this.LIZLLL.LIZIZ = 0;
        ((C464970I5c) this.LIZIZ).LIZIZ(this.LIZ);
        AbstractC465070I5m abstractC465070I5m2 = this.LIZLLL;
        SharedPreferences sharedPreferences = abstractC465070I5m2.LJ.LJI;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(abstractC465070I5m2.LIZIZ(), System.currentTimeMillis()).apply();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC465070I5m2.LIZIZ());
            sb.append("成功保存请求时间戳!");
            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZLLL.LIZIZ());
        sb2.append("工作完成，下次工作时间为: ");
        sb2.append(this.LIZJ.format(new Date(this.LIZLLL.LIZ.longValue() + this.LIZLLL.LIZ())));
        C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb2));
    }

    public C464990I5e(AbstractC465070I5m abstractC465070I5m, C465100I5p c465100I5p, C464970I5c c464970I5c, SimpleDateFormat simpleDateFormat) {
        this.LIZLLL = abstractC465070I5m;
        this.LIZ = c465100I5p;
        this.LIZIZ = c464970I5c;
        this.LIZJ = simpleDateFormat;
    }
}
