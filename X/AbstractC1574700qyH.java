package X;

import android.content.Context;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import java.util.Map;

/* renamed from: X.0qyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1574700qyH {
    public String LIZ;
    public ExtraParams LIZIZ;
    public Map<String, String> LIZJ;

    public abstract boolean LIZ(Context context, BdpAppStatusListener bdpAppStatusListener);

    public AbstractC1574700qyH() {
        DistributeType distributeType = DistributeType.UNKNOWN;
    }
}
