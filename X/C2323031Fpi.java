package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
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

/* renamed from: X.1Fpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323031Fpi implements InterfaceC2323091Fpo {
    public final String a;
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
    public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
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

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseEnd() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseStart() {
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

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseEnd() {
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseStart() {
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

    public final void LIZIZ(HunterContext hunterContext) {
        this.e = hunterContext;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        C2323051Fpk.LJI(bundle);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
        LIZIZ(hunterContext);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
        C2323051Fpk.LIZ(hunterBindParams);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBindStart(HunterBindParams hunterBindParams) {
        C2323051Fpk.LIZIZ(this, hunterBindParams);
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

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri rawUri) {
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
    }

    public C2323031Fpi(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        JSONObject jSONObject = new JSONObject();
        this.c = jSONObject;
        jSONObject.putOpt(Scene.SCENE_SERVICE, scene);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) {
        Object obj;
        HunterDynamicData hunterDynamicData;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = false;
        HunterContext hunterContext = this.e;
        ImDynamicPatch imDynamicPatch = null;
        if (hunterContext != null && (hunterDynamicData = hunterContext.LJIILIIL) != null && (map = hunterDynamicData.LJ) != null) {
            obj = map.get("imDynamicPatch");
        } else {
            obj = null;
        }
        if (obj instanceof ImDynamicPatch) {
            imDynamicPatch = (ImDynamicPatch) obj;
        }
        LIZ(imDynamicPatch);
    }

    public final void LIZ(ImDynamicPatch imDynamicPatch) {
        String str;
        String channel;
        String bundle;
        String value;
        Uri uri;
        IHunterUri iHunterUri;
        String url;
        TemplateBundleSourceEnum templateBundleSourceEnum;
        IHunterUri iHunterUri2;
        IHunterUri iHunterUri3;
        JSONObject jSONObject = this.c;
        String string = null;
        if (imDynamicPatch != null) {
            str = imDynamicPatch.schema;
        } else {
            str = null;
        }
        jSONObject.putOpt("schema", str);
        JSONObject jSONObject2 = this.c;
        HunterContext hunterContext = this.e;
        if (hunterContext != null && (iHunterUri3 = hunterContext.LJIIL) != null) {
            channel = iHunterUri3.getChannel();
        } else {
            channel = null;
        }
        jSONObject2.putOpt("channel", channel);
        JSONObject jSONObject3 = this.c;
        HunterContext hunterContext2 = this.e;
        if (hunterContext2 != null && (iHunterUri2 = hunterContext2.LJIIL) != null) {
            bundle = iHunterUri2.getBundle();
        } else {
            bundle = null;
        }
        jSONObject3.putOpt("bundle", bundle);
        this.c.putOpt(Scene.SCENE_SERVICE, this.a);
        this.c.putOpt(Scene.SCENE_SERVICE, this.a);
        JSONObject jSONObject4 = this.c;
        HunterContext hunterContext3 = this.e;
        if (hunterContext3 != null && (templateBundleSourceEnum = hunterContext3.LJIIIZ) != null) {
            value = templateBundleSourceEnum.getValue();
        } else {
            value = null;
        }
        jSONObject4.putOpt("template_bundle_source", value);
        JSONObject jSONObject5 = this.c;
        HunterContext hunterContext4 = this.e;
        if (hunterContext4 != null && (iHunterUri = hunterContext4.LJIIL) != null && (url = iHunterUri.getUrl()) != null) {
            string = url;
        } else {
            HunterContext hunterContext5 = this.e;
            if (hunterContext5 != null && (uri = hunterContext5.LIZIZ) != null) {
                string = uri.toString();
            }
        }
        jSONObject5.putOpt("raw_schema", string);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHunterLoadEnd(com.bytedance.ies.hunter.model.HunterLoadParams r6) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.C2323051Fpk.LJ(r6)
            com.bytedance.ies.hunter.model.HunterLoadParams$HunterLoadStatus r4 = r6.LIZIZ
            com.bytedance.ies.hunter.model.HunterLoadParams$HunterLoadStatus r0 = com.bytedance.ies.hunter.model.HunterLoadParams.HunterLoadStatus.SUCCESS
            java.lang.String r3 = "bullet_res_from"
            java.lang.String r1 = "status_load"
            r2 = 0
            if (r4 != r0) goto L76
            java.lang.String r0 = "0"
            r5.LIZJ(r1, r0)
            com.bytedance.ies.hunter.base.HunterContext r0 = r5.e
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.LJIIIIZZ
        L1e:
            r5.LIZJ(r3, r0)
        L21:
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r5.b
            if (r0 == 0) goto L72
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getCacheFrom()
        L31:
            java.lang.String r0 = "preloadScroll"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L69
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r5.b
            if (r0 == 0) goto L70
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.getCacheFrom()
        L49:
            java.lang.String r0 = "preloadEnter"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L69
            java.lang.ref.WeakReference<com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView> r0 = r5.b
            if (r0 == 0) goto L61
            java.lang.Object r0 = r0.get()
            com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView r0 = (com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView) r0
            if (r0 == 0) goto L61
            java.lang.String r2 = r0.getCacheFrom()
        L61:
            java.lang.String r0 = "preloadIdle"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L96
        L69:
            com.bytedance.ies.hunter.base.IHunterView$LoadType r1 = r6.LIZ
            com.bytedance.ies.hunter.base.IHunterView$LoadType r0 = com.bytedance.ies.hunter.base.IHunterView.LoadType.LOAD_URI
            if (r1 != r0) goto L96
            return
        L70:
            r1 = r2
            goto L49
        L72:
            r1 = r2
            goto L31
        L74:
            r0 = r2
            goto L1e
        L76:
            java.lang.String r0 = "1"
            r5.LIZJ(r1, r0)
            java.lang.Throwable r0 = r6.LIZJ
            if (r0 == 0) goto L94
            java.lang.String r1 = r0.getMessage()
        L83:
            java.lang.String r0 = "error_desc"
            r5.LIZJ(r0, r1)
            com.bytedance.ies.hunter.base.HunterContext r0 = r5.e
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.LJIIIIZZ
        L8e:
            r5.LIZJ(r3, r0)
            goto L21
        L92:
            r0 = r2
            goto L8e
        L94:
            r1 = r2
            goto L83
        L96:
            X.1Fpm r0 = new X.1Fpm
            r0.<init>()
            X.C1802810wuC.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2323031Fpi.onHunterLoadEnd(com.bytedance.ies.hunter.model.HunterLoadParams):void");
    }

    public final void LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.c.putOpt(key, str);
    }
}
