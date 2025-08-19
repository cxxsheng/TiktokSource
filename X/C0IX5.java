package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0IX5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX5 {
    @JvmStatic
    public static void LIZ(MiniAppMetaInfo miniAppMetaInfo) {
        for (MiniAppPkgInfo miniAppPkgInfo : miniAppMetaInfo.getPkgList()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("validateMetaData: md5:");
            sb.append(miniAppPkgInfo.getMd5());
            sb.append(" paths:");
            sb.append(miniAppPkgInfo.getPaths().size());
            BdpLogger.d("MiniAppMetaLoader", StringBuilderCache.release(sb));
        }
        Iterator it = ((List) miniAppMetaInfo.LJJJIL.getValue()).iterator();
        while (it.hasNext()) {
            if (((XPluginPkgInfo) it.next()).LIZ().urls.length == 0) {
                BdpLogger.e("MiniAppMetaLoader", "meta xplugin urls check fail");
                throw new ErrorCodeEvent(ErrorCode.META.META_XPLUGIN_URL_NULL, "", null, null);
            }
        }
    }
}
