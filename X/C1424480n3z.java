package X;

import Y.AConsumerS112S0100000_25;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0n3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424480n3z implements InterfaceC1424080n3L {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public Disposable LIZLLL;
    public JSONArray LJ;
    public boolean LJFF;

    @Override // X.InterfaceC1424080n3L
    public final boolean isFinished() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1424080n3L
    public final Map<String, Object> getResult() {
        JSONArray jSONArray = this.LJ;
        if (jSONArray == null) {
            return new LinkedHashMap();
        }
        String str = this.LIZJ;
        Intrinsics.checkNotNull(jSONArray);
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(str, jSONArray));
    }

    @Override // X.InterfaceC1424080n3L
    public final void LIZ(C1424090n3M callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZLLL = Single.create(new SingleOnSubscribe() { // from class: X.0IEg
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0158  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
            /* JADX WARN: Type inference failed for: r15v0, types: [io.reactivex.SingleEmitter, io.reactivex.SingleEmitter<org.json.JSONArray>, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r9v3, types: [X.0IEj] */
            /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.SingleEmitter<org.json.JSONArray> r15) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 415
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C467350IEg.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS503S0200000_30(this, callBack, 129), 1), new AConsumerS112S0100000_25((Function1) new ALambdaS503S0200000_30(this, callBack, 130), 1));
    }

    public C1424480n3z(String localPath, int i) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.LIZ = localPath;
        this.LIZIZ = i;
        this.LIZJ = "lyrics";
    }
}
