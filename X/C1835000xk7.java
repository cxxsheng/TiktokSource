package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0xk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835000xk7<INPUT extends XBaseParamModel, OUTPUT extends XBaseResultModel> {
    public final INPUT LIZ;
    public final CompletionBlock<OUTPUT> LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final JSONObject LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public C1835000xk7(INPUT params, CompletionBlock<OUTPUT> callback) {
        InterfaceC1835010xk8 interfaceC1835010xk8;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LJIIL = -1;
        this.LJIILJJIL = ProfileManager.VERSION;
        if ((params instanceof InterfaceC1835010xk8) && (interfaceC1835010xk8 = (InterfaceC1835010xk8) params) != null) {
            this.LJIILJJIL = "imCreateGroupPanel";
            this.LIZJ = StringsKt__StringNumberConversionsKt.toIntOrNull(interfaceC1835010xk8.getGroupCreateType());
            this.LIZLLL = interfaceC1835010xk8.getCreateSource();
            this.LJ = interfaceC1835010xk8.getGroupName();
            this.LJFF = interfaceC1835010xk8.getGroupDesc();
            this.LJII = interfaceC1835010xk8.getGroupIcon();
            this.LJI = interfaceC1835010xk8.getEnterFrom();
            this.LJIIIIZZ = interfaceC1835010xk8.getStyle();
            String extraDict = interfaceC1835010xk8.getExtraDict();
            try {
                JSONObject jSONObject = new JSONObject(extraDict == null ? "" : extraDict);
                this.LJIIIZ = jSONObject.optString("recommend_id");
                this.LJIIJ = jSONObject.optString("enter_method");
                jSONObject.optString("school_name");
                this.LJIIL = jSONObject.optInt("enter_chat_action_type");
                this.LJIILIIL = jSONObject.optString("open_schema");
                this.LJIIJJI = jSONObject.optJSONObject("biz_ext");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ut.cre55", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
