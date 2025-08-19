package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.storage.service.StorageServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C3Q, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3Q extends C1C39 {
    public final StorageServiceImpl LIZJ;

    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) {
        return LJFF("getStorageInfoSync");
    }

    @Override // X.C1C39
    public final String LIZ(String str) {
        if (TextUtils.equals(str, "getStorageInfoSync")) {
            return SyncSampleEntry.TYPE;
        }
        return "async";
    }

    public C1C3Q(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getStorageInfoSync", "getStorageInfo"}), c1c36);
        this.LIZJ = new StorageServiceImpl(c1c36);
    }

    public final String LJFF(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StorageServiceImpl storageServiceImpl = this.LIZJ;
        double d = 1024;
        long jCeil = (long) Math.ceil((storageServiceImpl.LIZJ() * 1.0d) / d);
        long jCeil2 = (long) Math.ceil((10485760 * 1.0d) / d);
        SharedPreferences sp = storageServiceImpl.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(sp, "sp");
        Map<String, ?> all = sp.getAll();
        Intrinsics.checkExpressionValueIsNotNull(all, "sp.all");
        final JSONArray jSONArray = new JSONArray();
        StorageServiceImpl.LIZIZ(all.keySet(), new C1C3Y() { // from class: X.1C3W
            @Override // X.C1C3Y
            public final void onKeyAccepted(String str2) {
                jSONArray.put(str2);
            }
        });
        jSONObject.put("currentSize", jCeil);
        jSONObject.put("limitSize", jCeil2);
        jSONObject.put("keys", jSONArray);
        C1C39.LJ(str, jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.C1C39
    public final void LIZJ(Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C3V
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJFF = this.a.LJFF("getStorageInfo");
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(strLJFF);
                }
            }
        });
    }
}
