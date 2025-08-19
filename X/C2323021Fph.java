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
import com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323021Fph implements InterfaceC2323091Fpo {
    public static final /* synthetic */ int d = 0;
    public final JSONObject a;
    public boolean b;
    public HunterContext c;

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
        return this.c;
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
        LJ(null, "timestamp_start_client_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseStart() {
        LJ(null, "timestamp_start_server_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadClientDataParseEnd() {
        LJ(null, "timestamp_end_client_data_parse");
        LIZIZ("duration_client_data_parse");
    }

    @Override // X.InterfaceC2323081Fpn, com.ss.android.ugc.aweme.im.bullet.api.BusinessLoadLifecycle
    public final void onLoadRawDataParseEnd() {
        LJ(null, "timestamp_end_server_data_parse");
        LIZIZ("duration_server_data_parse");
    }

    public final void LIZLLL(HunterContext hunterContext) {
        this.c = hunterContext;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    @Deprecated(message = "废弃，不建议使用")
    public final void LLIZ(Bundle bundle) {
        C2323051Fpk.LJI(bundle);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterBind(HunterContext hunterContext) {
        LIZLLL(hunterContext);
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
        C2323051Fpk.LIZIZ(this, params);
        LJ(null, "timestamp_start_business");
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbility
    public final void processRawSchema(IHunterUri rawUri) {
        Intrinsics.checkNotNullParameter(rawUri, "rawUri");
        IHunterAbility.DefaultImpls.processRawSchema(this, rawUri);
    }

    public C2323021Fph(String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        this.a = jSONObject;
        jSONObject.putOpt(Scene.SCENE_SERVICE, scene);
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadEnd(HunterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2323051Fpk.LJ(params);
        LJ(null, "timestamp_end_load");
        LIZIZ("duration_load");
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
                jSONObject.putOpt("container_perf", this.a);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bul.imb7", "ohuprtemd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZIZ(String durationKey) {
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

    public final void LIZJ(ImDynamicPatch imDynamicPatch) {
        String str;
        String str2;
        JSONObject jSONObject = this.a;
        String string = null;
        if (imDynamicPatch != null) {
            str = imDynamicPatch.schema;
        } else {
            str = null;
        }
        jSONObject.putOpt("schema", str);
        if (imDynamicPatch != null && (str2 = imDynamicPatch.schema) != null) {
            Uri uri = Uri.parse(str2);
            JSONObject jSONObject2 = this.a;
            if (uri != null) {
                string = uri.toString();
            }
            jSONObject2.putOpt("schema", string);
            this.a.putOpt("channel", uri.getQueryParameter("channel"));
            this.a.putOpt("bundle", uri.getQueryParameter("bundle"));
            JSONObject jSONObject3 = this.a;
            String queryParameter = uri.getQueryParameter("surl");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("url");
            }
            jSONObject3.putOpt("surl", queryParameter);
        }
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
    public final void onHunterLoadStart(HunterLoadParams params) {
        Map<String, Object> map;
        Object obj;
        ImDynamicPatch imDynamicPatch;
        HunterDynamicData hunterDynamicData;
        Intrinsics.checkNotNullParameter(params, "params");
        C2323051Fpk.LJFF(this, params);
        HunterContext hunterContext = this.c;
        String str = null;
        if (hunterContext != null && (hunterDynamicData = hunterContext.LJIILIIL) != null) {
            map = hunterDynamicData.LJ;
        } else {
            map = null;
        }
        LJFF("from_type", params.LIZ.getType());
        LJ(null, "timestamp_start_bullet");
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
        LIZJ(imDynamicPatch);
        HunterContext hunterContext2 = this.c;
        if (hunterContext2 != null) {
            str = hunterContext2.LJIIIIZZ;
        }
        LJFF("bullet_res_from", str);
        this.b = false;
    }

    public final void LJFF(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a.putOpt(key, str);
    }

    public final void LJ(Long l, String key) {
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
        JSONObject jSONObject = this.a;
        if (l != null) {
            jCurrentTimeMillis2 = l.longValue();
        } else {
            jCurrentTimeMillis2 = System.currentTimeMillis();
        }
        jSONObject.putOpt(key, Long.valueOf(jCurrentTimeMillis2));
    }

    public final void LIZ(String key, String startKey, String endKey) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(startKey, "startKey");
        Intrinsics.checkNotNullParameter(endKey, "endKey");
        JSONObject jSONObject = this.a;
        jSONObject.putOpt(key, Long.valueOf(jSONObject.optLong(endKey) - this.a.optLong(startKey)));
    }
}
