package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0PRI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PRI extends C0PRN<C0PRQ> {
    public final String LIZIZ = "func2";
    public final String LIZJ = ProfileManager.VERSION;

    @Override // X.C0PRN
    public final long LIZJ(C0PRQ c0prq) {
        C0PRQ param = c0prq;
        Intrinsics.checkNotNullParameter(param, "param");
        return param.LIZ.getMusicId();
    }

    @Override // X.C0PRN
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void LIZLLL(String path, C0PRQ param) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        HashMap<String, String> map = param.LIZIZ;
        if (map != null) {
            map.put(this.LIZIZ, this.LIZJ);
        }
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel = param.LIZ;
        HashMap<String, String> map2 = param.LIZIZ;
        c0prg.getClass();
        C0PRG.LJJIIJ(musicPanel, path, map2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r1.equals("check_followed_permission_failed") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r1.equals("song_limt") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r1.equals("api_fail") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r1.equals("check_auth_permission_failed") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r1.equals("download_failed") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (r1.equals("success") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r5, X.C0PRQ r6) {
        /*
            r4 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0PRG r2 = X.C0PRG.LIZIZ
            r2.getClass()
            java.lang.String r1 = X.C0PRG.LJJJJLI(r5)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1867169789: goto L2b;
                case -1573175220: goto L34;
                case -263387179: goto L40;
                case 156934100: goto L64;
                case 360601806: goto L49;
                case 967005731: goto L52;
                case 1717498605: goto L5b;
                default: goto L1a;
            }
        L1a:
            long r2 = r4.LIZJ(r6)
            java.util.LinkedList r2 = r4.LIZIZ(r2)
            X.0PRR r0 = new X.0PRR
            r0.<init>(r1, r6)
            r2.add(r0)
            return
        L2b:
            java.lang.String r0 = "success"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            goto L1a
        L34:
            java.lang.String r0 = "start_sing"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
            r4.LIZLLL(r1, r6)
            return
        L40:
            java.lang.String r0 = "check_followed_permission_failed"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            goto L1a
        L49:
            java.lang.String r0 = "song_limt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            goto L1a
        L52:
            java.lang.String r0 = "api_fail"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            goto L1a
        L5b:
            java.lang.String r0 = "check_auth_permission_failed"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6c
            goto L1a
        L64:
            java.lang.String r0 = "download_failed"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1a
        L6c:
            r2.getClass()
            java.lang.String r0 = X.C0PRG.LJJJJLI(r1)
            r4.LIZ(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PRI.LJFF(java.lang.String, X.0PRQ):void");
    }
}
