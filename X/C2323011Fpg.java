package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView;
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323011Fpg implements InterfaceC2323091Fpo {
    public boolean a;
    public WeakReference<IMDynamicContainerView> b;
    public final JSONObject c;
    public boolean d;
    public HunterContext e;

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IAnnieXLifeCycle getAnnieXLifecycle() {
        return null;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onDestroy() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onFirstScreenCallBack() {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessUri(IHunterUri iHunterUri) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onJSRuntimeReady() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBulletStart(String str, Uri uri) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadBusinessStart(ImDynamicPatch imDynamicPatch) {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadFail(Throwable th) {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxEnd() {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadLynxStart() {
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onLoadSuccess(String str) {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onMeasureUpdate(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onPageUpdate() {
    }

    @Override // X.InterfaceC2323091Fpo
    public final HunterContext getHunterContext() {
        return this.e;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final String getAbilityId() {
        return IHunterAbility.DefaultImpls.getAbilityId(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletLifeCycle getBulletLifecycle() {
        return new C2323061Fpl(this);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final IBulletPerfClient getBulletPerfClient() {
        return new C2323101Fpp();
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final List<View> getChildViews() {
        return IHunterAbility.DefaultImpls.getChildViews(this);
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseStart() {
        LIZLLL(null, "timestamp_start_client_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseStart() {
        LIZLLL(null, "timestamp_start_server_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseEnd() throws JSONException {
        LIZLLL(null, "timestamp_end_client_data_parse");
        LIZIZ("duration_client_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseEnd() throws JSONException {
        LIZLLL(null, "timestamp_end_server_data_parse");
        LIZIZ("duration_server_data_parse");
    }

    public final void LIZJ(HunterContext hunterContext) {
        this.e = hunterContext;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        C2323051Fpk.LJI(bundle);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
        LIZJ(hunterContext);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
        C2323051Fpk.LIZ(hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
        C2323051Fpk.LIZJ(hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
        C2323051Fpk.LIZLLL(hunterCreateViewParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
        C2323051Fpk.LJII(hunterProcessParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
        C2323051Fpk.LJIIIIZZ(hunterProcessParams);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onTimingInfoBack(Map<String, Object> map) {
        BusinessLoadLifecycle.DefaultImpls.onTimingInfoBack(this, map);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final boolean matchRules(HunterContext hunterContext) {
        return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onContainerIdCallBack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.a) {
            LIZLLL(null, "timestamp_start_business");
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri rawUri) {
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
    }

    public C2323011Fpg(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        this.c = jSONObject;
        C969230bDi.LIZ(jSONObject, Scene.SCENE_SERVICE, scene);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        JSONObject jSONObject;
        Map<String, Object> dataProxy;
        Object obj = null;
        if (lynxInitDataWrapper != null && (dataProxy = lynxInitDataWrapper.getDataProxy()) != null) {
            obj = dataProxy.get("__clientData");
        }
        if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
            try {
                C969230bDi.LIZ(jSONObject, "container_perf", this.c);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.pla.bul.imb14", "ohuprtemd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZIZ(String durationKey) throws JSONException {
        Intrinsics.checkNotNullParameter(durationKey, "durationKey");
        switch (durationKey.hashCode()) {
            case -1245599221:
                if (durationKey.equals("duration_business")) {
                    LIZ("duration_business", "timestamp_start_business", "timestamp_start_bullet");
                    break;
                }
                break;
            case -618852753:
                if (durationKey.equals("duration_server_data_parse")) {
                    LIZ("duration_server_data_parse", "timestamp_start_server_data_parse", "timestamp_end_server_data_parse");
                    break;
                }
                break;
            case 140414129:
                if (durationKey.equals("duration_load")) {
                    LIZ("duration_load", "timestamp_start_business", "timestamp_end_load");
                    break;
                }
                break;
            case 1158259943:
                if (durationKey.equals("duration_client_data_parse")) {
                    LIZ("duration_client_data_parse", "timestamp_start_client_data_parse", "timestamp_end_client_data_parse");
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHunterLoadEnd(com.bytedance.ies.hunter.model.HunterLoadParams r4) {
        /*
            r3 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r3.b
            r2 = 0
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L9d
            long r0 = r0.getAsyncInitDuration()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L1a:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "duration_bind_thread"
            r3.LJ(r0, r1)
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r3.b
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getCacheFrom()
        L33:
            java.lang.String r0 = "cache_from"
            r3.LJ(r0, r1)
            java.lang.String r0 = "timestamp_end_load"
            r3.LIZLLL(r2, r0)
            java.lang.String r0 = "duration_load"
            r3.LIZIZ(r0)
            com.bytedance.ies.hunter.model.HunterLoadParams$HunterLoadStatus r1 = r4.LIZIZ
            com.bytedance.ies.hunter.model.HunterLoadParams$HunterLoadStatus r0 = com.bytedance.ies.hunter.model.HunterLoadParams.HunterLoadStatus.SUCCESS
            if (r1 != r0) goto L96
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r3.b
            if (r0 == 0) goto L99
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L99
            java.lang.String r1 = r0.getCacheFrom()
        L58:
            java.lang.String r0 = "preloadScroll"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L90
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r3.b
            if (r0 == 0) goto L97
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L97
            java.lang.String r1 = r0.getCacheFrom()
        L70:
            java.lang.String r0 = "preloadEnter"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L90
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r3.b
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L88
            java.lang.String r2 = r0.getCacheFrom()
        L88:
            java.lang.String r0 = "preloadIdle"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto La0
        L90:
            com.bytedance.ies.hunter.base.IHunterView$LoadType r1 = r4.LIZ
            com.bytedance.ies.hunter.base.IHunterView$LoadType r0 = com.bytedance.ies.hunter.base.IHunterView.LoadType.LOAD_URI
            if (r1 != r0) goto La0
        L96:
            return
        L97:
            r1 = r2
            goto L70
        L99:
            r1 = r2
            goto L58
        L9b:
            r1 = r2
            goto L33
        L9d:
            r0 = r2
            goto L1a
        La0:
            X.1Fpe r0 = new X.1Fpe
            r0.<init>()
            X.C1802810wuC.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2323011Fpg.onHunterLoadEnd(com.bytedance.ies.hunter.model.HunterLoadParams):void");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) {
        Map<String, Object> map;
        Object obj;
        ImDynamicPatch imDynamicPatch;
        String str;
        String channel;
        String bundle;
        String strLIZJ;
        IHunterUri iHunterUri;
        String value;
        String string;
        Uri uri;
        IHunterUri iHunterUri2;
        TemplateBundleSourceEnum templateBundleSourceEnum;
        IHunterUri iHunterUri3;
        IHunterUri iHunterUri4;
        IHunterUri iHunterUri5;
        HunterDynamicData hunterDynamicData;
        Intrinsics.checkNotNullParameter(params, "params");
        HunterContext hunterContext = this.e;
        String str2 = null;
        if (hunterContext != null && (hunterDynamicData = hunterContext.LJIILIIL) != null) {
            map = hunterDynamicData.LJ;
        } else {
            map = null;
        }
        LJ("from_type", params.LIZ.getType());
        LIZLLL(null, "timestamp_start_bullet");
        LIZIZ("duration_business");
        if (map != null) {
            obj = map.get("imDynamicPatch");
        } else {
            obj = null;
        }
        if (obj instanceof ImDynamicPatch) {
            imDynamicPatch = (ImDynamicPatch) obj;
        } else {
            imDynamicPatch = null;
        }
        JSONObject jSONObject = this.c;
        if (imDynamicPatch != null) {
            str = imDynamicPatch.schema;
        } else {
            str = null;
        }
        C969230bDi.LIZ(jSONObject, "schema", str);
        JSONObject jSONObject2 = this.c;
        HunterContext hunterContext2 = this.e;
        if (hunterContext2 != null && (iHunterUri5 = hunterContext2.LJIIL) != null) {
            channel = iHunterUri5.getChannel();
        } else {
            channel = null;
        }
        C969230bDi.LIZ(jSONObject2, "channel", channel);
        JSONObject jSONObject3 = this.c;
        HunterContext hunterContext3 = this.e;
        if (hunterContext3 != null && (iHunterUri4 = hunterContext3.LJIIL) != null) {
            bundle = iHunterUri4.getBundle();
        } else {
            bundle = null;
        }
        C969230bDi.LIZ(jSONObject3, "bundle", bundle);
        JSONObject jSONObject4 = this.c;
        HunterContext hunterContext4 = this.e;
        if (hunterContext4 == null || (iHunterUri3 = hunterContext4.LJIIL) == null || (strLIZJ = iHunterUri3.LIZJ("surl")) == null) {
            HunterContext hunterContext5 = this.e;
            if (hunterContext5 != null && (iHunterUri = hunterContext5.LJIIL) != null) {
                strLIZJ = iHunterUri.LIZJ("url");
            } else {
                strLIZJ = null;
            }
        }
        C969230bDi.LIZ(jSONObject4, "surl", strLIZJ);
        HunterContext hunterContext6 = this.e;
        if (hunterContext6 != null && (templateBundleSourceEnum = hunterContext6.LJIIIZ) != null) {
            value = templateBundleSourceEnum.getValue();
        } else {
            value = null;
        }
        LJ("template_bundle_source", value);
        HunterContext hunterContext7 = this.e;
        if (hunterContext7 == null || (iHunterUri2 = hunterContext7.LJIIL) == null || (string = iHunterUri2.getUrl()) == null) {
            HunterContext hunterContext8 = this.e;
            if (hunterContext8 != null && (uri = hunterContext8.LIZIZ) != null) {
                string = uri.toString();
            } else {
                string = null;
            }
        }
        LJ("raw_schema", string);
        HunterContext hunterContext9 = this.e;
        if (hunterContext9 != null) {
            str2 = hunterContext9.LJIIIIZZ;
        }
        LJ("bullet_res_from", str2);
        this.d = false;
    }

    public final void LJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        C969230bDi.LIZ(this.c, key, str);
    }

    public final void LIZLLL(Long l, String key) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(':');
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        sb.append(jCurrentTimeMillis);
        StringBuilderCache.release(sb);
        JSONObject jSONObject = this.c;
        if (l != null) {
            jCurrentTimeMillis2 = l.longValue();
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        C969230bDi.LIZ(jSONObject, key, Long.valueOf(jCurrentTimeMillis2));
    }

    public final void LIZ(String key, String startKey, String endKey) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(startKey, "startKey");
        Intrinsics.checkNotNullParameter(endKey, "endKey");
        JSONObject jSONObject = this.c;
        C969230bDi.LIZ(jSONObject, key, Long.valueOf(jSONObject.optLong(endKey) - this.c.optLong(startKey)));
    }
}
