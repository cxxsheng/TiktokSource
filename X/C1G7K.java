package X;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.frankie.IFrankieConfig;
import com.bytedance.frankie.model.PatchFetchInfo;
import com.bytedance.frankie.model.Response;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G7K, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7K {
    public final IFrankieConfig LIZ;
    public final Application LIZIZ;

    public static List LIZ(String str) throws IllegalAccessException {
        if (!TextUtils.isEmpty(str)) {
            Response response = (Response) GsonProtectorUtils.fromJson(new Gson(), str, Response.class);
            if (TextUtils.equals("success", response.message)) {
                List<PatchFetchInfo> list = response.data.patch;
                if (list == null) {
                    return new ArrayList();
                }
                return list;
            }
            throw new IllegalAccessException(String.format("an error occurred on this interface, response is %s", str));
        }
        throw new IllegalAccessException("response is null");
    }

    public C1G7K(Application application, IFrankieConfig iFrankieConfig) {
        this.LIZIZ = application;
        this.LIZ = iFrankieConfig;
    }
}
