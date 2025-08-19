package X;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1DGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257331DGu implements C1DH1 {
    public static String LJIIJ;
    public static String LJIIJJI;
    public C2257341DGv LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final C2257351DGw LIZLLL;
    public final C2257541DHp LJ;
    public final int LJFF;
    public final int LJI;
    public final Map<String, String> LJII;
    public final C1DGR LJIIIIZZ;
    public final C1DH4 LJIIIZ;

    @Override // X.C1DH1
    public final C2257541DHp LIZ() {
        return this.LJ;
    }

    @Override // X.C1DH1
    public final C2257351DGw LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C1DH1
    public final byte[] LIZIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // X.C1DH1
    public final Map<String, String> LIZLLL() {
        HashMap map = new HashMap();
        C2257341DGv c2257341DGv = this.LIZ;
        if (c2257341DGv != null) {
            HashMap map2 = new HashMap();
            map2.put("im-trace-receive_count", String.valueOf(c2257341DGv.LJ));
            map2.put("im-trace-error_count", String.valueOf(c2257341DGv.LJFF.size()));
            String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, CollectionsKt___CollectionsKt.take(c2257341DGv.LJFF, Math.max(0, 15)));
            Intrinsics.checkNotNullExpressionValue(strJoin, "TextUtils.join(\",\", deco…rMsgIds.take(max(0, 15)))");
            map2.put("im-trace-error_msg_ids", strJoin);
            map.putAll(map2);
        }
        String str = this.LIZIZ;
        if (str != null) {
            map.put("internal_ext", str);
        }
        String str2 = this.LIZJ;
        if (str2 != null) {
            map.put("cursor", str2);
        }
        String str3 = LJIIJ;
        if (str3 != null) {
            map.put("live_cursor", str3);
        }
        String str4 = LJIIJJI;
        if (str4 != null) {
            map.put("wrds_preload_ext", str4);
        }
        return map;
    }

    public C2257331DGu(int i, int i2, Map customParams, C2257211DGi messageDecoder, C1DH4 c1dh4) {
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        Intrinsics.checkNotNullParameter(messageDecoder, "messageDecoder");
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = customParams;
        this.LJIIIIZZ = messageDecoder;
        this.LJIIIZ = c1dh4;
        this.LIZLLL = new C2257351DGw(i, i2, customParams);
        this.LJ = new C2257541DHp(this);
    }
}
