package X;

import Y.AComparatorS64S0000000_10;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC468680IJj extends ContentObserver {
    public final RenamedLruCache<String, Boolean> LIZ;
    public final RenamedLruCache<String, Boolean> LIZIZ;
    public AsyncContext _async_context;

    public abstract boolean LIZ(String str);

    public abstract int LIZJ(Context context);

    public abstract List<C0IJZ> LJ();

    public abstract InterfaceC851870XNe LJFF();

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri, int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZLLL(uri, i, z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public AbstractC468680IJj() {
        super(null);
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "BaseObserver_<init>_handler");
        this.LIZ = new RenamedLruCache<>(20);
        this.LIZIZ = new RenamedLruCache<>(5);
    }

    public static boolean LIZIZ(RenamedLruCache renamedLruCache, String str) {
        if (str == null) {
            return true;
        }
        if (renamedLruCache.get(str) != null) {
            Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScreenShot: imgPath has done; imagePath = ");
            sb.append(str);
            function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
            return true;
        }
        renamedLruCache.put(str, Boolean.TRUE);
        return false;
    }

    public final void LIZLLL(Uri uri, int i, boolean z) {
        boolean z2;
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = ReplayContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flags = ");
        sb.append(i);
        sb.append(" onChange uri = ");
        sb.append(uri);
        sb.append(" selfChange = ");
        sb.append(z);
        function3.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb));
        if (!ReplayContext.LJ.invoke().booleanValue()) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "enable function is false");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ReplayContext.LIZIZ.invoke().booleanValue()) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "background is true");
            return;
        }
        Application application = ReplayContext.LIZ;
        if (application == null) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "ctx is null");
            return;
        }
        if (C437320Gyd.LIZ()) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "isLowMemory");
            return;
        }
        if (LIZJ(application) != 0) {
            if (LIZIZ(this.LIZIZ, String.valueOf(uri))) {
                Function3<? super Integer, ? super String, ? super String, Unit> function32 = ReplayContext.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uri has done ");
                sb2.append(String.valueOf(uri));
                function32.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb2));
                return;
            }
            Function3<? super Integer, ? super String, ? super String, Unit> function33 = ReplayContext.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LJFF().getTag());
            sb3.append(" permission denied");
            function33.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb3));
            Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
            if (function2 != null) {
                function2.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", LJFF().getTag()), TuplesKt.to("result", "permission_denied")));
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        List<C0IJZ> listLJ = LJ();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        Function3<? super Integer, ? super String, ? super String, Unit> function34 = ReplayContext.LIZLLL;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getReplayMediaItems cost ");
        sb4.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
        sb4.append("ms result size ");
        sb4.append(listLJ.size());
        function34.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb4));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            if (((C0IJZ) obj).LIZLLL * 1000 < jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        C0IJZ c0ijz = (C0IJZ) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS64S0000000_10(20)));
        if (c0ijz == null) {
            ReplayContext.LIZLLL.invoke(4, "ReplayAndroid", "firstOne is null");
            return;
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        String strStringPlus = Intrinsics.stringPlus(c0ijz.LJIIJ, c0ijz.LIZIZ);
        if (!LIZ(strStringPlus)) {
            Function3<? super Integer, ? super String, ? super String, Unit> function35 = ReplayContext.LIZLLL;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("filePath not valid ");
            sb5.append(strStringPlus);
            function35.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb5));
            return;
        }
        long j = c0ijz.LIZJ;
        long jAbs = Math.abs(jCurrentTimeMillis4 - (1000 * j));
        Function3<? super Integer, ? super String, ? super String, Unit> function36 = ReplayContext.LIZLLL;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("checkDateAdded: ");
        sb6.append(jAbs);
        function36.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb6));
        if (jAbs < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            Function3<? super Integer, ? super String, ? super String, Unit> function37 = ReplayContext.LIZLLL;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("currentTS = ");
            sb7.append(jCurrentTimeMillis4);
            sb7.append("; dateAdded = ");
            sb7.append(c0ijz.LIZLLL);
            sb7.append("; currentTs = ");
            sb7.append(jCurrentTimeMillis4);
            sb7.append("; modify = ");
            sb7.append(c0ijz.LIZJ);
            sb7.append("; interval = ");
            sb7.append(jAbs);
            function37.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb7));
            return;
        }
        String str = c0ijz.LIZIZ;
        if (LIZIZ(this.LIZ, str)) {
            Function3<? super Integer, ? super String, ? super String, Unit> function38 = ReplayContext.LIZLLL;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("filePath has done ");
            sb8.append(str);
            function38.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb8));
            return;
        }
        Function3<? super Integer, ? super String, ? super String, Unit> function39 = ReplayContext.LIZLLL;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("flag = ");
        sb9.append(i);
        sb9.append("; filePath = ");
        sb9.append(strStringPlus);
        sb9.append("; dateAdded = ");
        sb9.append(j);
        function39.invoke(4, "ReplayAndroid", StringBuilderCache.release(sb9));
        Function2<? super String, ? super Map<String, String>, Unit> function22 = ReplayContext.LIZJ;
        if (function22 != null) {
            function22.invoke("replay_screen_capture", MapsKt__MapsKt.mapOf(TuplesKt.to("trigger", LJFF().getTag()), TuplesKt.to("result", "success")));
        }
        C851880XNf.LIZJ(C851880XNf.LIZJ, new C0XNY(LJFF(), false, "file", jCurrentTimeMillis4, null, 16));
        C851880XNf.LIZLLL(new C0XNV(LJFF(), null, c0ijz.LIZIZ, jCurrentTimeMillis4, 2), null);
    }
}
