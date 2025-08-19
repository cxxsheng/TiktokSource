package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13G5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13G5<ORIGIN_MODEL> {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public List<BaseRankModel<?>> LIZ;
    public List<? extends BaseRankModel<?>> LIZIZ;
    public C13GR LIZJ;
    public JsonObject LIZLLL;
    public List<BaseRankModel<?>> LJ;
    public boolean LJFF;
    public boolean LJI;
    public long LJII;
    public String LJIIIIZZ;
    public JSONObject LJIIIZ;
    public JSONObject LJIIJ;
    public Map<String, String> LJIIJJI;
    public final C20022813Fv<ORIGIN_MODEL> LJIIL;
    public final String LJIILIIL;

    public C13G5(String functionName, C20022813Fv sceneConfig) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        this.LJIIL = sceneConfig;
        this.LJIILIIL = functionName;
        this.LIZ = new ArrayList();
        this.LIZIZ = new ArrayList();
        this.LIZJ = new C13GR(0, null, null, 0, null, null, 63);
        this.LIZLLL = new JsonObject();
        this.LJ = new ArrayList();
        new HashMap();
        this.LJII = -1L;
    }
}
