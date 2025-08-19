package X;

import Y.ARunnableS373S0100000_37;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.request.ImageRequest;
import org.json.JSONException;

/* renamed from: X.0zCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891200zCl extends AbstractC1888610z8a<C1891190zCk> {
    public final InterfaceC1891220zCn LIZ;
    public String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("use fetcher: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1891200zCl(InterfaceC1891220zCn interfaceC1891220zCn) {
        this.LIZ = interfaceC1891220zCn;
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public final FetchState createFetchState(Consumer consumer, ProducerContext producerContext) {
        C1891190zCk c1891190zCk = new C1891190zCk(consumer, producerContext);
        c1891190zCk.LIZ = new C1891210zCm();
        return c1891190zCk;
    }

    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    public final void onFetchCompletion(FetchState fetchState, int i) throws JSONException {
        RunnableC1891350zD0 runnableC1891350zD0 = ((C1891190zCk) fetchState).LIZ.LJI;
        if (runnableC1891350zD0 != null) {
            runnableC1891350zD0.run();
        }
    }

    @Override // com.facebook.imagepipeline.producers.NetworkFetcher
    public final void fetch(FetchState fetchState, NetworkFetcher.Callback callback) throws JSONException {
        ImageRequest imageRequest;
        C1891190zCk c1891190zCk = (C1891190zCk) fetchState;
        if (c1891190zCk != null) {
            C1888630z8c c1888630z8c = new C1888630z8c(c1891190zCk, callback);
            c1891190zCk.LIZ.LJFF = c1891190zCk.getUri();
            C1891210zCm c1891210zCm = c1891190zCk.LIZ;
            c1891190zCk.getContext();
            c1891210zCm.getClass();
            c1891190zCk.LIZ.LIZLLL = c1891190zCk.getId();
            c1891190zCk.LIZ.LJIIIZ = c1891190zCk.getBackupUris();
            try {
                if (c1891190zCk.LIZ != null && c1891190zCk.getContext() != null && (imageRequest = c1891190zCk.getContext().getImageRequest()) != null) {
                    Priority priority = imageRequest.getPriority();
                    if (priority == Priority.LOW) {
                        c1891190zCk.LIZ.LJIILIIL = ImagePiplinePriority.LOW;
                    } else if (priority == Priority.MEDIUM) {
                        c1891190zCk.LIZ.LJIILIIL = ImagePiplinePriority.MEDIUM;
                    } else if (priority == Priority.HIGH) {
                        c1891190zCk.LIZ.LJIILIIL = ImagePiplinePriority.HIGH;
                    } else if (priority == Priority.IMMEDIATE) {
                        c1891190zCk.LIZ.LJIILIIL = ImagePiplinePriority.IMMEDIATE;
                    } else {
                        c1891190zCk.LIZ.LJIILIIL = ImagePiplinePriority.MEDIUM;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lig21.loa.FrescoFetcherAdapter", "initFetchParamsPriority", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c1891190zCk.getContext() != null) {
                c1891190zCk.LIZ.LJIIJJI = c1891190zCk.getContext().getCallerContext();
                if (c1891190zCk.getContext().getImageRequest() != null) {
                    c1891190zCk.LIZ.LJIIIIZZ = c1891190zCk.getContext().getImageRequest().getHttpHeader();
                }
            }
            C1887000z5z c1887000z5z = C1890610zBo.LIZ;
            if (c1887000z5z != null) {
                c1891190zCk.LIZ.LJII = c1887000z5z.LIZIZ;
            }
            final C1891460zDB c1891460zDBLIZ = this.LIZ.LIZ();
            this.LIZIZ = c1891460zDBLIZ.getClass().getName();
            c1891460zDBLIZ.LIZIZ(c1891190zCk.LIZ, c1888630z8c);
            c1891190zCk.getContext().addCallbacks(new C1887250z6O() { // from class: X.0zCp
                @Override // X.InterfaceC1885640z3n
                public final void onCancellationRequested() {
                    C1891460zDB c1891460zDB = (C1891460zDB) c1891460zDBLIZ;
                    if (c1891460zDB.LJ != null) {
                        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                            c1891460zDB.LJ.cancel();
                        } else {
                            c1891460zDB.LIZ.execute(new ARunnableS373S0100000_37(c1891460zDB, 12));
                        }
                    }
                }
            });
            C1891210zCm c1891210zCm2 = c1891190zCk.LIZ;
            if (c1891460zDBLIZ.LJ != null && c1891210zCm2 != null) {
                c1891460zDBLIZ.LJ.enqueue(new C1891470zDC(c1891460zDBLIZ, c1891210zCm2, c1888630z8c));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    @Override // X.AbstractC1888610z8a, com.facebook.imagepipeline.producers.NetworkFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map getExtraMap(com.facebook.imagepipeline.producers.FetchState r12, int r13) throws org.json.JSONException {
        /*
            r11 = this;
            X.0zCk r12 = (X.C1891190zCk) r12
            java.util.HashMap r4 = new java.util.HashMap
            r0 = 5
            r4.<init>(r0)
            X.0zCm r1 = r12.LIZ
            long r5 = r1.LIZIZ
            r9 = 0
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            java.lang.String r3 = "queue_time"
            r7 = -1
            if (r0 == 0) goto Lae
            long r1 = r1.LIZ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto Lae
            long r5 = r5 - r1
            java.lang.String r0 = java.lang.Long.toString(r5)
            r4.put(r3, r0)
        L24:
            X.0zCm r1 = r12.LIZ
            long r5 = r1.LIZJ
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            java.lang.String r3 = "fetch_time"
            if (r0 == 0) goto La6
            long r1 = r1.LIZIZ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto La6
            long r5 = r5 - r1
            java.lang.String r0 = java.lang.Long.toString(r5)
            r4.put(r3, r0)
        L3c:
            X.0zCm r1 = r12.LIZ
            long r5 = r1.LIZJ
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            java.lang.String r3 = "total_time"
            if (r0 == 0) goto L9e
            long r1 = r1.LIZ
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto L9e
            long r5 = r5 - r1
            java.lang.String r0 = java.lang.Long.toString(r5)
            r4.put(r3, r0)
        L54:
            java.lang.String r1 = "image_size"
            java.lang.String r0 = java.lang.Integer.toString(r13)
            r4.put(r1, r0)
            X.0zCm r0 = r12.LIZ
            boolean r0 = r0.LJ
            java.lang.String r5 = "1"
            if (r0 == 0) goto L9b
            r1 = r5
        L66:
            java.lang.String r0 = "hit_cdn_cache"
            r4.put(r0, r1)
            X.0zCm r0 = r12.LIZ
            long r0 = r0.LJIIJ
            java.lang.String r1 = java.lang.Long.toString(r0)
            java.lang.String r0 = "content_length"
            r4.put(r0, r1)
            X.0zCm r0 = r12.LIZ
            java.lang.String r1 = r0.LJIIL
            java.lang.String r0 = "x-imagex-extra"
            r4.put(r0, r1)
            X.0zCm r0 = r12.LIZ
            android.net.Uri r3 = r0.LJFF
            com.facebook.imagepipeline.producers.ProducerContext r0 = r12.getContext()
            if (r0 == 0) goto L98
            boolean r0 = r0.isPrefetch()
            java.lang.String r1 = java.lang.Boolean.toString(r0)
            java.lang.String r0 = "is_prefetch_image"
            r4.put(r0, r1)
        L98:
            if (r3 == 0) goto Le6
            goto Lb7
        L9b:
            java.lang.String r1 = "0"
            goto L66
        L9e:
            java.lang.String r0 = java.lang.Long.toString(r7)
            r4.put(r3, r0)
            goto L54
        La6:
            java.lang.String r0 = java.lang.Long.toString(r7)
            r4.put(r3, r0)
            goto L3c
        Lae:
            java.lang.String r0 = java.lang.Long.toString(r7)
            r4.put(r3, r0)
            goto L24
        Lb7:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> Ldc
            r2.<init>()     // Catch: org.json.JSONException -> Ldc
            java.lang.String r1 = "server_scene_tag"
            java.lang.String r0 = "sc"
            java.lang.String r0 = r3.getQueryParameter(r0)     // Catch: org.json.JSONException -> Ldc
            r2.put(r1, r0)     // Catch: org.json.JSONException -> Ldc
            java.lang.String r1 = "source_tag"
            java.lang.String r0 = "s"
            java.lang.String r0 = r3.getQueryParameter(r0)     // Catch: org.json.JSONException -> Ldc
            r2.put(r1, r0)     // Catch: org.json.JSONException -> Ldc
            java.lang.String r1 = "customParam"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: org.json.JSONException -> Ldc
            r4.put(r1, r0)     // Catch: org.json.JSONException -> Ldc
            return r4
        Ldc:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.b.lig21.loa.FrescoFetcherAdapter"
            java.lang.String r0 = "gexma"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
        Le6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891200zCl.getExtraMap(com.facebook.imagepipeline.producers.FetchState, int):java.util.Map");
    }
}
