package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.18KX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KX extends XBaseResultModel {
    public static final /* synthetic */ int LJIIIZ = 0;
    public Long LIZ;
    public Long LIZIZ;
    public Integer LIZJ;
    public Boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"startDate", "endDate", "alarmOffset", "allDay", MiPushMessage.KEY_TITLE, "notes", "location", "url"});
    }
}
