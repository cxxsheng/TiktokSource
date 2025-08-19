package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.service.model.PollSettingsModel;
import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* renamed from: X.151L, reason: invalid class name */
/* loaded from: classes37.dex */
public class C151L {

    @SerializedName("f2_hb")
    public int LIZ;

    @SerializedName("f2_yh")
    public int LIZIZ;

    @SerializedName("fp")
    public int LIZJ;

    @SerializedName("ap")
    public int LIZLLL;

    @SerializedName("ext")
    public JSONObject LJ;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("f2_hb: ");
        sb.append(this.LIZ);
        sb.append(" f2_yh: ");
        sb.append(this.LIZIZ);
        sb.append(" fp: ");
        sb.append(this.LIZJ);
        sb.append(" ap: ");
        sb.append(this.LIZLLL);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" ext: ");
            sb2.append(this.LJ);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public C151L(PollSettingsModel pollSettingsModel) {
    }

    public final void LIZIZ(JSONObject jSONObject) {
        this.LJ = jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0033, code lost:
    
        if (r5.LJ != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (X.C1225520ht5.LIZJ(com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1), com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5.LJ)) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r5.LJ != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004a, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("this.mExt = null ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0055, code lost:
    
        if (r4.LJ != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
    
        r1.append(r0);
        r1.append(",  s1.mExt = null ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0062, code lost:
    
        if (r5.LJ == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        r1.append(r2);
        com.bytedance.memoryx.StringBuilderCache.release(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof X.C151L
            r3 = 0
            if (r0 != 0) goto L6
            return r3
        L6:
            X.151L r5 = (X.C151L) r5
            if (r5 != 0) goto Lb
            return r3
        Lb:
            int r1 = r5.LIZ
            int r0 = r4.LIZ
            if (r1 == r0) goto L12
            return r3
        L12:
            int r1 = r5.LIZIZ
            int r0 = r4.LIZIZ
            if (r1 == r0) goto L19
            return r3
        L19:
            int r1 = r5.LIZJ
            int r0 = r4.LIZJ
            if (r1 == r0) goto L20
            return r3
        L20:
            int r1 = r5.LIZLLL
            int r0 = r4.LIZLLL
            if (r1 == r0) goto L27
            return r3
        L27:
            org.json.JSONObject r1 = r4.LJ
            r2 = 1
            if (r1 != 0) goto L31
            org.json.JSONObject r0 = r5.LJ
            if (r0 != 0) goto L46
            return r2
        L31:
            org.json.JSONObject r0 = r5.LJ
            if (r0 == 0) goto L4a
        L35:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            org.json.JSONObject r0 = r5.LJ
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            boolean r0 = X.C1225520ht5.LIZJ(r1, r0)
            if (r0 != 0) goto L6e
            return r3
        L46:
            org.json.JSONObject r0 = r5.LJ
            if (r0 == 0) goto L35
        L4a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "this.mExt = null "
            r1.append(r0)
            org.json.JSONObject r0 = r4.LJ
            if (r0 != 0) goto L6c
            r0 = 1
        L58:
            r1.append(r0)
            java.lang.String r0 = ",  s1.mExt = null "
            r1.append(r0)
            org.json.JSONObject r0 = r5.LJ
            if (r0 == 0) goto L65
            r2 = 0
        L65:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r3
        L6c:
            r0 = 0
            goto L58
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C151L.equals(java.lang.Object):boolean");
    }
}
