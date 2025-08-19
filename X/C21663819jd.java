package X;

import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.bytedance.applog.monitor.exception.ExceptionScene;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.19jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663819jd extends AbstractC21662819jT {
    public static final List<String> LJIIJJI = Collections.singletonList("Sender");
    public final long[] LJFF;
    public final ConcurrentHashMap<String, C21664019jf> LJI;
    public final C21670419kh LJII;
    public final String LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;

    @Override // X.AbstractC21662819jT
    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC21662819jT
    public final long[] LJ() {
        return this.LJFF;
    }

    @Override // X.AbstractC21662819jT
    public final boolean LJFF() {
        return !this.LIZJ;
    }

    @Override // X.AbstractC21662819jT
    public final long LJI() {
        if (this.LJII != null) {
            C21667219kB c21667219kB = this.LIZ.d.LJIIJJI;
            if (c21667219kB != null && c21667219kB.LJII) {
                long jLIZIZ = this.LIZ.d.LIZIZ();
                if (jLIZIZ <= this.LJII.LIZLLL) {
                    return jLIZIZ;
                }
            }
            return this.LJII.LIZLLL;
        }
        return this.LIZ.d.LIZIZ();
    }

    public C21663819jd(C21664819jn c21664819jn) {
        super(c21664819jn);
        this.LJFF = new long[]{ImSdkSlowDbOpCostLimitSettings.DEFAULT};
        this.LJI = new ConcurrentHashMap<>();
        this.LJIIIZ = 0L;
        this.LJIIJ = 0;
        this.LJII = null;
        this.LJIIIIZZ = "Sender";
    }

    public final C21664019jf LJII(String str) {
        if (!C12ZC.LJII(str)) {
            try {
                str = Uri.parse(str).getHost();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.eng.Sender", "ghos", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (!this.LJI.containsKey(str)) {
            ConcurrentHashMap<String, C21664019jf> concurrentHashMap = this.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIIIIZZ);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            concurrentHashMap.put(str, new C21664019jf(StringBuilderCache.release(sb), this.LIZ.d, this.LJII));
        }
        C21664019jf c21664019jf = this.LJI.get(str);
        this.LIZ.c.LJJLIL.LIZLLL(0, LJIIJJI, "{} congestion for host:{} is {}", this.LJIIIIZZ, str, c21664019jf);
        return c21664019jf;
    }

    @Override // X.AbstractC21662819jT
    public final synchronized boolean LIZJ(int i) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21664819jn c21664819jn = this.LIZ;
        C21665419jt c21665419jt = c21664819jn.k;
        C21668519kO c21668519kO = c21664819jn.c.LJJLIL;
        List<String> list = LJIIJJI;
        Object[] objArr = new Object[4];
        boolean z = false;
        objArr[0] = this.LJIIIIZZ;
        objArr[1] = Long.valueOf(jCurrentTimeMillis);
        if (c21665419jt != null) {
            str = c21665419jt.LJIIIIZZ;
        } else {
            str = "null";
        }
        objArr[2] = str;
        objArr[3] = Integer.valueOf(i);
        c21668519kO.LJFF(0, list, "{} start doWork curTs={}, curSid={}, requestFrom={}", objArr);
        if (this.LIZ.c.LJJI && !this.LIZ.c.LJJIFFI) {
            C20469814wX.LIZJ.LJI(ExceptionScene.DataUpload);
            this.LIZ.c.LJJLIL.LJIIJ(0, list, "{} not send events in tourist mode", this.LJIIIIZZ);
            return true;
        }
        if (c21665419jt != null) {
            c21665419jt.LIZJ();
        }
        C21664719jm c21664719jmLJI = this.LIZ.LJI();
        C21661419jF c21661419jF = this.LIZ.h;
        if (c21661419jF.LIZJ) {
            JSONObject jSONObjectLIZ = c21661419jF.LIZ();
            C0WQH.LIZ(jSONObjectLIZ);
            InterfaceC21418218l7 interfaceC21418218l7 = this.LIZ.c.LJIILL;
            if (interfaceC21418218l7 != null) {
                try {
                    ((C21659319iu) interfaceC21418218l7).LIZ(jSONObjectLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.app1.eng.Sender", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                    this.LIZ.c.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
                    this.LIZ.c.LJJLIL.LJIILLIIL(LJIIJJI, "header custom callback updateHeader error", th, new Object[0]);
                    this.LIZ.c.LJJJJL.LJIIJJI("Sender IHeaderCustomTimelyCallback updateHeader failed", th, true);
                }
            }
            C21670419kh c21670419kh = this.LJII;
            if (c21670419kh != null && c21670419kh.LIZ != -1) {
                c21664719jmLJI.LJIILL(jSONObjectLIZ, c21670419kh, i);
            } else {
                c21664719jmLJI.LJIILJJIL(jSONObjectLIZ, c21670419kh, i, this.LIZ.c.LJJJIL);
            }
            if (this.LJIIIZ > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= this.LJIIIZ) {
                this.LIZ.c.LJJLIL.LJFF(0, LJIIJJI, "{} work is timeout, will not do send.", this.LJIIIIZZ);
            } else if (!C21657419ib.LJFF) {
                LJIIJ(i, jCurrentTimeMillis);
            } else {
                while (LJIIJ(i, jCurrentTimeMillis)) {
                }
            }
            z = true;
        } else {
            this.LIZ.c.LJJJJL.LJIIJJI("Sender failed due to invalid did", null, true);
            C20469814wX.LIZJ.LIZLLL(ExceptionScene.DataUpload);
        }
        return z;
    }

    public C21663819jd(C21664819jn c21664819jn, C21670419kh c21670419kh) {
        super(c21664819jn);
        long[] jArr = {ImSdkSlowDbOpCostLimitSettings.DEFAULT};
        this.LJFF = jArr;
        this.LJI = new ConcurrentHashMap<>();
        this.LJIIIZ = 0L;
        this.LJIIJ = 0;
        this.LJII = c21670419kh;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sender_p_");
        sb.append(c21670419kh.LIZ);
        this.LJIIIIZZ = StringBuilderCache.release(sb);
        long j = c21670419kh.LIZLLL;
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            jArr[0] = j;
        }
    }

    public final void LJIIJJI(C21664619jl c21664619jl, boolean z) {
        InterfaceC21664419jj interfaceC21664419jjLIZIZ;
        C21664719jm c21664719jmLJI = this.LIZ.LJI();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            arrayList.add(c21664619jl);
        } else {
            arrayList2.add(c21664619jl);
        }
        ((C21668519kO) c21664719jmLJI.LJII()).LJFF(5, null, "setResult: del -> {}, fail -> {}", arrayList, arrayList2);
        Iterator it = arrayList2.iterator();
        ArrayList arrayList3 = new ArrayList();
        C21664919jo c21664919jo = c21664719jmLJI.LIZ.c;
        if (c21664919jo.LJJJJJ == null) {
            interfaceC21664419jjLIZIZ = C21664319ji.LIZ.LIZIZ(new Object[0]);
        } else {
            interfaceC21664419jjLIZIZ = c21664919jo.LJJJJJ;
        }
        while (it.hasNext()) {
            C21664619jl c21664619jl2 = (C21664619jl) it.next();
            long jLIZ = interfaceC21664419jjLIZIZ.LIZ();
            if (jLIZ > 0 && Math.abs(System.currentTimeMillis() - c21664619jl2.b) >= jLIZ) {
                arrayList.add(c21664619jl2);
                arrayList3.add(c21664619jl2);
                it.remove();
            } else {
                int maxRetryTimes = interfaceC21664419jjLIZIZ.getMaxRetryTimes();
                if (maxRetryTimes >= 0 && c21664619jl2.y >= maxRetryTimes) {
                    arrayList.add(c21664619jl2);
                    arrayList3.add(c21664619jl2);
                    it.remove();
                }
            }
        }
        try {
            SQLiteDatabase writableDatabase = c21664719jmLJI.LIZIZ.getWritableDatabase();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C21664619jl c21664619jl3 = (C21664619jl) it2.next();
                int iDelete = writableDatabase.delete("pack", "_id = ?", new String[]{String.valueOf(c21664619jl3.a)});
                if (iDelete <= 0) {
                    ((C21668519kO) c21664719jmLJI.LJII()).LJIJI("delete from db failed, pack: {}, rows: {}", c21664619jl3, Integer.valueOf(iDelete));
                    c21664719jmLJI.LIZ.c.LJJJJL.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
                    C21671519ks c21671519ks = c21664719jmLJI.LIZ.c.LJJJJJL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fail delete pack:");
                    sb.append(c21664619jl3.a);
                    StringBuilderCache.release(sb);
                    if (!c21671519ks.LIZ.isEmpty()) {
                        Iterator<InterfaceC21664519jk> it3 = c21671519ks.LIZ.iterator();
                        while (it3.hasNext()) {
                            it3.next().LJJJJJL();
                        }
                    }
                    c21664719jmLJI.LIZ.c.LJJJJL.LJIIJJI("delete pack failed for zero", null, true);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                C21664619jl c21664619jl4 = (C21664619jl) it4.next();
                long j = c21664619jl4.a;
                int i = c21664619jl4.y + 1;
                c21664619jl4.y = i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UPDATE pack SET _fail=");
                sb2.append(i);
                sb2.append(" WHERE ");
                sb2.append("_id");
                sb2.append("=");
                sb2.append(j);
                writableDatabase.execSQL(StringBuilderCache.release(sb2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sto.DbStore", "setResult", "java/lang/Throwable", ProfileManager.VERSION);
            ((C21668519kO) c21664719jmLJI.LJII()).LJI(5, "set result failed", th, new Object[0]);
            c21664719jmLJI.LIZ.c.LJJJJL.LJ(StatsCountKeys.DB_ERROR_COUNT, 1);
            C21671519ks c21671519ks2 = c21664719jmLJI.LIZ.c.LJJJJJL;
            if (!c21671519ks2.LIZ.isEmpty()) {
                th.toString();
                Iterator<InterfaceC21664519jk> it5 = c21671519ks2.LIZ.iterator();
                while (it5.hasNext()) {
                    it5.next().LJJJJJL();
                }
            }
            c21664719jmLJI.LIZ.c.LJJJJL.LJIIJJI("handle pack send result failed", th, true);
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            ((C21664619jl) it6.next()).LJJIJIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:47:0x0103, B:48:0x0109, B:50:0x010f, B:52:0x0119, B:55:0x012f, B:57:0x0147, B:59:0x0154, B:70:0x0178, B:63:0x0161, B:65:0x0167, B:68:0x0174, B:71:0x019e, B:72:0x01a3, B:74:0x01ad, B:75:0x01b3, B:77:0x01b9), top: B:109:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:47:0x0103, B:48:0x0109, B:50:0x010f, B:52:0x0119, B:55:0x012f, B:57:0x0147, B:59:0x0154, B:70:0x0178, B:63:0x0161, B:65:0x0167, B:68:0x0174, B:71:0x019e, B:72:0x01a3, B:74:0x01ad, B:75:0x01b3, B:77:0x01b9), top: B:109:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b3 A[Catch: all -> 0x01bf, TryCatch #3 {all -> 0x01bf, blocks: (B:47:0x0103, B:48:0x0109, B:50:0x010f, B:52:0x0119, B:55:0x012f, B:57:0x0147, B:59:0x0154, B:70:0x0178, B:63:0x0161, B:65:0x0167, B:68:0x0174, B:71:0x019e, B:72:0x01a3, B:74:0x01ad, B:75:0x01b3, B:77:0x01b9), top: B:109:0x0103 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(int r20, long r21) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21663819jd.LJIIJ(int, long):boolean");
    }

    public static void LJIIIIZZ(C21664919jo c21664919jo, C21664619jl c21664619jl, boolean z) {
        StatsCountKeys statsCountKeys;
        StatsCountKeys statsCountKeys2;
        StatsCountKeys statsCountKeys3;
        EventStage eventStage;
        if (c21664919jo.LJJJJL.LJIIIIZZ()) {
            Iterator it = ((ArrayList) c21664619jl.LJJIJIIJIL()).iterator();
            while (it.hasNext()) {
                C20468714wM c20468714wM = (C20468714wM) it.next();
                C20469114wQ c20469114wQ = c21664919jo.LJJJJL;
                if (z) {
                    eventStage = EventStage.REPORT_END;
                } else {
                    eventStage = EventStage.POST_FAILED;
                }
                C21667419kD.LIZJ(c20469114wQ, eventStage, c20468714wM);
            }
        }
        C20469114wQ c20469114wQ2 = c21664919jo.LJJJJL;
        int i = c21664619jl.W;
        if (i > 0) {
            if (z) {
                statsCountKeys3 = StatsCountKeys.REPORT_SUCCESS_LAUNCH_COUNT;
            } else {
                statsCountKeys3 = StatsCountKeys.REPORT_FAILED_LAUNCH_COUNT;
            }
            c20469114wQ2.LJ(statsCountKeys3, i);
        }
        int i2 = c21664619jl.f4541X;
        if (i2 > 0) {
            if (z) {
                statsCountKeys2 = StatsCountKeys.REPORT_SUCCESS_TERMINATE_COUNT;
            } else {
                statsCountKeys2 = StatsCountKeys.REPORT_FAILED_TERMINATE_COUNT;
            }
            c20469114wQ2.LJ(statsCountKeys2, i2);
        }
        int i3 = c21664619jl.f4542Y + c21664619jl.Z + c21664619jl.H0;
        if (i3 > 0) {
            if (z) {
                statsCountKeys = StatsCountKeys.REPORT_SUCCESS_EVENT_COUNT;
            } else {
                statsCountKeys = StatsCountKeys.REPORT_FAILED_EVENT_COUNT;
            }
            c20469114wQ2.LJ(statsCountKeys, i3);
        }
        if (!C21667519kE.LIZIZ()) {
            String str = c21664919jo.LJIIIIZZ;
            Set<Long> setLJJIIZI = c21664619jl.LJJIIZI();
            if (!((HashSet) setLJJIIZI).isEmpty() && !C21667519kE.LIZIZ()) {
                C21667519kE.LIZJ("event_upload_eid", new C18OG(str, setLJJIIZI, z));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        return r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21664119jg LJIIIZ(X.C21665019jp r32, java.lang.String[] r33, java.util.List<X.C21664619jl> r34, int r35, java.util.Map<java.lang.String, java.lang.String> r36, long r37) {
        /*
            Method dump skipped, instructions count: 1183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21663819jd.LJIIIZ(X.19jp, java.lang.String[], java.util.List, int, java.util.Map, long):X.19jg");
    }
}
