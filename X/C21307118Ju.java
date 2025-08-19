package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21307118Ju extends XBaseParamModel {
    public static final /* synthetic */ int LJIIIZ = 0;
    public long LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Long LJFF;
    public Boolean LJI;
    public String LJII;
    public String LJIIIIZZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"endDate", "startDate", "eventID", MiPushMessage.KEY_TITLE, "notes", "alarmOffsets", "allDay", "location", "url"});
    }

    public final String toString() {
        String canonicalName = C21307118Ju.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "XCalendarMethodParamModel";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(canonicalName);
        sb2.append('(');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("eventID = ");
        sb3.append(this.LIZJ);
        sb3.append(" , ");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("startDate = ");
        sb4.append(this.LIZIZ);
        sb4.append(" , ");
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("endDate = ");
        sb5.append(this.LIZ);
        sb5.append(" , ");
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("alarmOffsets = [ ");
        sb6.append(this.LJFF);
        sb6.append(' ');
        sb.append(StringBuilderCache.release(sb6));
        sb.append("], ");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("allDay = ");
        sb7.append(this.LJI);
        sb7.append(" , ");
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("title = ");
        sb8.append(this.LIZLLL);
        sb8.append(" , ");
        sb.append(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("notes = ");
        sb9.append(this.LJ);
        sb9.append(" , ");
        sb.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("location = ");
        sb10.append(this.LJII);
        sb10.append(" , ");
        sb.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("url = ");
        sb11.append(this.LJIIIIZZ);
        sb11.append(')');
        sb.append(StringBuilderCache.release(sb11));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ret.toString()");
        return string;
    }
}
