package com.bytedance.android.ad.adtracker.daemon;

import android.os.SystemClock;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LogQueue {
    public final List<Entry> LIZ = new ArrayList();

    public static final class Entry {
        public static final Companion LJI = new Companion();
        public long LIZ;
        public String LIZIZ;
        public String LIZJ;
        public int LIZLLL;
        public int LJ;
        public long LJFF;

        public static final class Companion extends Pools.SynchronizedPool<Entry> {
            public Companion() {
                super(20);
            }

            @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
            public Entry acquire() {
                Entry entry = (Entry) super.acquire();
                if (entry == null) {
                    entry = new Entry();
                }
                entry.LJFF = SystemClock.uptimeMillis();
                return entry;
            }

            public final void releases(Entry... entryArr) {
                for (Entry entry : entryArr) {
                    release(entry);
                }
            }

            @Override // androidx.core.util.Pools.SynchronizedPool, androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
            public boolean release(Entry entry) {
                boolean zRelease = super.release((Companion) entry);
                if (zRelease) {
                    entry.LIZ = 0L;
                    entry.LIZIZ = null;
                    entry.LIZJ = null;
                    entry.LIZLLL = 0;
                    entry.LJ = 0;
                    entry.LJFF = 0L;
                }
                return zRelease;
            }
        }
    }

    public final Entry LIZ(Entry entry) {
        Object next;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Entry entry2 = (Entry) next;
                if (entry2 != null && entry.LIZ == entry2.LIZ && !(!Intrinsics.areEqual(entry.LIZIZ, entry2.LIZIZ)) && !(!Intrinsics.areEqual(entry.LIZJ, entry2.LIZJ))) {
                    if ((entry2.LJ | entry.LJ) == 3) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        return (Entry) next;
    }
}
