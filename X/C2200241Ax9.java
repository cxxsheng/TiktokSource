package X;

import android.content.Context;
import android.net.Uri;
import com.aweme.im.platform.host.business.crossplatform.HunterPosition;
import com.aweme.im.platform.host.business.crossplatform.ImDynamicContainerInjectHunterAbilitySettings;
import com.aweme.im.platform.host.business.crossplatform.ImDynamicContainerUpdateFixSettings;
import com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeAbilityImpl;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPopupService;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ax9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200241Ax9 implements InterfaceC1747610vTA {
    public static final C2200241Ax9 LIZ = new C2200241Ax9();
    public static final IMJsRuntimeAbilityImpl LIZIZ = IMJsRuntimeAbilityImpl.LIZ;
    public static final boolean LIZJ = ((Boolean) ImDynamicContainerUpdateFixSettings.LIZ.getValue()).booleanValue();

    @Override // X.InterfaceC1747610vTA
    public final boolean LJII() {
        return LIZJ;
    }

    @Override // X.InterfaceC1747610vTA
    public final IMJsRuntimeAbilityImpl LJIIIIZZ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1747610vTA
    public final List<IHunterAbility> LJIIIZ() {
        Lazy lazy = ImDynamicContainerInjectHunterAbilitySettings.LIZ;
        if (((Boolean) ImDynamicContainerInjectHunterAbilitySettings.LIZ.getValue()).booleanValue()) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C2323281Fq7() { // from class: X.1Fq6
                @Override // X.C2323281Fq7
                public final void LIZJ(JSONObject clientData) {
                    Intrinsics.checkNotNullParameter(clientData, "clientData");
                    C522901u4.LIZ(clientData, LIZIZ());
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String LJII(java.lang.String r6) {
                    /*
                        java.lang.String r2 = "__serverData"
                        java.lang.String r5 = ""
                        r1 = 0
                        if (r6 == 0) goto Lf
                        boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L36
                        if (r0 != 0) goto Lf
                        r0 = 0
                        goto L10
                    Lf:
                        r0 = 1
                    L10:
                        if (r0 != 0) goto L27
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L36
                        r0.<init>(r6)     // Catch: java.lang.Throwable -> L36
                        java.lang.String r0 = r0.optString(r2)     // Catch: java.lang.Throwable -> L36
                        if (r0 == 0) goto L23
                        boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> L36
                        if (r0 == 0) goto L24
                    L23:
                        r1 = 1
                    L24:
                        if (r1 != 0) goto L27
                        goto L29
                    L27:
                        r1 = r5
                        goto L32
                    L29:
                        org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L36
                        r0.<init>(r6)     // Catch: java.lang.Throwable -> L36
                        java.lang.String r1 = r0.optString(r2)     // Catch: java.lang.Throwable -> L36
                    L32:
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L36
                        goto L49
                    L36:
                        r4 = move-exception
                        java.lang.String r3 = "c.aw.i.pla.hos.bu.cro1.ImDynamicContainerHunterInterceptorAbility"
                        java.lang.String r2 = "optServerDataValue"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L49:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        if (r0 != 0) goto L50
                        r5 = r1
                    L50:
                        java.lang.String r5 = (java.lang.String) r5
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2323271Fq6.LJII(java.lang.String):java.lang.String");
                }

                @Override // X.C2323281Fq7, com.bytedance.ies.hunter.ability.IHunterAbility
                public final boolean matchRules(HunterContext hunterContext) {
                    Object obj;
                    Conversation rawConversation;
                    Object obj2;
                    ClientData clientData;
                    C2322911FpW c2322911FpW;
                    Map<String, Object> map;
                    ClientData clientData2;
                    C2322911FpW c2322911FpW2;
                    Map<String, Object> map2;
                    boolean zMatchRules = super.matchRules(hunterContext);
                    if (zMatchRules) {
                        Message rawMessage = null;
                        if (hunterContext != null && (c2322911FpW2 = hunterContext.LIZJ) != null && (map2 = c2322911FpW2.LJFF) != null) {
                            obj = map2.get("clientData");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof ClientData) && (clientData2 = (ClientData) obj) != null) {
                            rawConversation = clientData2.getRawConversation();
                        } else {
                            rawConversation = null;
                        }
                        LJ(rawConversation);
                        if (hunterContext != null && (c2322911FpW = hunterContext.LIZJ) != null && (map = c2322911FpW.LJFF) != null) {
                            obj2 = map.get("clientData");
                        } else {
                            obj2 = null;
                        }
                        if ((obj2 instanceof ClientData) && (clientData = (ClientData) obj2) != null) {
                            rawMessage = clientData.getRawMessage();
                        }
                        LJFF(rawMessage);
                    }
                    return zMatchRules;
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
                @Override // X.C2323281Fq7
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper r9) {
                    /*
                        r8 = this;
                        if (r9 == 0) goto L97
                        java.lang.String r3 = r9.LIZIZ
                        java.lang.String r6 = r8.c
                        java.lang.String r7 = r8.LIZ(r6)
                        java.lang.String r4 = LJII(r3)
                        r2 = 0
                        java.lang.String r5 = "ImHunterInterceptorAbility mergeBizDataServerData scene:"
                        if (r4 == 0) goto L4b
                        boolean r0 = kotlin.text.StringsKt.isBlank(r4)     // Catch: java.lang.Throwable -> L4d
                        if (r0 != 0) goto L4b
                        if (r7 == 0) goto L78
                        boolean r0 = kotlin.text.StringsKt.isBlank(r7)     // Catch: java.lang.Throwable -> L4d
                        if (r0 != 0) goto L78
                        org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4d
                        r1.<init>(r4)     // Catch: java.lang.Throwable -> L4d
                        java.lang.String r0 = LJII(r7)     // Catch: java.lang.Throwable -> L4d
                        org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.StringExt_androidKt.toJSONObjectOrNull(r0)     // Catch: java.lang.Throwable -> L4d
                        com.bytedance.ies.bullet.service.base.utils.ExtKt.merge(r1, r0, r2)     // Catch: java.lang.Throwable -> L4d
                        java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)     // Catch: java.lang.Throwable -> L4d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4d
                        java.lang.String r0 = "{\"__serverData\": "
                        r1.append(r0)     // Catch: java.lang.Throwable -> L4d
                        r1.append(r2)     // Catch: java.lang.Throwable -> L4d
                        r0 = 125(0x7d, float:1.75E-43)
                        r1.append(r0)     // Catch: java.lang.Throwable -> L4d
                        java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4d
                        goto L78
                    L4b:
                        r3 = r7
                        goto L78
                    L4d:
                        r7 = move-exception
                        java.lang.String r4 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.aw.i.pla.hos.bu.cro1.ImDynamicContainerHunterInterceptorAbility"
                        java.lang.String r0 = "mergeBizDataServerData"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r4, r2)
                        com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.HUNTER
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r5)
                        r1.append(r6)
                        java.lang.String r0 = " exception:"
                        r1.append(r0)
                        java.lang.String r0 = r7.getMessage()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
                    L78:
                        com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.HUNTER
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r5)
                        r1.append(r6)
                        java.lang.String r0 = " data:"
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r0 = 0
                        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
                        r9.setInitData(r3)
                    L97:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2323271Fq6.LIZLLL(com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper):void");
                }
            });
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC1747610vTA
    public final void LIZLLL(String str) {
        IHunterPreActiveService.LIZ.getClass();
        C1561810qdU.LIZIZ.LIZ("im_commerce_show", str, new ArrayList());
    }

    @Override // X.InterfaceC1747610vTA
    public final void LJ(HunterPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        IHunterPreActiveService.LIZ.getClass();
        IHunterPreActiveService iHunterPreActiveService = C1561810qdU.LIZIZ;
        if (C0UIA.LIZ[position.ordinal()] == 1) {
            iHunterPreActiveService.LIZ("im_group_chains_show", "group_chains", new ArrayList());
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC1747610vTA
    public final JSONObject LJIIJ(HunterDynamicData hunterDynamicData, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (hunterDynamicData != null && (jSONObject2 = hunterDynamicData.LIZIZ) != null) {
            C522901u4.LIZ(jSONObject2, jSONObject);
            return jSONObject2;
        }
        return jSONObject;
    }

    @Override // X.InterfaceC1747610vTA
    public final void LIZJ(String str, Map map, JSONObject jSONObject) {
        Schedulers.io().scheduleDirect(new RunnableC2124208Dt(str, map, jSONObject));
    }

    @Override // X.InterfaceC1747610vTA
    public final void LIZIZ(Context context, Uri uri, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C0CZZ c0czz = new C0CZZ(str, jSONObject);
        IHunterPopupService.LIZ.getClass();
        C2200251AxA.LIZIZ.LIZ(context, uri, c0czz);
    }

    @Override // X.InterfaceC1747610vTA
    public final JSONObject LJI(Conversation conversation, String str, Message message, JSONObject jSONObject, Uri uri, List<String> list) {
        return C1730160v11.LIZ(conversation, str, message, jSONObject, uri, list);
    }

    @Override // X.InterfaceC1747610vTA
    public final void LJFF(String schema, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list) {
        HunterDynamicData hunterDynamicData;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str2 == null && jSONObject == null) {
            hunterDynamicData = null;
        } else {
            hunterDynamicData = new HunterDynamicData(str2, LJI(conversation, str, message, jSONObject, null, list), null, null, null, null, null, null, 1020);
        }
        C1AVK c1avk = C1AVK.LIZ;
        Uri uri = Uri.parse(schema);
        c1avk.getClass();
        C1AVK.LIZ(uri, hunterDynamicData, null);
    }

    @Override // X.InterfaceC1747610vTA
    public final void LIZ(Context context, String schema, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list) {
        C0CZZ c0czz;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str2 == null && jSONObject == null) {
            c0czz = null;
        } else {
            c0czz = new C0CZZ(str2, C1730160v11.LIZ(conversation, str, message, jSONObject, null, list));
        }
        IHunterPopupService.LIZ.getClass();
        IHunterPopupService iHunterPopupService = C2200251AxA.LIZIZ;
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        iHunterPopupService.LIZ(context, uri, c0czz);
    }
}
