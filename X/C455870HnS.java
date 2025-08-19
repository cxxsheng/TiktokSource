package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455870HnS implements InterfaceC1155220g3h {
    public static final C455870HnS LIZIZ = new C455870HnS();
    public volatile JSONObject LIZ;

    @Override // X.InterfaceC1155220g3h
    public final void onSuccess(JSONObject jSONObject) {
        if (jSONObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update config : ");
            sb.append(jSONObject);
            StringBuilderCache.release(sb);
        }
        this.LIZ = jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(int r7) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455870HnS.LIZ(int):java.lang.String");
    }

    @Override // X.InterfaceC1155220g3h
    public final void onFailed(int i, String str) {
        if (i != 90043) {
            this.LIZ = null;
        }
    }
}
