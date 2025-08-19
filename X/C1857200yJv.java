package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0yJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857200yJv {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("single_uid")
    public final String LIZIZ;

    @SerializedName("single_sec_uid")
    public final String LIZJ;

    @SerializedName("group_conversation_id")
    public final String LIZLLL;

    @SerializedName("notice_session_id")
    public final String LJ;

    @SerializedName("notice_fallback_avatar")
    public AppImageUri LJFF;

    @SerializedName("notice_fallback_name")
    public String LJI;
    public int LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHistory(type=");
        sb.append(this.LIZ);
        sb.append(", singleUid=");
        sb.append(this.LIZIZ);
        sb.append(", singleSecUid=");
        sb.append(this.LIZJ);
        sb.append(", groupConversationId=");
        sb.append(this.LIZLLL);
        sb.append(", noticeSessionId=");
        sb.append(this.LJ);
        sb.append(", noticeFallbackAvatar=");
        sb.append(this.LJFF);
        sb.append(", noticeFallbackName=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final AppImageUri LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public C1857200yJv() {
        this(0, null, null, null, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int hashCode() {
        /*
            r5 = this;
            int r1 = r5.LIZ
            r0 = -1
            r4 = 0
            if (r1 == r0) goto L3f
            r0 = 1
            if (r1 == r0) goto L4a
            r0 = 2
            if (r1 == r0) goto L34
            r0 = 3
            if (r1 == r0) goto L3f
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "type: "
            r2.append(r0)
            int r0 = r5.LIZ
            r2.append(r0)
            java.lang.String r0 = ", this: "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r0)
            r0 = 14
            X.C559630LqQ.LJI(r3, r4, r4, r0)
            return r1
        L34:
            r1 = 62
            java.lang.String r0 = r5.LIZLLL
            if (r0 == 0) goto L5f
            int r4 = r0.hashCode()
            goto L5f
        L3f:
            int r1 = r1 * 31
            java.lang.String r0 = r5.LJ
            if (r0 == 0) goto L5f
            int r4 = r0.hashCode()
            goto L5f
        L4a:
            r1 = 31
            java.lang.String r0 = r5.LIZIZ
            if (r0 == 0) goto L61
            int r0 = r0.hashCode()
        L54:
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r0 = r5.LIZJ
            if (r0 == 0) goto L5f
            int r4 = r0.hashCode()
        L5f:
            int r1 = r1 + r4
            return r1
        L61:
            r0 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1857200yJv.hashCode():int");
    }

    public final boolean LIZ() {
        int i = this.LIZ;
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Illegal type: ");
                        sb.append(this.LIZ);
                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
                        return false;
                    }
                    if (!IMCSBBoxExp.isEnable()) {
                        IMLog2.LJIIJ(IMModuleTag.CSBBox, "not in csb epx, remove csb box session", null);
                        return false;
                    }
                } else {
                    String str = this.LIZLLL;
                    if (str == null || str.length() == 0 || StringsKt__StringNumberConversionsKt.toLongOrNull(this.LIZLLL) == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Illegal conversationId: ");
                        sb2.append(this.LIZLLL);
                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb2)), false, false, 14);
                        return false;
                    }
                }
            } else {
                String str2 = this.LIZIZ;
                if (str2 != null && str2.length() != 0) {
                    String str3 = this.LIZJ;
                    if (str3 == null || str3.length() == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Illegal secUid: ");
                        sb3.append(this.LIZJ);
                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb3)), false, false, 14);
                        return false;
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Illegal uid: ");
                    sb4.append(this.LIZIZ);
                    C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb4)), false, false, 14);
                    return false;
                }
            }
        } else {
            String str4 = this.LJ;
            if (str4 != null && str4.length() != 0) {
                if (IMCSBBoxExp.isEnable() && Intrinsics.areEqual(this.LJ, "general_notice_59")) {
                    IMLog2.LJIIJ(IMModuleTag.CSBBox, "in csb epx, remove old group 59 notice session", null);
                    return false;
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Illegal noticeSessionId: ");
                sb5.append(this.LJ);
                C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb5)), false, false, 14);
                return false;
            }
        }
        return true;
    }

    public final void LJIIIIZZ(AppImageUri appImageUri) {
        this.LJFF = appImageUri;
    }

    public final void LJIIIZ(String str) {
        this.LJI = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1857200yJv.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.search.history.SearchHistory");
        C1857200yJv c1857200yJv = (C1857200yJv) obj;
        int i = this.LIZ;
        if (i != c1857200yJv.LIZ) {
            return false;
        }
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("type: ");
                        sb.append(this.LIZ);
                        sb.append(", this: ");
                        sb.append(this);
                        C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 14);
                        return false;
                    }
                } else {
                    return Intrinsics.areEqual(this.LIZLLL, c1857200yJv.LIZLLL);
                }
            } else {
                if (Intrinsics.areEqual(this.LIZIZ, c1857200yJv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1857200yJv.LIZJ)) {
                    return true;
                }
                return false;
            }
        }
        return Intrinsics.areEqual(this.LJ, c1857200yJv.LJ);
    }

    public C1857200yJv(int i, String str, String str2, String str3, String str4, AppImageUri appImageUri, String str5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = appImageUri;
        this.LJI = str5;
        this.LJII = -1;
    }
}
