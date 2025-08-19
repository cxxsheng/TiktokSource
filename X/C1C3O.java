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
import com.xiaomi.clientreport.data.Config;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C3O, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3O extends C1C39 {
    public final StorageServiceImpl LIZJ;

    @Override // X.C1C39
    public final String LIZLLL(Map<String, ? extends Object> map) {
        return LJFF("setStorageSync", map);
    }

    @Override // X.C1C39
    public final String LIZ(String str) {
        if (TextUtils.equals(str, "setStorageSync")) {
            return SyncSampleEntry.TYPE;
        }
        return "async";
    }

    public C1C3O(C1C36 c1c36) {
        super(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"setStorageSync", "setStorage"}), c1c36);
        this.LIZJ = new StorageServiceImpl(c1c36);
    }

    @Override // X.C1C39
    public final void LIZJ(final Map<String, ? extends Object> map, final InterfaceC1809530x52 interfaceC1809530x52) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.1C3U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strLJFF = this.a.LJFF("setStorage", map);
                InterfaceC1809530x52 interfaceC1809530x522 = interfaceC1809530x52;
                if (interfaceC1809530x522 != null) {
                    interfaceC1809530x522.invoke(strLJFF);
                }
            }
        });
    }

    public final String LJFF(String str, Map<String, ? extends Object> map) throws JSONException {
        long length;
        StorageServiceImpl.SetStorageResult setStorageResult;
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            C1C39.LIZIZ(0, str, "params is null", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "result.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        C1517130pTQ c1517130pTQ = new C1517130pTQ(map);
        String strLIZLLL = c1517130pTQ.LIZLLL("key");
        String strLIZLLL2 = c1517130pTQ.LIZLLL("data");
        String strLIZLLL3 = c1517130pTQ.LIZLLL("dataType");
        if (!Intrinsics.areEqual(strLIZLLL, "") && !Intrinsics.areEqual(strLIZLLL3, "")) {
            StorageServiceImpl storageServiceImpl = this.LIZJ;
            storageServiceImpl.getClass();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strLIZLLL2.getBytes(charset);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            long length2 = bytes.length;
            if (length2 > Config.DEFAULT_MAX_FILE_LENGTH) {
                setStorageResult = StorageServiceImpl.SetStorageResult.ITEM_LIMIT;
            } else {
                String string = storageServiceImpl.LIZIZ.getString(strLIZLLL, null);
                if (string != null) {
                    byte[] bytes2 = string.getBytes(charset);
                    Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                    length = bytes2.length;
                } else {
                    length = 0;
                }
                if ((storageServiceImpl.LIZJ() + length2) - length > 10485760) {
                    setStorageResult = StorageServiceImpl.SetStorageResult.TOTAL_LIMIT;
                } else {
                    String strLIZ = storageServiceImpl.LIZ(strLIZLLL);
                    SharedPreferences.Editor editorPutString = storageServiceImpl.LIZIZ.edit().putString(strLIZ, strLIZLLL2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append("__type__");
                    if (editorPutString.putString(StringBuilderCache.release(sb), strLIZLLL3).commit()) {
                        long j = length2 - length;
                        synchronized (storageServiceImpl) {
                            storageServiceImpl.LIZ.LIZ = storageServiceImpl.LIZJ() + j;
                        }
                        setStorageResult = StorageServiceImpl.SetStorageResult.SUCCESS;
                    } else {
                        setStorageResult = StorageServiceImpl.SetStorageResult.FAIL;
                    }
                }
            }
            int i = C1C3R.LIZ[setStorageResult.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C1C39.LJ(str, jSONObject);
                        }
                    } else {
                        C1C39.LIZIZ(21103, str, "set storage fail", jSONObject);
                    }
                } else {
                    C1C39.LIZIZ(21102, str, "exceed storage max size 10485760Mb", jSONObject);
                }
            } else {
                C1C39.LIZIZ(21101, str, "exceed storage item max length", jSONObject);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "result.toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        C1C39.LIZIZ(20000, str, "key or dataType is illegal", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "result.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
    }
}
