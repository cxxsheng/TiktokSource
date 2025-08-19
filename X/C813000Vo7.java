package X;

import android.database.ContentObserver;
import android.net.Uri;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vo7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813000Vo7 extends ContentObserver {
    public final Map<String, Pair<String, Function2<InitTask, InterfaceC812750Vni, Unit>>> LIZ;
    public AsyncContext _async_context;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(uri, z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C813000Vo7(TransmitHandler transmitHandler) {
        super(transmitHandler);
        this.LIZ = new LinkedHashMap();
    }

    public final void LIZ(Uri uri, boolean z) throws NumberFormatException {
        String queryParameter;
        String queryParameter2;
        super.onChange(z, uri);
        if (!z && uri != null && Intrinsics.areEqual(uri.getPath(), "/load_result") && (queryParameter = uri.getQueryParameter("id")) != null && (queryParameter2 = uri.getQueryParameter("result")) != null) {
            int i = Integer.parseInt(queryParameter2);
            InterfaceC812900Vnx.LIZ.getClass();
            Object obj = (InterfaceC812900Vnx) ((LinkedHashMap) C812890Vnw.LIZIZ).get(Integer.valueOf(i));
            if (!(obj instanceof InterfaceC812750Vni) || obj == null) {
                obj = C812840Vnr.LIZIZ;
            }
            Pair pair = (Pair) ((LinkedHashMap) this.LIZ).get(queryParameter);
            if (pair != null) {
                Function2 function2 = (Function2) pair.getSecond();
                C812990Vo6 c812990Vo6 = InitTask.Companion;
                Object first = pair.getFirst();
                c812990Vo6.getClass();
                InitTask initTask = InitTask.statusMap.get(first);
                if (initTask == null) {
                    Intrinsics.throwNpe();
                }
                function2.invoke(initTask, obj);
            }
            this.LIZ.remove(queryParameter);
        }
    }
}
