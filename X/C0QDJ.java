package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0QDJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDJ implements C0QD1, C0QDB {
    public final C0QDF LIZ;
    public final C0QD1 LIZIZ;
    public C0QDB LIZJ;
    public final ProducerResStep LIZLLL;

    public C0QDJ(C0QDF createConfig, C0QD1 c0qd1) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = c0qd1;
        this.LIZLLL = ProducerResStep.GeckoOffline;
    }

    public final void LIZLLL(C0Q5D c0q5d, String str) {
        StringBuilder sb = c0q5d.LIZ;
        sb.append("\n");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OffsetLayoutConfig step: ");
        sb2.append(this.LIZLLL);
        sb2.append(", content: ");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
    }

    public final String LJ(String str, List list) {
        String strJoinToString$default;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "_", null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        HashMap<String, String> map = this.LIZ.LIZ.get(str);
        if (map != null) {
            return map.get(strJoinToString$default);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0QDT] */
    @Override // X.C0QDB
    public final void LIZIZ(final C668750Q4w request, final C408340Fsz modifiedRequestParams) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        boolean z = this.LIZ.LIZJ.LIZJ().LIZJ;
        boolean zContains = this.LIZ.LIZJ.LIZJ().LIZLLL.contains(String.valueOf(request.LJI()));
        if (z && !zContains) {
            HashMap<String, HashMap<String, String>> map = this.LIZ.LIZ;
            final C0QDO c0qdo = new C0QDO(this, request, modifiedRequestParams);
            if (map.isEmpty()) {
                final ?? r3 = new InterfaceC670920QDf() { // from class: X.0QDT
                    @Override // X.InterfaceC670920QDf
                    public final void onSuccess() throws NumberFormatException {
                        this.LIZ.LIZLLL(request.LJ(), "GeckoOfflineResProducer loadReviewList success");
                        this.LIZ.LJFF(request, modifiedRequestParams, c0qdo);
                    }

                    @Override // X.InterfaceC670920QDf
                    public final void onFailed() {
                        this.LIZ.LIZLLL(request.LJ(), "GeckoOfflineResProducer loadReviewList Failed");
                        C0QDB c0qdb = this.LIZ.LIZJ;
                        if (c0qdb == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consumer");
                            c0qdb = null;
                        }
                        c0qdb.LIZIZ(request, modifiedRequestParams);
                    }
                };
                C0QD0 c0qd0LIZ = this.LIZ.LIZJ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZJ.getGeckoAccessKey());
                sb.append("offset/entrance.json");
                c0qd0LIZ.LIZIZ(StringBuilderCache.release(sb), new InterfaceC670960QDj() { // from class: X.0QDL
                    @Override // X.InterfaceC670960QDj
                    public final void onError(Throwable th) {
                        C0QDJ c0qdj = this.LIZ;
                        C0Q5D c0q5dLJ = request.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadOffsetConfigMapResource failed, throwable: ");
                        sb2.append(th);
                        c0qdj.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                        r3.onFailed();
                    }

                    @Override // X.InterfaceC670960QDj
                    public final void onSuccess(String str) {
                        HashMap<String, HashMap<String, String>> mapLIZIZ;
                        C0QDJ c0qdj = this.LIZ;
                        C0Q5D c0q5dLJ = request.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadGeckoOffsetLayoutConfigMap success, filePath: ");
                        sb2.append(str);
                        c0qdj.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                        if (str != null) {
                            C0QDJ c0qdj2 = this.LIZ;
                            C668750Q4w c668750Q4w = request;
                            InterfaceC670920QDf interfaceC670920QDf = r3;
                            c0qdj2.getClass();
                            try {
                                C0QDW c0qdw = (C0QDW) GsonHelper.get().fromJson(GsonHelper.get().newJsonReader(new FileReader(str)), new TypeToken<C0QDW>() { // from class: X.0QDh
                                }.getType());
                                HashMap<String, String> mapLIZ = null;
                                if (c0qdw != null) {
                                    mapLIZIZ = c0qdw.LIZIZ();
                                    mapLIZ = c0qdw.LIZ();
                                } else {
                                    mapLIZIZ = null;
                                }
                                if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                                    c0qdj2.LIZ.LIZ.clear();
                                    c0qdj2.LIZ.LIZ.putAll(mapLIZIZ);
                                    interfaceC670920QDf.onSuccess();
                                } else {
                                    new Throwable("offsetConfigMap is null or empty!");
                                    interfaceC670920QDf.onFailed();
                                }
                                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                                    c0qdj2.LIZ.LIZIZ.clear();
                                    c0qdj2.LIZ.LIZIZ.putAll(mapLIZ);
                                    interfaceC670920QDf.onSuccess();
                                    return;
                                } else {
                                    new Throwable("offsetUIFeatureMap is null or empty!");
                                    interfaceC670920QDf.onFailed();
                                    return;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.offset.OffsetLayoutConfigGeckoOfflineResProducer", "parseGeckoOffsetLayoutConfiMap", "java/lang/Throwable", ProfileManager.VERSION);
                                c0qdj2.LIZLLL(c668750Q4w.LJ(), "parseReviewList failed, throwable = " + th);
                                interfaceC670920QDf.onFailed();
                                return;
                            }
                        }
                        InterfaceC670920QDf interfaceC670920QDf2 = r3;
                        new Throwable("offsetConfigMap filePath is null!");
                        interfaceC670920QDf2.onFailed();
                    }
                });
                return;
            }
            LJFF(request, modifiedRequestParams, c0qdo);
            return;
        }
        C0Q5D c0q5dLJ = request.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("geckoOfflineProducer is banned by setting!!! ui_layout = ");
        sb2.append(request.LJI());
        sb2.append(", geckoOfflineEnable = ");
        sb2.append(z);
        sb2.append(", isDisableUILayout = ");
        sb2.append(zContains);
        sb2.append(", disableUILayoutList = ");
        sb2.append(this.LIZ.LIZJ.LIZJ().LIZLLL);
        LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
        C0QDB c0qdb = this.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZIZ(request, modifiedRequestParams);
    }

    @Override // X.C0QD1
    public final void LIZ(C668750Q4w request, C408340Fsz modifiedRequestParams, C0QDB consumer) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        C0QD1 c0qd1 = this.LIZIZ;
        if (c0qd1 != null) {
            c0qd1.LIZ(request, modifiedRequestParams, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    public final void LJFF(final C668750Q4w c668750Q4w, C408340Fsz c408340Fsz, final C0QDO c0qdo) throws NumberFormatException {
        int iLJI = c668750Q4w.LJI();
        int i = c408340Fsz.LIZ;
        if (i != 0) {
            iLJI = i;
        }
        List listLJFF = c668750Q4w.LJFF();
        C0Q5D c0q5dLJ = c668750Q4w.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadGeckoOffsetLayoutLayoutConfigByUIFeature uiFeatures(from server data): ");
        sb.append(listLJFF);
        LIZLLL(c0q5dLJ, StringBuilderCache.release(sb));
        Map<Integer, List<Integer>> map = c408340Fsz.LIZJ;
        if (map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<Integer> list = c408340Fsz.LIZJ.get(Integer.valueOf(iLJI));
            if (listLJFF != null) {
                arrayList.addAll(listLJFF);
            }
            if (list != null) {
                arrayList.addAll(list);
            }
            C0Q5D c0q5dLJ2 = c668750Q4w.LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadGeckoOffsetLayoutLayoutConfigByUIFeature offsetUIFeatureList(from client inject data): ");
            sb2.append(list);
            LIZLLL(c0q5dLJ2, StringBuilderCache.release(sb2));
            listLJFF = CollectionsKt___CollectionsKt.sorted(arrayList);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJ = LJ(String.valueOf(iLJI), listLJFF);
        objectRef.element = LJ;
        if (LJ == 0) {
            ArrayList arrayList2 = new ArrayList();
            if (listLJFF != null) {
                Iterator<T> it = listLJFF.iterator();
                while (it.hasNext()) {
                    String str = this.LIZ.LIZIZ.get(String.valueOf(((Number) it.next()).intValue()));
                    if (str != null) {
                        int i2 = Integer.parseInt(str);
                        if (!arrayList2.contains(Integer.valueOf(i2))) {
                            arrayList2.add(Integer.valueOf(i2));
                        }
                    }
                }
            }
            CollectionsKt__MutableCollectionsJVMKt.sort(arrayList2);
            objectRef.element = LJ(String.valueOf(iLJI), arrayList2);
            listLJFF = arrayList2;
        }
        if (objectRef.element == 0) {
            objectRef.element = LJ("common", listLJFF);
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            C0QD0 c0qd0LIZ = this.LIZ.LIZJ.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ.LIZJ.getGeckoAccessKey());
            sb3.append("offset/");
            sb3.append((String) objectRef.element);
            c0qd0LIZ.LIZIZ(StringBuilderCache.release(sb3), new InterfaceC670960QDj() { // from class: X.0QDP
                @Override // X.InterfaceC670960QDj
                public final void onError(Throwable th) {
                    C0QDJ c0qdj = this.LIZ;
                    C0Q5D c0q5dLJ3 = c668750Q4w.LJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("loadGeckoLayoutConfig failed, fileName: ");
                    sb4.append(objectRef.element);
                    sb4.append(", throwable: ");
                    sb4.append(th);
                    c0qdj.LIZLLL(c0q5dLJ3, StringBuilderCache.release(sb4));
                    c0qdo.onFailed(th);
                }

                @Override // X.InterfaceC670960QDj
                public final void onSuccess(String str2) {
                    C0QDJ c0qdj = this.LIZ;
                    C0Q5D c0q5dLJ3 = c668750Q4w.LJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("loadGeckoLayoutConfig success, filePath: ");
                    sb4.append(str2);
                    c0qdj.LIZLLL(c0q5dLJ3, StringBuilderCache.release(sb4));
                    if (str2 != null) {
                        C0QDJ c0qdj2 = this.LIZ;
                        C668750Q4w c668750Q4w2 = c668750Q4w;
                        C0QDZ c0qdz = c0qdo;
                        c0qdj2.getClass();
                        try {
                            Object objFromJson = GsonHelper.get().fromJson(GsonHelper.get().newJsonReader(new FileReader(str2)), new TypeToken<LayoutConfigModel>() { // from class: X.0QDb
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            c0qdj2.LIZLLL(c668750Q4w2.LJ(), "parseGeckoLayoutConfig success");
                            c0qdz.LIZ((LayoutConfigModel) objFromJson);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.offset.OffsetLayoutConfigGeckoOfflineResProducer", "pageclayconfi", "java/lang/Throwable", ProfileManager.VERSION);
                            c0qdj2.LIZLLL(c668750Q4w2.LJ(), "parseGeckoLayoutConfig failed");
                            c0qdz.onFailed(th);
                            return;
                        }
                    }
                    c0qdo.onFailed(new Throwable("loadGeckoLayoutConfig, filePath is null"));
                }
            });
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("targetFileName is null or empty, fileName: ");
        sb4.append((String) objectRef.element);
        c0qdo.onFailed(new Throwable(StringBuilderCache.release(sb4)));
    }

    @Override // X.C0QDB
    public final void LIZJ(C668750Q4w request, C408340Fsz modifiedRequestParams, LayoutConfigModel layoutConfigModel, ProducerResStep step) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        Intrinsics.checkNotNullParameter(layoutConfigModel, "layoutConfigModel");
        Intrinsics.checkNotNullParameter(step, "step");
        C0QDB c0qdb = this.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZJ(request, modifiedRequestParams, layoutConfigModel, step);
    }
}
