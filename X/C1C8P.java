package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1C8P, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8P {
    public final List<C1C8S> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new C1C8S[]{new C1C8S() { // from class: X.1C8O
        @Override // X.C1C8S
        public final void LIZ(SchemaInfo schemaInfo, C1C8R c1c8r) {
            boolean z;
            String token = schemaInfo.getToken();
            String strName = schemaInfo.getVersionType().name();
            String customField = schemaInfo.getCustomField("bdp_group_id");
            if (customField != null && customField.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            c1c8r.LIZIZ = new C19900012mp(token, strName, z);
        }
    }, new C1C8S() { // from class: X.1C8M
        @Override // X.C1C8S
        public final void LIZ(SchemaInfo schemaInfo, C1C8R c1c8r) {
            String strDecode;
            try {
                strDecode = URLDecoder.decode(schemaInfo.getCustomField("one_card_query"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.sc.pro3.ApiSchemaProcessor", "processBdpScheme", "java/lang/Exception", ProfileManager.VERSION);
                strDecode = null;
            }
            c1c8r.LIZ = new C1C3J(strDecode, schemaInfo);
        }
    }, new C1C8S() { // from class: X.1C8Q
        @Override // X.C1C8S
        public final void LIZ(SchemaInfo schemaInfo, C1C8R c1c8r) {
            c1c8r.LIZJ.LIZ = schemaInfo.getCustomField("lynxurl");
        }
    }});
    public final List<C1C8S> LIZIZ = new ArrayList();

    public final C1C8R LIZ(SchemaInfo schemaInfo) {
        String customField = schemaInfo.getCustomField("bdp_group_id");
        String customField2 = schemaInfo.getCustomField("bdp_card_id");
        if (customField2 != null && customField2.length() != 0) {
            if (customField == null || customField.length() == 0) {
                customField = customField2;
            }
            C1C8R c1c8r = new C1C8R(customField, customField2);
            Iterator<T> it = this.LIZ.iterator();
            while (it.hasNext()) {
                ((C1C8S) it.next()).LIZ(schemaInfo, c1c8r);
            }
            Iterator<C1C8S> it2 = this.LIZIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(schemaInfo, c1c8r);
            }
            return c1c8r;
        }
        return null;
    }
}
