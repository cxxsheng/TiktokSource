package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.IMHunterABParamsInjectFix;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FlameAchieveConfig;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2323281Fq7 implements IHunterAbility {
    public Uri a;
    public String b;
    public String c;
    public String d;
    public List<String> e;
    public String f;
    public Long g;
    public Message h;
    public Long i;
    public Conversation j;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
        IHunterAbility.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
        IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final String getAbilityId() {
        return IHunterAbility.DefaultImpls.getAbilityId(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletLifeCycle getBulletLifecycle() {
        return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletPerfClient getBulletPerfClient() {
        return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final List<View> getChildViews() {
        return IHunterAbility.DefaultImpls.getChildViews(this);
    }

    public final JSONObject LIZIZ() {
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImHunterInterceptorAbility getClientNormalData ");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getHunter().LJI(this.j, this.f, this.h, null, null, null));
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return platformAbility.getHunter().LJI(this.j, this.f, this.h, null, this.a, null);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
        IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams hunterBindParams) {
        IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
        IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
        IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
        IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
        IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
        IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri iHunterUri) {
        IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public void LIZJ(JSONObject clientData) {
        Intrinsics.checkNotNullParameter(clientData, "clientData");
        CommonExtKt.LJJL(clientData, LIZIZ());
    }

    public void LIZLLL(LynxInitDataWrapper lynxInitDataWrapper) {
        if (lynxInitDataWrapper != null) {
            lynxInitDataWrapper.setInitData(LIZ(this.c));
        }
    }

    public final void LJ(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        this.j = conversation;
        if (!Intrinsics.areEqual(this.f, conversation.getConversationId())) {
            this.f = conversation.getConversationId();
        }
        Long l = this.g;
        long conversationShortId = conversation.getConversationShortId();
        if (l == null || l.longValue() != conversationShortId) {
            this.g = Long.valueOf(conversation.getConversationShortId());
        }
    }

    public final void LJI(Long l) {
        Long lValueOf;
        if (l == null) {
            return;
        }
        this.i = l;
        Message message = this.h;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        if (!Intrinsics.areEqual(lValueOf, l)) {
            C1745320vPT.LIZ().LJFF(l.longValue(), this.j, new IRequestListener<Message>() { // from class: X.1Cun
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    this.a.LJFF(message2);
                }
            });
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public boolean matchRules(HunterContext hunterContext) {
        String queryParameter;
        Uri uri;
        Uri uri2;
        if (hunterContext != null && (uri2 = hunterContext.LIZIZ) != null) {
            queryParameter = uri2.getQueryParameter("need_im_data");
        } else {
            queryParameter = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImHunterInterceptorAbility matchRules needImData:");
        sb.append(queryParameter);
        sb.append(" hunterContext");
        if (hunterContext != null) {
            uri = hunterContext.LIZIZ;
        } else {
            uri = null;
        }
        sb.append(uri);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Intrinsics.areEqual(queryParameter, ProfileManager.VERSION);
    }

    public final String LIZ(String str) {
        String strLIZIZ;
        if (str == null) {
            return null;
        }
        C1748890vVE c1748890vVE = new C1748890vVE();
        Conversation conversation = this.j;
        C1748860vVB c1748860vVB = c1748890vVE.LIZ;
        c1748860vVB.LIZ = conversation;
        c1748860vVB.LIZIZ = this.h;
        c1748860vVB.LIZJ = this.d;
        AbstractC1748840vV9 abstractC1748840vV9LIZ = C1748830vV8.LIZ(str);
        if (abstractC1748840vV9LIZ != null) {
            strLIZIZ = abstractC1748840vV9LIZ.LIZIZ(c1748860vVB);
        } else {
            strLIZIZ = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImHunterInterceptorAbility getBizDataServerData scene");
        sb.append(str);
        sb.append(" data:");
        sb.append(strLIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return strLIZIZ;
    }

    public final void LJFF(Message message) {
        String conversationId;
        if (message == null) {
            return;
        }
        this.h = message;
        Long l = this.i;
        long msgId = message.getMsgId();
        if (l == null || l.longValue() != msgId) {
            LJI(Long.valueOf(message.getMsgId()));
        }
        if (!Intrinsics.areEqual(this.f, message.getConversationId())) {
            this.f = message.getConversationId();
        }
        Long l2 = this.g;
        long conversationShortId = message.getConversationShortId();
        if (l2 == null || l2.longValue() != conversationShortId) {
            this.g = Long.valueOf(message.getConversationShortId());
        }
        Conversation conversation = this.j;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (!Intrinsics.areEqual(conversationId, message.getConversationId())) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f);
            if (conversationLJII == null) {
                conversationLJII = C1723450uqC.LIZ().LJI(this.g);
            }
            LJ(conversationLJII);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) throws JSONException {
        Map<String, Object> dataProxy;
        String str;
        Map<String, Object> dataProxy2;
        String str2;
        JSONObject jSONObject;
        FlameAchieveConfig flameAchieveConfig;
        String strLIZ;
        String strLIZ2;
        JSONObject jSONObject2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, Object> dataProxy3;
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImHunterInterceptorAbility start templateData?.dataProxy");
        Object obj = null;
        if (lynxInitDataWrapper != null) {
            dataProxy = lynxInitDataWrapper.getDataProxy();
        } else {
            dataProxy = null;
        }
        sb.append(dataProxy);
        sb.append(" initData");
        if (lynxInitDataWrapper != null) {
            str = lynxInitDataWrapper.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (lynxInitDataWrapper != null && (dataProxy3 = lynxInitDataWrapper.getDataProxy()) != null) {
            obj = dataProxy3.get("__clientData");
        }
        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
            LIZJ(jSONObject);
            if (!((Boolean) IMHunterABParamsInjectFix.LIZ.getValue()).booleanValue()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
                Map<String, String> mapLIZ = C531960Kmt.LIZ.LIZ(this.f);
                List<String> list = this.e;
                if (list != null) {
                    for (Object obj2 : list) {
                        String str3 = mapLIZ.get(obj2);
                        if (str3 != null) {
                            linkedHashMap.put(obj2, str3);
                        }
                    }
                }
                jSONObject.put("conversation_ab_params", linkedHashMap);
            }
            JSONObject jSONObject3 = new JSONObject();
            IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("im_hunter_page_config", new C1730100v0v(this.j, null, null, null, null, null, null, null, null, null, null, null, null, this.a, false, 49150));
            if (iBusinessDataLJJJJLL instanceof FlameAchieveConfig) {
                flameAchieveConfig = (FlameAchieveConfig) iBusinessDataLJJJJLL;
            } else {
                flameAchieveConfig = null;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.HUNTER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImHunterInterceptorAbility getImHunterStrategyPageConfig ");
            if (flameAchieveConfig != null) {
                strLIZ = flameAchieveConfig.LIZ();
            } else {
                strLIZ = null;
            }
            sb2.append(strLIZ);
            JSONObject jSONObjectLIZ = null;
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            if (flameAchieveConfig != null) {
                strLIZ2 = flameAchieveConfig.LIZ();
            } else {
                strLIZ2 = null;
            }
            jSONObject3.put("page_config", StringExt_androidKt.toJSONObjectOrNull(strLIZ2));
            String str4 = this.c;
            if (str4 != null) {
                C1748890vVE c1748890vVE = new C1748890vVE();
                Conversation conversation = this.j;
                C1748860vVB c1748860vVB = c1748890vVE.LIZ;
                c1748860vVB.LIZ = conversation;
                c1748860vVB.LIZIZ = this.h;
                c1748860vVB.LIZJ = this.d;
                c1748860vVB.LIZLLL = this.a;
                AbstractC1748840vV9 abstractC1748840vV9LIZ = C1748830vV8.LIZ(str4);
                if (abstractC1748840vV9LIZ != null) {
                    jSONObjectLIZ = abstractC1748840vV9LIZ.LIZ(c1748860vVB);
                } else {
                    jSONObjectLIZ = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ImHunterInterceptorAbility getBizDataClientData scene");
                sb3.append(str4);
                sb3.append(" data:");
                if (jSONObjectLIZ != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
            }
            CommonExtKt.LJJL(jSONObject3, jSONObjectLIZ);
            try {
                Object objOpt = jSONObject.opt("biz_ext");
                if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObject2.opt(next));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.cro1.ImHunterInterceptorAbility", "mergeBizExtData", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.HUNTER, "ImHunterInterceptorAbility getImHunterStrategyPageConfig error", e);
            }
            jSONObject.putOpt("biz_ext", jSONObject3);
        }
        LIZLLL(lynxInitDataWrapper);
        IMModuleTag iMModuleTag3 = IMModuleTag.HUNTER;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ImHunterInterceptorAbility end templateData?.dataProxy");
        if (lynxInitDataWrapper != null) {
            dataProxy2 = lynxInitDataWrapper.getDataProxy();
        } else {
            dataProxy2 = null;
        }
        sb4.append(dataProxy2);
        sb4.append(' ');
        if (lynxInitDataWrapper != null) {
            str2 = lynxInitDataWrapper.LIZIZ;
        } else {
            str2 = null;
        }
        sb4.append(str2);
        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
        IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
        this.a = null;
        this.g = null;
        this.f = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114 A[SYNTHETIC] */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHunterProcessUri(com.bytedance.ies.hunter.base.IHunterUri r15) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2323281Fq7.onHunterProcessUri(com.bytedance.ies.hunter.base.IHunterUri):void");
    }
}
