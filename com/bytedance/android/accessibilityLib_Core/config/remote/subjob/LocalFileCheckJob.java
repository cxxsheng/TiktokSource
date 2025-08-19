package com.bytedance.android.accessibilityLib_Core.config.remote.subjob;

import X.C2318761Fip;
import X.C2318771Fiq;
import X.C563620Lwr;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS92S1200000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class LocalFileCheckJob {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 6));
    public final String LIZIZ = "r_accessibility.txt_identify";
    public final String LIZJ = "r_accessibility.txt_path";

    public final void LIZ(String str, Function1<? super List<String>, Unit> callback) {
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalFileIfValid url = ");
            sb.append(str);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            if (str != null && str.length() != 0) {
                String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(str, "/", (String) null, 2, (Object) null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("keyIdentifyValue = ");
                sb2.append(strSubstringAfterLast$default);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                String string = ((Keva) this.LIZ.getValue()).getString(this.LIZIZ, "");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("localIdentify = ");
                sb3.append(string);
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
                if (Intrinsics.areEqual(string, strSubstringAfterLast$default)) {
                    AccessibilityCommonToolExtKt.LJ("localIdentify == keyIdentifyValue");
                    String string2 = ((Keva) this.LIZ.getValue()).getString(this.LIZJ, "");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("localFilePath = ");
                    sb4.append(string2);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb4));
                    if (string2 != null && string2.length() != 0) {
                        File file = new File(string2);
                        if (file.exists()) {
                            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
                            if (inputStreamReader instanceof BufferedReader) {
                                bufferedReader = (BufferedReader) inputStreamReader;
                            } else {
                                bufferedReader = new BufferedReader(inputStreamReader, 8192);
                            }
                            List<String> lines = TextStreamsKt.readLines(bufferedReader);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("rTxtLines.size = ");
                            sb5.append(lines.size());
                            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb5));
                            callback.invoke(lines);
                            return;
                        }
                    }
                }
                AccessibilityCommonToolExtKt.LJ("local not exist, need download and unzip");
                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C563620Lwr.LIZ(), null), "r_accessibility");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                String absolutePath = file2.getAbsolutePath();
                Intrinsics.checkNotNull(absolutePath);
                C2318761Fip.LIZ(new C2318771Fiq(str, absolutePath), new ALambdaS92S1200000_10((Function1) callback, (Function1<? super List<String>, Unit>) this, (LocalFileCheckJob) strSubstringAfterLast$default, (String) 1));
                return;
            }
            callback.invoke(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.con1.rem.sub3.loc63", "glocfiifval", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Try exception occur ");
            sb6.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("getLocalFileIfValid error = ");
            sb7.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb7));
            callback.invoke(null);
        }
    }
}
