package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.scope.MetaService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.scope.ServiceContainer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21234017wV {
    public static final boolean LIZIZ(InterfaceC1530005s7 interfaceC1530005s7) {
        Intrinsics.checkNotNullParameter(interfaceC1530005s7, "<this>");
        ScopeManager.LIZ.getClass();
        if (ScopeManager.LJ(interfaceC1530005s7) != null) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(InterfaceC1530005s7 interfaceC1530005s7) {
        Intrinsics.checkNotNullParameter(interfaceC1530005s7, "<this>");
        ScopeManager.LIZ.getClass();
        C21233917wU c21233917wULJ = ScopeManager.LJ(interfaceC1530005s7);
        if (c21233917wULJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scope ");
            sb.append(interfaceC1530005s7);
            sb.append(" is not entered");
            C17PO.LIZ(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        if (c21233917wULJ == ScopeManager.LIZJ) {
            C17PO.LIZ(new IllegalArgumentException("Cannot leave root scope"));
        } else {
            c21233917wULJ.LIZ();
        }
    }

    public static final void LIZ(InterfaceC1530005s7 interfaceC1530005s7) {
        InterfaceC1530005s7 parentScope;
        int readHoldCount;
        int readHoldCount2;
        InterfaceC21081417Uz interfaceC21081417Uz;
        Intrinsics.checkNotNullParameter(interfaceC1530005s7, "<this>");
        ScopeManager.LIZ.getClass();
        if (ScopeManager.LJ(interfaceC1530005s7) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Scope ");
            sb.append(interfaceC1530005s7);
            sb.append(" is already entered");
            C17PO.LIZ(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        if (!(interfaceC1530005s7 instanceof InterfaceC21081417Uz) || (interfaceC21081417Uz = (InterfaceC21081417Uz) interfaceC1530005s7) == null || (parentScope = interfaceC21081417Uz.getParentScope()) == null) {
            parentScope = ScopeManager.LJ;
        }
        C21233917wU c21233917wULJ = ScopeManager.LJ(parentScope);
        if (c21233917wULJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Enclosing scope ");
            sb2.append(parentScope);
            sb2.append(" is not entered");
            C17PO.LIZ(new IllegalStateException(StringBuilderCache.release(sb2)));
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c21233917wULJ.LIZIZ;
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
            if (!c21233917wULJ.LIZ) {
                C21233917wU c21233917wU = new C21233917wU(interfaceC1530005s7, c21233917wULJ, new AObjectS521S0100000_43(interfaceC1530005s7, 17));
                ReentrantReadWriteLock reentrantReadWriteLock2 = c21233917wU.LIZIZ;
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock2.readLock();
                if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                    readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                    for (int i3 = 0; i3 < readHoldCount2; i3++) {
                        lock2.unlock();
                    }
                } else {
                    readHoldCount2 = 0;
                }
                ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                writeLock2.lock();
                try {
                    c21233917wULJ.LJ(c21233917wU);
                    ((ConcurrentHashMap) ScopeManager.LIZLLL).put(interfaceC1530005s7, c21233917wU);
                    ScopeManager.LIZ.getClass();
                    Set setLIZIZ = ScopeManager.LIZIZ(ScopeManager.LIZLLL(interfaceC1530005s7));
                    Collection<MetaService> metaServices = c21233917wULJ.LJI(interfaceC1530005s7);
                    Intrinsics.checkNotNullParameter(metaServices, "metaServices");
                    ServiceContainer serviceContainer = c21233917wU.LJII;
                    serviceContainer.getClass();
                    Iterator it = ((ArrayList) metaServices).iterator();
                    while (it.hasNext()) {
                        serviceContainer.LJFF.LIZ((MetaService) it.next());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ScopeManager.LIZ.getClass();
                    ScopeManager.LIZ(linkedHashMap, setLIZIZ);
                    c21233917wU.LJFF(linkedHashMap);
                    if (c21233917wU.LIZ) {
                        while (i < readHoldCount) {
                            lock.lock();
                            i++;
                        }
                        writeLock.unlock();
                        return;
                    }
                    for (int i4 = 0; i4 < readHoldCount2; i4++) {
                        lock2.lock();
                    }
                    writeLock2.unlock();
                    while (i < readHoldCount) {
                        lock.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return;
                } finally {
                    for (int i5 = 0; i5 < readHoldCount2; i5++) {
                        lock2.lock();
                    }
                    writeLock2.unlock();
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Enclosing scope ");
            sb3.append(parentScope);
            sb3.append(" is destroyed");
            throw new IllegalStateException(StringBuilderCache.release(sb3));
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }
}
