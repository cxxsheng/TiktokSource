package X;

import Y.ACallableS11S2100000_44;
import Y.ACallableS431S0100000_44;
import com.bytedance.keva.Keva;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RQ implements InterfaceC21097617aV {
    public final Keva LIZ;

    @Override // X.InterfaceC21097617aV
    public final Completable clear() {
        this.LIZ.clear();
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
        return completableComplete;
    }

    @Override // X.InterfaceC21097617aV
    public final Single getString() {
        Single singleFromCallable = Single.fromCallable(new ACallableS11S2100000_44(this, 0));
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
        return singleFromCallable;
    }

    @Override // X.InterfaceC21097617aV
    public final Single<Map<String, ?>> getAll() {
        Single<Map<String, ?>> singleFromCallable = Single.fromCallable(new ACallableS431S0100000_44(this, 17));
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
        return singleFromCallable;
    }

    public C18RQ(Keva kevaImpl) {
        Intrinsics.checkNotNullParameter(kevaImpl, "kevaImpl");
        this.LIZ = kevaImpl;
    }

    @Override // X.InterfaceC21097617aV
    public final Completable LIZ(String str) {
        LJ("__version__", str);
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
        return completableComplete;
    }

    @Override // X.InterfaceC21097617aV
    public final void LJII(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.erase(key);
    }

    @Override // X.InterfaceC21097617aV
    public final long LJIIIIZZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getLong(key, 0L);
    }

    @Override // X.InterfaceC21097617aV
    public final boolean LJIIIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getBoolean(key, false);
    }

    @Override // X.InterfaceC21097617aV
    public final Completable LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeBoolean(key, true);
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
        return completableComplete;
    }

    @Override // X.InterfaceC21097617aV
    public final Completable LJFF(Map<String, ?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (Map.Entry<String, ?> entry : value.entrySet()) {
            Object value2 = entry.getValue();
            if (value2 instanceof Boolean) {
                Keva keva = this.LIZ;
                String key = entry.getKey();
                Object value3 = entry.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                keva.storeBoolean(key, ((Boolean) value3).booleanValue());
            } else if (value2 instanceof String) {
                Keva keva2 = this.LIZ;
                String key2 = entry.getKey();
                Object value4 = entry.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.String");
                keva2.storeString(key2, (String) value4);
            } else if (value2 instanceof byte[]) {
                Keva keva3 = this.LIZ;
                String key3 = entry.getKey();
                Object value5 = entry.getValue();
                Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.ByteArray");
                keva3.storeBytes(key3, (byte[]) value5);
            } else if (value2 instanceof Integer) {
                Keva keva4 = this.LIZ;
                String key4 = entry.getKey();
                Object value6 = entry.getValue();
                Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type kotlin.Int");
                keva4.storeInt(key4, ((Integer) value6).intValue());
            } else if (value2 instanceof Long) {
                Keva keva5 = this.LIZ;
                String key5 = entry.getKey();
                Object value7 = entry.getValue();
                Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type kotlin.Long");
                keva5.storeLong(key5, ((Long) value7).longValue());
            } else if (value2 instanceof Float) {
                Keva keva6 = this.LIZ;
                String key6 = entry.getKey();
                Object value8 = entry.getValue();
                Intrinsics.checkNotNull(value8, "null cannot be cast to non-null type kotlin.Float");
                keva6.storeFloat(key6, ((Float) value8).floatValue());
            } else if (value2 instanceof Double) {
                Keva keva7 = this.LIZ;
                String key7 = entry.getKey();
                Object value9 = entry.getValue();
                Intrinsics.checkNotNull(value9, "null cannot be cast to non-null type kotlin.Double");
                keva7.storeDouble(key7, ((Double) value9).doubleValue());
            }
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
        return completableComplete;
    }

    @Override // X.InterfaceC21097617aV
    public final void LIZLLL(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeLong(key, j);
    }

    @Override // X.InterfaceC21097617aV
    public final void LJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.storeString(key, str);
    }

    @Override // X.InterfaceC21097617aV
    public final String LJI(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String string = this.LIZ.getString(key, defValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
