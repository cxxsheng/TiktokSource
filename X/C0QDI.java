package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QDI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDI implements C0QD1, C0QDB {
    public final C0QD8 LIZ;
    public final C0QD1 LIZIZ;
    public C0QDB LIZJ;
    public final ProducerResStep LIZLLL;

    public final String LJFF(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(C1621630sBy.LJI().getAssets().open(str), "utf-8"));
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                bufferedReader.close();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
    }

    public C0QDI(C0QD8 createConfig, C0QD1 c0qd1) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = c0qd1;
        this.LIZLLL = ProducerResStep.LocalAssets;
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

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0QDR] */
    @Override // X.C0QDB
    public final void LIZIZ(final C668750Q4w request, final C408340Fsz modifiedRequestParams) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        if (this.LIZ.LIZIZ.LIZJ().LJ) {
            if (this.LIZ.LIZ.isEmpty()) {
                ?? r5 = new Object() { // from class: X.0QDR
                    public final void LIZIZ() {
                        this.LIZ.LIZLLL(request.LJ(), "LocalAssetsResProducer loadEntranceList success.");
                        this.LIZ.LJ(request, modifiedRequestParams);
                    }

                    public final void LIZ() {
                        this.LIZ.LIZLLL(request.LJ(), "LocalAssetsResProducer loadEntranceList failure.");
                        C0QDB c0qdb = this.LIZ.LIZJ;
                        if (c0qdb == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consumer");
                            c0qdb = null;
                        }
                        c0qdb.LIZIZ(request, modifiedRequestParams);
                    }
                };
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.LIZIZ.LIZIZ());
                    sb.append("entrance.json");
                    String strRelease = StringBuilderCache.release(sb);
                    LIZLLL(request.LJ(), "loadEntranceFile, path: " + strRelease);
                    List list = (List) GsonHelper.get().fromJson(LJFF(strRelease), new TypeToken<List<? extends C0QDS>>() { // from class: X.0QDY
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        this.LIZ.LIZ.clear();
                        this.LIZ.LIZ.addAll(list);
                        r5.LIZIZ();
                        return;
                    } else {
                        new Throwable("entranceList is null or empty!");
                        r5.LIZ();
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.res2.pro16.loc36", "loentfi", "java/lang/Throwable", ProfileManager.VERSION);
                    r5.LIZ();
                    return;
                }
            }
            LJ(request, modifiedRequestParams);
            return;
        }
        LIZLLL(request.LJ(), "localAssetsProducer is banned by setting!!!");
        C0QDB c0qdb = this.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZIZ(request, modifiedRequestParams);
    }

    public final void LJ(C668750Q4w c668750Q4w, C408340Fsz c408340Fsz) {
        boolean z;
        C0QDB c0qdb;
        Object next;
        String strRelease;
        String strLIZIZ;
        int iLJI = c668750Q4w.LJI();
        int i = c408340Fsz.LIZIZ;
        int i2 = c408340Fsz.LIZ;
        if (i2 != 0) {
            iLJI = i2;
        }
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            z = true;
            c0qdb = null;
            if (it.hasNext()) {
                next = it.next();
                C0QDS c0qds = (C0QDS) next;
                if (c0qds.LIZLLL() == iLJI && (c0qds.LIZJ() == 0 || c0qds.LIZJ() == i)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0QDS c0qds2 = (C0QDS) next;
        if (c0qds2 != null && (strLIZIZ = c0qds2.LIZIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZIZ.LIZIZ());
            sb.append(strLIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        C0Q5D c0q5dLJ = c668750Q4w.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get assets fileName: ");
        sb2.append(strRelease);
        sb2.append(", with request[ui_layout = ");
        sb2.append(c668750Q4w.LJI());
        sb2.append(", orientation = ");
        sb2.append(c668750Q4w.LIZIZ());
        sb2.append(']');
        LIZLLL(c0q5dLJ, StringBuilderCache.release(sb2));
        if (strRelease != null && strRelease.length() != 0) {
            z = false;
        }
        if (z) {
            C0QDB c0qdb2 = this.LIZJ;
            if (c0qdb2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
            } else {
                c0qdb = c0qdb2;
            }
            c0qdb.LIZIZ(c668750Q4w, c408340Fsz);
            return;
        }
        try {
            Object objFromJson = GsonHelper.get().fromJson(LJFF(strRelease), new TypeToken<LayoutConfigModel>() { // from class: X.0QDe
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            LayoutConfigModel layoutConfigModel = (LayoutConfigModel) objFromJson;
            LIZLLL(c668750Q4w.LJ(), "parse local assets file success.");
            C0QDB c0qdb3 = this.LIZJ;
            if (c0qdb3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                c0qdb3 = null;
            }
            c0qdb3.LIZJ(c668750Q4w, c408340Fsz, layoutConfigModel, this.LIZLLL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.res2.pro16.loc36", "loasslaycon", "java/lang/Throwable", ProfileManager.VERSION);
            C0Q5D c0q5dLJ2 = c668750Q4w.LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parse local assets file failed, throwable = ");
            sb3.append(th);
            LIZLLL(c0q5dLJ2, StringBuilderCache.release(sb3));
            C0QDB c0qdb4 = this.LIZJ;
            if (c0qdb4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
            } else {
                c0qdb = c0qdb4;
            }
            c0qdb.LIZIZ(c668750Q4w, c408340Fsz);
        }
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
