package X;

import O.O;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "能不新增就别新增了")
/* renamed from: X.0TIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748650TIe extends LogicComponent<C0TSG> implements C0TSG, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C748650TIe b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public InterfaceC679930Qey f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C428370GkC.LIZIZ(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C428370GkC.LIZJ(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C748650TIe.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C748650TIe.class, "nextApi", "getNextApi()Lcom/ss/android/ugc/aweme/tools/infini/next/InfiniNextApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C748650TIe.class, "quickStoryPublishApi", "getQuickStoryPublishApi()Lcom/ss/android/ugc/aweme/social/camera/component/QuickStoryPublishApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.C0TSG
    public final void As() {
        String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f110840);
        C2274291DtI.LJ(this);
        if (!C2274291DtI.LJ(this).isFinishing()) {
            if (this.f == null) {
                Activity activityLJ = C2274291DtI.LJ(this);
                Intrinsics.checkNotNull(activityLJ);
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZJ = string;
                this.f = CreativeStyleProgressFactory.LIZ(activityLJ, 1220, creativeStyleProgressBuilder);
            }
            InterfaceC679930Qey interfaceC679930Qey = this.f;
            Intrinsics.checkNotNull(interfaceC679930Qey);
            if (!interfaceC679930Qey.isShowing()) {
                InterfaceC679930Qey interfaceC679930Qey2 = this.f;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.show();
                }
                InterfaceC679930Qey interfaceC679930Qey3 = this.f;
                if (interfaceC679930Qey3 != null) {
                    interfaceC679930Qey3.show();
                }
            }
        }
        C428370GkC.LIZ(new C539610KzE(null));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0QZ9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2268221DjV.LIZ().LJJLJLI().LIZJ(C2274291DtI.LJ(this));
    }

    public C748650TIe(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniNextApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0TD2.class);
        this.g = "InfiniEventBusComponent";
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C697120RFz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C2268221DjV.LIZ().LJJLJLI().LIZJ(C2274291DtI.LJ(this));
        C2274291DtI.LJ(this).overridePendingTransition(0, 0);
    }

    @Subscribe
    public final void onAvatarUploadComplete(C748490THo event) throws JSONException {
        String relatedReviewContent;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC679930Qey interfaceC679930Qey = this.f;
        if (interfaceC679930Qey != null) {
            Intrinsics.checkNotNull(interfaceC679930Qey);
            if (interfaceC679930Qey.isShowing()) {
                try {
                    InterfaceC679930Qey interfaceC679930Qey2 = this.f;
                    if (interfaceC679930Qey2 != null) {
                        interfaceC679930Qey2.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ev.inf104", "disloa", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (event.LIZ) {
            CreationData creationData = (CreationData) this.c.getValue(this, h[0]);
            String str = event.LIZIZ;
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            creationData.getEditContextModel().setOriginAvatarUri(str);
            try {
                UnModifyPublishParams unModifyPublishParams = creationData.getPassThroughData().getUnModifyPublishParams();
                if (unModifyPublishParams != null) {
                    relatedReviewContent = unModifyPublishParams.getRelatedReviewContent();
                } else {
                    relatedReviewContent = null;
                }
                JSONArray jSONArray = new JSONArray(relatedReviewContent);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    if (jSONObject.has("biz") && JSONObjectProtectorUtils.getInt(jSONObject, "biz") == 4) {
                        jSONObject.put(MiPushMessage.KEY_CONTENT, str);
                    }
                }
                UnModifyPublishParams unModifyPublishParams2 = creationData.getPassThroughData().getUnModifyPublishParams();
                if (unModifyPublishParams2 != null) {
                    unModifyPublishParams2.setRelatedReviewContent(jSONArray.toString());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.inf.cre1", "seavrel3rev2con2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C1776250wDM.LIZIZ, O.C("VideoComposerAdapter -> update origin avatar fail: ", e2.getMessage()));
            }
            if (C0GKD.LIZ()) {
                C0TD2 c0td2 = (C0TD2) this.e.getValue(this, h[2]);
                if (c0td2 != null) {
                    c0td2.bU0(QuickStoryPublishScene.EDIT_BOTTOM_BAR);
                    return;
                }
                return;
            }
            ((InfiniNextApi) this.d.getValue(this, h[1])).Rs(System.currentTimeMillis(), false);
            return;
        }
        if (TextUtils.isEmpty(event.LIZJ)) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), C2274291DtI.LJ(this).getString(R.string.__res_0x7f110830));
        } else {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), event.LIZJ);
        }
    }
}
