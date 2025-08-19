package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QDK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDK implements C0QD1, C0QDB {
    public final C0QD9 LIZ;
    public final C0QD1 LIZIZ;
    public C0QDB LIZJ;
    public final ProducerResStep LIZLLL;

    public C0QDK(C0QD9 createConfig, C0QD1 c0qd1) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = c0qd1;
        this.LIZLLL = ProducerResStep.GeckoOffline;
    }

    public final void LIZLLL(C0Q5D c0q5d, String str) {
        StringBuilder sb = c0q5d.LIZ;
        sb.append("\n");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("step: ");
        sb2.append(this.LIZLLL);
        sb2.append(", content: ");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0QDU] */
    @Override // X.C0QDB
    public final void LIZIZ(final C668750Q4w request, final C408340Fsz modifiedRequestParams) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        boolean z = this.LIZ.LIZIZ.LIZJ().LIZJ;
        boolean zContains = this.LIZ.LIZIZ.LIZJ().LIZLLL.contains(String.valueOf(request.LJI()));
        if (z && !zContains) {
            List<C0QDS> list = this.LIZ.LIZ;
            final C0QDN c0qdn = new C0QDN(this, request, modifiedRequestParams);
            if (list.isEmpty()) {
                final ?? r3 = new InterfaceC670930QDg() { // from class: X.0QDU
                    @Override // X.InterfaceC670930QDg
                    public final void onSuccess() {
                        this.LIZ.LIZLLL(request.LJ(), "GeckoOfflineResProducer loadReviewList success");
                        this.LIZ.LJ(request, modifiedRequestParams, c0qdn);
                    }

                    @Override // X.InterfaceC670930QDg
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
                System.currentTimeMillis();
                C0QD0 c0qd0LIZ = this.LIZ.LIZIZ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.LIZIZ.getGeckoAccessKey());
                sb.append("entrance.json");
                c0qd0LIZ.LIZIZ(StringBuilderCache.release(sb), new InterfaceC670960QDj() { // from class: X.0QDM
                    @Override // X.InterfaceC670960QDj
                    public final void onError(Throwable th) {
                        C0QDK c0qdk = this.LIZ;
                        C0Q5D c0q5dLJ = request.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadReviewListResource failed, throwable: ");
                        sb2.append(th);
                        c0qdk.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                        r3.onFailed();
                    }

                    @Override // X.InterfaceC670960QDj
                    public final void onSuccess(String str) {
                        C0QDK c0qdk = this.LIZ;
                        C0Q5D c0q5dLJ = request.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadReviewListResource success, filePath: ");
                        sb2.append(str);
                        c0qdk.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                        if (str != null) {
                            C0QDK c0qdk2 = this.LIZ;
                            C668750Q4w c668750Q4w = request;
                            InterfaceC670930QDg interfaceC670930QDg = r3;
                            c0qdk2.getClass();
                            System.currentTimeMillis();
                            try {
                                List list2 = (List) GsonHelper.get().fromJson(GsonHelper.get().newJsonReader(new FileReader(str)), new TypeToken<List<? extends C0QDS>>() { // from class: X.0QDX
                                }.getType());
                                if (list2 != null && !list2.isEmpty()) {
                                    c0qdk2.LIZ.LIZ.clear();
                                    c0qdk2.LIZ.LIZ.addAll(list2);
                                    interfaceC670930QDg.onSuccess();
                                    return;
                                } else {
                                    new Throwable("reviewList is null or empty!");
                                    interfaceC670930QDg.onFailed();
                                    return;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.res2.pro16.gec12", "pageclayconrev2li", "java/lang/Throwable", ProfileManager.VERSION);
                                c0qdk2.LIZLLL(c668750Q4w.LJ(), "parseReviewList failed, throwable = " + th);
                                interfaceC670930QDg.onFailed();
                                return;
                            }
                        }
                        InterfaceC670930QDg interfaceC670930QDg2 = r3;
                        new Throwable("reviewList filePath is null!");
                        interfaceC670930QDg2.onFailed();
                    }
                });
                return;
            }
            LJ(request, modifiedRequestParams, c0qdn);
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
        sb2.append(this.LIZ.LIZIZ.LIZJ().LIZLLL);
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

    public final void LJ(final C668750Q4w c668750Q4w, C408340Fsz c408340Fsz, final C0QDN c0qdn) {
        final String strLIZIZ;
        Object next;
        int iLJI = c668750Q4w.LJI();
        int i = c408340Fsz.LIZIZ;
        int i2 = c408340Fsz.LIZ;
        if (i2 != 0) {
            iLJI = i2;
        }
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            strLIZIZ = null;
            if (it.hasNext()) {
                next = it.next();
                C0QDS c0qds = (C0QDS) next;
                if (c0qds.LIZLLL() == iLJI && (c0qds.LIZJ() == 0 || c0qds.LIZJ() == i)) {
                    if (Intrinsics.areEqual(c0qds.LIZ(), "") || Intrinsics.areEqual(c0qds.LIZ(), "android")) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C0QDS c0qds2 = (C0QDS) next;
        if (c0qds2 != null && (strLIZIZ = c0qds2.LIZIZ()) != null && strLIZIZ.length() != 0) {
            C0QD0 c0qd0LIZ = this.LIZ.LIZIZ.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ.getGeckoAccessKey());
            sb.append(strLIZIZ);
            c0qd0LIZ.LIZIZ(StringBuilderCache.release(sb), new InterfaceC670960QDj() { // from class: X.0QDQ
                @Override // X.InterfaceC670960QDj
                public final void onError(Throwable th) {
                    C0QDK c0qdk = this.LIZ;
                    C0Q5D c0q5dLJ = c668750Q4w.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadGeckoLayoutConfig failed, fileName: ");
                    sb2.append(strLIZIZ);
                    sb2.append(", throwable: ");
                    sb2.append(th);
                    c0qdk.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                    c0qdn.onFailed(th);
                }

                @Override // X.InterfaceC670960QDj
                public final void onSuccess(String str) {
                    C0QDK c0qdk = this.LIZ;
                    C0Q5D c0q5dLJ = c668750Q4w.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadGeckoLayoutConfig success, filePath: ");
                    sb2.append(str);
                    c0qdk.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
                    if (str != null) {
                        C0QDK c0qdk2 = this.LIZ;
                        C668750Q4w c668750Q4w2 = c668750Q4w;
                        InterfaceC670870QDa interfaceC670870QDa = c0qdn;
                        c0qdk2.getClass();
                        try {
                            Object objFromJson = GsonHelper.get().fromJson(GsonHelper.get().newJsonReader(new FileReader(str)), new TypeToken<LayoutConfigModel>() { // from class: X.0QDd
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            c0qdk2.LIZLLL(c668750Q4w2.LJ(), "parseGeckoLayoutConfig success");
                            interfaceC670870QDa.LIZ((LayoutConfigModel) objFromJson);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.res2.pro16.gec12", "pageclayconfi", "java/lang/Throwable", ProfileManager.VERSION);
                            c0qdk2.LIZLLL(c668750Q4w2.LJ(), "parseGeckoLayoutConfig failed");
                            interfaceC670870QDa.onFailed(th);
                            return;
                        }
                    }
                    c0qdn.onFailed(new Throwable("loadGeckoLayoutConfig, filePath is null"));
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("targetFileName is null or empty, fileName: ");
        sb2.append(strLIZIZ);
        sb2.append(", reviewList: ");
        sb2.append(this.LIZ.LIZ);
        c0qdn.onFailed(new Throwable(StringBuilderCache.release(sb2)));
    }

    @Override // X.C0QDB
    public final void LIZJ(C668750Q4w request, C408340Fsz modifiedRequestParams, LayoutConfigModel layoutConfig, ProducerResStep step) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(step, "step");
        C0QDB c0qdb = this.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZJ(request, modifiedRequestParams, layoutConfig, step);
    }
}
