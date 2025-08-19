package X;

import Y.ACallableS435S0100000_49;
import com.GlobalProxyLancet;
import com.benchmark.collection.ByteBenchV2;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.1Dix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267881Dix implements InterfaceC2267821Dir {
    public final /* synthetic */ ByteBenchV2 LIZ;

    public C2267881Dix(ByteBenchV2 byteBenchV2) {
        this.LIZ = byteBenchV2;
    }

    public final void LIZIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("info： ");
        sb.append(i);
        sb.append(", message: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("BytebenchV2");
        switch (i) {
            case 100:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.INIT;
                break;
            case 101:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.RUN;
                break;
            case 102:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.STOP;
                break;
            case 103:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.LOAD;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LIZJ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cost_time", jCurrentTimeMillis);
                    jSONObject.put("result", 0);
                    jSONObject.put("message", str);
                    C1791950wcg.onEvent("bytebench_collection_load_task_v2", jSONObject);
                    break;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            case 104:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.QUITTING;
                this.LIZ.LIZIZ();
                break;
            case 105:
                C2268111DjK.LIZ(new ACallableS435S0100000_49(this, 1), C2268111DjK.LJ).LIZIZ(new InterfaceC2268151DjO<Boolean, Void>() { // from class: X.1Diz
                    @Override // X.InterfaceC2268151DjO
                    public final void LIZ(C2268111DjK c2268111DjK) {
                        if (c2268111DjK.LIZJ()) {
                            C1784050wPw.LIZ("BytebenchV2");
                        }
                    }
                }, C2268111DjK.LJFF);
                break;
        }
    }

    public final void LIZ(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event： ");
        sb.append(i);
        sb.append("result: ");
        sb.append(i2);
        sb.append(", message: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1784050wPw.LJ("BytebenchV2");
        switch (i) {
            case 100:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.INVALID;
                break;
            case 101:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.LOAD;
                break;
            case 102:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.INIT;
                break;
            case 103:
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.INIT;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LIZJ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cost_time", jCurrentTimeMillis);
                    jSONObject.put("result", i2);
                    jSONObject.put("message", str);
                    C1791950wcg.onEvent("bytebench_collection_load_task_v2", jSONObject);
                    break;
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            case 104:
                this.LIZ.LIZIZ();
                this.LIZ.LIZLLL = ByteBenchV2.STATUS.INVALID;
                break;
        }
    }
}
