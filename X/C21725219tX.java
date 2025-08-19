package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21725219tX {
    public static void LIZ(ClipboardManager clipboardManager) {
        if (HeliosOptimize.shouldSkip(101800, clipboardManager)) {
            clipboardManager.clearPrimaryClip();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101800, clipboardManager, objArr)) {
            clipboardManager.clearPrimaryClip();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(517552297);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101800, "android/content/ClipboardManager", "clearPrimaryClip", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.clearPrimaryClip();
    }

    public static ClipboardManager LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return (ClipboardManager) context.getSystemService("clipboard");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.cli14", "gcli2man", "java/lang/Throwable", ProfileManager.VERSION);
            C462740HyX.LIZLLL(6, "ClipboardUtils", "Can't create handler inside thread that has not called Looper.prepare() ", th);
            if (Looper.myLooper() != null) {
                return null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            return (ClipboardManager) context.getSystemService("clipboard");
        }
    }

    public static Pair<Boolean, ClipData> LIZJ(Context context) {
        C21726319ti.LIZ(context);
        C0IPD.LIZ(context).getClass();
        if (C0IPD.LIZ != null && !TextUtils.isEmpty("KEY_LAST_CLIPBOARD_TIME_STAMP")) {
            SharedPreferences.Editor editorEdit = C0IPD.LIZ.edit();
            editorEdit.putLong("KEY_LAST_CLIPBOARD_TIME_STAMP", -1L);
            editorEdit.apply();
        }
        return new Pair<>(Boolean.TRUE, null);
    }

    public static void LIZLLL(ClipboardManager clipboardManager, ClipData clipData) {
        boolean z;
        if (clipboardManager != null) {
            InterfaceC21728819u7 interfaceC21728819u7 = (InterfaceC21728819u7) C455620Hn3.LIZ(InterfaceC21728819u7.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPrimaryClip, compliance == null? ");
            if (interfaceC21728819u7 == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C462740HyX.LIZ("ClipboardUtils", StringBuilderCache.release(sb));
            if (interfaceC21728819u7 != null) {
                interfaceC21728819u7.setPrimaryClip(clipboardManager, clipData);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipData);
            }
        }
    }
}
