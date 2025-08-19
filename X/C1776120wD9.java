package X;

import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.PermissionState;
import com.bytedance.ilasdk.jni.ReadAssetLatLngDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wD9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776120wD9 extends ReadAssetLatLngDelegate {
    public static Uri LIZ(Uri uri) {
        if (HeliosOptimize.shouldSkip(100048, MediaStore.class)) {
            return MediaStore.setRequireOriginal(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(100048, MediaStore.class, objArr)) {
            return MediaStore.setRequireOriginal(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/net/Uri;");
        extraInfo.setHashTokenValue(-1845054464);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100048, "android/provider/MediaStore", "setRequireOriginal", MediaStore.class, objArr, "android.net.Uri", extraInfo);
        return resultPreInvoke.isIntercept() ? (Uri) resultPreInvoke.getReturnValue() : MediaStore.setRequireOriginal(uri);
    }

    @Override // com.bytedance.ilasdk.jni.ReadAssetLatLngDelegate
    public final int UpdateLatLng(PermissionState permissionState, Asset asset) {
        Object objCreateFailure;
        C1775490wC8 c1775490wC8;
        String str;
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ILASDKImpl.LIZIZ.getClass();
            if (ContextCompat.checkSelfPermission(ILASDKImpl.LJI(), "android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                return 2;
            }
        }
        if (permissionState != PermissionState.Disable) {
            if (asset != null) {
                try {
                    if (asset.getMedia_type_() == AssetMediaType.kAssetTypeVideo) {
                        z = true;
                    }
                    String asset_id_ = asset.getAsset_id_();
                    Intrinsics.checkNotNullExpressionValue(asset_id_, "asset.asset_id_");
                    String source_ = asset.getSource_();
                    Intrinsics.checkNotNullExpressionValue(source_, "asset.source_");
                    Pair pairLIZIZ = LIZIZ(asset_id_, source_, z);
                    asset.setLatitude_(((Number) pairLIZIZ.getFirst()).floatValue());
                    asset.setLongitude_(((Number) pairLIZIZ.getSecond()).floatValue());
                    ILASDKImpl.LIZIZ.getClass();
                    c1775490wC8 = ILASDKImpl.LJIIJJI;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ila.in.AssetHelper", "UpdateLatLng", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    kotlin.Result.m1866constructorimpl(objCreateFailure);
                }
                if (c1775490wC8 != null) {
                    int iSwigValue = LogSeverity.kLogDebug.swigValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) asset.getAsset_id_());
                    sb.append(' ');
                    if (z) {
                        str = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str = "image";
                    }
                    sb.append(str);
                    sb.append(" lat = ");
                    sb.append(asset.getLatitude_());
                    sb.append(", long = ");
                    sb.append(asset.getLongitude_());
                    c1775490wC8.Log(iSwigValue, "ILA-[AssetHelper]", StringBuilderCache.release(sb));
                    if (Unit.INSTANCE != null) {
                        objCreateFailure = Unit.INSTANCE;
                        kotlin.Result.m1866constructorimpl(objCreateFailure);
                        return !kotlin.Result.m1873isSuccessimpl(objCreateFailure) ? 1 : 0;
                    }
                }
            }
            throw new IllegalArgumentException("asset is null");
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c3  */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(java.lang.String r21, java.lang.String r22, boolean r23) throws java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1776120wD9.LIZIZ(java.lang.String, java.lang.String, boolean):kotlin.Pair");
    }
}
