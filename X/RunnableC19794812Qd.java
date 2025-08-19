package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.cache.SCApkInfo;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19794812Qd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ InterfaceC19796612Qv b;

    public RunnableC19794812Qd(String str, C19795012Qf c19795012Qf) {
        this.a = str;
        this.b = c19795012Qf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (StringExtKt.isNotNullOrEmpty(this.a)) {
            File file = new File(C19794712Qc.LIZ(), this.a);
            String str = this.a;
            InterfaceC19796612Qv interfaceC19796612Qv = this.b;
            if (file.exists()) {
                C0HPZ.LIZIZ(file);
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearApkCache, version:");
                sb.append(str);
                sb.append(", path: ");
                sb.append(file.getAbsolutePath());
                LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
                if (interfaceC19796612Qv != null) {
                    interfaceC19796612Qv.LIZ(CollectionsKt__CollectionsJVMKt.listOf(file.getAbsolutePath()));
                    return;
                }
                return;
            }
            return;
        }
        File file2 = new File(C19794712Qc.LIZ());
        InterfaceC19796612Qv interfaceC19796612Qv2 = this.b;
        SCApkInfo sCApkInfo = (SCApkInfo) C19800512Si.LIZJ(SCApkInfo.class, C12QW.LIZJ("sc_apk_info"));
        if (sCApkInfo == null) {
            LogUtil.LIZIZ("HamletCacheManager", "clearApkCache: curApkInfo is null");
            if (interfaceC19796612Qv2 != null) {
                interfaceC19796612Qv2.LIZ(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        String apkVersion = sCApkInfo.getApkVersion();
        if (apkVersion != null && apkVersion.length() != 0) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    if (!Intrinsics.areEqual(file3.getName(), apkVersion)) {
                        C0HPZ.LIZIZ(file3);
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("clearApkCache: ");
                        sb2.append(file3.getAbsolutePath());
                        LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb2));
                        String absolutePath = file3.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    }
                }
            }
            if (interfaceC19796612Qv2 == null) {
                return;
            }
            interfaceC19796612Qv2.LIZ(arrayList);
            return;
        }
        LogUtil.LIZIZ("HamletCacheManager", "clearApkCache: curApkInfo.apkVersion is empty");
        if (interfaceC19796612Qv2 != null) {
            interfaceC19796612Qv2.LIZ(CollectionsKt__CollectionsKt.emptyList());
        }
    }
}
