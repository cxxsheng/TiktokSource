package X;

import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.168W, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C168W extends BaseAnchorV2<C169Y, C207711169q, C168U> implements C16MC {
    public final Activity A;
    public final AObjectS179S0100000_42 B;
    public boolean C;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final C16B1 LJJIL() {
        return new C207711169q(this.d);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final IEvent LJIILL() {
        final C207711169q c207711169qLJJI = LJJI();
        return new C168U(c207711169qLJJI) { // from class: X.168O
            public final C207711169q LJI;

            /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
            @Override // X.C168U
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF() throws org.json.JSONException {
                /*
                    r20 = this;
                    r8 = r20
                    X.169q r0 = r8.LJI
                    com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.d
                    r7 = 0
                    if (r5 == 0) goto L62
                    com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r5.getPoiAnchorStructV2()
                    if (r0 == 0) goto L62
                    com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
                    if (r0 == 0) goto L62
                    com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
                    if (r0 == 0) goto L62
                    com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r10 = r0.getPoiItemAnchorInfo()
                    if (r10 == 0) goto L63
                    com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag r9 = r10.getSuffix()
                L23:
                    java.lang.String r4 = "show_poi_tag"
                    X.169q r0 = r8.LJI
                    com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.d
                    java.lang.String r1 = r0.e
                    X.0jYL r0 = new X.0jYL
                    r0.<init>()
                    org.json.JSONObject r3 = r0.LIZJ()
                    X.168Y r0 = new X.168Y
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    r0.<init>(r4, r3)
                    r8.LIZIZ(r2, r1, r0)
                    X.169q r0 = r8.LJI
                    org.json.JSONObject r6 = r0.c
                    if (r6 == 0) goto L65
                    java.util.Iterator r2 = r6.keys()
                    java.lang.String r0 = "keys(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                L4e:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L65
                    java.lang.Object r1 = r2.next()
                    java.lang.String r1 = (java.lang.String) r1
                    java.lang.String r0 = r6.optString(r1)
                    r3.put(r1, r0)
                    goto L4e
                L62:
                    r10 = r7
                L63:
                    r9 = r7
                    goto L23
                L65:
                    X.169q r0 = r8.LJI
                    java.lang.String r1 = r0.e
                    X.168Y r0 = new X.168Y
                    java.lang.String r2 = ""
                    r0.<init>(r2, r3)
                    r8.LIZIZ(r5, r1, r0)
                    if (r9 == 0) goto L7d
                    int r0 = r9.getType()
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                L7d:
                    java.lang.String r0 = "suffix"
                    r3.put(r0, r7)
                    if (r10 == 0) goto Lce
                    java.util.List r11 = r10.getMinorTags()
                    if (r11 == 0) goto Lce
                    java.lang.String r12 = ","
                    r13 = 0
                    r15 = 0
                    r0 = 179(0xb3, float:2.51E-43)
                    kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                    kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                    r18 = 30
                    r14 = r13
                    r16 = r13
                    r17 = r0
                    r19 = r13
                    java.lang.String r1 = kotlin.collections.CollectionsKt.joinToString$default(r11, r12, r13, r14, r15, r16, r17, r18, r19)
                La3:
                    java.lang.String r0 = "minor_tags"
                    r3.put(r0, r1)
                    if (r10 == 0) goto Lb0
                    java.lang.String r1 = r10.getRequestId()
                    if (r1 != 0) goto Lb1
                Lb0:
                    r1 = r2
                Lb1:
                    java.lang.String r0 = "request_id"
                    r3.put(r0, r1)
                    if (r5 == 0) goto Lc5
                    com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = r5.getPoiAnchorStructV2()
                    if (r0 == 0) goto Lc5
                    java.lang.String r0 = r0.getPoiSubTitle()
                    if (r0 == 0) goto Lc5
                    r2 = r0
                Lc5:
                    java.lang.String r0 = "content_type"
                    r3.put(r0, r2)
                    X.C1002310c54.LIZLLL(r4, r3)
                    return
                Lce:
                    r1 = r2
                    goto La3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C168O.LJFF():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
            @Override // X.C168U
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() {
                /*
                    Method dump skipped, instructions count: 277
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C168O.LIZLLL():void");
            }

            {
                Intrinsics.checkNotNullParameter(c207711169qLJJI, "vm");
                this.LJI = c207711169qLJJI;
            }

            @Override // X.C168U
            public final void LJ(JSONObject obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                C207711169q c207711169q = this.LJI;
                LIZIZ(c207711169q.d, c207711169q.e, new C168Y("", obj));
                C1002310c54.LIZLLL("life_anchor_text_type_show_status", obj);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void onDestroyView() {
        super.onDestroyView();
        LJJ().reset();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.168Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJI().j.removeObserver(this.a.B);
            }
        });
        this.C = false;
    }

    public final void LJJIZ(String str, Map<String, String> params) {
        String microAppId;
        String aid;
        String authorUid;
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = LJJI().l;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (poiTradeGoodsLifeComment != null) {
            microAppId = poiTradeGoodsLifeComment.getMicroAppId();
        } else {
            microAppId = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(microAppId)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_param_for_special", "micro_app");
            jSONObject.put("entrance_form", "poi_detail");
            Aweme aweme = this.k;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            jSONObject.put("group_id", aid);
            Aweme aweme2 = this.k;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            jSONObject.put("author_id", authorUid);
            jSONObject.put("enter_from_merge", this.b);
            jSONObject.put("enter_position", "product_anchor");
            JSONObject jSONObject2 = LJJI().c;
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            jSONObject.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            jSONObject.put("impr_id", LJJI().b);
            InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
            if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), LJJI().d)) != null) {
                jSONObject.put("search_id", jSONObjectLIZLLL.optString("search_id"));
                jSONObject.put("search_result_id", jSONObjectLIZLLL.optString("search_result_id"));
            }
            params.put("external_bdp_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C168W(ViewGroup parent, Activity activity, String eventType) {
        super(parent, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.A = activity;
        this.B = new AObjectS179S0100000_42(this, 128);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        if (!this.C) {
            if (this.A instanceof LifecycleOwner) {
                LJJI().j.observe((LifecycleOwner) this.A, this.B);
                this.C = true;
            } else {
                PoiMobUtilsV2.LJIIL(this.b, 2130, this.k, "GoodsAnchor.prepare");
                throw new IllegalStateException("host activity must be a lifecycle");
            }
        }
        LJJ().reset();
        LJJI().al1(aweme, this.b, jSONObject);
    }
}
