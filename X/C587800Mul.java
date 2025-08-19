package X;

import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Mul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587800Mul implements InterfaceC587860Mur {
    public final /* synthetic */ InterfaceC587780Muj LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;

    public C587800Mul(InterfaceC587780Muj interfaceC587780Muj, String str, String str2) {
        this.LIZ = interfaceC587780Muj;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }

    @Override // X.InterfaceC587860Mur
    public final void LIZ(boolean z, final String str, final ResourceFrom resourceFrom, final Long l, Map<String, Object> map) {
        Object objCreateFailure;
        String strName;
        String strName2 = null;
        if (!z) {
            InterfaceC587780Muj interfaceC587780Muj = this.LIZ;
            Throwable th = new Throwable(str);
            if (resourceFrom != null) {
                strName2 = resourceFrom.name();
            }
            interfaceC587780Muj.LIZJ(l, strName2, th);
            return;
        }
        try {
            objCreateFailure = (ECHybridConfigDTO) new Gson().fromJson(str, ECHybridConfigDTO.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.hy.dat.ECHybridDataEngine$Companion$checkValidInner$2", "ores", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        final ECHybridConfigDTO eCHybridConfigDTO = (ECHybridConfigDTO) objCreateFailure;
        if (eCHybridConfigDTO != null) {
            InterfaceC587780Muj interfaceC587780Muj2 = this.LIZ;
            String str2 = this.LIZIZ;
            final String str3 = this.LIZJ;
            String minSupportAppVersion = eCHybridConfigDTO.getMinSupportAppVersion();
            if (minSupportAppVersion == null) {
                Throwable th3 = new Throwable("illegal gecko data");
                if (resourceFrom != null) {
                    strName2 = resourceFrom.name();
                }
                interfaceC587780Muj2.LIZJ(l, strName2, th3);
                return;
            }
            if (C02AD.LIZ(str2, minSupportAppVersion) >= 0) {
                if (resourceFrom != null) {
                    strName = resourceFrom.name();
                } else {
                    strName = null;
                }
                interfaceC587780Muj2.LIZIZ(strName, l, eCHybridConfigDTO, map);
                Lazy<Boolean> lazy = ECHybridDataEngine.LJIJ;
                if (ECHybridDataEngine.Companion.LIZJ() && !ECHybridDataEngine.LJIJI.getValue().booleanValue()) {
                    if (map != null && Intrinsics.areEqual(map.get("is_from_keva"), Boolean.TRUE)) {
                        ECHybridDataEngine.Companion.LIZ(str3, str2);
                        return;
                    }
                    if (resourceFrom != null) {
                        strName2 = resourceFrom.name();
                    }
                    if (!StringsKt__StringsJVMKt.equals(String.valueOf(strName2), "gecko", true)) {
                        return;
                    }
                    Single.fromCallable(new Callable() { // from class: X.0Mun
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Lazy lazy2 = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZ(C0NFS.LIZIZ, "ECHybridDataEngine#checkValidInner(), write config to keva");
                            KevaGeckoDataLoader kevaGeckoDataLoader = KevaGeckoDataLoader.a;
                            String str4 = str3;
                            String str5 = str;
                            Intrinsics.checkNotNull(str5);
                            ECHybridConfigDTO eCHybridConfigDTO2 = eCHybridConfigDTO;
                            ResourceFrom resourceFrom2 = resourceFrom;
                            Long l2 = l;
                            kevaGeckoDataLoader.getClass();
                            KevaGeckoDataLoader.LIZLLL(str4, str5, resourceFrom2, l2, eCHybridConfigDTO2);
                            return Unit.INSTANCE;
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minVersion is: ");
            sb.append(minSupportAppVersion);
            sb.append(", appVersion is: ");
            sb.append(str2);
            Throwable th4 = new Throwable(StringBuilderCache.release(sb));
            if (resourceFrom != null) {
                strName2 = resourceFrom.name();
            }
            interfaceC587780Muj2.LIZJ(l, strName2, th4);
            return;
        }
        InterfaceC587780Muj interfaceC587780Muj3 = this.LIZ;
        Throwable th5 = new Throwable(str);
        if (resourceFrom != null) {
            strName2 = resourceFrom.name();
        }
        interfaceC587780Muj3.LIZJ(l, strName2, th5);
    }
}
