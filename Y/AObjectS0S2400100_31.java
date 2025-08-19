package Y;

import X.C1501000p3P;
import X.C1529280pn1;
import X.C1529290pn2;
import X.C406030FpG;
import android.net.Uri;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.builtin.BuiltInMetaManager;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.meta.MetaManager;
import com.bytedance.interaction.game.ext.goldenFinger.predefine.security.GoldenFingerFileValidate;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class AObjectS0S2400100_31 implements Function1 {
    public final int $t;
    public long j6;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S2400100_31 aObjectS0S2400100_31, Object obj) throws JSONException, NoSuchAlgorithmException, IOException {
        boolean z;
        String str;
        String str2;
        C1529290pn2 c1529290pn2;
        C1529290pn2 c1529290pn22;
        String strName;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            String filePath = response.getFilePath();
            ResourceFrom from = response.getFrom();
            ResourceFrom resourceFrom = ResourceFrom.BUILTIN;
            if (from != resourceFrom && response.getFrom() != ResourceFrom.GECKO) {
                z = false;
            } else {
                z = true;
            }
            if (response.getFrom() == resourceFrom && filePath != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS0S2400100_31.j6;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("assets://");
                sb.append(filePath);
                C406030FpG c406030FpG = new C406030FpG(StringBuilderCache.release(sb), z, jCurrentTimeMillis);
                ConcurrentHashMap<String, C406030FpG> concurrentHashMap = MetaManager.LJIIIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("builtin_path_");
                sb2.append(aObjectS0S2400100_31.s0);
                concurrentHashMap.put(StringBuilderCache.release(sb2), c406030FpG);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("matchRule", (List) aObjectS0S2400100_31.l2);
                pairArr[1] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
                ResourceFrom from2 = response.getFrom();
                if (from2 != null) {
                    strName = from2.name();
                } else {
                    strName = null;
                }
                pairArr[2] = TuplesKt.to("from", strName);
                C1501000p3P.LJ("interactive_predefine", "BuiltInMetaManager findTargetJsFile success", MapsKt__MapsKt.mapOf(pairArr));
                ((BuiltInMetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis, true, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "");
            } else {
                File file = new File(filePath);
                GoldenFingerFileValidate goldenFingerFileValidate = ((BuiltInMetaManager) aObjectS0S2400100_31.l3).LIZLLL;
                C1529280pn1 c1529280pn1 = (C1529280pn1) aObjectS0S2400100_31.l5;
                if (c1529280pn1 != null && (c1529290pn22 = c1529280pn1.LIZIZ) != null) {
                    str = c1529290pn22.LIZ;
                } else {
                    str = null;
                }
                goldenFingerFileValidate.getClass();
                GoldenFingerFileValidate.TypeEnum typeEnumLIZ = GoldenFingerFileValidate.LIZ(str);
                if (filePath != null && file.exists() && typeEnumLIZ != null) {
                    GoldenFingerFileValidate goldenFingerFileValidate2 = ((BuiltInMetaManager) aObjectS0S2400100_31.l3).LIZLLL;
                    C1529280pn1 c1529280pn12 = (C1529280pn1) aObjectS0S2400100_31.l5;
                    if (c1529280pn12 != null && (c1529290pn2 = c1529280pn12.LIZIZ) != null) {
                        str2 = c1529290pn2.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    goldenFingerFileValidate2.getClass();
                    boolean zLIZJ = GoldenFingerFileValidate.LIZJ(typeEnumLIZ, str2, file);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - aObjectS0S2400100_31.j6;
                    if (zLIZJ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("file://");
                        sb3.append(file.getPath());
                        MetaManager.LJIIIZ.put(aObjectS0S2400100_31.s0, new C406030FpG(StringBuilderCache.release(sb3), z, jCurrentTimeMillis2));
                        C1501000p3P.LJ("interactive_predefine", "BuiltInMetaManager findTargetJsFile success", MapsKt__MapsKt.mapOf(TuplesKt.to("matchRule", (List) aObjectS0S2400100_31.l2), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis2)), TuplesKt.to("from", response.getSourceType(response.getFrom()))));
                        ((BuiltInMetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis2, true, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "");
                    } else {
                        MetaManager.LJIIIZ.remove(aObjectS0S2400100_31.s0);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(filePath);
                        sb4.append('/');
                        sb4.append(aObjectS0S2400100_31.s1);
                        C1501000p3P.LJFF("interactive_predefine", "validateResult error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("filePath", StringBuilderCache.release(sb4))));
                        ((BuiltInMetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis2, false, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "validate error");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S2400100_31 aObjectS0S2400100_31, Object obj) throws JSONException, NoSuchAlgorithmException, IOException {
        boolean z;
        String str;
        String str2;
        String strName;
        C1529290pn2 c1529290pn2;
        C1529290pn2 c1529290pn22;
        String strName2;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSucceed()) {
            String filePath = response.getFilePath();
            ResourceFrom from = response.getFrom();
            ResourceFrom resourceFrom = ResourceFrom.BUILTIN;
            if (from != resourceFrom && response.getFrom() != ResourceFrom.GECKO) {
                z = false;
            } else {
                z = true;
            }
            if (response.getFrom() == resourceFrom && filePath != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS0S2400100_31.j6;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("assets://");
                sb.append(filePath);
                C406030FpG c406030FpG = new C406030FpG(StringBuilderCache.release(sb), z, jCurrentTimeMillis);
                ConcurrentHashMap<String, C406030FpG> concurrentHashMap = MetaManager.LJIIIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("builtin_path_");
                sb2.append(aObjectS0S2400100_31.s0);
                concurrentHashMap.put(StringBuilderCache.release(sb2), c406030FpG);
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("matchRule", (List) aObjectS0S2400100_31.l2);
                pairArr[1] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
                ResourceFrom from2 = response.getFrom();
                if (from2 != null) {
                    strName2 = from2.name();
                } else {
                    strName2 = null;
                }
                pairArr[2] = TuplesKt.to("from", strName2);
                C1501000p3P.LJ("interactive_predefine", "findTargetJsFile success", MapsKt__MapsKt.mapOf(pairArr));
                ((MetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis, true, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "");
            } else {
                File file = new File(filePath);
                GoldenFingerFileValidate goldenFingerFileValidate = ((MetaManager) aObjectS0S2400100_31.l3).LJFF;
                C1529280pn1 c1529280pn1 = (C1529280pn1) aObjectS0S2400100_31.l5;
                if (c1529280pn1 != null && (c1529290pn22 = c1529280pn1.LIZIZ) != null) {
                    str = c1529290pn22.LIZ;
                } else {
                    str = null;
                }
                goldenFingerFileValidate.getClass();
                GoldenFingerFileValidate.TypeEnum typeEnumLIZ = GoldenFingerFileValidate.LIZ(str);
                if (filePath != null && file.exists() && typeEnumLIZ != null) {
                    GoldenFingerFileValidate goldenFingerFileValidate2 = ((MetaManager) aObjectS0S2400100_31.l3).LJFF;
                    C1529280pn1 c1529280pn12 = (C1529280pn1) aObjectS0S2400100_31.l5;
                    if (c1529280pn12 != null && (c1529290pn2 = c1529280pn12.LIZIZ) != null) {
                        str2 = c1529290pn2.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    goldenFingerFileValidate2.getClass();
                    boolean zLIZJ = GoldenFingerFileValidate.LIZJ(typeEnumLIZ, str2, file);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - aObjectS0S2400100_31.j6;
                    if (zLIZJ) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("file://");
                        sb3.append(file.getPath());
                        MetaManager.LJIIIZ.put(aObjectS0S2400100_31.s0, new C406030FpG(StringBuilderCache.release(sb3), z, jCurrentTimeMillis2));
                        Pair[] pairArr2 = new Pair[3];
                        pairArr2[0] = TuplesKt.to("matchRule", (List) aObjectS0S2400100_31.l2);
                        pairArr2[1] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis2));
                        ResourceFrom from3 = response.getFrom();
                        if (from3 != null) {
                            strName = from3.name();
                        } else {
                            strName = null;
                        }
                        pairArr2[2] = TuplesKt.to("from", strName);
                        C1501000p3P.LJ("interactive_predefine", "findTargetJsFile success", MapsKt__MapsKt.mapOf(pairArr2));
                        ((MetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis2, true, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "");
                    } else {
                        MetaManager.LJIIIZ.remove(aObjectS0S2400100_31.s0);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(filePath);
                        sb4.append('/');
                        sb4.append(aObjectS0S2400100_31.s1);
                        C1501000p3P.LJFF("interactive_predefine", "validateResult error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("filePath", StringBuilderCache.release(sb4))));
                        ((MetaManager) aObjectS0S2400100_31.l3).LIZIZ().LIZ(aObjectS0S2400100_31.s0, jCurrentTimeMillis2, false, z, response.getSourceType(response.getFrom()), (Uri) aObjectS0S2400100_31.l4, "validate error");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.AObjectS0S2400100_31) (LINE:134414339) Y.AObjectS0S2400100_31.j6 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.String), (r0 I:Y.AObjectS0S2400100_31) (LINE:134414341) Y.AObjectS0S2400100_31.s0 java.lang.String, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.AObjectS0S2400100_31, java.lang.Object] */
    public AObjectS0S2400100_31(long j, long j2, String str, List<String> list, BuiltInMetaManager builtInMetaManager, Uri uri, C1529280pn1 c1529280pn1, String str2) {
        long j3;
        String str3;
        obj.$t = str2;
        obj.j6 = j3;
        obj.s0 = str3;
        obj.l2 = str;
        obj.l3 = list;
        obj.l4 = builtInMetaManager;
        obj.l5 = uri;
        obj.s1 = c1529280pn1;
        ?? obj = new Object();
    }
}
