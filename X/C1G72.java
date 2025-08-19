package X;

import O.O;
import Y.AComparatorS95S0000000_45;
import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.core.exception.PatchException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* renamed from: X.1G72, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G72 {
    public static final Object LJIIL = new Object();
    public static final Object LJIILIIL = new Object();
    public final C1G7Q LIZ;
    public final C1G8D LIZIZ;
    public final C1G77 LIZJ;
    public final C1G7L LIZLLL;
    public final Application LJ;
    public final InterfaceC459770Htk LJFF;
    public List<InterfaceC21750219xZ> LJI;
    public final ConcurrentHashMap<C1G7C, C1G7F> LJII = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1G7B> LJIIIIZZ = new ConcurrentHashMap<>();
    public final Set<C1G7F> LJIIIZ = new HashSet();
    public final boolean LJIIJ;
    public final String LJIIJJI;

    public final void LJII() {
        List<InterfaceC21750219xZ> list = this.LJI;
        if (list != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                ((InterfaceC21750219xZ) it.next()).onChanged();
            }
        }
    }

    public final void LIZLLL() {
        synchronized (LJIILIIL) {
            Iterator<C1G7C> it = this.LIZLLL.LIZIZ().iterator();
            while (it.hasNext()) {
                C1G7C next = it.next();
                C1G7L c1g7l = this.LIZLLL;
                c1g7l.getClass();
                if (!next.LJIILIIL) {
                    if (TextUtils.equals(c1g7l.LIZ, next.LJIIJ)) {
                        boolean zLJII = C0HT2.LJII(next.LIZ);
                        if (next.LIZIZ && C0HT2.LJI(next.LIZJ)) {
                            zLJII = false;
                        }
                        if ((!next.LIZLLL || C0HT2.LJII(next.LJFF)) && zLJII) {
                        }
                    }
                    it.remove();
                    if (this.LJIIJ) {
                        C0HT2.LIZJ(next.LIZ);
                        LJIIJ();
                    }
                }
            }
            Iterator<Map.Entry<C1G7C, C1G7F>> it2 = this.LJII.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<C1G7C, C1G7F> next2 = it2.next();
                C1G7F value = next2.getValue();
                if (value != null) {
                    if (!this.LIZLLL.LIZIZ().contains(next2.getKey())) {
                        LJIIIIZZ(value);
                        it2.remove();
                    }
                }
            }
            for (C1G7C c1g7c : this.LIZLLL.LIZIZ()) {
                if (this.LJII.get(c1g7c) == null) {
                    this.LJII.put(c1g7c, C1G7F.LIZ(c1g7c, this.LIZIZ, this.LIZ, this.LJFF));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1G7Q] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Closeable] */
    public final void LJIIJ() throws Throwable {
        String strLIZIZ;
        C0IHA c0iha;
        if (this.LJIIJ) {
            C1G7L c1g7l = this.LIZLLL;
            C1G77 c1g77 = this.LIZJ;
            try {
                strLIZIZ = C1G71.LIZIZ(c1g7l);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.LocalRecordParser$JsonParser", "tj", "org/json/JSONException", ProfileManager.VERSION);
                C2331381G7p.LIZIZ("LocalRecordParser", O.C("to json error. ", c1g7l.toString()), e);
            }
            if (TextUtils.equals("{}", strLIZIZ)) {
                strLIZIZ = "";
            }
            File fileLIZ = c1g77.LIZ.LIZ();
            ?? fileOutputStream = c1g77.LIZ;
            if (fileOutputStream.LIZLLL == null) {
                fileOutputStream.LIZLLL = new File(fileOutputStream.LIZIZ(), "public.lock");
            }
            File file = fileOutputStream.LIZLLL;
            C0IHA c0iha2 = null;
            try {
                try {
                    C0HT2.LIZLLL(fileLIZ);
                    fileOutputStream = new FileOutputStream(fileLIZ);
                    try {
                        try {
                            c0iha = new C0IHA(file);
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (c0iha2 != null) {
                        }
                        C439690H5w.LIZ(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.reparo.co.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                    C2331381G7p.LIZIZ("LocalRecordParser", "close lock helper failed.(write)", e3);
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = 0;
                C439690H5w.LIZ(fileOutputStream);
                throw th;
            }
            try {
                fileOutputStream.write(strLIZIZ.getBytes());
                c0iha.close();
                fileOutputStream = fileOutputStream;
            } catch (IOException e5) {
                e = e5;
                c0iha2 = c0iha;
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                C2331381G7p.LIZIZ("LocalRecordParser", "write local record failed. ", e);
                if (c0iha2 != null) {
                    c0iha2.close();
                    fileOutputStream = fileOutputStream;
                }
                C439690H5w.LIZ(fileOutputStream);
            } catch (Throwable th3) {
                th = th3;
                c0iha2 = c0iha;
                try {
                    c0iha2.close();
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.reparo.co.par3.LocalRecordParser", "wr", "java/io/IOException", ProfileManager.VERSION);
                    C2331381G7p.LIZIZ("LocalRecordParser", "close lock helper failed.(write)", e6);
                }
                C439690H5w.LIZ(fileOutputStream);
                throw th;
            }
            C439690H5w.LIZ(fileOutputStream);
        }
    }

    public final boolean LIZJ(C1G7B c1g7b) {
        synchronized (LJIILIIL) {
            Iterator<C1G7C> it = this.LJII.keySet().iterator();
            while (it.hasNext()) {
                if (c1g7b.LIZ(it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void LJIIIIZZ(C1G7F c1g7f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start offline patch ");
        sb.append(c1g7f.LIZJ.toString());
        C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb));
        C1G74 c1g74 = c1g7f.LJFF;
        C2331301G7h c2331301G7h = c1g74.LIZIZ.LIZIZ;
        if (c2331301G7h != null) {
            c2331301G7h.LIZ = false;
        }
        c1g74.LIZJ.getClass();
        ((HashSet) this.LJIIIZ).add(c1g7f);
        c1g7f.LIZ = false;
        if (this.LJIIJ) {
            C0HT2.LIZJ(c1g7f.LIZJ.LIZ);
        }
    }

    public final void LIZ(boolean z) {
        String str;
        synchronized (LJIILIIL) {
            Object[] objArr = new Object[1];
            if (this.LJIIJ) {
                str = "main";
            } else {
                str = "sub";
            }
            objArr[0] = str;
            C2331381G7p.LIZJ("PatchManager", String.format("clear all patches in %s process.", objArr));
            this.LIZLLL.LIZIZ().clear();
            LIZLLL();
            if (this.LJIIJ) {
                LJIIJ();
                C1G7Q c1g7q = this.LIZ;
                if (c1g7q.LJ == null) {
                    c1g7q.LJ = new File(c1g7q.LIZIZ(), "install");
                }
                C0HT2.LIZJ(c1g7q.LJ);
                if (z) {
                    LJII();
                }
            }
        }
    }

    public final boolean LIZIZ(C1G7F c1g7f) {
        synchronized (LJIILIIL) {
            for (C1G7C c1g7c : this.LJII.keySet()) {
                C1G7F c1g7f2 = this.LJII.get(c1g7c);
                if (c1g7f2 != null && c1g7f2.LIZ && TextUtils.equals(c1g7c.LJII, c1g7f.LIZJ.LJII)) {
                    return true;
                }
            }
            Iterator it = ((HashSet) this.LJIIIZ).iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((C1G7F) it.next()).LIZJ.LJII, c1g7f.LIZJ.LJII)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void LJIIIZ(final C1G7F c1g7f) {
        C1G7C c1g7c = c1g7f.LIZJ;
        if (!this.LJIIJ && !c1g7c.LJIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the patch doesn't support sub process ");
            sb.append(c1g7c.toString());
            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb));
            return;
        }
        boolean z = c1g7c.LJIIJJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("postLoadTask, asyncLoad = ");
        sb2.append(z);
        C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb2));
        if (!z) {
            LJFF(c1g7f, C2331231G7a.LIZIZ);
        } else {
            C1G81.LIZ().execute(new Runnable() { // from class: X.1G7W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJFF(c1g7f, C2331231G7a.LIZIZ);
                }
            });
        }
    }

    public final void LJ(boolean z) {
        int i;
        if (z) {
            synchronized (LJIILIIL) {
                C1G7L c1g7lLIZ = this.LIZJ.LIZ();
                if (!TextUtils.equals(this.LIZLLL.LIZ(), c1g7lLIZ.LIZ())) {
                    this.LIZLLL.LIZ = c1g7lLIZ.LIZ();
                }
                Set<C1G7C> setLIZIZ = this.LIZLLL.LIZIZ();
                Iterator<C1G7C> it = setLIZIZ.iterator();
                while (it.hasNext()) {
                    if (!c1g7lLIZ.LIZIZ().contains(it.next())) {
                        it.remove();
                    }
                }
                setLIZIZ.addAll(c1g7lLIZ.LIZIZ());
            }
        }
        LIZLLL();
        if (!z) {
            Set<Map.Entry<C1G7C, C1G7F>> setEntrySet = this.LJII.entrySet();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(setEntrySet);
            Collections.sort(arrayList, new AComparatorS95S0000000_45(1));
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C1FFN c1ffn = ((C1G7F) ((Map.Entry) it2.next()).getValue()).LJ;
                if (c1ffn != null && c1ffn.LIZJ()) {
                    WandTrick.LJFF = c1ffn.LIZ();
                    break;
                }
            }
        }
        Iterator<Map.Entry<C1G7C, C1G7F>> it3 = this.LJII.entrySet().iterator();
        while (it3.hasNext()) {
            C1G7F value = it3.next().getValue();
            if (value != null && !value.LIZ) {
                if (z) {
                    if (value.LIZJ.LIZLLL) {
                        i = 1;
                    } else if (LIZIZ(value)) {
                        i = 2;
                    } else {
                        LJIIIZ(value);
                    }
                    LJI(value, i, C2331231G7a.LIZIZ);
                } else {
                    LJIIIZ(value);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1G76, X.1G7a] */
    public final synchronized void LJFF(final C1G7F c1g7f, final C2331231G7a c2331231G7a) {
        if (c1g7f.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already load ");
            sb.append(c1g7f.LIZJ.toString());
            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb));
            c2331231G7a.LIZLLL();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start load patch ");
        sb2.append(c1g7f.LIZJ.toString());
        C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb2));
        if (LIZIZ(c1g7f)) {
            LJI(c1g7f, 2, c2331231G7a);
            return;
        }
        final C1G7C c1g7cLIZ = c1g7f.LIZJ.LIZ();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final C1G7H c1g7h = new C1G7H();
        ?? r5 = new C2331231G7a(c2331231G7a) { // from class: X.1G76
            @Override // X.C2331231G7a
            public final void LIZJ() throws Throwable {
                C1G7F c1g7f2 = c1g7f;
                c1g7f2.getClass();
                c1g7f2.LIZ = true;
                if (!c1g7cLIZ.equals(c1g7f2.LIZJ)) {
                    this.LJI.LJIIJ();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load patch success");
                sb3.append(c1g7cLIZ.toString());
                C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb3));
                C1G7C c1g7c = c1g7cLIZ;
                long j = jElapsedRealtime;
                C1G7H c1g7h2 = c1g7h;
                Event eventLIZIZ = PatchEventReporter.LIZIZ(c1g7c, true);
                eventLIZIZ.LIZLLL = j;
                eventLIZIZ.LJFF = true;
                eventLIZIZ.LJIIIZ();
                Event event = new Event();
                event.LIZ = "PatchEventReporter";
                event.LIZJ = "patch_load_duration";
                event.LJIILIIL = PatchEventReporter.LIZ;
                event.LIZIZ = 0;
                event.LJI = true;
                event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIZ), "patch_id");
                event.LJIIIIZZ(C1G88.LIZ(Boolean.valueOf(c1g7c.LJIIJJI)), "is_async");
                while (!c1g7h2.LJ.isEmpty()) {
                    String[] strArrPop = c1g7h2.LJ.pop();
                    long[] jArrPop = c1g7h2.LJFF.pop();
                    for (int i = 0; i < strArrPop.length && !TextUtils.isEmpty(strArrPop[i]); i++) {
                        if (jArrPop[i] >= 0) {
                            String strRelease = strArrPop[i];
                            int i2 = 1;
                            while (c1g7h2.LIZ.containsKey(strRelease)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(strArrPop[i]);
                                sb4.append(i2);
                                strRelease = StringBuilderCache.release(sb4);
                                i2++;
                            }
                            c1g7h2.LIZ.put(strRelease, Long.valueOf(jArrPop[i]));
                        } else {
                            c1g7h2.LIZIZ.put("nativeErr", strArrPop[i]);
                        }
                    }
                }
                for (Map.Entry<String, Long> entry : c1g7h2.LIZ.entrySet()) {
                    String key = entry.getKey();
                    Long value = entry.getValue();
                    if (event.LJIIJ == null) {
                        event.LJIIJ = new HashMap<>();
                    }
                    event.LJIIJ.put(key, value);
                }
                for (Map.Entry<String, String> entry2 : c1g7h2.LIZIZ.entrySet()) {
                    event.LJIIIIZZ(entry2.getValue(), entry2.getKey());
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("error tag ");
                    sb5.append(entry2.getKey());
                    sb5.append(" : ");
                    sb5.append(entry2.getValue());
                    C2331381G7p.LJ("DurationMetric", StringBuilderCache.release(sb5));
                }
                event.LJIIIZ();
            }

            @Override // X.C2331231G7a
            public final void LIZIZ(PatchException patchException) throws Throwable {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load patch failed ");
                sb3.append(c1g7cLIZ.toString());
                C2331381G7p.LIZIZ("PatchManager", StringBuilderCache.release(sb3), patchException);
                C1G7C c1g7c = c1g7cLIZ;
                long j = jElapsedRealtime;
                Event eventLIZIZ = PatchEventReporter.LIZIZ(c1g7c, false);
                eventLIZIZ.LIZLLL = j;
                eventLIZIZ.LJ(patchException);
                eventLIZIZ.LJIIIZ();
                C1G7F c1g7f2 = c1g7f;
                c1g7f2.getClass();
                if (!c1g7cLIZ.equals(c1g7f2.LIZJ)) {
                    this.LJI.LJIIJ();
                }
            }
        };
        try {
            try {
                c1g7f.LJFF.LIZ(r5, c1g7h);
            } catch (PatchException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.patch.Patch", "lo", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
                r5.LIZIZ(e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.reparo.co.PatchManager", "loadPatch", "java/lang/Throwable", ProfileManager.VERSION);
            c2331231G7a.LIZ(new PatchException("unknownError", th, 0));
        }
    }

    public static void LJI(C1G7F c1g7f, int i, C2331231G7a c2331231G7a) {
        if ((i & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load in fake ");
            sb.append(c1g7f.LIZJ.toString());
            sb.append(" : there are so libraries in the patch");
            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb));
        }
        if ((i & 2) != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load in fake ");
            sb2.append(c1g7f.LIZJ.toString());
            sb2.append(" : the patch of the same issueId has been posted online");
            C2331381G7p.LIZJ("PatchManager", StringBuilderCache.release(sb2));
        }
        c1g7f.getClass();
        c1g7f.LIZ = true;
        c2331231G7a.LIZLLL();
    }

    public C1G72(Application application, C1G7Q c1g7q, C1G8D c1g8d, InterfaceC459770Htk interfaceC459770Htk, String str, boolean z) {
        this.LJ = application;
        this.LIZ = c1g7q;
        this.LIZIZ = c1g8d;
        this.LJFF = interfaceC459770Htk;
        this.LJIIJ = z;
        this.LJIIJJI = str;
        C1G77 c1g77 = new C1G77(c1g7q);
        this.LIZJ = c1g77;
        this.LIZLLL = c1g77.LIZ();
    }
}
