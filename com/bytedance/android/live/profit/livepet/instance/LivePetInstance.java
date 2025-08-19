package com.bytedance.android.live.profit.livepet.instance;

import X.AbstractC21065217Ot;
import X.C02PC;
import X.C1486800ogV;
import X.C1641610siC;
import X.C17AI;
import X.C17MI;
import X.C21064617On;
import X.C21065417Ov;
import X.C21065817Oz;
import X.C21092817Zj;
import X.C21092917Zk;
import X.C21223317um;
import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.common.JsonObjectAccessor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.subjects.SingleSubject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class LivePetInstance {
    public final Context LIZ;
    public final C21065417Ov LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C17MI LJ;
    public final SingleSubject<AbstractC21065217Ot> LJFF;
    public final SingleSubject<AbstractC21065217Ot> LJI;

    public final void LIZ() {
        if (!this.LIZJ) {
            if (!this.LIZLLL) {
                this.LIZJ = true;
                C21223317um.LIZ("LivePet/Instance", "instance create");
                String str = this.LIZIZ.LIZIZ;
                if (str == null) {
                    str = "";
                }
                C1641610siC c1641610siC = new C1641610siC(str);
                C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
                C21065817Oz c21065817OzLIZJ = C21064617On.LIZ.LIZJ(this.LIZIZ.LIZ);
                if (c21065817OzLIZJ != null) {
                    LivePetInstance$appendUrlParams$petConfig$1 factory = LivePetInstance$appendUrlParams$petConfig$1.INSTANCE;
                    Intrinsics.checkNotNullParameter(factory, "factory");
                    JsonObject jsonObjectDeepCopy = c21065817OzLIZJ.LIZ.deepCopy();
                    Intrinsics.checkNotNullExpressionValue(jsonObjectDeepCopy, "deepCopy(...)");
                    C21065817Oz c21065817Oz = (C21065817Oz) ((JsonObjectAccessor) factory.invoke(jsonObjectDeepCopy));
                    if (c21065817Oz != null) {
                        C02PC c02pc = c21065817Oz.LIZIZ;
                        KProperty<Object> property = C21065817Oz.LIZJ[0];
                        c02pc.getClass();
                        Intrinsics.checkNotNullParameter(property, "property");
                        JsonObject jsonObject = c21065817Oz.LIZ;
                        String str2 = c02pc.LIZ;
                        Gson gson = GsonHelper.get();
                        Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
                        jsonObject.add(str2, GsonProtectorUtils.toJsonTree(gson, null, c02pc.LIZIZ));
                        Set<Map.Entry<String, JsonElement>> setEntrySet = c21065817Oz.LIZ.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Intrinsics.checkNotNull(entry);
                            String str3 = (String) entry.getKey();
                            JsonElement jsonElement = (JsonElement) entry.getValue();
                            if (!jsonElement.isJsonNull()) {
                                Intrinsics.checkNotNull(str3);
                                c1641610siCLIZLLL.LIZIZ(str3, jsonElement.toString());
                            }
                        }
                    }
                }
                C21092917Zk c21092917ZkIC0 = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LIZ, c1641610siC.LIZJ(), new ALambdaS927S0100000_43(this, 158));
                if (c21092917ZkIC0 != null) {
                    this.LJ = c21092917ZkIC0;
                    C21092817Zj c21092817Zj = c21092917ZkIC0.e;
                    if (c21092817Zj != null) {
                        c21092817Zj.load(null, null);
                        return;
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
            "Already destroyed".toString();
            throw new IllegalStateException("Already destroyed");
        }
        "Already created".toString();
        throw new IllegalStateException("Already created");
    }

    public LivePetInstance(Context context, C21065417Ov loadParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        this.LIZ = context;
        this.LIZIZ = loadParams;
        SingleSubject<AbstractC21065217Ot> singleSubject = new SingleSubject<>();
        this.LJFF = singleSubject;
        this.LJI = singleSubject;
    }
}
