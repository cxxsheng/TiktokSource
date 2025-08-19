package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.gkfs.storage.io.GkFSBlockMMapBuffer;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Bpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221151Bpm {
    public static C2221131Bpk[] LIZLLL() {
        C2221131Bpk c2221131Bpk = AbstractC2221171Bpo.h;
        if (c2221131Bpk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maxBlockId");
        }
        IntProgression intProgressionDownTo = RangesKt___RangesKt.downTo(c2221131Bpk.LIZ, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intProgressionDownTo, 10));
        Iterator<Integer> it = intProgressionDownTo.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2221131Bpk(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            AbstractC2221171Bpo.f4613m.getClass();
            File fileLJFF = LJFF((C2221131Bpk) next);
            if (fileLJFF != null && fileLJFF.exists()) {
                arrayList2.add(next);
            }
        }
        Object[] array = arrayList2.toArray(new C2221131Bpk[0]);
        if (array != null) {
            return (C2221131Bpk[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static C2221131Bpk LIZJ(File file) {
        String it = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        String strSubstring = it.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) it, ".", 0, false, 6, (Object) null));
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstring);
        if (intOrNull != null) {
            return new C2221131Bpk(intOrNull.intValue());
        }
        return C2221131Bpk.LIZIZ;
    }

    public static File LJFF(C2221131Bpk c2221131Bpk) {
        if (Intrinsics.areEqual(c2221131Bpk, C2221131Bpk.LIZIZ)) {
            return null;
        }
        File file = AbstractC2221171Bpo.j;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootDir");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2221131Bpk.LIZ);
        sb.append(".gkfsb");
        return new File(file, StringBuilderCache.release(sb));
    }

    public static AbstractC2221171Bpo LJ(C2221131Bpk c2221131Bpk) {
        int readHoldCount;
        AbstractC2221171Bpo abstractC2221171Bpo;
        ReentrantReadWriteLock reentrantReadWriteLock = AbstractC2221171Bpo.k;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C2221161Bpn c2221161BpnRemove = AbstractC2221171Bpo.l.remove(c2221131Bpk);
            if (c2221161BpnRemove != null) {
                abstractC2221171Bpo = c2221161BpnRemove.LIZIZ;
            } else {
                abstractC2221171Bpo = null;
            }
            return abstractC2221171Bpo;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static AbstractC2221171Bpo LIZIZ(C2221131Bpk c2221131Bpk) {
        int readHoldCount;
        AbstractC2221171Bpo abstractC2221171BpoLIZ;
        ReentrantReadWriteLock reentrantReadWriteLock = AbstractC2221171Bpo.k;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            AbstractC2221171Bpo.f4613m.getClass();
            File fileLJFF = LJFF(c2221131Bpk);
            if (fileLJFF != null) {
                if (!fileLJFF.isFile()) {
                    AbstractC2221171Bpo.l.remove(c2221131Bpk);
                    return null;
                }
                C2221201Bpr c2221201Bpr = AbstractC2221171Bpo.l;
                C2221161Bpn c2221161Bpn = c2221201Bpr.get(c2221131Bpk);
                if (c2221161Bpn == null || (abstractC2221171BpoLIZ = c2221161Bpn.LIZIZ) == null) {
                    abstractC2221171BpoLIZ = LIZ(c2221131Bpk, fileLJFF, fileLJFF.length());
                    c2221201Bpr.put(c2221131Bpk, new C2221161Bpn(abstractC2221171BpoLIZ));
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return abstractC2221171BpoLIZ;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return null;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public static AbstractC2221171Bpo LIZ(final C2221131Bpk c2221131Bpk, final File file, long j) {
        Object objCreateFailure;
        try {
            objCreateFailure = new GkFSBlockMMapBuffer(c2221131Bpk, file, j);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.sto1.io.GkFSBlockBuffer$Companion", "createBuffer", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        final Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GkFSExecutor.LIZ(new Runnable() { // from class: X.0qbb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new C1560430qbG(EventSubType.BUILD_MMAP_BLOCK_BUFFER_FAILED, (String) null, (String) null, thM1869exceptionOrNullimpl.getMessage(), (String) null, 54).LIZIZ();
                }
            });
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        AbstractC2221171Bpo abstractC2221171Bpo = (AbstractC2221171Bpo) objCreateFailure;
        if (abstractC2221171Bpo == null) {
            return new AbstractC2221171Bpo(c2221131Bpk, file) { // from class: X.1Bpi
                public final RandomAccessFile n;

                @Override // X.AbstractC2221171Bpo
                public final int LIZ() {
                    return 1;
                }

                @Override // X.AbstractC2221171Bpo
                public final void LIZLLL(long j2) {
                }

                @Override // java.io.Flushable
                public final void flush() {
                }

                public final void finalize() {
                    LIZJ();
                }

                @Override // X.AbstractC2221171Bpo
                public final void LIZJ() {
                    synchronized (this) {
                        try {
                            this.n.close();
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.gkfs.sto1.io.GkFSBlockSafetyBuffer", "oclo", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GkFSBlockNormalBuffer@");
                    sb.append(hashCode());
                    sb.append("(id=");
                    sb.append(this.e.LIZ);
                    sb.append(", cacheSize=");
                    sb.append(LIZIZ());
                    sb.append(", backingFile=");
                    sb.append(this.f);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.n = new RandomAccessFile(file, "rws");
                }

                @Override // X.AbstractC2221171Bpo
                public final void LJ(int i, long j2, byte[] bArr, int i2) {
                    synchronized (this) {
                        this.n.seek(j2);
                        this.n.read(bArr, i, i2);
                    }
                }

                @Override // X.AbstractC2221171Bpo
                public final void LJFF(int i, long j2, byte[] bArr, int i2) {
                    synchronized (this) {
                        this.n.seek(j2);
                        this.n.write(bArr, i, i2);
                    }
                }
            };
        }
        return abstractC2221171Bpo;
    }
}
