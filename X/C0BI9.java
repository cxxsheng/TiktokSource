package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import io.reactivex.functions.Function4;
import java.util.List;

/* renamed from: X.0BI9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BI9 implements Function4<FeedDataKey, List<FeedItem>, Integer, List<FeedItem>, List<FeedItem>> {
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // io.reactivex.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> apply(com.bytedance.android.livesdk.feed.feed.FeedDataKey r8, java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r9, java.lang.Integer r10, java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r11) {
        /*
            r7 = this;
            com.bytedance.android.livesdk.feed.feed.FeedDataKey r8 = (com.bytedance.android.livesdk.feed.feed.FeedDataKey) r8
            java.util.List r9 = (java.util.List) r9
            java.util.List r11 = (java.util.List) r11
            if (r8 == 0) goto Lc7
            java.lang.String r0 = r8.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc7
            java.lang.String r0 = r8.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L31
            java.lang.String r0 = r8.a     // Catch: java.lang.Exception -> L25
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L25
            java.lang.String r0 = "style"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L25
            goto L32
        L25:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.f.ban12"
            java.lang.String r2 = "app1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L31:
            r1 = 0
        L32:
            java.lang.String r0 = "5"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc7
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r9)
            r4 = 1
            r3 = 6
            r2 = 0
            if (r0 != 0) goto L6d
            r1 = 1
            r5 = 0
        L45:
            int r0 = r9.size()
            if (r5 >= r0) goto L6e
            java.lang.Object r0 = r9.get(r5)
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            int r0 = r0.type
            if (r0 != r3) goto L62
            int r0 = r5 % 2
            if (r0 != r4) goto L65
            if (r1 == 0) goto L60
            int r0 = r5 + (-1)
            java.util.Collections.swap(r9, r5, r0)
        L60:
            r1 = r1 ^ 1
        L62:
            int r5 = r5 + 1
            goto L45
        L65:
            if (r1 != 0) goto L60
            int r0 = r5 + (-1)
            java.util.Collections.swap(r9, r5, r0)
            goto L60
        L6d:
            r1 = 1
        L6e:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r11)
            if (r0 != 0) goto Lc7
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r9)
            if (r0 == 0) goto Lc2
            r6 = 0
        L7b:
            int r0 = r11.size()
            if (r2 >= r0) goto Lc7
            int r5 = r2 + r6
            java.lang.Object r0 = r11.get(r2)
            com.bytedance.android.live.base.model.feed.FeedItem r0 = (com.bytedance.android.live.base.model.feed.FeedItem) r0
            int r0 = r0.type
            if (r0 != r3) goto La4
            int r0 = r5 % 2
            if (r0 != r4) goto Lad
            if (r1 == 0) goto La2
            if (r2 != 0) goto La7
            int r0 = r11.size()
            int r0 = r0 + 1
            if (r2 >= r0) goto La7
            r0 = 1
            java.util.Collections.swap(r11, r2, r0)
        La1:
            r2 = 1
        La2:
            r1 = r1 ^ 1
        La4:
            int r2 = r2 + 1
            goto L7b
        La7:
            int r0 = r2 + (-1)
            java.util.Collections.swap(r11, r2, r0)
            goto La2
        Lad:
            if (r1 != 0) goto La2
            if (r2 != 0) goto Lbc
            int r0 = r11.size()
            if (r0 <= r4) goto Lbc
            r0 = 1
            java.util.Collections.swap(r11, r2, r0)
            goto La1
        Lbc:
            int r0 = r2 + (-1)
            java.util.Collections.swap(r11, r2, r0)
            goto La2
        Lc2:
            int r6 = r9.size()
            goto L7b
        Lc7:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BI9.apply(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
