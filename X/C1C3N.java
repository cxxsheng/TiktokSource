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

/* renamed from: X.1C3N, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3N extends C1C39 {
    public final StorageServiceImpl LIZJ;

    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) {
        return LJFF("removeStorageSync", map);
    }

    @Override // X.C1C39
    public final String LIZ(String str) {
        if (TextUtils.equals(str, "removeStorageSync")) {
            return SyncSampleEntry.TYPE;
        }
        return "async";
    }

    public C1C3N(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"removeStorageSync", "removeStorage"}), c1c36);
        this.LIZJ = new StorageServiceImpl(c1c36);
    }

    @Override // X.C1C39
    public final void LIZJ(final Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C3T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJFF = this.a.LJFF("removeStorage", map);
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(strLJFF);
                }
            }
        });
    }

    public final String LJFF(String str, Map<String, ? extends Object> map) throws JSONException {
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
        if (storageServiceImpl.LIZIZ.getString(strLIZLLL, null) != null) {
            long j = -r0.length();
            synchronized (storageServiceImpl) {
                storageServiceImpl.LIZ.LIZ = storageServiceImpl.LIZJ() + j;
            }
        }
        SharedPreferences.Editor editorRemove = storageServiceImpl.LIZIZ.edit().remove(strLIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("__type__");
        if (editorRemove.remove(StringBuilderCache.release(sb)).commit()) {
            C1C39.LJ(str, jSONObject);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove storage fail,key == ");
            sb2.append(strLIZLLL);
            C1C39.LIZIZ(21101, str, StringBuilderCache.release(sb2), jSONObject);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
    }
}
