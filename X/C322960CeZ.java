package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationTrackMeta;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322960CeZ implements InterfaceC319430CXi {
    public final Context a;
    public final AnchorV4VM b;
    public final AnchorV4KolEvaluationMeta c;
    public final AnchorV4KolEvaluationDisplay d;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    public final void LIZ(int i) throws JSONException {
        String str;
        AnchorV4KolEvaluationBusinessMeta businessMeta;
        String kolVideoPlaySchema;
        String contentSource;
        AnchorV4KolEvaluationBusinessMeta businessMeta2;
        List<String> kolAuthorIdList;
        Object orNull;
        AnchorV4KolEvaluationBusinessMeta businessMeta3;
        List<String> kolAwemeIdList;
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta = this.c;
        if (anchorV4KolEvaluationMeta != null && (businessMeta3 = anchorV4KolEvaluationMeta.getBusinessMeta()) != null && (kolAwemeIdList = businessMeta3.getKolAwemeIdList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(kolAwemeIdList, i);
        } else {
            str = null;
        }
        Object obj = "";
        if (str == null) {
            str = "";
        }
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta2 = this.c;
        if (anchorV4KolEvaluationMeta2 != null && (businessMeta2 = anchorV4KolEvaluationMeta2.getBusinessMeta()) != null && (kolAuthorIdList = businessMeta2.getKolAuthorIdList()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(kolAuthorIdList, i)) != null) {
            obj = orNull;
        }
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta3 = this.c;
        if (anchorV4KolEvaluationMeta3 != null && (businessMeta = anchorV4KolEvaluationMeta3.getBusinessMeta()) != null && (kolVideoPlaySchema = businessMeta.getKolVideoPlaySchema()) != null) {
            Uri uri = Uri.parse(kolVideoPlaySchema);
            if (StringsKt__StringsKt.contains$default((CharSequence) kolVideoPlaySchema, (CharSequence) "#click_video_id", false, 2, (Object) null)) {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(kolVideoPlaySchema, "#click_video_id", str, false, 4, (Object) null);
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("tracker"));
                if (jSONObjectLJIJI == null) {
                    jSONObjectLJIJI = new JSONObject();
                }
                jSONObjectLJIJI.put("kol_video_id", str);
                jSONObjectLJIJI.put("kol_author_id", obj);
                jSONObjectLJIJI.put("kol_video_rank", i + 1);
                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                eCUrlUtil.replaceOrAppend(strReplace$default, "tracker", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                kolVideoPlaySchema = eCUrlUtil.replaceOrAppend(strReplace$default, "enter_from", "kol_product_video");
            }
            ECRouterService.INSTANCE.openSchema(this.a, kolVideoPlaySchema);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AnchorV4KolEvaluationTrackMeta trackMeta = this.c.getTrackMeta();
            if (trackMeta != null && (contentSource = trackMeta.getContentSource()) != null) {
                linkedHashMap.put("content_source", contentSource);
            }
            linkedHashMap.put("video_id", str);
            linkedHashMap.put("location", "module");
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VM = this.b;
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
            if (anchorV4TrackerImplLIZIZ != null) {
                anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                anchorV4TrackerImplLIZIZ.LIZ("goods_video_click", true, "", false, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    @Override // X.InterfaceC319430CXi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(android.view.View r9, com.bytedance.android.shopping.anchorv4.dto.base.Action r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C322960CeZ.h0(android.view.View, com.bytedance.android.shopping.anchorv4.dto.base.Action, java.lang.Object):void");
    }

    public C322960CeZ(Context context, AnchorV4VM vm, AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta, AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = context;
        this.b = vm;
        this.c = anchorV4KolEvaluationMeta;
        this.d = anchorV4KolEvaluationDisplay;
    }
}
