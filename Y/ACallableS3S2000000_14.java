package Y;

import X.C0NFS;
import X.C5632021j;
import X.C595590NHm;
import X.C595630NHq;
import X.InterfaceC587860Mur;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.gecko.DefaultGeckoDataLoader;
import com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes7.dex */
public class ACallableS3S2000000_14 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S2000000_14 aCallableS3S2000000_14) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NFS c0nfs = C0NFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridDataEngine#asyncUpdateConfigToKeva(), load start, url = ");
        sb.append(aCallableS3S2000000_14.s0);
        ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb));
        DefaultGeckoDataLoader defaultGeckoDataLoader = new DefaultGeckoDataLoader();
        final String str = aCallableS3S2000000_14.s0;
        final String str2 = aCallableS3S2000000_14.s1;
        defaultGeckoDataLoader.LIZ(str, true, null, new InterfaceC587860Mur() { // from class: X.0Mum
            @Override // X.InterfaceC587860Mur
            public final void LIZ(boolean z, String str3, ResourceFrom resourceFrom, Long l, Map<String, Object> map) {
                String strName;
                Object objCreateFailure;
                Lazy lazy2 = ECMallLogUtil.LIZ;
                C0NFS c0nfs2 = C0NFS.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECHybridDataEngine#asyncUpdateConfigToKeva(), load end, url = ");
                sb2.append(str);
                sb2.append(", isSuccess = ");
                sb2.append(z);
                sb2.append(", from = ");
                sb2.append(resourceFrom);
                sb2.append(", version = ");
                sb2.append(l);
                ECMallLogUtil.LIZ(c0nfs2, StringBuilderCache.release(sb2));
                if (z) {
                    Intrinsics.checkNotNull(str3);
                    if (str3.length() > 0) {
                        Object obj = null;
                        if (resourceFrom != null) {
                            strName = resourceFrom.name();
                        } else {
                            strName = null;
                        }
                        if (StringsKt__StringsJVMKt.equals(String.valueOf(strName), "gecko", true)) {
                            try {
                                objCreateFailure = (ECHybridConfigDTO) new Gson().fromJson(str3, ECHybridConfigDTO.class);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.ECHybridDataEngine$Companion$asyncUpdateConfigToKeva$observable$1$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj = objCreateFailure;
                            }
                            ECHybridConfigDTO eCHybridConfigDTO = (ECHybridConfigDTO) obj;
                            if (eCHybridConfigDTO != null) {
                                String str4 = str2;
                                String str5 = str;
                                Lazy lazy3 = ECMallLogUtil.LIZ;
                                C0NFS c0nfs3 = C0NFS.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ECHybridDataEngine#asyncUpdateConfigToKeva(), check load result, minSupportAppVersion = ");
                                sb3.append(eCHybridConfigDTO.getMinSupportAppVersion());
                                sb3.append(", currentAppVersion = ");
                                sb3.append(str4);
                                ECMallLogUtil.LIZ(c0nfs3, StringBuilderCache.release(sb3));
                                String minSupportAppVersion = eCHybridConfigDTO.getMinSupportAppVersion();
                                if (minSupportAppVersion != null && C02AD.LIZ(str4, minSupportAppVersion) >= 0) {
                                    KevaGeckoDataLoader.a.getClass();
                                    KevaGeckoDataLoader.LIZLLL(str5, str3, resourceFrom, l, eCHybridConfigDTO);
                                }
                            }
                        }
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS3S2000000_14 aCallableS3S2000000_14) {
        return C595630NHq.LIZ.put(aCallableS3S2000000_14.s1, new C595590NHm(AnnieXWebModelBuilder.LIZIZ(new AnnieXWebModelBuilder(null, "webcast", null, 5, null), C5632021j.LIZ(aCallableS3S2000000_14.s0), null, 120), System.currentTimeMillis()));
    }

    public ACallableS3S2000000_14(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
