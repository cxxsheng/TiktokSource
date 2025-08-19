package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19954212vZ extends AbstractC19939512tC {
    public boolean LJIJJ;
    public WeakReference<Aweme> LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public JSONObject LJJI;
    public boolean LJJIFFI;
    public ArrayList<String> LJJII;

    @Override // X.AbstractC19939512tC
    public final Aweme LJIIJJI() {
        WeakReference<Aweme> weakReference = this.LJIJJLI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.AbstractC19939512tC
    public final ConcurrentHashMap<String, Object> LJIIIZ() {
        Aweme awemeLJIIJJI;
        if (!this.LJIL && (awemeLJIIJJI = LJIIJJI()) != null) {
            synchronized (this) {
                if (!this.LJIL) {
                    this.LJIIJ = LJJIIJZLJL(awemeLJIIJJI);
                }
                this.LJIL = true;
            }
        }
        return this.LJIIJ;
    }

    @Override // X.AbstractC19939512tC
    public final JSONObject LJIILLIIL() {
        String str;
        if (!this.LJJ) {
            this.LJJ = true;
            Object objLIZLLL = LIZLLL("eco_sati_score");
            if ((objLIZLLL instanceof String) && (str = (String) objLIZLLL) != null && str.length() > 0 && (true ^ StringsKt__StringsKt.isBlank(str))) {
                this.LJJI = new JSONObject(str);
            }
        }
        return this.LJJI;
    }

    @Override // X.C0ISC
    public final JSONObject LJIIIIZZ() throws JSONException {
        JSONObject jSONObjectLJIIIIZZ = super.LJIIIIZZ();
        jSONObjectLJIIIIZZ.putOpt("aidKey", this.LIZIZ);
        jSONObjectLJIIIIZZ.putOpt("requestId", this.LJ);
        jSONObjectLJIIIIZZ.putOpt("enterFrom", this.LJFF);
        jSONObjectLJIIIIZZ.putOpt("displayBeginTimeMs", Long.valueOf(this.LJI));
        jSONObjectLJIIIIZZ.putOpt("fromActionType", this.LJII);
        jSONObjectLJIIIIZZ.putOpt("isStartLoadmore", Integer.valueOf(this.LJIIIIZZ));
        ConcurrentHashMap<String, Object> concurrentHashMapLJIIIZ = LJIIIZ();
        if (concurrentHashMapLJIIIZ != null && (!concurrentHashMapLJIIIZ.isEmpty())) {
            jSONObjectLJIIIIZZ.putOpt("cloud_features", JSONObject.wrap(concurrentHashMapLJIIIZ));
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LJIIJJI;
        if (concurrentHashMap != null && (!concurrentHashMap.isEmpty())) {
            jSONObjectLJIIIIZZ.putOpt("smart_results", JSONObject.wrap(concurrentHashMap));
        }
        return jSONObjectLJIIIIZZ;
    }

    @Override // X.AbstractC19939512tC
    public final List<String> LJIIZILJ() {
        String str;
        if (!this.LJJIFFI) {
            this.LJJIFFI = true;
            Object objLIZLLL = LIZLLL("eco_tag_list");
            if ((objLIZLLL instanceof String) && (str = (String) objLIZLLL) != null) {
                if (str.length() > 0 && (true ^ StringsKt__StringsKt.isBlank(str))) {
                    JSONArray jSONArray = new JSONArray(str);
                    ArrayList<String> arrayList = new ArrayList<>();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(String.valueOf(jSONArray.optInt(i)));
                    }
                    this.LJJII = arrayList;
                }
            }
        }
        return this.LJJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19954212vZ(String aidKey) {
        super(aidKey);
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C0ISC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(org.json.JSONObject r7) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19954212vZ.LIZJ(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.concurrent.ConcurrentHashMap LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme r17) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19954212vZ.LJJIIJZLJL(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.concurrent.ConcurrentHashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0474 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0486 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0496 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04a6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04b6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04c6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04d6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x04e6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04f6 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0506 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0516 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0526 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0538 A[Catch: all -> 0x0545, TryCatch #4 {all -> 0x0545, blocks: (B:150:0x046a, B:152:0x0474, B:153:0x0479, B:155:0x0486, B:156:0x048b, B:158:0x0496, B:159:0x049b, B:161:0x04a6, B:162:0x04ab, B:164:0x04b6, B:165:0x04bb, B:167:0x04c6, B:168:0x04cb, B:170:0x04d6, B:171:0x04db, B:173:0x04e6, B:174:0x04eb, B:176:0x04f6, B:177:0x04fb, B:179:0x0506, B:180:0x050b, B:182:0x0516, B:183:0x051b, B:185:0x0526, B:186:0x052b, B:188:0x0538, B:189:0x053d), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC19939512tC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.android.ugc.aweme.feed.model.Aweme r49) {
        /*
            Method dump skipped, instructions count: 1419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19954212vZ.LJJI(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
