package X;

import android.util.Pair;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0iQG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1246090iQG implements ActionInvoker {
    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) {
        int i2;
        C1246840iRT.LJ.getClass();
        C1246360iQh c1246360iQhLIZ = C1246840iRT.LIZ(i);
        if (c1246360iQhLIZ != null && "around".equals(c1246360iQhLIZ.LJIIIIZZ)) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        Pair<Boolean, Object> pairLIZ = C1247190iS2.LIZ(null, obj, objArr, i, str3, extraInfo.isReflection(), i2, str, str2);
        return new Result(((Boolean) pairLIZ.first).booleanValue(), pairLIZ.second);
    }

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
        int i2 = i;
        C1246840iRT.LJ.getClass();
        switch (i2) {
            case 100101:
                i2 = 100106;
                break;
            case 100201:
                i2 = 100205;
                break;
            case 100401:
                i2 = 100404;
                break;
            case 100403:
                i2 = 100405;
                break;
        }
        C1247190iS2.LIZ(obj2, obj, objArr, i2, "", extraInfo.isReflection(), 3, str, str2);
    }
}
