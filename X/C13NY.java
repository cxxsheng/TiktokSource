package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;

/* renamed from: X.13NY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NY implements VideoUrlHook {
    public static final C13NY a = new C13NY();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "SingleBitRateUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        if (PlayerSettingCenter.getEnableVideoUrlHookOpt().booleanValue() && PlayerSettingCenter.isEnableSingleBitrateHookOpt().booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a A[Catch: all -> 0x005f, TryCatch #0 {all -> 0x005f, blocks: (B:30:0x005a, B:12:0x0017, B:14:0x001d, B:16:0x0023, B:18:0x002c, B:20:0x0032, B:22:0x0038, B:24:0x0044, B:27:0x004f), top: B:39:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0017 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.playerkit.videoview.urlselector.Output process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook.Chain r10) {
        /*
            r9 = this;
            r8 = 0
            if (r10 == 0) goto L14
            com.ss.android.ugc.playerkit.videoview.urlselector.Input r7 = r10.input()
            if (r7 == 0) goto L15
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r6 = r7.getUrlModel()
        Ld:
            X.13NY r5 = X.C13NY.a
            r2 = 1
            r1 = 0
            if (r6 == 0) goto L58
            goto L17
        L14:
            r7 = r8
        L15:
            r6 = r8
            goto Ld
        L17:
            java.util.List r0 = r6.getBitRate()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L2c
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L5f
            if (r0 != r2) goto L2c
            java.util.List r0 = r6.getUrlList()     // Catch: java.lang.Throwable -> L5f
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r8 = X.C20042413Nj.LIZ(r9, r0, r6, r8, r7)     // Catch: java.lang.Throwable -> L5f
            return r8
        L2c:
            java.util.List r0 = r6.getBitRate()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L58
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L5f
            if (r0 != r2) goto L58
            java.util.List r0 = r6.getBitRate()     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L5f
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r1 = (com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate) r1     // Catch: java.lang.Throwable -> L5f
            if (r1 == 0) goto L4f
            java.util.List r0 = r1.urlList()     // Catch: java.lang.Throwable -> L5f
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r0 = X.C20042413Nj.LIZ(r5, r0, r6, r1, r7)     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L4f
            return r0
        L4f:
            java.util.List r0 = r6.getUrlList()     // Catch: java.lang.Throwable -> L5f
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r8 = X.C20042413Nj.LIZ(r9, r0, r6, r8, r7)     // Catch: java.lang.Throwable -> L5f
            return r8
        L58:
            if (r10 == 0) goto L7f
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r8 = r10.proceed(r7)     // Catch: java.lang.Throwable -> L5f
            return r8
        L5f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sim2.im.url9.sin25"
            java.lang.String r2 = "pr"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isFixSomeCrash()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L80
            if (r6 == 0) goto L7f
            java.util.List r0 = r6.getUrlList()
            com.ss.android.ugc.playerkit.videoview.urlselector.Output r8 = X.C20042413Nj.LIZ(r5, r0, r6, r8, r7)
        L7f:
            return r8
        L80:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13NY.process(com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook$Chain):com.ss.android.ugc.playerkit.videoview.urlselector.Output");
    }
}
