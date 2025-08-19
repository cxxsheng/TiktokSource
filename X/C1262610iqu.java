package X;

import Y.AConsumerS279S0200000_27;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262610iqu {
    public static final C1262610iqu LIZIZ = new C1262610iqu();
    public C1261800ipb LIZ;

    public final void LIZLLL() {
        C1261800ipb c1261800ipb;
        Runnable runnable;
        if (this.LIZ == null) {
            return;
        }
        C1274240j9f c1274240j9f = C1274240j9f.LIZ;
        c1274240j9f.getClass();
        if (!C1274240j9f.LIZIZ && (c1261800ipb = this.LIZ) != null && (runnable = c1261800ipb.LJII) != null) {
            runnable.run();
        }
        c1274240j9f.getClass();
        if (!C1274240j9f.LIZIZ) {
            return;
        }
        C1262590iqs c1262590iqs = C1262590iqs.LIZJ;
        final C1262590iqs c1262590iqs2 = C1262590iqs.LIZJ;
        synchronized (c1262590iqs2) {
            c1262590iqs2.LIZ.execute(new Runnable() { // from class: X.0ir1
                @Override // java.lang.Runnable
                public final void run() {
                    final C1262590iqs this$0 = c1262590iqs2;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (this$0.LIZIZ.get() == 0) {
                        for (InterfaceC1262660iqz interfaceC1262660iqz : CollectionsKt___CollectionsKt.toList(((LinkedHashMap) C1262930irQ.LIZ).values())) {
                            for (final C1262700ir3 c1262700ir3 : interfaceC1262660iqz.LIZLLL()) {
                                this$0.LIZIZ.incrementAndGet();
                                final boolean z = interfaceC1262660iqz instanceof C1262870irK;
                                final long jCurrentTimeMillis = System.currentTimeMillis();
                                if (z) {
                                    C1261880ipj.LIZ(9, -1L, c1262700ir3.LJ);
                                }
                                C1274240j9f c1274240j9f2 = C1274240j9f.LIZ;
                                File file = c1262700ir3.LIZIZ;
                                int i = c1262700ir3.LIZ;
                                String extraJson = c1262700ir3.LIZJ;
                                c1274240j9f2.getClass();
                                Intrinsics.checkNotNullParameter(file, "file");
                                Intrinsics.checkNotNullParameter(extraJson, "extraJson");
                                Observable observableCreate = Observable.create(new C1263440isF(file, extraJson, i));
                                Intrinsics.checkNotNullExpressionValue(observableCreate, "create { _observer ->\n            uploadFileInternal(file, type, extraJson, _observer)\n        }");
                                observableCreate.observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0ir2
                                    @Override // io.reactivex.functions.Consumer
                                    public final void accept(Object obj) {
                                        int i2;
                                        C1262590iqs this$02 = this$0;
                                        boolean z2 = z;
                                        C1262700ir3 _uploaderInfo = c1262700ir3;
                                        long j = jCurrentTimeMillis;
                                        Boolean result = (Boolean) obj;
                                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                                        Intrinsics.checkNotNullParameter(_uploaderInfo, "$_uploaderInfo");
                                        this$02.LIZIZ.decrementAndGet();
                                        if (z2) {
                                            String str = _uploaderInfo.LJ;
                                            Intrinsics.checkNotNullExpressionValue(result, "result");
                                            if (result.booleanValue()) {
                                                i2 = 10;
                                            } else {
                                                i2 = 11;
                                            }
                                            C1261880ipj.LIZ(i2, System.currentTimeMillis() - j, str);
                                        }
                                        C444910HPy.LIZJ(_uploaderInfo.LIZLLL);
                                    }
                                }, new AConsumerS279S0200000_27(this$0, c1262700ir3, 0));
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LJ() {
        C1261800ipb c1261800ipb = this.LIZ;
        if (c1261800ipb == null) {
            return;
        }
        Intrinsics.checkNotNull(c1261800ipb);
        if (c1261800ipb.LJI.containsKey(1001)) {
            C1261800ipb c1261800ipb2 = this.LIZ;
            Intrinsics.checkNotNull(c1261800ipb2);
            if (c1261800ipb2.LJI.containsKey(4)) {
                C1261800ipb c1261800ipb3 = this.LIZ;
                Intrinsics.checkNotNull(c1261800ipb3);
                c1261800ipb3.LJI.remove(1001);
            }
        }
        C1261800ipb config = this.LIZ;
        Intrinsics.checkNotNull(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator it = ((LinkedHashMap) C1262930irQ.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC1262660iqz) ((Map.Entry) it.next()).getValue()).LIZ(config);
        }
        C1261850ipg c1261850ipg = C1261850ipg.LIZJ;
        C1261800ipb c1261800ipb4 = this.LIZ;
        Intrinsics.checkNotNull(c1261800ipb4);
        c1261850ipg.LIZIZ(c1261800ipb4);
        LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c A[Catch: all -> 0x01d7, TryCatch #0 {all -> 0x01d7, blocks: (B:30:0x00d6, B:32:0x00da, B:34:0x00e7, B:45:0x0145, B:47:0x0149, B:49:0x0156, B:54:0x017e, B:56:0x0182, B:58:0x018f, B:66:0x01d1, B:63:0x01b7, B:65:0x01bd, B:37:0x010c, B:39:0x011b, B:41:0x011f), top: B:71:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b7 A[Catch: all -> 0x01d7, TryCatch #0 {all -> 0x01d7, blocks: (B:30:0x00d6, B:32:0x00da, B:34:0x00e7, B:45:0x0145, B:47:0x0149, B:49:0x0156, B:54:0x017e, B:56:0x0182, B:58:0x018f, B:66:0x01d1, B:63:0x01b7, B:65:0x01bd, B:37:0x010c, B:39:0x011b, B:41:0x011f), top: B:71:0x00d6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1262610iqu.LIZJ():void");
    }

    public final InterfaceC1262660iqz LIZ(int i) {
        if (this.LIZ == null) {
            return null;
        }
        return (InterfaceC1262660iqz) ((LinkedHashMap) C1262930irQ.LIZ).get(Integer.valueOf(i));
    }

    public final synchronized void LIZIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = config;
        C1262930irQ.LIZ(config);
        C1261850ipg.LIZJ.LIZIZ(config);
        LIZJ();
    }
}
