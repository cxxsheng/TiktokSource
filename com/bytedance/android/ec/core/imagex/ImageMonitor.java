package com.bytedance.android.ec.core.imagex;

import X.C1886790z5e;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LruCache;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class ImageMonitor implements ByteXGenericLifecycleObserver {
    public static Point b;
    public static final ImageMonitor a = new ImageMonitor();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy((ImageMonitor$thresholdLargeImageMemorySize$2) new Function0<Long>() { // from class: com.bytedance.android.ec.core.imagex.ImageMonitor$thresholdLargeImageMemorySize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            ImageSettings.INSTANCE.getClass();
            return Long.valueOf(((Number) ImageSettings.LJIIJJI.getValue()).intValue() * 1024 * 1024);
        }
    });
    public static final Lazy d = LazyKt__LazyJVMKt.lazy((ImageMonitor$requestedImages$2) new Function0<LruCache<String, Object>>() { // from class: com.bytedance.android.ec.core.imagex.ImageMonitor$requestedImages$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LruCache<String, Object> invoke() {
            ImageSettings.INSTANCE.getClass();
            return new LruCache<>(((Number) ImageSettings.LIZIZ.getValue()).intValue());
        }
    });
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final Lazy f = LazyKt__LazyJVMKt.lazy((ImageMonitor$calculateBackgroundDurationEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageMonitor$calculateBackgroundDurationEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            ImageSettings.INSTANCE.getClass();
            if (((Number) ImageSettings.LJIILJJIL.getValue()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy g = LazyKt__LazyJVMKt.lazy((ImageMonitor$backgroundTimeRanges$2) new Function0<LinkedList<C1886790z5e>>() { // from class: com.bytedance.android.ec.core.imagex.ImageMonitor$backgroundTimeRanges$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedList<C1886790z5e> invoke() {
            return new LinkedList<>();
        }
    });

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onBackground();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x043d A[LOOP:1: B:267:0x0437->B:269:0x043d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0853 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x08ce  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0911 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0927  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x09a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x09d2  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0b27 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:705:0x09de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:732:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.facebook.imagepipeline.request.ImageRequest r49, X.C1886380z4z r50, org.json.JSONObject r51, boolean r52, boolean r53, boolean r54) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageMonitor.LJII(com.facebook.imagepipeline.request.ImageRequest, X.0z4z, org.json.JSONObject, boolean, boolean, boolean):void");
    }

    public static long LJ() {
        return ((Number) c.getValue()).longValue();
    }

    public final Point LJIIIIZZ() {
        Point pointScreenSize;
        if (b == null) {
            Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
            if (applicationContext != null) {
                pointScreenSize = ECUIExtensionsKt.screenSize(applicationContext);
            } else {
                pointScreenSize = null;
            }
            b = pointScreenSize;
        }
        return b;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onForeground() {
        C1886790z5e c1886790z5e = (C1886790z5e) ((LinkedList) g.getValue()).peekLast();
        if (c1886790z5e != null && c1886790z5e.LIZIZ == -1) {
            c1886790z5e.LIZIZ = SystemClock.elapsedRealtime();
        }
    }

    public static boolean LIZJ() {
        if (!ECAppInfoService.INSTANCE.isLocalTest()) {
            int iRandom = (int) (Math.random() * 100);
            ImageSettings.INSTANCE.getClass();
            if (iRandom >= ((int) (((Number) ImageSettings.LJIILL.getValue()).floatValue() * 100))) {
                return false;
            }
            return true;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onBackground() {
        Lazy lazy = g;
        int size = ((LinkedList) lazy.getValue()).size();
        ImageSettings.INSTANCE.getClass();
        if (size >= ((Number) ImageSettings.LJIILJJIL.getValue()).intValue()) {
            ((LinkedList) lazy.getValue()).removeFirst();
        }
        ((LinkedList) lazy.getValue()).addLast(new C1886790z5e(SystemClock.elapsedRealtime()));
    }

    public static long LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return -1L;
        }
        long jOptLong = jSONObject.optLong("producer_start", -1L);
        long jOptLong2 = jSONObject.optLong("producer_end", -1L);
        if (jOptLong < 0 || jOptLong2 < 0) {
            return -1L;
        }
        return jOptLong2 - jOptLong;
    }

    public static boolean LJFF(Uri uri) {
        String path;
        if (uri != null && (path = uri.getPath()) != null && ((LruCache) d.getValue()).get(path) != null) {
            return true;
        }
        return false;
    }

    public static void LJI(Uri uri) {
        String path;
        if (uri != null && (path = uri.getPath()) != null) {
            ((LruCache) d.getValue()).put(path, ProfileManager.VERSION);
        }
    }

    public static JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                jSONObject2.put(next, objOpt);
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZ(kotlin.ranges.LongRange r13) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.ec.core.imagex.ImageMonitor.g
            java.lang.Object r0 = r0.getValue()
            java.util.AbstractSequentialList r0 = (java.util.AbstractSequentialList) r0
            java.util.Iterator r12 = r0.iterator()
            r10 = 0
            r8 = 0
        L10:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r5 = r12.next()
            X.0z5e r5 = (X.C1886790z5e) r5
            r5.getClass()
            java.lang.String r0 = "range"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            long r3 = r13.getLast()
            long r1 = r13.getFirst()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Leb
            long r3 = r13.getLast()
            long r1 = r13.getFirst()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5d
            long r1 = r5.LIZIZ
            long r3 = r5.LIZ
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5d
            long r1 = r13.getFirst()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L5d
            long r3 = r5.LIZIZ
            long r1 = r13.getLast()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L5d
            long r2 = r5.LIZIZ
            long r0 = r5.LIZ
        L5a:
            long r2 = r2 - r0
        L5b:
            long r8 = r8 + r2
            goto L10
        L5d:
            long r3 = r13.getLast()
            long r1 = r13.getFirst()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L8c
            long r1 = r5.LIZIZ
            long r3 = r5.LIZ
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L8c
            long r1 = r13.getFirst()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L8c
            long r3 = r5.LIZIZ
            long r1 = r13.getLast()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L8c
            long r2 = r13.getLast()
            long r0 = r13.getFirst()
            goto L5a
        L8c:
            long r6 = r5.LIZ
            long r3 = r5.LIZIZ
            long r1 = r13.getFirst()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto La3
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto La3
            long r2 = r5.LIZIZ
            long r0 = r13.getFirst()
            goto L5a
        La3:
            long r6 = r5.LIZ
            long r3 = r5.LIZIZ
            long r1 = r13.getLast()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto Lba
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto Lba
            long r2 = r13.getLast()
            long r0 = r5.LIZ
            goto L5a
        Lba:
            long r1 = r5.LIZ
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 <= 0) goto Leb
            long r1 = r5.LIZIZ
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 > 0) goto Leb
            long r3 = r13.getFirst()
            long r1 = r5.LIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld9
            long r2 = r13.getLast()
            long r0 = r13.getFirst()
            goto L5a
        Ld9:
            long r3 = r13.getLast()
            long r1 = r5.LIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Leb
            long r2 = r13.getLast()
            long r0 = r5.LIZ
            goto L5a
        Leb:
            r2 = 0
            goto L5b
        Lef:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageMonitor.LIZ(kotlin.ranges.LongRange):long");
    }
}
