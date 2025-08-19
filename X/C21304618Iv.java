package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.18Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21304618Iv extends XBaseResultModel {
    public static final /* synthetic */ int LJII = 0;
    public Long LIZ;
    public Long LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"startDate", "endDate", "alarmOffset", "allDay", MiPushMessage.KEY_TITLE, "notes", "location", "url"});
    }
}
