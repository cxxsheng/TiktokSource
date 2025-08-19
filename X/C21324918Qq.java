package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21324918Qq extends AbstractC21325818Qz {
    public final Context LIZ;
    public final Calendar LIZIZ;
    public final List<String> LIZJ;

    @Override // X.AbstractC21325818Qz
    public final void LIZJ(String vale) {
        Intrinsics.checkNotNullParameter(vale, "vale");
    }

    @Override // X.AbstractC21325818Qz
    public final Integer LIZ() {
        return 6;
    }

    @Override // X.AbstractC21325818Qz
    public final Integer LIZIZ() {
        return 0;
    }

    @Override // X.AbstractC21325818Qz
    public final String LIZLLL(int i) throws Resources.NotFoundException {
        if (i > 6 || i < 0) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(this.LIZIZ.getTimeInMillis());
        gregorianCalendar.add(5, i);
        if (this.LIZIZ.get(1) == gregorianCalendar.get(1) && this.LIZIZ.get(2) == gregorianCalendar.get(2) && this.LIZIZ.get(5) == gregorianCalendar.get(5)) {
            String string = this.LIZ.getResources().getString(R.string.__res_0x7f111f5f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        int i2 = gregorianCalendar.get(5);
        int i3 = gregorianCalendar.get(2) + 1;
        int i4 = gregorianCalendar.get(7);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i3);
        sb.append(this.LIZ.getResources().getString(R.string.__res_0x7f111f6e));
        sb.append(i2);
        sb.append(this.LIZ.getResources().getString(R.string.__res_0x7f111f6b));
        sb.append(' ');
        sb.append(this.LIZJ.get(i4 - 1));
        return StringBuilderCache.release(sb);
    }

    public C21324918Qq(Context context, Calendar curCalendar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curCalendar, "curCalendar");
        this.LIZ = context;
        this.LIZIZ = curCalendar;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{context.getResources().getString(R.string.__res_0x7f111f70), context.getResources().getString(R.string.__res_0x7f111f6d), context.getResources().getString(R.string.__res_0x7f111f72), context.getResources().getString(R.string.__res_0x7f111f73), context.getResources().getString(R.string.__res_0x7f111f71), context.getResources().getString(R.string.__res_0x7f111f6c), context.getResources().getString(R.string.__res_0x7f111f6f)});
    }
}
