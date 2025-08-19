package X;

import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830640WbT {
    public static final C830650WbU LIZ(IDanmakuController iDanmakuController, InterfaceC830620WbR data) {
        Intrinsics.checkNotNullParameter(iDanmakuController, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        WeakHashMap<InterfaceC830620WbR, C830650WbU> weakHashMap = C830650WbU.LIZLLL;
        C830650WbU c830650WbU = weakHashMap.get(data);
        if (c830650WbU == null) {
            c830650WbU = new C830650WbU(new WeakReference(iDanmakuController), data);
            weakHashMap.put(data, c830650WbU);
        }
        return c830650WbU;
    }
}
