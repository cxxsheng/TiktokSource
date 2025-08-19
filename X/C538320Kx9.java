package X;

import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.manager.TimonMediaManager;
import com.google.gson.JsonObject;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0Kx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538320Kx9<T> implements TimonMediaCallback<T> {
    public final TimonMediaCallback<T> LIZ;
    public final TimonMedia.ExtraInfo LIZIZ;

    public C538320Kx9(TimonMediaCallback<T> timonMediaCallback, TimonMedia.ExtraInfo extraInfo) {
        this.LIZ = timonMediaCallback;
        this.LIZIZ = extraInfo;
        JsonObject jsonObject = TimonMediaManager.LIZ;
        TimonMediaManager.LIZJ.LIZ(310001, extraInfo.LJIIIIZZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("method_id", String.valueOf(extraInfo.LJFF))));
    }

    @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
    public final void LIZ(int i, T t2, String str) {
        this.LIZIZ.LJI.put("result_code", String.valueOf(i));
        JsonObject jsonObject = TimonMediaManager.LIZ;
        InterfaceC538370KxE interfaceC538370KxE = TimonMediaManager.LIZJ;
        TimonMedia.ExtraInfo extraInfo = this.LIZIZ;
        interfaceC538370KxE.LIZ(extraInfo.LJFF, extraInfo.LJIIIIZZ, extraInfo.LJI);
        this.LIZ.LIZ(i, t2, str);
    }
}
