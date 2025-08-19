package X;

import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.JumpFullXPlayResultModel;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.124G, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124G extends AbstractC1412660mkv<C124H, JumpFullXPlayResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C124G(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameStartParam cloudGameStartParamLJIJJ;
        C19758012Bz c19758012BzLJJJJLI;
        CGMapPlayProvider cGMapPlayProvider;
        C19758012Bz c19758012BzLJJJJLI2;
        CGMapPlayProvider cGMapPlayProvider2;
        CloudGameStartParam cloudGameStartParamLJIJJ2;
        JSONObject jSONObject;
        C124W c124wLIZJ;
        String str;
        C124H params = (C124H) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null) {
            CloudGameFloatViewHelper cloudGameFloatViewHelper = anonymousClass1258LJJIJL.LIZJ;
            if (cloudGameFloatViewHelper != null) {
                cloudGameFloatViewHelper.LJIIL();
            }
            InterfaceC197421125w interfaceC197421125w = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w != null) {
                cloudGameStartParamLJIJJ = interfaceC197421125w.LJIJJ();
                if (cloudGameStartParamLJIJJ != null) {
                    Map<Pair<CloudGameContext.CloudScene, CloudGameContext.DownLoadPage>, String> map = CloudGameContext.LIZ;
                    cloudGameStartParamLJIJJ.LIZLLL = CloudGameContext.LIZIZ(cloudGameStartParamLJIJJ.LIZLLL);
                    cloudGameStartParamLJIJJ.LJI = C122S.LIZ;
                    cloudGameStartParamLJIJJ.LJIJJ = "now_play";
                    Map<String, Object> map2 = cloudGameStartParamLJIJJ.LJIIIIZZ;
                    if (map2 != null) {
                        map2.remove("launch_scene");
                    }
                    cloudGameStartParamLJIJJ.LJIJJLI = null;
                    Map<String, Object> map3 = cloudGameStartParamLJIJJ.LJII;
                    if (map3 != null) {
                        map3.remove("deep_link");
                    }
                }
            } else {
                cloudGameStartParamLJIJJ = null;
            }
            if (anonymousClass1258LJJIJL != null) {
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258LJJIJL.LIZ;
                if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                    if (cloudGameStartParamLJIJJ == null || (str = cloudGameStartParamLJIJJ.LIZLLL) == null) {
                        str = "";
                    }
                    c124wLIZJ.LJJLIIIJLLLLLLLZ("game_id", str);
                }
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258LJJIJL.LIZ;
                if (interfaceC197421125w3 != null && (cloudGameStartParamLJIJJ2 = interfaceC197421125w3.LJIJJ()) != null && (jSONObject = cloudGameStartParamLJIJJ2.LJJIJIIJIL) != null) {
                    jSONObject.put("source_name", "same_style_game_finish");
                }
                anonymousClass1258LJJIJL.LJJIJIL = false;
                InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258LJJIJL.LIZ;
                if (interfaceC197421125w4 != null && (c19758012BzLJJJJLI2 = interfaceC197421125w4.LJJJJLI()) != null && (cGMapPlayProvider2 = (CGMapPlayProvider) c19758012BzLJJJJLI2.LIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null) {
                    cGMapPlayProvider2.c = params.LIZ();
                }
            }
            if (cloudGameStartParamLJIJJ != null) {
                InterfaceC197421125w interfaceC197421125w5 = anonymousClass1258LJJIJL.LIZ;
                if (interfaceC197421125w5 != null) {
                    interfaceC197421125w5.LJIIIIZZ(cloudGameStartParamLJIJJ, "float_ball", new C12AB());
                }
            } else if (anonymousClass1258LJJIJL != null) {
            }
            InterfaceC197421125w interfaceC197421125w6 = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w6 != null && (c19758012BzLJJJJLI = interfaceC197421125w6.LJJJJLI()) != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012BzLJJJJLI.LIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null) {
                cGMapPlayProvider.c = null;
            }
        }
        JumpFullXPlayResultModel jumpFullXPlayResultModel = new JumpFullXPlayResultModel();
        jumpFullXPlayResultModel.LIZ(JumpFullXPlayResultModel.Code.Success);
        finishWithResult(jumpFullXPlayResultModel);
    }
}
