package X;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Kwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538160Kwt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C538250Kx2 c538250Kx2, TimonMedia.ExtraInfo extraInfo, C538320Kx9 c538320Kx9) {
        boolean z;
        List listEmptyList;
        String str;
        String strRelease;
        Uri uriFromFile;
        boolean zLIZIZ;
        String strSubstring;
        String strSubstring2;
        String str2;
        String str3;
        String str4 = c538250Kx2.LIZ;
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((str2 = c538250Kx2.LIZIZ) == null || str2.length() == 0)) {
            int i = C538180Kwv.LIZ[c538250Kx2.LJI.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str3 = "audio/mpeg";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str3 = "video/mp4";
                }
            } else {
                str3 = "image/jpeg";
            }
            c538250Kx2.LIZ = str3;
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str3);
            if (extensionFromMimeType == null) {
                extensionFromMimeType = C538170Kwu.LIZ(c538250Kx2.LJI);
            }
            String str5 = C538150Kws.LIZ;
            c538250Kx2.LIZIZ = C538150Kws.LJ(extensionFromMimeType);
        } else {
            String str6 = c538250Kx2.LIZ;
            if (str6 != null && str6.length() != 0) {
                String str7 = c538250Kx2.LIZIZ;
                if (str7 == null || str7.length() == 0) {
                    String extensionFromMimeType2 = MimeTypeMap.getSingleton().getExtensionFromMimeType(c538250Kx2.LIZ);
                    if (extensionFromMimeType2 == null) {
                        extensionFromMimeType2 = C538170Kwu.LIZ(c538250Kx2.LJI);
                    }
                    String str8 = C538150Kws.LIZ;
                    c538250Kx2.LIZIZ = C538150Kws.LJ(extensionFromMimeType2);
                }
            } else {
                String str9 = c538250Kx2.LIZIZ;
                if (str9 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str9, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.size() >= 2 && MimeTypeMap.getSingleton().hasExtension((String) CollectionsKt___CollectionsKt.last(listEmptyList)) && (str = (String) CollectionsKt___CollectionsKt.last(listEmptyList)) != null) {
                    c538250Kx2.LIZ = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
                }
                c538320Kx9.LIZ(ResultCode.ArgumentError.getValue(), null, "参数错误, 文件名缺少后缀,或未设置文件源bitmap、uri、inputStream、file、absolutePath");
            }
        }
        String str10 = c538250Kx2.LJFF;
        if (str10 != null && str10.length() != 0) {
            String str11 = c538250Kx2.LJFF;
            if (str11 != null && StringsKt__StringsJVMKt.startsWith$default(str11, "/", false, 2, null)) {
                String str12 = c538250Kx2.LJFF;
                if (str12 != null) {
                    strSubstring2 = str12.substring(1);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                } else {
                    strSubstring2 = null;
                }
                c538250Kx2.LJFF = strSubstring2;
            } else {
                String str13 = c538250Kx2.LJFF;
                if (str13 != null && StringsKt__StringsJVMKt.endsWith$default(str13, "/", false, 2, null)) {
                    String str14 = c538250Kx2.LJFF;
                    if (str14 != null) {
                        strSubstring = str14.substring(0, str14.length() - 1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = null;
                    }
                    c538250Kx2.LJFF = strSubstring;
                }
            }
        } else {
            int i2 = C538180Kwv.LIZJ[c538250Kx2.LJI.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    strRelease = Environment.DIRECTORY_MUSIC;
                    Intrinsics.checkExpressionValueIsNotNull(strRelease, "Environment.DIRECTORY_MUSIC");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Environment.DIRECTORY_DCIM);
                sb.append(File.separator);
                sb.append("Camera");
                strRelease = StringBuilderCache.release(sb);
            }
            c538250Kx2.LJFF = strRelease;
        }
        if ((c538250Kx2.LIZJ != null || c538250Kx2.LIZLLL != null || c538250Kx2.LJ != null) && c538250Kx2.LIZIZ != null && c538250Kx2.LIZ != null && c538250Kx2.LJFF != null) {
            try {
                Map<String, String> map = extraInfo.LJI;
                String str15 = c538250Kx2.LIZ;
                if (str15 == null) {
                    str15 = "";
                }
                map.put("mime_type", str15);
                extraInfo.LJI.put("media_type", String.valueOf(c538250Kx2.LJI.ordinal()));
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    int i4 = C538190Kww.LIZ[c538250Kx2.LJI.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                String str16 = C538150Kws.LIZ;
                                uriFromFile = C538150Kws.LIZ(context, c538250Kx2);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            String str17 = C538150Kws.LIZ;
                            uriFromFile = C538150Kws.LIZJ(context, c538250Kx2);
                        }
                    } else {
                        String str18 = C538150Kws.LIZ;
                        uriFromFile = C538150Kws.LIZIZ(context, c538250Kx2);
                    }
                } else {
                    String str19 = C538150Kws.LIZ;
                    uriFromFile = Uri.fromFile(new File(C538150Kws.LIZLLL(c538250Kx2)));
                }
                if (uriFromFile == null) {
                    if (((Boolean) TimonMediaManager.LIZIZ.getValue()).booleanValue() && extraInfo.LJII) {
                        extraInfo.LJII = false;
                        TimonMediaInternal.LIZIZ.insertAlbumFallback$permission_keeper_storage_release((Activity) context, c538250Kx2, extraInfo, c538320Kx9);
                        return;
                    } else {
                        c538320Kx9.LIZ(ResultCode.CreateSaveUriError.getValue(), null, "创建保存的uri失败");
                        return;
                    }
                }
                if (c538250Kx2.LIZJ != null) {
                    extraInfo.LJI.put("input_source", ProfileManager.VERSION);
                    zLIZIZ = C537650Kw4.LIZ(context, c538250Kx2, uriFromFile);
                } else if (c538250Kx2.LIZLLL != null) {
                    extraInfo.LJI.put("input_source", "4");
                    zLIZIZ = C537650Kw4.LIZIZ(context, c538250Kx2, uriFromFile);
                } else if (c538250Kx2.LJ != null) {
                    extraInfo.LJI.put("input_source", "5");
                    if (c538250Kx2.LJ != null) {
                        String str20 = c538250Kx2.LJ;
                        if (str20 == null) {
                            Intrinsics.throwNpe();
                        }
                        c538250Kx2.LIZLLL = new File(str20);
                        zLIZIZ = C537650Kw4.LIZIZ(context, c538250Kx2, uriFromFile);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                if (zLIZIZ) {
                    if (i3 < 29) {
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriFromFile));
                    } else {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("is_pending", (Integer) 0);
                        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(context.getContentResolver(), uriFromFile, contentValues, null, null);
                    }
                    c538320Kx9.LIZ(ResultCode.RESULT_OK.getValue(), uriFromFile, null);
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.per.sto1.co.MediaSaveImpl", "saveOneMediaInner$permission_keeper_storage_release", "java/lang/Throwable", ProfileManager.VERSION);
                TimonMediaManager.LIZLLL.invoke(th, "TimonMedia saveOneMediaInner 运行出错", MapsKt__MapsJVMKt.mapOf(new Pair("model", c538250Kx2.toString())));
                c538320Kx9.LIZ(ResultCode.Unknown.getValue(), null, th.getMessage());
                return;
            }
        }
        c538320Kx9.LIZ(ResultCode.ArgumentError.getValue(), null, "参数错误, 文件名缺少后缀,或未设置文件源bitmap、uri、inputStream、file、absolutePath");
    }
}
