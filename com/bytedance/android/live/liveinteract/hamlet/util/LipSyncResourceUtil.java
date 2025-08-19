package com.bytedance.android.live.liveinteract.hamlet.util;

import X.C1637570sbg;
import X.C2315281FdD;
import X.C945080aal;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.hamlet.util.LipSyncResourceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LipSyncResourceUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        ALogger.i("HamletAvatar", "prepareResource");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0PN2
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C1621630sBy.LJI(), null), "hamlet_avatar"), "lip_sync_config");
                    Context contextLJI = C1621630sBy.LJI();
                    Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                    LipSyncResourceUtil.LIZ(contextLJI, file, "lip_sync_config");
                    C647790PMg.LIZ.LIZ("extra_lip_sync_config_result", 1, 0, "", null);
                    it.onNext(Boolean.TRUE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.ham.uti.LipSyncResourceUtil$prepareResource$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    String stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    C647790PMg.LIZ.LIZ("extra_lip_sync_config_result", 1, -1, stackTraceString, null);
                    it.onNext(Boolean.FALSE);
                }
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(60), 81), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(61), 81)), compositeDisposable);
    }

    public static void LIZIZ(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        Throwable th = null;
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return;
                }
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.liv1.ham.uti.lip", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th;
            }
        }
    }

    public static void LIZ(Context context, File file, String str) throws IOException {
        String str2;
        String strLJFF;
        String[] list = context.getAssets().list(str);
        if (list == null) {
            return;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        for (String str3 : list) {
            if (str.length() == 0) {
                str2 = str3;
            } else {
                str2 = str + '/' + str3;
            }
            String[] list2 = context.getAssets().list(str2);
            if (list2 != null && list2.length != 0) {
                File file2 = new File(file, str3);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                Intrinsics.checkNotNull(str2);
                LIZ(context, file2, str2);
            } else {
                InputStream inputStreamOpen = context.getAssets().open(str2);
                Throwable th = null;
                try {
                    Intrinsics.checkNotNull(str3);
                    int length = str3.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            if (str3.charAt(i) == '_') {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    String strSubstring = str3.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = str3.substring(i + 1, str3.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    File file3 = new File(file, strSubstring);
                    if (file3.exists()) {
                        String absolutePath = file3.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        strLJFF = C2315281FdD.LJFF(absolutePath);
                    } else {
                        strLJFF = null;
                    }
                    if (!file3.exists() || strLJFF == null || !Intrinsics.areEqual(strSubstring2, strLJFF)) {
                        if (file3.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                        }
                        file3.createNewFile();
                        Intrinsics.checkNotNull(inputStreamOpen);
                        LIZIZ(file3, inputStreamOpen);
                    }
                    CloseableKt.closeFinally(inputStreamOpen, null);
                } finally {
                }
            }
        }
    }
}
