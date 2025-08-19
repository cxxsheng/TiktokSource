package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import com.ss.ugc.aweme.creative.VideoModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TXE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXE {
    public static final boolean LJ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        int iLJJIJIL = awemeDraft.LJJIJIL();
        if (iLJJIJIL != 0 && iLJJIJIL != 7 && iLJJIJIL != 16 && iLJJIJIL != 1022 && iLJJIJIL != 1023) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        int iLJJIJIL = awemeDraft.LJJIJIL();
        if (iLJJIJIL != 10 && iLJJIJIL != 17 && iLJJIJIL != 21 && iLJJIJIL != 1025 && iLJJIJIL != 1035) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(AwemeDraft awemeDraft) {
        int iLJJIJIL;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        VideoModel video = awemeDraft.LJJIJ().getVideo();
        if ((video == null || !video.isDynamicRecorder()) && (iLJJIJIL = awemeDraft.LJJIJIL()) != 20 && iLJJIJIL != 1024 && iLJJIJIL != 1033 && iLJJIJIL != 1026 && iLJJIJIL != 1027) {
            switch (iLJJIJIL) {
                case 12:
                case 13:
                case 14:
                    return true;
                default:
                    return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r8, java.lang.String r9) throws org.json.JSONException {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "fil1stiid"
            java.lang.String r3 = "c.s.a.u.aw.t.dra.dra2.nl.dra33"
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "stickerId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r8.getType()
            java.lang.String r7 = ""
            r0 = 1
            if (r1 == r0) goto L36
            r0 = 12
            if (r1 == r0) goto L34
            r0 = 14
            if (r1 == r0) goto L31
            r0 = 8
            if (r1 == r0) goto L2e
            r0 = 9
            if (r1 != r0) goto L34
            java.lang.String r2 = "hashtag_sticker_id"
            goto L38
        L2e:
            java.lang.String r2 = "mention_sticker_id"
            goto L38
        L31:
            java.lang.String r2 = "groot_sticker_id"
            goto L38
        L34:
            r2 = r7
            goto L38
        L36:
            java.lang.String r2 = "poi_sticker_id"
        L38:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = r8.getAttr()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L41
            r7 = r0
        L41:
            r1.<init>(r7)     // Catch: java.lang.Exception -> L49
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r2)     // Catch: java.lang.Exception -> L49
            goto L4e
        L49:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            r1 = 0
        L4e:
            int r0 = r2.length()
            if (r0 <= 0) goto L7f
            int r0 = r9.length()
            if (r0 <= 0) goto L7f
            if (r1 == 0) goto L62
            int r0 = r1.length()
            if (r0 != 0) goto L7f
        L62:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
            java.lang.String r0 = r8.getAttr()     // Catch: java.lang.Exception -> L6c
            r1.<init>(r0)     // Catch: java.lang.Exception -> L6c
            goto L75
        L6c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L75:
            r1.put(r2, r9)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            r8.setAttr(r0)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TXE.LIZIZ(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, java.lang.String):void");
    }

    public static final String LIZJ(String draftDir, String relativePath) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (StringsKt__StringsJVMKt.startsWith$default(relativePath, C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null), false, 2, null)) {
            return relativePath;
        }
        if (draftDir.length() > 0 && relativePath.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FileExtKt.LIZ(draftDir));
            sb.append(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(relativePath, (CharSequence) "."), (CharSequence) "/"), (CharSequence) FileExtKt.LIZ(draftDir)));
            return StringBuilderCache.release(sb);
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final String LIZLLL(String draftDir, String absolutePath) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        if (StringsKt__StringsJVMKt.startsWith$default(absolutePath, "./", false, 2, null)) {
            return absolutePath;
        }
        if (draftDir.length() > 0 && absolutePath.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("./");
            sb.append(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(absolutePath, (CharSequence) FileExtKt.LIZ(draftDir)), (CharSequence) "."), (CharSequence) "/"));
            return StringBuilderCache.release(sb);
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
