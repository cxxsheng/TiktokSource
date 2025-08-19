package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.13Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20053913Ru {
    public static final C20053913Ru LJFF = new C20053913Ru();
    public final Object LIZ = new Object();
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final CopyOnWriteArraySet<Integer> LIZJ = new CopyOnWriteArraySet<>();
    public final LinkedList<C13S0> LIZLLL = new LinkedList<>();
    public final LimitSizeLinkedHashMap<String, Integer> LJ = new LimitSizeLinkedHashMap<>(10);

    public final int LIZ(String str, String str2) {
        boolean z;
        int i = this.LIZIZ.get();
        boolean z2 = true;
        if (!TextUtils.isEmpty(str) && this.LJ.containsKey(str)) {
            z = true;
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(str2) || !this.LJ.containsKey(str2)) {
            z2 = false;
        }
        if (z) {
            return this.LJ.get(str).intValue();
        }
        if (!z2) {
            return i;
        }
        return this.LJ.get(str2).intValue();
    }
}
