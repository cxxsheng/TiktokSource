package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.container.LaunchData;

/* renamed from: X.0Iof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC482100Iof {
    String getLaunchType();

    void handleStartLaunch(SchemaInfo schemaInfo, LaunchData launchData);

    Chain<MiniAppFileDao> waitMetaResult();
}
