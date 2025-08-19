package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538220Kwz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, Intent intent, C538320Kx9 c538320Kx9, TimonMediaType timonMediaType) {
        Object obj;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        String strRelease;
        String str;
        String str2;
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (intent == null) {
                intent = new Intent();
            }
            if (intent.getAction() == null) {
                int i = C538210Kwy.LIZ[timonMediaType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            str2 = "android.provider.MediaStore.RECORD_SOUND";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str2 = "android.media.action.VIDEO_CAPTURE";
                    }
                } else {
                    str2 = "android.media.action.IMAGE_CAPTURE";
                }
                intent.setAction(str2);
            }
            if (!intent.hasExtra("output")) {
                String str3 = C538150Kws.LIZ;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.getDefault());
                Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
                Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance(Tim…one.getTimeZone(\"GMT+8\"))");
                String str4 = simpleDateFormat.format(calendar.getTime());
                Intrinsics.checkExpressionValueIsNotNull(str4, "format.format(date)");
                int i2 = C538200Kwx.LIZIZ[timonMediaType.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(fragmentActivity, Environment.DIRECTORY_ALARMS);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(fragmentActivity, Environment.DIRECTORY_MOVIES);
                    }
                } else {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(fragmentActivity, Environment.DIRECTORY_PICTURES);
                }
                int i3 = C538200Kwx.LIZJ[timonMediaType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AUDIO_");
                            sb.append(str4);
                            sb.append('_');
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("VIDEO_");
                        sb2.append(str4);
                        sb2.append('_');
                        strRelease = StringBuilderCache.release(sb2);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("JPEG_");
                    sb3.append(str4);
                    sb3.append('_');
                    strRelease = StringBuilderCache.release(sb3);
                }
                int i4 = C538200Kwx.LIZLLL[timonMediaType.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            str = ".mp3";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = ".mp4";
                    }
                } else {
                    str = ".jpg";
                }
                File fileCreateTempFile = File.createTempFile(strRelease, str, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(fragmentActivity.getPackageName());
                sb4.append(".timon.media.file.provider.authority");
                Uri uriForFile = FileProvider.getUriForFile(fragmentActivity, StringBuilderCache.release(sb4), fileCreateTempFile);
                Intrinsics.checkExpressionValueIsNotNull(uriForFile, "FileProvider.getUriForFi…EDIA_PROVIDER, imageFile)");
                intent.putExtra("output", uriForFile);
            }
            Bundle extras = intent.getExtras();
            if (extras != null && (obj = extras.get("output")) != null) {
                C538480KxP.LIZ(fragmentActivity, intent, new C538260Kx3((Uri) obj, c538320Kx9));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
        }
        c538320Kx9.LIZ(ResultCode.ArgumentError.getValue(), null, "context 不是一个 FragmentActivity");
    }
}
