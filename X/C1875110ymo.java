package X;

import Y.AConsumerS285S0200000_37;
import Y.AOSubscribeS375S0200000_37;
import Y.ARunnableS373S0100000_37;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.core.RecommendSchedulerImpl$preload$2;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.domainservice.utils.AppEventUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0ymo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875110ymo implements InterfaceC1875160ymt {
    public final List<Asset> LIZ;
    public final C1875260yn3 LIZIZ;
    public final InterfaceC1875220ymz LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public final List<Asset> LJFF;
    public final long LJI;
    public final List<MaterialFeatureBean> LJII;
    public final /* synthetic */ C1875090ymm LJIIIIZZ;

    public final void LIZ() {
        final C1875090ymm c1875090ymm = this.LJIIIIZZ;
        synchronized (c1875090ymm.LIZIZ) {
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                final String path = (String) it.next();
                Intrinsics.checkNotNullParameter(path, "path");
                C1875470ynO.LIZ().scheduleDirect(new Runnable() { // from class: X.0ymj
                    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
                    
                        r3 = (kotlinx.coroutines.Job) ((java.util.concurrent.ConcurrentHashMap) r6.LIZJ).get(r5);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
                    
                        if (r3 == null) goto L22;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
                    
                        r1 = com.bytedance.memoryx.StringBuilderCache.get();
                        r1.append("cancel:");
                        r1.append(r5);
                        r1.append(' ');
                        X.C1874860ymP.LIZ("recommend_scheduler ", com.bytedance.memoryx.StringBuilderCache.release(r1));
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
                    
                        if (r3.isActive() == false) goto L21;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
                    
                        kotlinx.coroutines.Job.DefaultImpls.cancel$default(r3, (java.util.concurrent.CancellationException) null, 1, (java.lang.Object) null);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
                    
                        ((java.util.concurrent.ConcurrentHashMap) r6.LIZJ).remove(r5);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                    
                        r0 = (X.InterfaceC1875050ymi) ((java.util.concurrent.ConcurrentHashMap) r6.LIZLLL).get(r5);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:23:0x009f, code lost:
                    
                        if (r0 == null) goto L25;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a1, code lost:
                    
                        r0.release();
                        r0 = (X.InterfaceC1875050ymi) ((java.util.concurrent.ConcurrentHashMap) r6.LIZLLL).remove(r5);
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r9 = this;
                            X.0ymm r6 = r1
                            java.lang.String r5 = r2
                            java.lang.String r0 = "this$0"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            java.lang.String r0 = "$path"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            java.util.List<X.0ymo> r4 = r6.LIZIZ
                            monitor-enter(r4)
                            java.util.Map<java.lang.String, kotlinx.coroutines.Job> r0 = r6.LIZJ     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Lb0
                            boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> Lb0
                            if (r0 == 0) goto Lae
                            java.util.List<X.0ymo> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0     // Catch: java.lang.Throwable -> Lb0
                            java.util.Iterator r8 = r0.iterator()     // Catch: java.lang.Throwable -> Lb0
                        L23:
                            boolean r0 = r8.hasNext()     // Catch: java.lang.Throwable -> Lb0
                            r7 = 0
                            if (r0 == 0) goto L5e
                            java.lang.Object r3 = r8.next()     // Catch: java.lang.Throwable -> Lb0
                            r0 = r3
                            X.0ymo r0 = (X.C1875110ymo) r0     // Catch: java.lang.Throwable -> Lb0
                            java.util.List<com.bytedance.creationkit.domainservice.model.Asset> r1 = r0.LIZ     // Catch: java.lang.Throwable -> Lb0
                            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb0
                            r0 = 10
                            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> Lb0
                            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lb0
                            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lb0
                        L42:
                            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> Lb0
                            if (r0 == 0) goto L56
                            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> Lb0
                            com.bytedance.creationkit.domainservice.model.Asset r0 = (com.bytedance.creationkit.domainservice.model.Asset) r0     // Catch: java.lang.Throwable -> Lb0
                            java.lang.String r0 = r0.getResourcePath()     // Catch: java.lang.Throwable -> Lb0
                            r2.add(r0)     // Catch: java.lang.Throwable -> Lb0
                            goto L42
                        L56:
                            boolean r0 = r2.contains(r5)     // Catch: java.lang.Throwable -> Lb0
                            if (r0 == 0) goto L23
                            if (r3 != 0) goto Lae
                        L5e:
                            java.util.Map<java.lang.String, kotlinx.coroutines.Job> r0 = r6.LIZJ     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Lb0
                            java.lang.Object r3 = r0.get(r5)     // Catch: java.lang.Throwable -> Lb0
                            kotlinx.coroutines.Job r3 = (kotlinx.coroutines.Job) r3     // Catch: java.lang.Throwable -> Lb0
                            if (r3 == 0) goto L95
                            java.lang.String r2 = "recommend_scheduler "
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb0
                            java.lang.String r0 = "cancel:"
                            r1.append(r0)     // Catch: java.lang.Throwable -> Lb0
                            r1.append(r5)     // Catch: java.lang.Throwable -> Lb0
                            r0 = 32
                            r1.append(r0)     // Catch: java.lang.Throwable -> Lb0
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lb0
                            X.C1874860ymP.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Lb0
                            boolean r0 = r3.isActive()     // Catch: java.lang.Throwable -> Lb0
                            if (r0 == 0) goto L8e
                            r0 = 1
                            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r3, r7, r0, r7)     // Catch: java.lang.Throwable -> Lb0
                        L8e:
                            java.util.Map<java.lang.String, kotlinx.coroutines.Job> r0 = r6.LIZJ     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Lb0
                            r0.remove(r5)     // Catch: java.lang.Throwable -> Lb0
                        L95:
                            java.util.Map<java.lang.String, X.0ymi> r0 = r6.LIZLLL     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Lb0
                            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> Lb0
                            X.0ymi r0 = (X.InterfaceC1875050ymi) r0     // Catch: java.lang.Throwable -> Lb0
                            if (r0 == 0) goto Lae
                            r0.release()     // Catch: java.lang.Throwable -> Lb0
                            java.util.Map<java.lang.String, X.0ymi> r0 = r6.LIZLLL     // Catch: java.lang.Throwable -> Lb0
                            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> Lb0
                            java.lang.Object r0 = r0.remove(r5)     // Catch: java.lang.Throwable -> Lb0
                            X.0ymi r0 = (X.InterfaceC1875050ymi) r0     // Catch: java.lang.Throwable -> Lb0
                        Lae:
                            monitor-exit(r4)
                            return
                        Lb0:
                            r0 = move-exception
                            monitor-exit(r4)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1875060ymj.run():void");
                    }
                });
            }
            ((CopyOnWriteArrayList) c1875090ymm.LIZIZ).remove(this);
            ((ConcurrentHashMap) c1875090ymm.LJ).remove(this);
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS373S0100000_37(this, 3));
        }
    }

    public final void LIZLLL() {
        C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("push[] taskCode:", Integer.valueOf(hashCode())));
        C1875090ymm c1875090ymm = this.LJIIIIZZ;
        synchronized (c1875090ymm.LIZIZ) {
            ((CopyOnWriteArrayList) c1875090ymm.LIZIZ).add(this);
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS373S0100000_37(this, 2));
            for (Asset asset : this.LIZ) {
                C1875260yn3 requestModel = this.LIZIZ;
                Intrinsics.checkNotNullParameter(asset, "asset");
                Intrinsics.checkNotNullParameter(requestModel, "requestModel");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C1875080yml(CoroutineExceptionHandler.Key, c1875090ymm, asset))), null, null, new RecommendSchedulerImpl$preload$2(c1875090ymm, requestModel, asset, this, null), 3, null);
            }
        }
    }

    public final void LIZJ(boolean z) {
        String str;
        String string;
        String string2;
        C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("mobMaterialProcess -- justExtraction = ", Boolean.valueOf(this.LIZLLL)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1875090ymm c1875090ymm = this.LJIIIIZZ;
        linkedHashMap.put("total_duration", String.valueOf(System.currentTimeMillis() - this.LJI));
        String str2 = "0";
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("success", str);
        linkedHashMap.put("count", String.valueOf(this.LIZ.size()));
        C1758280vkN c1758280vkN = (C1758280vkN) ((ConcurrentHashMap) c1875090ymm.LJ).get(this);
        if (c1758280vkN == null || (string = Integer.valueOf(c1758280vkN.LIZIZ).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("bim_result_count", string);
        C1758280vkN c1758280vkN2 = (C1758280vkN) ((ConcurrentHashMap) c1875090ymm.LJ).get(this);
        if (c1758280vkN2 != null && (string2 = Integer.valueOf(c1758280vkN2.LIZ).toString()) != null) {
            str2 = string2;
        }
        linkedHashMap.put("hit_cache_count", str2);
        AppEventUtils.LIZ("tools_edit_generic_template_process_materials", linkedHashMap);
        ((ConcurrentHashMap) this.LJIIIIZZ.LJ).remove(this);
    }

    public final void LIZIZ(final Asset asset, final Throwable e) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(e, "e");
        C1875090ymm c1875090ymm = this.LJIIIIZZ;
        synchronized (c1875090ymm.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[path, code, msg] | [");
            sb.append((Object) asset.getResourcePath());
            sb.append(", ");
            sb.append(-1);
            sb.append(", ");
            sb.append((Object) e.getMessage());
            sb.append(']');
            C1874860ymP.LIZIZ("recommend_scheduler ", StringBuilderCache.release(sb));
            if (((CopyOnWriteArrayList) this.LJFF).contains(asset)) {
                LIZJ(false);
                ((CopyOnWriteArrayList) c1875090ymm.LIZIZ).remove(this);
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0ymp
                    public final /* synthetic */ int b = -1;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1875110ymo this$0 = this.a;
                        int i = this.b;
                        Asset asset2 = asset;
                        Throwable e2 = e;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(asset2, "$asset");
                        Intrinsics.checkNotNullParameter(e2, "$e");
                        InterfaceC1875220ymz interfaceC1875220ymz = this$0.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((Object) asset2.getResourcePath());
                        sb2.append(" extract material feature error: ");
                        sb2.append((Object) e2.getMessage());
                        interfaceC1875220ymz.onError(i, StringBuilderCache.release(sb2));
                    }
                });
            }
        }
    }

    public final void LJ(Asset asset, final MaterialFeatureBean materialFeatureBean, final boolean z) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(materialFeatureBean, "materialFeatureBean");
        ((CopyOnWriteArrayList) this.LJII).add(materialFeatureBean);
        String resourcePath = asset.getResourcePath();
        if (((CopyOnWriteArrayList) this.LJFF).contains(asset)) {
            ((CopyOnWriteArrayList) this.LJFF).remove(asset);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish&remove: ");
            sb.append((Object) resourcePath);
            sb.append(",taskCode:");
            sb.append(hashCode());
            C1874860ymP.LIZ("recommend_scheduler ", StringBuilderCache.release(sb));
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0ymq
                @Override // java.lang.Runnable
                public final void run() {
                    C1875110ymo this$0 = this.a;
                    MaterialFeatureBean materialFeatureBean2 = materialFeatureBean;
                    boolean z2 = z;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(materialFeatureBean2, "$materialFeatureBean");
                    this$0.LIZJ.LJ(materialFeatureBean2.getAsset(), z2);
                }
            });
            if (((CopyOnWriteArrayList) this.LJFF).isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAllAssetsExtractFinish, size:");
                sb2.append(((CopyOnWriteArrayList) this.LJII).size());
                sb2.append(",taskCode:");
                sb2.append(hashCode());
                C1874860ymP.LIZJ("recommend_scheduler ", StringBuilderCache.release(sb2));
                AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS373S0100000_37(this, 4));
                LIZJ(true);
                if (this.LIZLLL) {
                    C1874860ymP.LIZ("recommend_scheduler ", "addAllScanTask, finish all extraction");
                    C1875090ymm c1875090ymm = this.LJIIIIZZ;
                    synchronized (c1875090ymm.LIZIZ) {
                        ((CopyOnWriteArrayList) c1875090ymm.LIZIZ).remove(this);
                    }
                    return;
                }
                if (!this.LIZIZ.LIZ.getIgnoreExtractError() && this.LIZ.size() != ((CopyOnWriteArrayList) this.LJII).size()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("assets.size != featureList.size, ");
                    sb3.append(this.LIZ.size());
                    sb3.append(" != ");
                    sb3.append(((CopyOnWriteArrayList) this.LJII).size());
                    throw new RuntimeException(StringBuilderCache.release(sb3));
                }
                Observable observableObserveOn = Observable.create(new AOSubscribeS375S0200000_37(this, this.LJIIIIZZ, 0)).observeOn(AndroidSchedulers.mainThread());
                C1875090ymm c1875090ymm2 = this.LJIIIIZZ;
                observableObserveOn.subscribe(new AConsumerS285S0200000_37(this, c1875090ymm2, 2), new AConsumerS285S0200000_37(this, c1875090ymm2, 3));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1875110ymo(C1875090ymm this$0, List<? extends Asset> assets, C1875260yn3 requestModel, InterfaceC1875220ymz recommendCallback, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(recommendCallback, "recommendCallback");
        this.LJIIIIZZ = this$0;
        this.LIZ = assets;
        this.LIZIZ = requestModel;
        this.LIZJ = recommendCallback;
        this.LIZLLL = z;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assets, 10));
        Iterator it = assets.iterator();
        while (it.hasNext()) {
            arrayList.add(((Asset) it.next()).getResourcePath());
        }
        this.LJ = arrayList;
        this.LJFF = new CopyOnWriteArrayList(this.LIZ);
        this.LJI = System.currentTimeMillis();
        this.LJII = new CopyOnWriteArrayList();
    }
}
