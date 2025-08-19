package X;

import O.O;
import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import java.io.File;

/* renamed from: X.0vOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745010vOy {
    public static void LIZ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            contentResolver.delete(uri, null, null);
            return;
        }
        Object[] objArr = {uri, null, null};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            contentResolver.delete(uri, null, null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1624338453);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Integer) resultPreInvoke.getReturnValue()).intValue();
        } else {
            contentResolver.delete(uri, null, null);
        }
    }

    public static File LIZIZ() {
        return new File(O.C(C1900090zR6.LJIILIIL().toString(), "/im/audio/download/"));
    }

    public static File LIZJ() {
        return new File(O.C(C1900090zR6.LJIILIIL().toString(), "/im/audio/download/", C0FQE.LIZ(), "/"));
    }

    public static String LJ(Message message) {
        StringBuilder sb = new StringBuilder(C1900090zR6.LJIILIIL().toString());
        sb.append("/im/audio/download/");
        sb.append(C0FQE.LIZ());
        sb.append("/");
        if (message != null) {
            sb.append(message.getConversationShortId());
        }
        return sb.toString();
    }

    public static String LIZLLL(AudioContent audioContent, String str) {
        if (audioContent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(audioContent.getMd5());
            sb.append(".m4a");
            return StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(".m4a");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(System.currentTimeMillis());
        sb3.append(".m4a");
        return StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00f5: MOVE (r9 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:67567861), block:B:65:0x00f5 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[Catch: IOException -> 0x00d9, TRY_ENTER, TryCatch #0 {IOException -> 0x00d9, blocks: (B:59:0x00d1, B:60:0x00d4, B:38:0x00a1, B:47:0x00b6, B:56:0x00cb), top: B:77:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6 A[Catch: IOException -> 0x00d9, TRY_ENTER, TryCatch #0 {IOException -> 0x00d9, blocks: (B:59:0x00d1, B:60:0x00d4, B:38:0x00a1, B:47:0x00b6, B:56:0x00cb), top: B:77:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb A[Catch: IOException -> 0x00d9, TRY_ENTER, TryCatch #0 {IOException -> 0x00d9, blocks: (B:59:0x00d1, B:60:0x00d4, B:38:0x00a1, B:47:0x00b6, B:56:0x00cb), top: B:77:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.im.core.model.Message r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745010vOy.LJFF(com.bytedance.im.core.model.Message, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
