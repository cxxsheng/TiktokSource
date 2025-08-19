package Y;

import X.C1534370pvE;
import X.C1534380pvF;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AFunctionS470S0200000_31 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$0(AFunctionS470S0200000_31 aFunctionS470S0200000_31, Object it) {
        JSONObject jSONObjectLIZIZ;
        IHybridComponent.HybridType hybridType;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = ((C1534370pvE) aFunctionS470S0200000_31.l0).LIZIZ();
        JsonObject jsonObjectLIZJ = ((C1534370pvE) aFunctionS470S0200000_31.l0).LIZJ();
        if (jsonObjectLIZJ != null) {
            jSONObjectLIZIZ = FastJSONObject.LIZIZ(jsonObjectLIZJ);
        } else {
            jSONObjectLIZIZ = null;
        }
        String bizKey = ((CallContext) aFunctionS470S0200000_31.l1).getBizKey();
        Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
        if (Intrinsics.areEqual(((C1534370pvE) aFunctionS470S0200000_31.l0).LIZ(), "web")) {
            hybridType = IHybridComponent.HybridType.H5;
        } else {
            hybridType = IHybridComponent.HybridType.LYNX;
        }
        return Integer.valueOf(ResourceLoaderHelper.preload$default(strLIZIZ, jSONObjectLIZIZ, "jsb", bizKey, null, null, hybridType, 48, null));
    }

    public static final Object apply$1(AFunctionS470S0200000_31 aFunctionS470S0200000_31, Object it) throws Throwable {
        JSONObject jSONObject;
        String sessionId;
        PreloadType preloadType;
        BulletContext bulletContext;
        Intrinsics.checkNotNullParameter(it, "it");
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        Forest forest = forestLoader.getDefault();
        String strLIZIZ = ((C1534370pvE) aFunctionS470S0200000_31.l0).LIZIZ();
        JsonObject jsonObjectLIZJ = ((C1534370pvE) aFunctionS470S0200000_31.l0).LIZJ();
        if (jsonObjectLIZJ != null) {
            jSONObject = new JSONObject(jsonObjectLIZJ.toString());
        } else {
            jSONObject = null;
        }
        ContextProviderFactory contextProviderFactory = ((C1534380pvF) aFunctionS470S0200000_31.l1).a;
        if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        if (Intrinsics.areEqual(((C1534370pvE) aFunctionS470S0200000_31.l0).LIZ(), "web")) {
            preloadType = PreloadType.WEB;
        } else {
            preloadType = PreloadType.LYNX;
        }
        forestLoader.getClass();
        return Integer.valueOf(ForestLoader.LIZLLL(forest, strLIZIZ, jSONObject, "jsb", sessionId, preloadType, null, false));
    }

    public AFunctionS470S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
