package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVK extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "CampaignSaveImageMethod";
    public String b = "";
    public final String c = "campaign.saveImage";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.c;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            C20710515uG.LIZ(this.c);
            String strOptString = XCollectionsKt.optString(params, "base64", "");
            this.b = XCollectionsKt.optString(params, "format", "jpg");
            byte[] bArrDecode = Base64.decode(strOptString, 0);
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (strOptString.length() == 0 || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("status_code", 0);
                onFailure(callback, -3, "param is error", linkedHashMap);
                objCreateFailure = Unit.INSTANCE;
            } else {
                if (!Intrinsics.areEqual(this.b, "jpg") && !Intrinsics.areEqual(this.b, "png")) {
                    this.b = "jpg";
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                UGPermissionsCert.LIZ.getClass();
                UGFileUtilsKt.doWithStoragePermission(currentActivity, UGPermissionsCert.LJIIIIZZ, new OnPermissionResult() { // from class: X.0L6H
                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onFailed() {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "需要授权相册才能保存图片哦～").show();
                        XBridgeMethod.Callback callback2 = callback;
                        if (callback2 != null) {
                            C0KVK c0kvk = this.LIZ;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            linkedHashMap2.put("status_code", -1);
                            c0kvk.onFailure(callback2, 0, "no permission", linkedHashMap2);
                        }
                        CampaignLogger.INSTANCE.w(this.LIZ.a, "save bitmap to local fail, no permission");
                    }

                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onSuccess() {
                        String str = "jpg";
                        try {
                            String str2 = this.LIZ.b;
                            if (Intrinsics.areEqual(str2, "png") || Intrinsics.areEqual(str2, "jpg")) {
                                str = this.LIZ.b;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("/IMG_");
                            sb.append(DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())));
                            sb.append('.');
                            sb.append(str);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(UGFileUtilsKt.getStorageDir("/share", true));
                            sb2.append(strRelease);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start save bitmap to local, time is ");
                            sb3.append(System.currentTimeMillis());
                            campaignLogger.e("saveBitmapToLocal", StringBuilderCache.release(sb3));
                            Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                            UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
                            UGFileUtilsKt.saveBitmap(bitmap, strRelease2, uGPermissionsCert.getProviderQrcodeCert());
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("save bitmap to local success, time is ");
                            sb4.append(System.currentTimeMillis());
                            campaignLogger.e("saveBitmapToLocal", StringBuilderCache.release(sb4));
                            File file = new File(strRelease2);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true));
                            sb5.append('/');
                            sb5.append(file.getName());
                            String strRelease3 = StringBuilderCache.release(sb5);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("start copy file to local, time is ");
                            sb6.append(System.currentTimeMillis());
                            campaignLogger.e("saveBitmapToLocal", StringBuilderCache.release(sb6));
                            boolean zCopyFile = UGFileUtilsKt.copyFile(strRelease2, strRelease3, uGPermissionsCert.getProviderQrcodeCert());
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("copy file to local success, time is ");
                            sb7.append(System.currentTimeMillis());
                            campaignLogger.e("saveBitmapToLocal", StringBuilderCache.release(sb7));
                            if (zCopyFile) {
                                ShareServiceImpl.LIZIZ().forceIgnoreCheckAfterImgSave(UGFileUtilsKt.convertToAbsPath(strRelease3, false, uGPermissionsCert.getProviderQrcodeCert()));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            String str3 = this.LIZ.a;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("save bitmap to local, isSaveSuccess: ");
                            sb8.append(zCopyFile);
                            campaignLogger.i(str3, StringBuilderCache.release(sb8));
                            if (zCopyFile) {
                                XBridgeMethod.Callback callback2 = callback;
                                if (callback2 != null) {
                                    C0KVK c0kvk = this.LIZ;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put("status_code", 1);
                                    XCoreBridgeMethod.onSuccess$default(c0kvk, callback2, linkedHashMap2, null, 4, null);
                                    return;
                                }
                                return;
                            }
                            XBridgeMethod.Callback callback3 = callback;
                            if (callback3 != null) {
                                C0KVK c0kvk2 = this.LIZ;
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                linkedHashMap3.put("status_code", 0);
                                c0kvk2.onFailure(callback3, 0, "saveImage fail", linkedHashMap3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.CampaignSaveImageMethod$handle$1$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            XBridgeMethod.Callback callback4 = callback;
                            if (callback4 != null) {
                                C0KVK c0kvk3 = this.LIZ;
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                linkedHashMap4.put("status_code", 0);
                                c0kvk3.onFailure(callback4, 0, "saveImage fail", linkedHashMap4);
                            }
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            String str4 = this.LIZ.a;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("save bitmap to local error, exception: ");
                            sb9.append(e);
                            campaignLogger2.e(str4, StringBuilderCache.release(sb9));
                        }
                    }
                });
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam27", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception when call handle ");
            sb.append(callback);
            String strRelease = StringBuilderCache.release(sb);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("status_code", 0);
            onFailure(callback, 0, strRelease, linkedHashMap2);
        }
    }
}
