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
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QDH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDH implements C0QD1, C0QDB {
    public final C0QDE LIZ;
    public final C0QD1 LIZIZ;
    public C0QDB LIZJ;
    public final ProducerResStep LIZLLL;

    public final String LJI(String str) throws IOException {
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

    public C0QDH(C0QDE createConfig, C0QD1 c0qd1) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = c0qd1;
        this.LIZLLL = ProducerResStep.LocalAssets;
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

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0QDV] */
    @Override // X.C0QDB
    public final void LIZIZ(final C668750Q4w request, final C408340Fsz modifiedRequestParams) throws NumberFormatException {
        HashMap<String, HashMap<String, String>> mapLIZIZ;
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        C0QDB c0qdb = null;
        HashMap<String, String> mapLIZ = null;
        if (this.LIZ.LIZJ.LIZJ().LJ) {
            if (this.LIZ.LIZ.isEmpty()) {
                ?? r5 = new Object() { // from class: X.0QDV
                    public final void LIZ() {
                        this.LIZ.LIZLLL(request.LJ(), "LocalAssetsResProducer loadEntranceList failure.");
                        C0QDB c0qdb2 = this.LIZ.LIZJ;
                        if (c0qdb2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("consumer");
                            c0qdb2 = null;
                        }
                        c0qdb2.LIZIZ(request, modifiedRequestParams);
                    }
                };
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.LIZJ.LIZIZ());
                    sb.append("offset/entrance.json");
                    String strRelease = StringBuilderCache.release(sb);
                    LIZLLL(request.LJ(), "loadOffsetEntranceFile, path: " + strRelease);
                    C0QDW c0qdw = (C0QDW) GsonHelper.get().fromJson(LJI(strRelease), new TypeToken<C0QDW>() { // from class: X.0QDi
                    }.getType());
                    if (c0qdw != null) {
                        mapLIZIZ = c0qdw.LIZIZ();
                        mapLIZ = c0qdw.LIZ();
                    } else {
                        mapLIZIZ = null;
                    }
                    if (mapLIZIZ == null || mapLIZIZ.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        this.LIZ.LIZ.clear();
                        this.LIZ.LIZ.putAll(mapLIZIZ);
                        LIZLLL(request.LJ(), "LocalAssetsResProducer loadEntranceList success.");
                        LJFF(request, modifiedRequestParams);
                    } else {
                        new Throwable("offsetConfigMap is null or empty!");
                        r5.LIZ();
                    }
                    if (mapLIZ != null && !mapLIZ.isEmpty()) {
                        this.LIZ.LIZIZ.clear();
                        this.LIZ.LIZIZ.putAll(mapLIZ);
                        LIZLLL(request.LJ(), "LocalAssetsResProducer loadEntranceList success.");
                        LJFF(request, modifiedRequestParams);
                        return;
                    }
                    new Throwable("offsetUIFeatureMap is null or empty!");
                    r5.LIZ();
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.mul3.lay4.offset.OffsetLayoutConfigLocalAssetsResProducer", "loadOffsetEntranceFile", "java/lang/Throwable", ProfileManager.VERSION);
                    r5.LIZ();
                    return;
                }
            }
            LJFF(request, modifiedRequestParams);
            return;
        }
        LIZLLL(request.LJ(), "localAssetsProducer is banned by setting!!!");
        C0QDB c0qdb2 = this.LIZJ;
        if (c0qdb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            c0qdb = c0qdb2;
        }
        c0qdb.LIZIZ(request, modifiedRequestParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[PHI: r0
      0x00c8: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v26 java.lang.String), (r0v28 java.lang.String) binds: [B:16:0x006d, B:28:0x00bb, B:30:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C668750Q4w r9, X.C408340Fsz r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QDH.LJFF(X.0Q4w, X.0Fsz):void");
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
