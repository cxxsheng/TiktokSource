package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.18Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21304818Ix extends XBaseParamModel {
    public static final Set<String> LJIILJJIL = SetsKt__SetsKt.mutableSetOf("DAILY", "WEEKLY", "MONTHLY", "YEARLY");
    public String LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public Long LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"identifier", "repeatFrequency", "repeatInterval", "repeatCount", "startDate", "endDate", MiPushMessage.KEY_TITLE, "notes", "allDay", "alarmOffset", "location", "url", "calendarName"});
    }
}
