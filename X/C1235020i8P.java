package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0i8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1235020i8P {
    public static final List<C1233300i5d> LJI = Collections.synchronizedList(new ArrayList());

    @SerializedName("event_type")
    public String LIZ;

    @SerializedName("event_name")
    public String LIZIZ;

    @SerializedName("event_params")
    public Map<String, ?> LIZJ;

    @SerializedName("label_name")
    public String LIZLLL;

    @SerializedName("created_timestamp")
    public long LJ;

    @SerializedName("process_name")
    public String LJFF;

    public long LIZIZ() {
        return this.LJ;
    }

    public String LIZJ() {
        return this.LIZIZ;
    }

    public String LIZLLL() {
        return this.LIZ;
    }

    public String LJ() {
        return this.LIZLLL;
    }

    public Map<String, ?> LJFF() {
        return this.LIZJ;
    }

    public String LJI() {
        return this.LJFF;
    }

    static {
        new AtomicInteger(0);
    }

    public final C1235020i8P LIZ() {
        return new C1235020i8P(LIZLLL(), LIZJ(), LJFF(), LJ(), LIZIZ(), LJI());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SfwEvent(eventType='");
        sb.append(LIZLLL());
        sb.append("', eventName='");
        sb.append(LIZJ());
        sb.append("', params=");
        sb.append(LJFF());
        sb.append(", labelName=");
        sb.append(LJ());
        sb.append(", createdTimestamp=");
        sb.append(LIZIZ());
        sb.append(", processName=");
        sb.append(LJI());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void LJII(String str) {
        this.LIZLLL = str;
    }

    public void LJIIIIZZ(Map<String, ?> map) {
        this.LIZJ = map;
    }

    public final List<C1235020i8P> LJIIIZ(Set<String> set) {
        C1235020i8P c1235020i8PLIZ;
        if (set.size() == 1) {
            LJII((String) CollectionsKt___CollectionsKt.first(set));
            if (this instanceof C1233300i5d) {
                c1235020i8PLIZ = LIZ();
            } else {
                c1235020i8PLIZ = this;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(c1235020i8PLIZ);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        for (String str : set) {
            C1235020i8P c1235020i8PLIZ2 = LIZ();
            c1235020i8PLIZ2.LIZLLL = str;
            arrayList.add(c1235020i8PLIZ2);
        }
        return arrayList;
    }

    public C1235020i8P(String str, String str2, Map<String, ?> map, String str3, long j, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
        this.LIZLLL = str3;
        this.LJ = j;
        this.LJFF = str4;
    }
}
