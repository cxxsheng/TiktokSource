package X;

import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.14so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20446714so implements Runnable {
    public static final RunnableC20446714so a = new RunnableC20446714so();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            IMLog2.LJIIJ(IMModuleTag.BIZ_DB, "DbSchemaChecker checkAndRepair start", null);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setLastCheckAndFixDbSchemaTimestamp(System.currentTimeMillis());
            Iterator it = CollectionsKt__CollectionsJVMKt.listOf(new AbstractC20446614sn() { // from class: X.14ss
                @Override // X.AbstractC20446614sn
                public final void LIZJ() {
                }

                @Override // X.AbstractC20446614sn
                public final InterfaceC20446414sl LIZIZ() {
                    InterfaceC20447914t0 interfaceC20447914t0LJFF = DBHelper.LJFF();
                    if (interfaceC20447914t0LJFF != null) {
                        return ((C20444814sV) interfaceC20447914t0LJFF).LIZ();
                    }
                    return null;
                }
            }).iterator();
            while (it.hasNext()) {
                C20446514sm.LIZ((AbstractC20446614sn) it.next());
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
