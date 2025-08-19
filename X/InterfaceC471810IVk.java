package X;

import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;

/* renamed from: X.0IVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC471810IVk {
    void onRefreshError(String str, String str2);

    void onRefreshFinish(String str, PluginFileDao pluginFileDao, SchemaInfo schemaInfo, PkgReader pkgReader);

    void onRefreshStart(String str);
}
