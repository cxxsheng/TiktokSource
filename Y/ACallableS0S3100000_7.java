package Y;

import X.C0D93;
import X.C330200CqF;
import X.C338350D8c;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S3100000_7 implements Callable {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S3100000_7 aCallableS0S3100000_7) {
        C338350D8c c338350D8c = new C338350D8c();
        c338350D8c.a = aCallableS0S3100000_7.s0;
        c338350D8c.b = aCallableS0S3100000_7.s1;
        c338350D8c.c = aCallableS0S3100000_7.s2;
        Integer num = (Integer) aCallableS0S3100000_7.l3;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c338350D8c, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c338350D8c, null);
            }
        }
        c338350D8c.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c338350D8c.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c338350D8c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS0S3100000_7 r6) {
        /*
            java.lang.String r0 = r6.s0
            org.json.JSONObject r5 = X.C337620D5h.LJIJI(r0)
            if (r5 != 0) goto L1a
            kotlin.Lazy r0 = com.bytedance.android.shopping.feed.utils.DataChecker.LIZ
            java.lang.Object r3 = r6.l3
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r2 = r6.s1
            java.lang.String r1 = r6.s2
            java.lang.String r0 = "entranceInfo error to json"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r1, r0)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.Lazy r0 = com.bytedance.android.shopping.feed.utils.DataChecker.LIZ
            java.lang.Object r3 = r6.l3
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r2 = r6.s1
            java.lang.String r4 = r6.s2
            java.lang.String r0 = "carrier_source"
            java.lang.String r0 = r5.optString(r0)
            java.lang.String r6 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r0 = r0.length()
            if (r0 != 0) goto L3b
            java.lang.String r0 = "carrier_source is empty"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r4, r0)
            goto L17
        L3b:
            java.lang.String r0 = "source_method"
            java.lang.String r0 = r5.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r0 = r0.length()
            if (r0 != 0) goto L50
            java.lang.String r0 = "source_method is empty"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r4, r0)
            goto L17
        L50:
            java.lang.String r0 = "group_id"
            java.lang.String r0 = r5.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r0 = r0.length()
            if (r0 != 0) goto L74
            java.lang.String r0 = "item_id"
            java.lang.String r0 = r5.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r0 = r0.length()
            if (r0 != 0) goto L74
            java.lang.String r0 = "group_id is empty"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r4, r0)
            goto L17
        L74:
            java.lang.String r1 = "cid"
            java.lang.Object r0 = r5.opt(r1)
            if (r0 == 0) goto L8f
            java.lang.String r0 = r5.optString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            int r0 = r0.length()
            if (r0 != 0) goto L8f
            java.lang.String r0 = "cid length is zero"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r4, r0)
            goto L17
        L8f:
            java.lang.String r0 = "shop_id"
            java.lang.Object r0 = r5.opt(r0)
            if (r0 == 0) goto L17
            java.lang.String r0 = "shop_id is forbidden"
            com.bytedance.android.shopping.feed.utils.DataChecker.LIZIZ(r3, r2, r4, r0)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S3100000_7.call$0(Y.ACallableS0S3100000_7):java.lang.Object");
    }

    public ACallableS0S3100000_7(String str, Context context, String str2, String str3, int i) {
        this.$t = i;
        this.s0 = str;
        this.l3 = context;
        this.s1 = str2;
        this.s2 = str3;
    }

    public ACallableS0S3100000_7(Integer num, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = num;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = "0";
    }
}
