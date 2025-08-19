package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.19tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21725619tb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ IZlinkDepend c;
    public final /* synthetic */ C21723619tH d;

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = new JSONObject();
        String str = this.a;
        final String strLIZ = "";
        if (!TextUtils.isEmpty(str)) {
            strLIZ = C21724119tM.LIZ(str, "", jSONObject);
        }
        C21721319su.LIZ("zlink_token_verify", jSONObject);
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = this.b;
        }
        this.d.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finalSchema: ");
        sb.append(strLIZ);
        C462740HyX.LIZJ("DeepLinkResolver", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strLIZ)) {
            C462750HyY.LJI(new Runnable() { // from class: X.19tf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zDealWithSchema = this.b.c.dealWithSchema(strLIZ);
                    this.b.d.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("host deal result= ");
                    sb2.append(zDealWithSchema);
                    C462740HyX.LIZ("DeepLinkResolver", StringBuilderCache.release(sb2));
                }
            });
        }
    }

    public RunnableC21725619tb(C21723619tH c21723619tH, String str, String str2, IZlinkDepend iZlinkDepend) {
        this.d = c21723619tH;
        this.a = str;
        this.b = str2;
        this.c = iZlinkDepend;
    }
}
