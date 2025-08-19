package com.bytedance.android.ec.core.cps;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.cps.CyberProtectionCollectorKt$getSignHash$2", f = "CyberProtectionCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CyberProtectionCollectorKt$getSignHash$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;

    public CyberProtectionCollectorKt$getSignHash$2(Continuation<? super CyberProtectionCollectorKt$getSignHash$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CyberProtectionCollectorKt$getSignHash$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strMd5Hex;
        Signature[] signatureArr;
        Signature signature;
        byte[] byteArray;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextLIZJ = CyberProtectionCollectorKt.LIZJ();
            byte[] byteArray2 = null;
            if (contextLIZJ == null) {
                return null;
            }
            PackageManager packageManager = contextLIZJ.getPackageManager();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, contextLIZJ.getPackageName(), 64);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures) != null && (signature = (Signature) ArraysKt___ArraysKt.firstOrNull(signatureArr)) != null && (byteArray = signature.toByteArray()) != null) {
                strMd5Hex = DigestUtils.md5Hex(byteArray);
                if (strMd5Hex == null || StringsKt__StringsKt.isBlank(strMd5Hex)) {
                }
                return strMd5Hex;
            }
            strMd5Hex = null;
            if (Build.VERSION.SDK_INT >= 28) {
                Signature[] apkContentsSigners = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, contextLIZJ.getPackageName(), 134217728).signingInfo.getApkContentsSigners();
                Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getApkContentsSigners(...)");
                Signature signature2 = (Signature) ArraysKt___ArraysKt.firstOrNull(apkContentsSigners);
                if (signature2 != null) {
                    byteArray2 = signature2.toByteArray();
                }
                return DigestUtils.md5Hex(byteArray2);
            }
            return strMd5Hex;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
