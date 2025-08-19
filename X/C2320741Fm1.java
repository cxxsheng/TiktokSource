package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateInfoSource;

/* renamed from: X.1Fm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320741Fm1 {
    public IGXEngineTemplateInfoSource LIZ;

    public C2320741Fm1() {
        C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineTemplateInfoSource.class).LIZIZ(true);
        c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.1Fm2
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                this.LIZ.LIZ = (IGXEngineTemplateInfoSource) obj;
            }
        });
        c2320431FlWLIZIZ.LIZJ();
    }
}
