package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.ICommonParamProvider;
import com.bytedance.sync.SyncSDK;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.14W8, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W8 implements ICommonParamProvider {
    public final ICommonParamProvider a;

    @Override // com.bytedance.sync.ICommonParamProvider
    public final Map<String, String> getCommonParams() {
        Map map;
        ICommonParamProvider iCommonParamProvider;
        Map<String, String> commonParams;
        ICommonParamProvider iCommonParamProvider2 = this.a;
        if (iCommonParamProvider2 == null || (map = iCommonParamProvider2.getCommonParams()) == null) {
            map = new HashMap();
        }
        map.put("bytesync_sdk_version", String.valueOf(-1));
        Collection<C14ZI> registeredBusinesses = SyncSDK.getRegisteredBusinesses();
        if (registeredBusinesses != null && !registeredBusinesses.isEmpty()) {
            for (C14ZI c14zi : registeredBusinesses) {
                if (c14zi != null && (iCommonParamProvider = c14zi.LIZ.LIZIZ) != null && (commonParams = iCommonParamProvider.getCommonParams()) != null) {
                    for (Map.Entry<String, String> entry : commonParams.entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("duplicate key between the common param of ");
                            sb.append(c14zi.LIZ.LIZ);
                            sb.append(" and host/other biz. ignore it");
                            C20332614aP.LIZIZ(StringBuilderCache.release(sb));
                        } else {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        }
        return map;
    }

    public C14W8(ICommonParamProvider iCommonParamProvider) {
        this.a = iCommonParamProvider;
    }
}
