package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.extents.api.builtin.impl.storage.service.StorageServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C3P, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3P extends C1C39 {
    public final StorageServiceImpl LIZJ;

    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) {
        return LJFF("getStorageSync", map);
    }

    @Override // X.C1C39
    public final String LIZ(String str) {
        if (TextUtils.equals(str, "getStorageSync")) {
            return SyncSampleEntry.TYPE;
        }
        return "async";
    }

    public C1C3P(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getStorageSync", "getStorage"}), c1c36);
        this.LIZJ = new StorageServiceImpl(c1c36);
    }

    @Override // X.C1C39
    public final void LIZJ(final Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C3S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJFF = this.a.LJFF("getStorage", map);
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(strLJFF);
                }
            }
        });
    }

    public final String LJFF(String str, Map<String, ? extends Object> map) throws JSONException {
        C1C3X c1c3x;
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            C1C39.LIZIZ(0, str, "params is null", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        String strLIZLLL = new C1517130pTQ(map).LIZLLL("key");
        if (Intrinsics.areEqual(strLIZLLL, "")) {
            C1C39.LIZIZ(20000, str, "key is illegal", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "result.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        StorageServiceImpl storageServiceImpl = this.LIZJ;
        String strLIZ = storageServiceImpl.LIZ(strLIZLLL);
        String string = storageServiceImpl.LIZIZ.getString(strLIZ, null);
        if (string != null) {
            SharedPreferences sharedPreferences = storageServiceImpl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("__type__");
            String string2 = sharedPreferences.getString(StringBuilderCache.release(sb), "");
            if (string2 == null) {
                Intrinsics.throwNpe();
            }
            c1c3x = new C1C3X(true, string, string2);
        } else {
            c1c3x = new C1C3X(false, "", "String");
        }
        if (c1c3x.LIZ) {
            jSONObject.put("data", c1c3x.LIZIZ);
            jSONObject.put("dataType", c1c3x.LIZJ);
            C1C39.LJ(str, jSONObject);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data not found, key == ");
            sb2.append(str);
            C1C39.LIZIZ(21101, str, StringBuilderCache.release(sb2), jSONObject);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
    }
}
