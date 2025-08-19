package X;

import X.C721202kx;
import X.InterfaceC719002kb;
import X.InterfaceC724002lP;
import android.os.Build;
import android.os.Parcel;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.parcel.JsonByteArray;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.bytedance.timon.ruler.adapter.provider.SettingsAndLocalStrategyProvider;
import com.bytedance.timonbase.TMEnv;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02lN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723802lN implements InterfaceC724402lT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC724402lT
    public final boolean LIZ() {
        return true;
    }

    public final InterfaceC724002lP LIZIZ() {
        return (InterfaceC724002lP) this.LJFF.getValue();
    }

    @Override // X.InterfaceC724402lT
    public final String name() {
        return "ParcelProvider";
    }

    @Override // X.InterfaceC724402lT
    public final int priority() {
        return 1;
    }

    @Override // X.InterfaceC724402lT
    public final void reset() {
        this.LJ = true;
    }

    @Override // X.InterfaceC724402lT
    public final boolean isSkip() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC724402lT
    public final String signature() {
        String string;
        InterfaceC724002lP interfaceC724002lPLIZIZ = LIZIZ();
        if (interfaceC724002lPLIZIZ != null && (string = interfaceC724002lPLIZIZ.getString("signature")) != null) {
            return string;
        }
        return "";
    }

    public C723802lN() {
        Lazy lazy = SettingsAndLocalStrategyProvider.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rule_settings_storage_with_parcel_");
        sb.append("v1");
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = Constants.EXTRA_KEY_APP_VERSION;
        this.LIZJ = "os_version";
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC724002lP>() { // from class: com.bytedance.timon.ruler.adapter.provider.LocalParcelStrategyProvider$localStorage$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC724002lP invoke() {
                InterfaceC724002lP interfaceC724002lPLIZ;
                InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
                if (interfaceC719002kb != null && (interfaceC724002lPLIZ = interfaceC719002kb.LIZ(this.this$0.LIZ)) != null) {
                    if (interfaceC724002lPLIZ.LIZ()) {
                        String string = interfaceC724002lPLIZ.getString(this.this$0.LIZIZ);
                        boolean z = TMEnv.LIZ;
                        if (Intrinsics.areEqual(string, String.valueOf(TMEnv.LJIIIZ)) && Intrinsics.areEqual(interfaceC724002lPLIZ.getString(this.this$0.LIZJ), String.valueOf(Build.VERSION.SDK_INT))) {
                            return interfaceC724002lPLIZ;
                        }
                    }
                    interfaceC724002lPLIZ.clear();
                    return interfaceC724002lPLIZ;
                }
                return null;
            }
        });
    }

    @Override // X.InterfaceC724402lT
    public final JsonObject strategies() {
        String string;
        byte[] bytes;
        InterfaceC724002lP interfaceC724002lPLIZIZ = LIZIZ();
        byte[] bytes2 = null;
        if (interfaceC724002lPLIZIZ != null) {
            string = interfaceC724002lPLIZIZ.getString("signature");
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("is_parcel_mode", Boolean.TRUE);
        jsonObject.addProperty("signature", string);
        InterfaceC724002lP interfaceC724002lPLIZIZ2 = LIZIZ();
        if (interfaceC724002lPLIZIZ2 != null) {
            bytes2 = interfaceC724002lPLIZIZ2.getBytes("rules");
        }
        if (bytes2 != null && bytes2.length != 0) {
            jsonObject.add("rules", new JsonByteArray(bytes2));
        }
        InterfaceC724002lP interfaceC724002lPLIZIZ3 = LIZIZ();
        if (interfaceC724002lPLIZIZ3 != null && (bytes = interfaceC724002lPLIZIZ3.getBytes("strategy_set")) != null && bytes.length != 0) {
            List<RuleModel> list = StrategyStore.LIZ;
            JsonObject jsonObject2 = new JsonObject();
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
            try {
                parcelObtain.unmarshall(bytes, 0, bytes.length);
                parcelObtain.setDataPosition(0);
                int i = parcelObtain.readInt();
                if (i != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (int i2 = 0; i2 < i; i2++) {
                        String string2 = parcelObtain.readString();
                        int i3 = parcelObtain.readInt();
                        if (i3 <= parcelObtain.dataAvail()) {
                            byte[] bArr = new byte[i3];
                            parcelObtain.readByteArray(bArr);
                            Pair pair = TuplesKt.to(string2, new JsonByteArray(bArr));
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        } else {
                            throw new IllegalStateException("parcel data is invalid");
                        }
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
                    }
                }
                parcelObtain.recycle();
                jsonObject.add("strategy_set", jsonObject2);
                return jsonObject;
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        return jsonObject;
    }

    @Override // X.InterfaceC724402lT
    public final void update() {
        String strSignature;
        JsonElement jsonElement;
        InterfaceC724002lP interfaceC724002lPLIZIZ = LIZIZ();
        if (interfaceC724002lPLIZIZ != null && true == interfaceC724002lPLIZIZ.LIZ()) {
            boolean zIsEmpty = this.LJ;
            String asString = null;
            if (!zIsEmpty) {
                strSignature = signature();
                zIsEmpty = TextUtils.isEmpty(strSignature);
            } else {
                strSignature = null;
            }
            if (!zIsEmpty) {
                SettingsAndLocalStrategyProvider settingsAndLocalStrategyProvider = SettingsAndLocalStrategyProvider.LIZLLL;
                if (C1244540iNl.LJI) {
                    asString = settingsAndLocalStrategyProvider.signature();
                } else {
                    JsonObject jsonObjectStrategies = settingsAndLocalStrategyProvider.strategies();
                    if (jsonObjectStrategies != null && (jsonElement = jsonObjectStrategies.get("signature")) != null) {
                        asString = jsonElement.getAsString();
                    }
                }
                if (TextUtils.isEmpty(asString) || TextUtils.equals(strSignature, asString)) {
                    return;
                }
            }
            JsonObject jsonObjectStrategies2 = SettingsAndLocalStrategyProvider.LIZLLL.strategies();
            if (jsonObjectStrategies2 != null && jsonObjectStrategies2.size() != 0) {
                JsonObject jsonObjectLIZ = StrategyStore.LIZ(jsonObjectStrategies2);
                if (jsonObjectLIZ != null) {
                    InterfaceC724002lP interfaceC724002lPLIZIZ2 = LIZIZ();
                    if (interfaceC724002lPLIZIZ2 != null) {
                        interfaceC724002lPLIZIZ2.clear();
                    }
                    JsonElement jsonElement2 = jsonObjectLIZ.get("signature");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "it.get(StrategyContract.Key.MD5)");
                    String signature = jsonElement2.getAsString();
                    JsonElement jsonElement3 = jsonObjectLIZ.get("rules");
                    if (jsonElement3 != null) {
                        byte[] bArr = ((JsonByteArray) jsonElement3).a;
                        JsonElement jsonElement4 = jsonObjectLIZ.get("strategy_set");
                        if (jsonElement4 != null) {
                            byte[] bArr2 = ((JsonByteArray) jsonElement4).a;
                            InterfaceC724002lP interfaceC724002lPLIZIZ3 = LIZIZ();
                            if (interfaceC724002lPLIZIZ3 != null) {
                                Intrinsics.checkExpressionValueIsNotNull(signature, "signature");
                                interfaceC724002lPLIZIZ3.putString("signature", signature);
                            }
                            InterfaceC724002lP interfaceC724002lPLIZIZ4 = LIZIZ();
                            if (interfaceC724002lPLIZIZ4 != null) {
                                interfaceC724002lPLIZIZ4.putBytes("rules", bArr);
                            }
                            InterfaceC724002lP interfaceC724002lPLIZIZ5 = LIZIZ();
                            if (interfaceC724002lPLIZIZ5 != null) {
                                interfaceC724002lPLIZIZ5.putBytes("strategy_set", bArr2);
                            }
                            InterfaceC724002lP interfaceC724002lPLIZIZ6 = LIZIZ();
                            if (interfaceC724002lPLIZIZ6 != null) {
                                interfaceC724002lPLIZIZ6.putString(this.LIZIZ, String.valueOf(TMEnv.LJIIIZ));
                            }
                            InterfaceC724002lP interfaceC724002lPLIZIZ7 = LIZIZ();
                            if (interfaceC724002lPLIZIZ7 != null) {
                                interfaceC724002lPLIZIZ7.putString(this.LIZJ, String.valueOf(Build.VERSION.SDK_INT));
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.JsonByteArray");
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ruler.parcel.JsonByteArray");
                    }
                }
                this.LJ = false;
            }
        }
    }
}
