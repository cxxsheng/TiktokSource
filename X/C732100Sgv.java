package X;

import com.bytedance.creationkit.jni.NPVideoSlotInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732100Sgv {
    public final Function1<NPVideoSlotInfo, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C732100Sgv(Function1<? super NPVideoSlotInfo, Unit> onVoiceVolumeChanged) {
        Intrinsics.checkNotNullParameter(onVoiceVolumeChanged, "onVoiceVolumeChanged");
        this.LIZ = onVoiceVolumeChanged;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: Exception -> 0x0208, TryCatch #0 {Exception -> 0x0208, blocks: (B:4:0x0016, B:6:0x001c, B:7:0x0020, B:9:0x0026, B:11:0x0037, B:14:0x003e, B:15:0x0042, B:17:0x0048, B:19:0x0058, B:20:0x0060, B:27:0x0070, B:28:0x0079, B:30:0x007f, B:32:0x0090, B:34:0x00a6, B:35:0x00aa, B:36:0x00af, B:38:0x00b5, B:39:0x00ca, B:41:0x00d0, B:43:0x00e8, B:48:0x00f3, B:49:0x00fb, B:51:0x0105, B:55:0x0116, B:56:0x011a, B:60:0x012d, B:61:0x0131, B:65:0x013e, B:66:0x0146, B:68:0x017a), top: B:103:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5 A[Catch: Exception -> 0x0208, TryCatch #0 {Exception -> 0x0208, blocks: (B:4:0x0016, B:6:0x001c, B:7:0x0020, B:9:0x0026, B:11:0x0037, B:14:0x003e, B:15:0x0042, B:17:0x0048, B:19:0x0058, B:20:0x0060, B:27:0x0070, B:28:0x0079, B:30:0x007f, B:32:0x0090, B:34:0x00a6, B:35:0x00aa, B:36:0x00af, B:38:0x00b5, B:39:0x00ca, B:41:0x00d0, B:43:0x00e8, B:48:0x00f3, B:49:0x00fb, B:51:0x0105, B:55:0x0116, B:56:0x011a, B:60:0x012d, B:61:0x0131, B:65:0x013e, B:66:0x0146, B:68:0x017a), top: B:103:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC741680SwN r17, java.util.ArrayList<com.bytedance.creationkit.jni.TrackChangeInfo> r18) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C732100Sgv.LIZ(X.0SwN, java.util.ArrayList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r8, com.bytedance.creationkit.jni.NPVideoSlotInfo r9, com.bytedance.creationkit.jni.NPVideoSlotInfo r10) {
        /*
            r7 = 0
            if (r10 != 0) goto L4
            return r7
        L4:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r8.LJIIJ()
            java.util.List r0 = r0.LLJ()
            java.util.Iterator r2 = r0.iterator()
        L10:
            boolean r0 = r2.hasNext()
            r6 = 0
            if (r0 == 0) goto L96
            java.lang.Object r5 = r2.next()
            r1 = r5
            X.0Sgu r1 = (X.InterfaceC732090Sgu) r1
            java.lang.String r0 = r1.LJJIJIIJI()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L10
            java.lang.String r1 = r1.LJJIJIIJI()
            if (r9 == 0) goto L94
            java.lang.String r0 = r9.getSlotID()
        L32:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L10
        L38:
            X.0Sgu r5 = (X.InterfaceC732090Sgu) r5
            if (r5 == 0) goto L84
            if (r9 == 0) goto L56
            long r3 = r9.getResStartTime()
            long r1 = r10.getResStartTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L56
            long r3 = r9.getResEndTime()
            long r1 = r10.getResEndTime()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L8f
        L56:
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditorRuntime r0 = r8.LIZLLL()
            r0.LJJZZI()
            if (r9 != 0) goto L8f
            r0 = r6
        L60:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L84
            if (r9 == 0) goto L6c
            java.lang.String r6 = r9.getPath()
        L6c:
            java.lang.String r0 = r10.getPath()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L84
            java.lang.String r1 = r10.getPath()
            java.lang.String r0 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.tools.biz.render.RenderBuz r0 = com.ss.android.ugc.aweme.tools.biz.render.RenderBuz.GENERIC_TEMPLATE
            r5.LJJI(r1, r0)
        L84:
            float r1 = r10.getVolume()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8e
            r7 = 1
        L8e:
            return r7
        L8f:
            java.lang.String r0 = r9.getPath()
            goto L60
        L94:
            r0 = r6
            goto L32
        L96:
            r5 = r6
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C732100Sgv.LIZIZ(com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime, com.bytedance.creationkit.jni.NPVideoSlotInfo, com.bytedance.creationkit.jni.NPVideoSlotInfo):boolean");
    }
}
