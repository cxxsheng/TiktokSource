package X;

import android.content.Context;
import com.ss.android.ecom.pigeon.base.debug.IPigeonDebugDepend;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpDepend;
import com.ss.android.ecom.pigeon.depend.log.ILogDepend;
import com.ss.android.ecom.pigeon.depend.storage.IPigeonKVCacheDepend;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0ecn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1100100ecn extends CoroutineScope {
    IPigeonDebugDepend Ed1();

    IPigeonHttpDepend Hi1();

    IPigeonFrontierDepend dZ0();

    Context getAppContext();

    ILogDepend getLogDepend();

    boolean isForCMode();

    IPigeonKVCacheDepend r41();
}
