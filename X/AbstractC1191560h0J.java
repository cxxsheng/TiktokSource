package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0h0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1191560h0J implements InterfaceC1201170hFo {
    public boolean LIZ;
    public int LIZJ;
    public String LIZIZ = "";
    public final NextLiveData<Boolean> LIZLLL = new NextLiveData<>();
    public final NextLiveData<Boolean> LJ = new NextLiveData<>();
    public final NextLiveData<byte[]> LJFF = new NextLiveData<>();
    public final NextLiveData<String> LJI = new NextLiveData<>();
    public final NextLiveData<AsrSignalEnum> LJII = new NextLiveData<>();

    @Override // X.InterfaceC1201170hFo
    public final NextLiveData LIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1201170hFo
    public final NextLiveData LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1201170hFo
    public final NextLiveData LJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1201170hFo
    public final int LJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1201170hFo
    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1201170hFo
    public final NextLiveData LJIIIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1201170hFo
    public final NextLiveData LJIILJJIL() {
        return this.LJII;
    }

    @Override // X.InterfaceC1201170hFo
    public final boolean LJIIZILJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1201170hFo
    public final boolean LJIILIIL() {
        SearchAiVoiceInputExperiment.Config config = SearchAiVoiceInputExperiment.LIZ;
        if (config == null || !config.enableConveyHistoryToContext()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1201170hFo
    public final JSONArray LJIJ() throws JSONException {
        int length;
        Object objOpt;
        String name;
        JSONArray jSONArrayLLJI = C1IUN.LIZJ.LLJI();
        if (jSONArrayLLJI != null) {
            length = jSONArrayLLJI.length();
        } else {
            length = 0;
        }
        if (length <= 0) {
            return null;
        }
        if (jSONArrayLLJI == null) {
            objOpt = null;
        } else {
            try {
                objOpt = jSONArrayLLJI.opt(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.abi.AbsAsrContext", "ghisar", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("voice_search", "getHistoryArray fail", e);
                return null;
            }
        }
        if (objOpt instanceof String) {
            JSONArray jSONArray = new JSONArray();
            int length2 = jSONArrayLLJI.length();
            for (int i = 0; i < length2; i++) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("text", jSONArrayLLJI.opt(i));
                jSONObject.putOpt("create_time", 0);
                jSONArray.put(jSONObject.put("class", ""));
            }
            return jSONArray;
        }
        if (objOpt instanceof JSONObject) {
            final JSONArray jSONArray2 = new JSONArray();
            C0Z1B.LIZ(jSONArrayLLJI, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.search.asr.ability.AbsAsrContext$getHistoryArray$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject2) throws JSONException {
                    JSONObject it = jSONObject2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    JSONArray jSONArray3 = jSONArray2;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("text", it.optString("word"));
                    jSONObject3.putOpt("create_time", Long.valueOf(it.optLong("timeStamp")));
                    jSONArray3.put(jSONObject3.putOpt("class", it.optString("type")));
                    return Unit.INSTANCE;
                }
            });
            return jSONArray2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse history words error, type is ");
        if (objOpt == null) {
            name = null;
        } else {
            name = objOpt.getClass().getName();
        }
        sb.append(name);
        C1181120gjT.LIZJ("voice_search", StringBuilderCache.release(sb), null);
        return null;
    }

    @Override // X.InterfaceC1201170hFo
    public final void LIZLLL(int i) {
        this.LIZJ = i;
    }

    @Override // X.InterfaceC1201170hFo
    public final void LJFF(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC1201170hFo
    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1201170hFo
    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1181120gjT.LIZ(getScene(), msg);
    }

    @Override // X.InterfaceC1201170hFo
    public final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1181120gjT.LIZ(getScene(), msg);
    }

    @Override // X.InterfaceC1201170hFo
    public final void e(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1181120gjT.LIZJ(getScene(), msg, th);
    }
}
