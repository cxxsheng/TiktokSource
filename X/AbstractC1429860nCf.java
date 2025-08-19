package X;

import android.util.Pair;
import com.bytedance.android.annie.bridge.method.abs.RequestResultModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0nCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1429860nCf {
    public final C1429870nCg LIZ;

    public AbstractC1429860nCf(C1429870nCg params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final RequestResultModel LIZ(C1429890nCi c1429890nCi) {
        Object str;
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(c1429890nCi, "<this>");
        RequestResultModel requestResultModel = new RequestResultModel();
        requestResultModel.LIZIZ(RequestResultModel.Code.Success);
        String strLJFF = this.LIZ.LJFF();
        Intrinsics.checkNotNull(strLJFF);
        byte[] bArr = c1429890nCi.LIZJ;
        if (Intrinsics.areEqual(strLJFF, "json")) {
            JsonParser jsonParser = new JsonParser();
            Intrinsics.checkNotNull(bArr);
            str = GsonProtectorUtils.parse(jsonParser, new String(bArr, Charsets.UTF_8)).getAsJsonObject();
        } else {
            Intrinsics.checkNotNull(bArr);
            str = new String(bArr, Charsets.UTF_8);
        }
        requestResultModel.LJFF(str);
        requestResultModel.LIZLLL(Integer.valueOf(c1429890nCi.LIZ));
        requestResultModel.LJI(this.LIZ.LJFF());
        List<? extends Pair<String, String>> list = c1429890nCi.LIZIZ;
        if (list != null) {
            jsonObject = new JsonObject();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                jsonObject.addProperty((String) pair.first, (String) pair.second);
            }
        } else {
            jsonObject = null;
        }
        requestResultModel.LIZJ(jsonObject);
        return requestResultModel;
    }
}
