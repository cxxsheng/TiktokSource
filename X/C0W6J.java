package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.serverpush.api.PushSettingsApiManager;
import java.util.concurrent.Callable;

/* renamed from: X.0W6J, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0W6J extends C0G80<BaseResponse> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C0W6I b;

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        final String str = (String) objArr[0];
        final int iIntValue = ((Integer) objArr[1]).intValue();
        C0W6I c0w6i = this.b;
        c0w6i.a = iIntValue;
        c0w6i.b = str;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0W6K
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0W6J c0w6j = this.c;
                if (c0w6j.b.c) {
                    if (c0w6j.a) {
                        return PushSettingsApiManager.LJIIIIZZ(iIntValue, str);
                    }
                    return PushSettingsApiManager.LJI(iIntValue, str);
                }
                return PushSettingsApiManager.LJII(str, iIntValue);
            }
        }, 0);
        return true;
    }

    public C0W6J(C0W6I c0w6i, boolean z) {
        this.b = c0w6i;
        this.a = z;
    }
}
