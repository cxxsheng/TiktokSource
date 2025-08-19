package X;

import bytekn.foundation.concurrent.CurrentThreadKt;
import bytekn.foundation.concurrent.executor.AsyncExecutor;
import bytekn.foundation.io.file.ContentEncoding;
import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.IOException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1FdA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315251FdA {
    public static boolean LJIL;
    public static boolean LJJ;
    public static boolean LJJI;
    public static boolean LJJIFFI;
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public final InterfaceC2316331Feu LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final C2315371FdM LJIIIIZZ;
    public final C2315371FdM LJIIIZ;
    public final C2315371FdM LJIIJ;
    public final C2317631Fh0<Long> LJIIJJI = new C2317631Fh0<>(0L);
    public final C2317631Fh0<Integer> LJIIL = new C2317631Fh0<>(0);
    public final C2317631Fh0<C2315581Fdh> LJIILIIL = new C2317631Fh0<>(null);
    public final C2315741Fdx LJIILJJIL = new C2315741Fdx();
    public final C2317631Fh0<Boolean> LJIILL;
    public final C2317631Fh0<Boolean> LJIILLIIL;
    public final C2317631Fh0<Long> LJIIZILJ;
    public final Map<String, C2315311FdG> LJIJ;
    public final AsyncExecutor LJIJI;
    public final RunnableC2315351FdK LJIJJ;
    public static final Regex LJIJJLI = new Regex("[a-z0-9_-]{1,120}");
    public static boolean LJJII = true;

    public final void LIZJ() {
        if (!this.LJIILLIIL.LIZ.booleanValue()) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final Set<String> LJII() {
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object[] array = this.LJIJ.keySet().toArray(new String[0]);
            if (array != null) {
                CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, array);
                return CollectionsKt___CollectionsKt.toSet(linkedHashSet);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    public final boolean LJIIIZ() {
        if (this.LJIIL.LIZ.intValue() >= 2000 && this.LJIIL.LIZ.intValue() >= this.LJIJ.size()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [V, java.lang.Boolean] */
    public final void LJ() {
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            if (this.LJIILL.LIZ.booleanValue() && !this.LJIILLIIL.LIZ.booleanValue()) {
                Iterator it = new ArrayList(this.LJIJ.values()).iterator();
                while (it.hasNext()) {
                    C2315301FdF c2315301FdF = ((C2315311FdG) it.next()).LIZLLL.LIZ;
                    if (c2315301FdF != null) {
                        c2315301FdF.LIZ();
                    }
                }
                LJIJJ();
                C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                if (c2315581Fdh != null) {
                    c2315581Fdh.close();
                }
                C2317341FgX.LIZIZ(this.LJIILIIL, null);
                this.LJIILLIIL.LIZ = Boolean.TRUE;
            } else {
                this.LJIILLIIL.LIZ = Boolean.TRUE;
            }
            c2315741Fdx.LIZIZ();
            if (C2315281FdD.LJ(this.LIZ)) {
                FileManager fileManager = FileManager.LIZ;
                String str = this.LIZ;
                fileManager.getClass();
                FileManager.LJIIIIZZ(str);
            }
        } catch (Throwable th) {
            c2315741Fdx.LIZIZ();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v17, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v18, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [V, java.lang.Boolean] */
    public final void LJIIIIZZ() {
        if (this.LJIILL.LIZ.booleanValue()) {
            return;
        }
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            FileManager fileManager = FileManager.LIZ;
            C2315371FdM c2315371FdM = this.LJIIJ;
            fileManager.getClass();
            if (FileManager.LIZJ(c2315371FdM)) {
                if (FileManager.LIZJ(this.LJIIIIZZ)) {
                    if (FileManager.LJIILIIL(this.LJIIJ) && FileManager.LIZJ(this.LJIIJ)) {
                        throw new IOException(Intrinsics.stringPlus("failed to delete ", this.LJIIJ));
                    }
                } else {
                    C2315291FdE.LIZIZ(this.LJIIJ, this.LJIIIIZZ, false);
                }
            }
            if (FileManager.LIZJ(this.LJIIIIZZ)) {
                try {
                    LJIILL();
                    LJIILIIL();
                    this.LJIILL.LIZ = Boolean.TRUE;
                    return;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "ini", "bytekn/foundation/io/file/IOException", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiskLruCache ");
                    sb.append(this.LIZ);
                    sb.append(" is corrupt: ");
                    sb.append((Object) e.getMessage());
                    sb.append(", removing");
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("DiskLruCache", strRelease, null);
                    try {
                        LJ();
                    } finally {
                        this.LJIILLIIL.LIZ = Boolean.FALSE;
                    }
                }
            }
            LJIIZILJ();
            this.LJIILL.LIZ = Boolean.TRUE;
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    public final void LJIILJJIL() {
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            FileManager fileManager = FileManager.LIZ;
            C2315371FdM c2315371FdM = this.LJIIJ;
            fileManager.getClass();
            if (FileManager.LIZJ(c2315371FdM)) {
                if (FileManager.LIZJ(this.LJIIIIZZ)) {
                    FileManager.LJIILIIL(this.LJIIJ);
                } else {
                    C2315291FdE.LIZIZ(this.LJIIJ, this.LJIIIIZZ, false);
                }
            }
            if (FileManager.LIZJ(this.LJIIIIZZ)) {
                try {
                    LJIILL();
                    LJIILIIL();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "reop", "java/lang/Exception", ProfileManager.VERSION);
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiskLruCache ");
                    sb.append(this.LIZ);
                    sb.append(" is corrupt: ");
                    sb.append((Object) e.getMessage());
                    sb.append(", removing");
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZIZ("DiskLruCache", strRelease, null);
                    LJ();
                }
            }
            FileManager fileManager2 = FileManager.LIZ;
            String str = this.LIZ;
            fileManager2.getClass();
            if (!FileManager.LIZLLL(str)) {
                FileManager.LJIIIIZZ(this.LIZ);
            }
            LJIIZILJ();
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    public final void LJIJJ() {
        while (this.LJIIJJI.LIZ.longValue() > this.LIZLLL) {
            int size = this.LJIJ.size();
            int i = 0;
            for (Map.Entry<String, C2315311FdG> entry : this.LJIJ.entrySet()) {
                InterfaceC2316331Feu interfaceC2316331Feu = this.LJ;
                if (interfaceC2316331Feu != null && interfaceC2316331Feu.isAllowed(entry.getKey())) {
                    i++;
                } else {
                    if (size - i < 10) {
                        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
                        c2315741Fdx.LIZ();
                        try {
                            long j = this.LIZLLL;
                            c2315741Fdx.LIZIZ();
                            long j2 = j * 2;
                            this.LJIILJJIL.LIZ();
                            try {
                                this.LIZLLL = j2;
                                if (this.LJIILL.LIZ.booleanValue()) {
                                    this.LJIJI.execute(this.LJIJJ);
                                }
                            } finally {
                            }
                        } finally {
                        }
                    }
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove ");
                    sb.append(entry.getKey());
                    sb.append(" because exceed to maxSize(");
                    sb.append(this.LIZLLL);
                    sb.append(')');
                    String strRelease = StringBuilderCache.release(sb);
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZ("DiskLruCache", strRelease);
                    LJIJ(entry.getKey());
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [V, java.lang.Long] */
    public final void LJIILIIL() {
        String str;
        C2315341FdJ c2315341FdJLIZ;
        Double d;
        FileManager fileManager = FileManager.LIZ;
        C2315371FdM c2315371FdM = this.LJIIIZ;
        fileManager.getClass();
        FileManager.LJIILIIL(c2315371FdM);
        Iterator<C2315311FdG> it = this.LJIJ.values().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            C2315311FdG next = it.next();
            C2317631Fh0<C2315301FdF> c2317631Fh0 = next.LIZLLL;
            if (c2317631Fh0.LIZ == null) {
                int i2 = this.LIZJ;
                while (i < i2) {
                    C2317631Fh0<Long> c2317631Fh02 = this.LJIIJJI;
                    c2317631Fh02.LIZ = Long.valueOf(c2317631Fh02.LIZ.longValue() + next.LIZIZ.get(i).longValue());
                    i++;
                }
            } else {
                c2317631Fh0.LIZ = null;
                int i3 = this.LIZJ;
                while (i < i3) {
                    C2315281FdD.LIZLLL(next.LIZ(i));
                    C2315281FdD.LIZLLL(next.LIZIZ(i));
                    i++;
                }
                it.remove();
            }
        }
        if (this.LJI) {
            return;
        }
        Iterator<T> it2 = this.LJIJ.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (((C2315311FdG) entry.getValue()).LJFF.size() > 0) {
                long jDoubleValue = 0;
                if (((C2315311FdG) entry.getValue()).LJFF.get(0).longValue() <= 0) {
                    FileManager fileManager2 = FileManager.LIZ;
                    C2315371FdM c2315371FdMLIZ = ((C2315311FdG) entry.getValue()).LIZ(0);
                    fileManager2.getClass();
                    if (FileManager.LIZJ(c2315371FdMLIZ)) {
                        C2315371FdM c2315371FdMLIZ2 = ((C2315311FdG) entry.getValue()).LIZ(0);
                        if (c2315371FdMLIZ2 != null && (str = c2315371FdMLIZ2.LIZ) != null && (c2315341FdJLIZ = FileManager.LIZ(new File(str))) != null && (d = c2315341FdJLIZ.LJ) != null) {
                            jDoubleValue = (long) d.doubleValue();
                        }
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String str2 = ((String) entry.getKey()) + ":modifiedAt:" + jDoubleValue;
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZ("DiskLruCache", str2);
                        ((C2315311FdG) entry.getValue()).LJFF.set(0, Long.valueOf(jDoubleValue));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [V, java.lang.Integer] */
    public final void LJIILL() {
        String str;
        C2315491FdY c2315491FdYLJIIJ;
        boolean z;
        int i;
        String str2;
        C2315371FdM c2315371FdM = this.LJIIIIZZ;
        FileManager.LIZ.getClass();
        C2315451FdU c2315451FdULJIIJJI = null;
        if (c2315371FdM != null && (str = c2315371FdM.LIZ) != null && (c2315491FdYLJIIJ = FileManager.LJIIJ(str)) != null) {
            C2315381FdN c2315381FdN = new C2315381FdN(c2315491FdYLJIIJ, ContentEncoding.Ascii);
            try {
                try {
                    String strLIZIZ = c2315381FdN.LIZIZ();
                    String strLIZIZ2 = c2315381FdN.LIZIZ();
                    String strLIZIZ3 = c2315381FdN.LIZIZ();
                    String strLIZIZ4 = c2315381FdN.LIZIZ();
                    String strLIZIZ5 = c2315381FdN.LIZIZ();
                    if (!this.LJII && !Intrinsics.areEqual(String.valueOf(this.LIZIZ), strLIZIZ3)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Intrinsics.areEqual("libcore.io.DiskLruCache", strLIZIZ) && Intrinsics.areEqual(ProfileManager.VERSION, strLIZIZ2) && !z && Intrinsics.areEqual(String.valueOf(this.LIZJ), strLIZIZ4) && Intrinsics.areEqual(strLIZIZ5, "")) {
                        int i2 = 0;
                        while (true) {
                            try {
                                String strLIZIZ6 = c2315381FdN.LIZIZ();
                                if (strLIZIZ6 == null || !LJIILLIIL(strLIZIZ6)) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "reajou", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        Collection<C2315311FdG> collectionValues = this.LJIJ.values();
                        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                            i = 0;
                        } else {
                            i = 0;
                            for (C2315311FdG c2315311FdG : collectionValues) {
                                if (c2315311FdG.LJFF.size() > 0 && c2315311FdG.LJFF.get(0).longValue() > 0 && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        }
                        this.LJIIL.LIZ = Integer.valueOf((i2 - this.LJIJ.size()) - i);
                        if (c2315381FdN.LJ == -1) {
                            LJIIZILJ();
                        } else {
                            C2317631Fh0<C2315581Fdh> c2317631Fh0 = this.LJIILIIL;
                            FileManager fileManager = FileManager.LIZ;
                            C2315371FdM c2315371FdM2 = this.LJIIIIZZ;
                            fileManager.getClass();
                            if (c2315371FdM2 != null && (str2 = c2315371FdM2.LIZ) != null) {
                                c2315451FdULJIIJJI = FileManager.LJIIJJI(str2, true);
                            }
                            Intrinsics.checkNotNull(c2315451FdULJIIJJI);
                            C2317341FgX.LIZIZ(c2317631Fh0, new C2315461FdV(c2315451FdULJIIJJI, ContentEncoding.Ascii));
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected journal header: [");
                    sb.append((Object) strLIZIZ);
                    sb.append(", ");
                    sb.append((Object) strLIZIZ2);
                    sb.append(", ");
                    sb.append((Object) strLIZIZ4);
                    sb.append(", ");
                    sb.append((Object) strLIZIZ5);
                    sb.append(']');
                    throw new IOException(StringBuilderCache.release(sb));
                } finally {
                    FileManager.LIZ.getClass();
                    FileManager.LIZIZ(c2315381FdN);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ca.dis3.dis16", "reajou", "java/lang/Exception", ProfileManager.VERSION);
                throw e2;
            }
        }
    }

    public final void LJIIZILJ() {
        String str;
        C2315451FdU c2315451FdULJIIJJI;
        String str2;
        C2315371FdM c2315371FdM;
        String str3;
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZ("DiskLruCache", "rebuildJournal");
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
            if (c2315581Fdh != null) {
                c2315581Fdh.close();
            }
            C2315451FdU c2315451FdULJIIJJI2 = null;
            try {
                FileManager fileManager = FileManager.LIZ;
                c2315371FdM = this.LJIIIZ;
                fileManager.getClass();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "rebjou", "java/lang/Exception", ProfileManager.VERSION);
                FileManager fileManager2 = FileManager.LIZ;
                C2315371FdM pathComponent = this.LJIIIZ;
                fileManager2.getClass();
                Intrinsics.checkNotNullParameter(pathComponent, "pathComponent");
                String str4 = pathComponent.LIZ;
                if (str4 != null) {
                    new File(str4).getAbsoluteFile().createNewFile();
                }
                C2315371FdM c2315371FdM2 = this.LJIIIZ;
                if (c2315371FdM2 != null && (str = c2315371FdM2.LIZ) != null) {
                    c2315451FdULJIIJJI = FileManager.LJIIJJI(str, false);
                }
            }
            if (c2315371FdM != null && (str3 = c2315371FdM.LIZ) != null) {
                c2315451FdULJIIJJI = FileManager.LJIIJJI(str3, false);
                if (c2315451FdULJIIJJI != null) {
                    C2315461FdV c2315461FdV = new C2315461FdV(c2315451FdULJIIJJI, ContentEncoding.Ascii);
                    try {
                        c2315461FdV.LIZIZ("libcore.io.DiskLruCache");
                        c2315461FdV.LIZIZ("\n");
                        c2315461FdV.LIZIZ(ProfileManager.VERSION);
                        c2315461FdV.LIZIZ("\n");
                        if (this.LJII) {
                            c2315461FdV.LIZIZ("0");
                        } else {
                            c2315461FdV.LIZIZ(String.valueOf(this.LIZIZ));
                        }
                        c2315461FdV.LIZIZ("\n");
                        c2315461FdV.LIZIZ(String.valueOf(this.LIZJ));
                        c2315461FdV.LIZIZ("\n");
                        c2315461FdV.LIZIZ("\n");
                        for (C2315311FdG c2315311FdG : this.LJIJ.values()) {
                            if (c2315311FdG.LIZLLL.LIZ != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("DIRTY ");
                                sb.append(c2315311FdG.LIZ);
                                sb.append('\n');
                                c2315461FdV.LIZIZ(StringBuilderCache.release(sb));
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("CLEAN ");
                                sb2.append(c2315311FdG.LIZ);
                                sb2.append(c2315311FdG.LIZJ());
                                sb2.append('\n');
                                c2315461FdV.LIZIZ(StringBuilderCache.release(sb2));
                            }
                            if (c2315311FdG.LJFF.size() > 0 && c2315311FdG.LJFF.get(0).longValue() > 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("USE ");
                                sb3.append(c2315311FdG.LIZ);
                                sb3.append(c2315311FdG.LIZLLL());
                                sb3.append('\n');
                                c2315461FdV.LIZIZ(StringBuilderCache.release(sb3));
                            }
                        }
                        c2315461FdV.close();
                        FileManager fileManager3 = FileManager.LIZ;
                        C2315371FdM c2315371FdM3 = this.LJIIIIZZ;
                        fileManager3.getClass();
                        if (FileManager.LIZJ(c2315371FdM3)) {
                            C2315291FdE.LIZIZ(this.LJIIIIZZ, this.LJIIJ, true);
                        }
                        C2315291FdE.LIZIZ(this.LJIIIZ, this.LJIIIIZZ, false);
                        FileManager.LJIILIIL(this.LJIIJ);
                        C2317631Fh0<C2315581Fdh> c2317631Fh0 = this.LJIILIIL;
                        C2315371FdM c2315371FdM4 = this.LJIIIIZZ;
                        if (c2315371FdM4 != null && (str2 = c2315371FdM4.LIZ) != null) {
                            c2315451FdULJIIJJI2 = FileManager.LJIIJJI(str2, true);
                        }
                        Intrinsics.checkNotNull(c2315451FdULJIIJJI2);
                        C2317341FgX.LIZIZ(c2317631Fh0, new C2315461FdV(c2315451FdULJIIJJI2, ContentEncoding.Ascii));
                    } catch (Throwable th) {
                        c2315461FdV.close();
                        throw th;
                    }
                }
            }
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    public static boolean LJIJJLI(String str) {
        return LJIJJLI.matches(str);
    }

    public final void LJIIJ(final C2315311FdG c2315311FdG) {
        if (this.LJFF) {
            if (!CurrentThreadKt.LIZ()) {
                LJIIJJI(c2315311FdG);
                return;
            } else {
                this.LJIJI.execute(new Runnable() { // from class: X.1Fe1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIJJI(c2315311FdG);
                    }
                });
                return;
            }
        }
        LJIIJJI(c2315311FdG);
    }

    public final boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LIZJ();
            if (LJIJJLI(str)) {
                C2315311FdG c2315311FdG = this.LJIJ.get(str);
                if (c2315311FdG == null) {
                    return false;
                }
                if (!c2315311FdG.LIZJ.LIZ.booleanValue()) {
                    return false;
                }
                c2315741Fdx.LIZIZ();
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            sb.append((Object) str);
            sb.append('\"');
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    public final void LJIIJJI(C2315311FdG c2315311FdG) {
        try {
            C2315741Fdx c2315741Fdx = this.LJIILJJIL;
            c2315741Fdx.LIZ();
            try {
                c2315311FdG.LJFF.set(0, Long.valueOf(System.currentTimeMillis()));
                C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                if (c2315581Fdh != null) {
                    c2315581Fdh.LIZIZ("USE " + c2315311FdG.LIZ + c2315311FdG.LIZLLL() + '\n');
                }
                C2315581Fdh c2315581Fdh2 = this.LJIILIIL.LIZ;
                if (c2315581Fdh2 != null) {
                    c2315581Fdh2.LIZ();
                }
            } finally {
                c2315741Fdx.LIZIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "markEntryUsedSync", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("DiskLruCache", "markEntryUsedSync ", e);
        }
    }

    public final void LJIIL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LJIIIIZZ();
            LIZJ();
            if (LJIJJLI(key)) {
                C2315311FdG c2315311FdG = this.LJIJ.get(key);
                if (c2315311FdG == null) {
                    c2315311FdG = new C2315311FdG(this, key);
                    this.LJIJ.put(key, c2315311FdG);
                }
                LJIIJ(c2315311FdG);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            sb.append(key);
            sb.append('\"');
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [V, X.1FdF] */
    public final C2315301FdF LJFF(String str) {
        C2315301FdF c2315301FdF;
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LJIIIIZZ();
            LIZJ();
            if (LJIJJLI(str)) {
                C2315311FdG c2315311FdG = this.LJIJ.get(str);
                if (c2315311FdG == null) {
                    c2315311FdG = new C2315311FdG(this, str);
                    this.LJIJ.put(str, c2315311FdG);
                } else {
                    if (c2315311FdG.LIZLLL.LIZ != null) {
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key: ");
                        sb.append(str);
                        sb.append(" is now in editing, return null!");
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZ("DiskLruCache", strRelease);
                        c2315301FdF = null;
                    }
                    return c2315301FdF;
                }
                ?? c2315301FdF2 = new C2315301FdF(this, c2315311FdG);
                c2315311FdG.LIZLLL.LIZ = c2315301FdF2;
                C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                if (c2315581Fdh != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DIRTY ");
                    sb2.append(str);
                    sb2.append('\n');
                    c2315581Fdh.LIZIZ(StringBuilderCache.release(sb2));
                }
                C2315581Fdh c2315581Fdh2 = this.LJIILIIL.LIZ;
                c2315301FdF = c2315301FdF2;
                if (c2315581Fdh2 != null) {
                    c2315581Fdh2.LIZ();
                    c2315301FdF = c2315301FdF2;
                }
                return c2315301FdF;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            sb3.append(str);
            sb3.append('\"');
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [V, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v29, types: [V, java.lang.Long] */
    public final boolean LJIJ(String str) {
        int i = 0;
        if (str == null) {
            return false;
        }
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LJIIIIZZ();
            LIZJ();
            if (LJIJJLI(str)) {
                C2315311FdG c2315311FdG = this.LJIJ.get(str);
                if (c2315311FdG == null || c2315311FdG.LIZLLL.LIZ != null) {
                    return false;
                }
                C2317631Fh0<Integer> c2317631Fh0 = this.LJIIL;
                c2317631Fh0.LIZ = Integer.valueOf(c2317631Fh0.LIZ.intValue() + 1);
                C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                if (c2315581Fdh != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("REMOVE ");
                    sb.append((Object) str);
                    sb.append('\n');
                    String csa = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(csa, "csa");
                    c2315581Fdh.LIZ.append((CharSequence) csa);
                }
                C2315581Fdh c2315581Fdh2 = this.LJIILIIL.LIZ;
                if (c2315581Fdh2 != null) {
                    c2315581Fdh2.LIZ();
                }
                this.LJIJ.remove(str);
                int i2 = this.LIZJ;
                while (i < i2) {
                    int i3 = i + 1;
                    C2315371FdM c2315371FdMLIZ = c2315311FdG.LIZ(i);
                    try {
                        C2315281FdD.LIZLLL(c2315371FdMLIZ);
                        C2317631Fh0<Long> c2317631Fh02 = this.LJIIJJI;
                        c2317631Fh02.LIZ = Long.valueOf(c2317631Fh02.LIZ.longValue() - c2315311FdG.LIZIZ.get(i).longValue());
                        c2315311FdG.LIZIZ.set(i, 0L);
                        i = i3;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "rem", "java/lang/Exception", ProfileManager.VERSION);
                        throw new Exception(Intrinsics.stringPlus("failed to delete ", c2315371FdMLIZ));
                    }
                }
                if (LJIIIZ()) {
                    this.LJIJI.execute(this.LJIJJ);
                }
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            sb2.append((Object) str);
            sb2.append('\"');
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000a, B:5:0x0013, B:7:0x001d, B:13:0x0033, B:15:0x0044, B:17:0x0053, B:19:0x0057, B:21:0x0062, B:23:0x0066, B:24:0x006a, B:34:0x007d, B:33:0x007b, B:35:0x0081, B:37:0x00c0, B:38:0x00df, B:40:0x00e3, B:42:0x00f8, B:43:0x0117, B:45:0x013a, B:46:0x013d, B:48:0x014d, B:50:0x0153, B:51:0x015b, B:53:0x016a, B:8:0x0028, B:56:0x0186, B:57:0x01a0), top: B:61:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000a, B:5:0x0013, B:7:0x001d, B:13:0x0033, B:15:0x0044, B:17:0x0053, B:19:0x0057, B:21:0x0062, B:23:0x0066, B:24:0x006a, B:34:0x007d, B:33:0x007b, B:35:0x0081, B:37:0x00c0, B:38:0x00df, B:40:0x00e3, B:42:0x00f8, B:43:0x0117, B:45:0x013a, B:46:0x013d, B:48:0x014d, B:50:0x0153, B:51:0x015b, B:53:0x016a, B:8:0x0028, B:56:0x0186, B:57:0x01a0), top: B:61:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000a, B:5:0x0013, B:7:0x001d, B:13:0x0033, B:15:0x0044, B:17:0x0053, B:19:0x0057, B:21:0x0062, B:23:0x0066, B:24:0x006a, B:34:0x007d, B:33:0x007b, B:35:0x0081, B:37:0x00c0, B:38:0x00df, B:40:0x00e3, B:42:0x00f8, B:43:0x0117, B:45:0x013a, B:46:0x013d, B:48:0x014d, B:50:0x0153, B:51:0x015b, B:53:0x016a, B:8:0x0028, B:56:0x0186, B:57:0x01a0), top: B:61:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0153 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:3:0x000a, B:5:0x0013, B:7:0x001d, B:13:0x0033, B:15:0x0044, B:17:0x0053, B:19:0x0057, B:21:0x0062, B:23:0x0066, B:24:0x006a, B:34:0x007d, B:33:0x007b, B:35:0x0081, B:37:0x00c0, B:38:0x00df, B:40:0x00e3, B:42:0x00f8, B:43:0x0117, B:45:0x013a, B:46:0x013d, B:48:0x014d, B:50:0x0153, B:51:0x015b, B:53:0x016a, B:8:0x0028, B:56:0x0186, B:57:0x01a0), top: B:61:0x000a }] */
    /* JADX WARN: Type inference failed for: r0v25, types: [V, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v30, types: [V, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v32, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v38, types: [V, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v40, types: [V] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315251FdA.LIZ(java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [V, java.lang.Integer] */
    public final C2315431FdS LJI(String str) {
        C2315491FdY[] c2315491FdYArr;
        int i;
        C2315491FdY c2315491FdY;
        C2315491FdY c2315491FdYLJIIJ;
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            LJIIIIZZ();
            LIZJ();
            if (LJIJJLI(str)) {
                C2315311FdG c2315311FdG = this.LJIJ.get(str);
                if (c2315311FdG == null) {
                    return null;
                }
                if (!c2315311FdG.LIZJ.LIZ.booleanValue()) {
                    return null;
                }
                int i2 = this.LIZJ;
                c2315491FdYArr = new C2315491FdY[i2];
                C2315371FdM[] c2315371FdMArr = new C2315371FdM[i2];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    C2315371FdM c2315371FdMLIZ = c2315311FdG.LIZ(i3);
                    c2315371FdMArr[i3] = c2315371FdMLIZ;
                    if (c2315371FdMLIZ != null) {
                        FileManager.LIZ.getClass();
                        String str2 = c2315371FdMLIZ.LIZ;
                        if (str2 == null) {
                            c2315491FdYLJIIJ = null;
                        } else {
                            c2315491FdYLJIIJ = FileManager.LJIIJ(str2);
                        }
                        c2315491FdYArr[i3] = c2315491FdYLJIIJ;
                    }
                    i3 = i4;
                }
                C2317631Fh0<Integer> c2317631Fh0 = this.LJIIL;
                c2317631Fh0.LIZ = Integer.valueOf(c2317631Fh0.LIZ.intValue() + 1);
                C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                if (c2315581Fdh != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("READ ");
                    sb.append((Object) str);
                    sb.append('\n');
                    String csa = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(csa, "csa");
                    c2315581Fdh.LIZ.append((CharSequence) csa);
                }
                if (!LJJ) {
                    LJIIJ(c2315311FdG);
                } else {
                    C2315581Fdh c2315581Fdh2 = this.LJIILIIL.LIZ;
                    if (c2315581Fdh2 != null) {
                        c2315581Fdh2.LIZ();
                    }
                }
                if (LJIIIZ()) {
                    this.LJIJI.execute(this.LJIJJ);
                }
                c2315311FdG.LJ.LIZ.longValue();
                return new C2315431FdS(this, str, c2315371FdMArr, c2315491FdYArr, CollectionsKt___CollectionsKt.toLongArray(c2315311FdG.LIZIZ));
            }
            LJIJ(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keys must match regex [a-z0-9_-]{1,120}: \"");
            sb2.append((Object) str);
            sb2.append('\"');
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis16", "g", "java/lang/Exception", ProfileManager.VERSION);
            for (i = 0; i < this.LIZJ && (c2315491FdY = c2315491FdYArr[i]) != null; i++) {
                FileManager.LIZ.getClass();
                FileManager.LIZIZ(c2315491FdY);
            }
            return null;
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Type inference failed for: r0v7, types: [V, X.1FdF] */
    /* JADX WARN: Type inference failed for: r4v7, types: [V, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL(java.lang.String r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315251FdA.LJIILLIIL(java.lang.String):boolean");
    }

    public final void LJIJI(Set<String> set, Function2<? super Integer, ? super Long, Unit> function2) {
        long jLongValue;
        C212597181o<Long> c212597181o;
        Long l;
        long j = 0;
        int i = 0;
        for (String str : set) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove ");
            sb.append(str);
            sb.append(" because that have not been used for a period of time.");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("DiskLruCache", strRelease);
            C2315311FdG c2315311FdG = this.LJIJ.get(str);
            if (c2315311FdG != null && (c212597181o = c2315311FdG.LIZIZ) != null && (l = c212597181o.get(0)) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (LJIJ(str)) {
                i++;
                j += jLongValue;
            }
        }
        function2.invoke(Integer.valueOf(i), Long.valueOf(j));
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [V, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v36, types: [V, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v38, types: [V] */
    /* JADX WARN: Type inference failed for: r0v61, types: [V, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v9, types: [V, java.lang.Integer] */
    public final void LIZLLL(C2315301FdF c2315301FdF, boolean z) {
        long jLongValue;
        String str;
        C2315341FdJ c2315341FdJLIZ;
        Long l;
        C2315741Fdx c2315741Fdx = this.LJIILJJIL;
        c2315741Fdx.LIZ();
        try {
            C2315311FdG c2315311FdG = c2315301FdF.LIZ;
            if (Intrinsics.areEqual(c2315311FdG.LIZLLL.LIZ, c2315301FdF)) {
                if (z && !c2315311FdG.LIZJ.LIZ.booleanValue()) {
                    int i = this.LIZJ;
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = i2 + 1;
                        if (c2315301FdF.LIZIZ.LIZ[i2]) {
                            if (c2315311FdG.LIZIZ(i2) != null) {
                                FileManager fileManager = FileManager.LIZ;
                                C2315371FdM c2315371FdMLIZIZ = c2315311FdG.LIZIZ(i2);
                                fileManager.getClass();
                                if (!FileManager.LIZJ(c2315371FdMLIZIZ)) {
                                    c2315301FdF.LIZ();
                                    return;
                                }
                            }
                            i2 = i3;
                        } else {
                            c2315301FdF.LIZ();
                            throw new IllegalStateException(Intrinsics.stringPlus("Newly created entry didn't create value for index ", Integer.valueOf(i2)));
                        }
                    }
                }
                int i4 = this.LIZJ;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = i5 + 1;
                    C2315371FdM c2315371FdMLIZIZ2 = c2315311FdG.LIZIZ(i5);
                    if (c2315371FdMLIZIZ2 != null) {
                        if (z) {
                            FileManager.LIZ.getClass();
                            if (FileManager.LIZJ(c2315371FdMLIZIZ2)) {
                                C2315371FdM c2315371FdMLIZ = c2315311FdG.LIZ(i5);
                                FileManager.LJIILL(c2315371FdMLIZIZ2, c2315371FdMLIZ);
                                long jLongValue2 = c2315311FdG.LIZIZ.get(i5).longValue();
                                if (c2315371FdMLIZ != null && (str = c2315371FdMLIZ.LIZ) != null && (c2315341FdJLIZ = FileManager.LIZ(new File(str))) != null && (l = c2315341FdJLIZ.LJFF) != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                c2315311FdG.LIZIZ.set(i5, Long.valueOf(jLongValue));
                                C2317631Fh0<Long> c2317631Fh0 = this.LJIIJJI;
                                c2317631Fh0.LIZ = Long.valueOf((c2317631Fh0.LIZ.longValue() - jLongValue2) + jLongValue);
                            }
                        } else {
                            C2315281FdD.LIZLLL(c2315371FdMLIZIZ2);
                        }
                    }
                    i5 = i6;
                }
                C2317631Fh0<Integer> c2317631Fh02 = this.LJIIL;
                c2317631Fh02.LIZ = Integer.valueOf(c2317631Fh02.LIZ.intValue() + 1);
                c2315311FdG.LIZLLL.LIZ = null;
                if (c2315311FdG.LIZJ.LIZ.booleanValue() | z) {
                    c2315311FdG.LIZJ.LIZ = Boolean.TRUE;
                    C2315581Fdh c2315581Fdh = this.LJIILIIL.LIZ;
                    if (c2315581Fdh != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CLEAN ");
                        sb.append(c2315311FdG.LIZ);
                        sb.append(c2315311FdG.LIZJ());
                        sb.append('\n');
                        c2315581Fdh.LIZIZ(StringBuilderCache.release(sb));
                    }
                    if (LJIL) {
                        c2315311FdG.LJFF.set(0, Long.valueOf(System.currentTimeMillis()));
                        C2315581Fdh c2315581Fdh2 = this.LJIILIIL.LIZ;
                        if (c2315581Fdh2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("USE ");
                            sb2.append(c2315311FdG.LIZ);
                            sb2.append(c2315311FdG.LIZLLL());
                            sb2.append('\n');
                            c2315581Fdh2.LIZIZ(StringBuilderCache.release(sb2));
                        }
                    }
                    if (z) {
                        C2317631Fh0<Long> c2317631Fh03 = this.LJIIZILJ;
                        c2317631Fh03.LIZ = Long.valueOf(c2317631Fh03.LIZ.longValue() + 1);
                        c2315311FdG.LJ.LIZ = this.LJIIZILJ.LIZ;
                    }
                } else {
                    this.LJIJ.remove(c2315311FdG.LIZ);
                    C2315581Fdh c2315581Fdh3 = this.LJIILIIL.LIZ;
                    if (c2315581Fdh3 != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("REMOVE ");
                        sb3.append(c2315311FdG.LIZ);
                        sb3.append('\n');
                        c2315581Fdh3.LIZIZ(StringBuilderCache.release(sb3));
                    }
                }
                C2315581Fdh c2315581Fdh4 = this.LJIILIIL.LIZ;
                if (c2315581Fdh4 != null) {
                    c2315581Fdh4.LIZ();
                }
                if (this.LJIIJJI.LIZ.longValue() > this.LIZLLL || LJIIIZ()) {
                    this.LJIJI.execute(this.LJIJJ);
                }
                return;
            }
            throw new IllegalStateException();
        } finally {
            c2315741Fdx.LIZIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FdK] */
    public C2315251FdA(String str, int i, int i2, long j, InterfaceC2316331Feu interfaceC2316331Feu, boolean z, boolean z2, boolean z3) {
        Map<String, C2315311FdG> c2316701FfV;
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = interfaceC2316331Feu;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        Boolean bool = Boolean.FALSE;
        this.LJIILL = new C2317631Fh0<>(bool);
        this.LJIILLIIL = new C2317631Fh0<>(bool);
        this.LJIIZILJ = new C2317631Fh0<>(0L);
        if (LJJII) {
            c2316701FfV = new C695902gs<>(new C2316701FfV(false));
        } else {
            c2316701FfV = new C2316701FfV<>(false);
        }
        this.LJIJ = c2316701FfV;
        this.LJIJI = new AsyncExecutor();
        this.LJIJJ = new Runnable() { // from class: X.1FdK
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v10, types: [V, java.lang.Integer] */
            @Override // java.lang.Runnable
            public final void run() {
                boolean z4;
                C2315251FdA c2315251FdA = this.a;
                C2315741Fdx c2315741Fdx = c2315251FdA.LJIILJJIL;
                c2315741Fdx.LIZ();
                try {
                    if (!c2315251FdA.LJIILL.LIZ.booleanValue()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4 | c2315251FdA.LJIILLIIL.LIZ.booleanValue()) {
                        return;
                    }
                    c2315251FdA.LJIJJ();
                    if (c2315251FdA.LJIIIZ()) {
                        c2315251FdA.LJIIZILJ();
                        c2315251FdA.LJIIL.LIZ = 0;
                    }
                } finally {
                    c2315741Fdx.LIZIZ();
                }
            }
        };
        C2315371FdM c2315371FdMLIZ = new C2315371FdM(str).LIZ("journal");
        Intrinsics.checkNotNull(c2315371FdMLIZ);
        this.LJIIIIZZ = c2315371FdMLIZ;
        C2315371FdM c2315371FdMLIZ2 = new C2315371FdM(str).LIZ("journal.tmp");
        Intrinsics.checkNotNull(c2315371FdMLIZ2);
        this.LJIIIZ = c2315371FdMLIZ2;
        C2315371FdM c2315371FdMLIZ3 = new C2315371FdM(str).LIZ("journal.bkp");
        Intrinsics.checkNotNull(c2315371FdMLIZ3);
        this.LJIIJ = c2315371FdMLIZ3;
    }
}
