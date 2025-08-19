package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManagerV2;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13WT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WT implements InterfaceC20069313Xs {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final /* synthetic */ CacheLoaderV2 LJ;

    @Override // X.InterfaceC20069313Xs
    public final void LIZ(int i, long j, long j2, String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[PHI: r6
      0x006d: PHI (r6v1 boolean) = (r6v0 boolean), (r6v4 boolean) binds: [B:22:0x006a, B:8:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13WT.LIZJ():void");
    }

    public C13WT(CacheLoaderV2 cacheLoaderV2) {
        this.LJ = cacheLoaderV2;
    }

    @Override // X.InterfaceC20069313Xs
    public final void LIZIZ(int i, String str, String filePath, long j, final long j2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (str != null) {
            boolean z = false;
            int i4 = 2;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "golden_house.", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on preload callback keyEvent = ");
                sb.append(i);
                sb.append(",context = ");
                sb.append(str);
                C20123313hk.LIZIZ(StringBuilderCache.release(sb));
                String strSubstring = str.substring(13);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (TextUtils.isEmpty(strSubstring)) {
                    return;
                }
                final int i5 = 3;
                final int i6 = 1;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 7) {
                                if (i == 8) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("黄金屋缓存任务-开始执行, aid = ");
                                    sb2.append(strSubstring);
                                    C20123313hk.LIZIZ(StringBuilderCache.release(sb2));
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("黄金屋缓存任务-添加队列, aid = ");
                            sb3.append(strSubstring);
                            C20123313hk.LIZIZ(StringBuilderCache.release(sb3));
                            return;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("黄金屋缓存任务-取消, aid = ");
                        sb4.append(strSubstring);
                        C20123313hk.LIZIZ(StringBuilderCache.release(sb4));
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("黄金屋缓存任务-预加载结束，失败, aid = ");
                    sb5.append(strSubstring);
                    C20123313hk.LIZIZ(StringBuilderCache.release(sb5));
                    C13WP c13wpLJJIJL = CacheLoaderV2.LJJIJL(strSubstring, this.LJ.LIZIZ);
                    if (c13wpLJJIJL != null) {
                        c13wpLJJIJL.LIZLLL = 3;
                        String str2 = DataManagerV2.LIZ;
                        C13WR.LIZ(c13wpLJJIJL);
                        this.LIZJ++;
                        final int i7 = c13wpLJJIJL.LJ;
                        AnonymousClass0291.LIZ("golden_house_download_aweme", new Function0<JSONObject>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.GReporterV2$reportDownloadAweme$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                                JSONObject jSONObjectPut = new JSONObject().put("download_ret", i5).put("count", i6).put("size", j2).put(MiPushCommandMessage.KEY_REASON, i7);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                return jSONObjectPut;
                            }
                        });
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("download fail,aweme:");
                        sb6.append(c13wpLJJIJL);
                        C13WO.LIZ(StringBuilderCache.release(sb6));
                    } else {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("download fail and not find aweme:");
                        sb7.append(strSubstring);
                        C13WO.LIZ(StringBuilderCache.release(sb7));
                    }
                    if (this.LJ.LIZIZ.size() != 0) {
                        return;
                    }
                    LIZJ();
                    return;
                }
                if (j2 >= j && j2 > 0 && !TextUtils.isEmpty(filePath)) {
                    z = true;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("黄金屋缓存任务-下载成功, aid = ");
                sb8.append(strSubstring);
                sb8.append(", complete:");
                sb8.append(z);
                sb8.append(", path:");
                sb8.append(filePath);
                sb8.append(",fileSize = ");
                sb8.append(j);
                sb8.append(", cacheSize = ");
                sb8.append(j2);
                C20123313hk.LIZIZ(StringBuilderCache.release(sb8));
                C13WP c13wpLJJIJL2 = CacheLoaderV2.LJJIJL(strSubstring, this.LJ.LIZIZ);
                if (c13wpLJJIJL2 != null) {
                    if (!z) {
                        i4 = 3;
                    }
                    c13wpLJJIJL2.LIZLLL = i4;
                    c13wpLJJIJL2.LJFF = filePath;
                    String str3 = DataManagerV2.LIZ;
                    C13WR.LIZ(c13wpLJJIJL2);
                    if (z) {
                        this.LJ.LIZ.add(c13wpLJJIJL2);
                        this.LIZLLL++;
                        final int i8 = c13wpLJJIJL2.LJ;
                        AnonymousClass0291.LIZ("golden_house_download_aweme", new Function0<JSONObject>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.GReporterV2$reportDownloadAweme$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                                JSONObject jSONObjectPut = new JSONObject().put("download_ret", i6).put("count", i6).put("size", j2).put(MiPushCommandMessage.KEY_REASON, i8);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                return jSONObjectPut;
                            }
                        });
                    } else {
                        this.LIZJ++;
                        final int i9 = 2;
                        final int i10 = c13wpLJJIJL2.LJ;
                        AnonymousClass0291.LIZ("golden_house_download_aweme", new Function0<JSONObject>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.GReporterV2$reportDownloadAweme$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                                JSONObject jSONObjectPut = new JSONObject().put("download_ret", i9).put("count", i6).put("size", j2).put(MiPushCommandMessage.KEY_REASON, i10);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                return jSONObjectPut;
                            }
                        });
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("download success,complete：");
                    sb9.append(z);
                    sb9.append(" aweme:");
                    sb9.append(c13wpLJJIJL2);
                    C13WO.LIZ(StringBuilderCache.release(sb9));
                } else {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("download success and not find aweme:");
                    sb10.append(strSubstring);
                    C13WO.LIZ(StringBuilderCache.release(sb10));
                }
                if (this.LJ.LIZIZ.size() != 0) {
                    return;
                }
                LIZJ();
            }
        }
    }
}
