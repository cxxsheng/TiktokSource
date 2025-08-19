package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.components.TopGuideGaussComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.helper.SlcTemplateViewHelper;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantLynx;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderSliceModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.JsonObject;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331430CsE extends FrameLayout implements InterfaceC331050Crc<List<? extends HeaderPendantModel>>, InterfaceC330490Cqi {
    public final InterfaceC330420Cqb a;
    public final Map<String, AbstractC331460CsH> b;
    public final Map<String, C331440CsF> c;
    public final List<InterfaceC331480CsJ<?>> d;
    public C330660Cqz e;

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LJIILIIL();
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
        Iterator<InterfaceC331480CsJ<?>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LIZLLL(z);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LJI(z);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LJIIJ(z);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LJIILIIL();
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPageSelected(int i) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).onPageSelected(i);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.PendantContainerLayout", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_pendant_PendantContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [X.0Cqz, X.0D3Q] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r22v0, types: [X.0CsE, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.bytedance.android.ec.core.anchorv3.PdpTaskManager] */
    public final void LIZ(List<HeaderPendantModel> list) throws JSONException {
        String sliceId;
        SlcElement sliceTemplate;
        SlcTemplateViewInfo slcTemplateViewInfo;
        View view;
        IECLiveHybridComponent iECLiveHybridComponent;
        View hybridView;
        String lynxUrl;
        JSONObject jSONObject;
        String string;
        Lifecycle lifecycle;
        String str;
        String str2;
        JsonObject lynxData;
        ?? arrayList;
        ArrayList arrayList2;
        final List<HeaderPendantModel> list2 = list;
        C330660Cqz c330660Cqz = this.e;
        if (c330660Cqz != null) {
            c330660Cqz.LIZJ = true;
        }
        this.e = null;
        ?? r7 = this.a.getAnchorV4VM().P2;
        if (!r7.LIZ) {
            if (C337140D3l.LIZ.LJFF()) {
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (((HeaderPendantModel) obj).getSlice() == null) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = 0;
                }
            } else {
                arrayList = list2;
            }
            C337150D3m c337150D3m = C337140D3l.LIZ;
            if (arrayList != 0) {
                arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((HeaderPendantModel) obj2).getLynx() == null) {
                        arrayList2.add(obj2);
                    }
                }
            } else {
                arrayList2 = null;
            }
            C337140D3l.LIZ.LJFF();
            ?? r0 = new C0D3Q() { // from class: X.0Cqz
                @Override // X.C0D3Q
                public final void LIZLLL() throws JSONException {
                    this.LJ.LIZ(list2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            };
            r7.LJII(r0, true);
            this.e = r0;
            list2 = arrayList2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ((ArrayList) this.d).clear();
        if (list2 != null) {
            for (HeaderPendantModel headerPendantModel : list2) {
                if (headerPendantModel.getNative() != null) {
                    AbstractC331460CsH c331470CsI = (AbstractC331460CsH) ((LinkedHashMap) this.b).get(headerPendantModel.getId());
                    if (c331470CsI == null) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        InterfaceC330420Cqb headAbility = this.a;
                        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
                        if (Intrinsics.areEqual(headerPendantModel.getId(), "tab")) {
                            c331470CsI = new C331470CsI(context, headAbility, headerPendantModel);
                            if (headerPendantModel.getId() != null) {
                                this.b.put(headerPendantModel.getId(), c331470CsI);
                            }
                        }
                    }
                    ((ArrayList) this.d).add(c331470CsI);
                    c331470CsI.LIZIZ(headerPendantModel.getNative());
                    Object obj3 = ((C331470CsI) c331470CsI).d;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.View");
                    View view2 = (View) obj3;
                    if (view2 != null) {
                        C0DU9.LIZ(view2);
                        addView(view2);
                    }
                } else if (headerPendantModel.getSlice() != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C331450CsG c331450CsG = new C331450CsG(context2, this.a, headerPendantModel);
                    ((ArrayList) this.d).add(c331450CsG);
                    HeaderSliceModel slice = headerPendantModel.getSlice();
                    c331450CsG.b = slice;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("head-pendant-");
                    if (slice != null) {
                        sliceId = slice.getSliceId();
                    } else {
                        sliceId = null;
                    }
                    sb.append(sliceId);
                    String strRelease = StringBuilderCache.release(sb);
                    if (slice != null && slice.getGeckoSlice() != null) {
                        C326100Cjd c326100CjdLIZIZ = c331450CsG.a.G5().LIZIZ(strRelease, slice.getGeckoSlice());
                        if (c326100CjdLIZIZ != null) {
                            c331450CsG.d = c326100CjdLIZIZ.LIZ;
                            if (c326100CjdLIZIZ.LIZIZ) {
                                c331450CsG.LIZ();
                            }
                        }
                    } else {
                        C326080Cjb c326080CjbG5 = c331450CsG.a.G5();
                        if (slice != null) {
                            sliceTemplate = slice.getSliceTemplate();
                        } else {
                            sliceTemplate = null;
                        }
                        SlcTemplateViewInfo slcTemplateViewInfoLIZJ = c326080CjbG5.LIZJ(strRelease, sliceTemplate);
                        if (slcTemplateViewInfoLIZJ != null) {
                            c331450CsG.c = slcTemplateViewInfoLIZJ;
                            c331450CsG.LIZ();
                        } else {
                            c331450CsG.c = null;
                        }
                    }
                    SlcTemplateViewHelper slcTemplateViewHelper = c331450CsG.d;
                    if ((slcTemplateViewHelper != null && (view = slcTemplateViewHelper.LIZJ) != null) || ((slcTemplateViewInfo = c331450CsG.c) != null && (view = slcTemplateViewInfo.getView()) != null)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
                        C0DU9.LIZ(view);
                        addView(view);
                    }
                } else if (headerPendantModel.getLynx() != null) {
                    C331440CsF c331440CsF = (C331440CsF) ((LinkedHashMap) this.c).get(headerPendantModel.getId());
                    if (c331440CsF == null) {
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        c331440CsF = new C331440CsF(context3, this.a, headerPendantModel);
                        if (headerPendantModel.getId() != null) {
                            this.c.put(headerPendantModel.getId(), c331440CsF);
                        }
                    }
                    ((ArrayList) this.d).add(c331440CsF);
                    if (headerPendantModel.getConfig() != null) {
                        headerPendantModel.getLynx().setConfig(headerPendantModel.getConfig());
                    }
                    HeaderPendantLynx lynx = headerPendantModel.getLynx();
                    c331440CsF.d = lynx;
                    if (lynx != null && (lynxUrl = lynx.getLynxUrl()) != null) {
                        HeaderPendantLynx headerPendantLynx = c331440CsF.d;
                        if (headerPendantLynx != null && (lynxData = headerPendantLynx.getLynxData()) != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(lynxData)) != null) {
                            AnchorV4DataManager.LIZ.getClass();
                            jSONObject.put("identifier", AnchorV4DataManager.LJ);
                        } else {
                            jSONObject = null;
                        }
                        try {
                            Uri.Builder builderBuildUpon = Uri.parse(lynxUrl).buildUpon();
                            C02YQ.LIZ.getClass();
                            if (C02YQ.LIZ()) {
                                builderBuildUpon.appendQueryParameter("disable_host_jsb_method", ProfileManager.VERSION);
                            }
                            AnchorV4DataManager.LIZ.getClass();
                            String str3 = AnchorV4DataManager.LJ;
                            if (str3 != null) {
                                builderBuildUpon.appendQueryParameter("identifier", str3);
                            }
                            Lazy<Boolean> lazy = TopGuideGaussComponent.e;
                            String str4 = "0";
                            if (!C331420CsD.LIZ()) {
                                str = "0";
                            } else {
                                str = ProfileManager.VERSION;
                            }
                            builderBuildUpon.appendQueryParameter("gauss", str);
                            if (c331440CsF.b.isVideoPlaying()) {
                                str2 = "0";
                            } else {
                                str2 = ProfileManager.VERSION;
                            }
                            builderBuildUpon.appendQueryParameter("video_state", str2);
                            if (c331440CsF.b.dB()) {
                                str4 = ProfileManager.VERSION;
                            }
                            builderBuildUpon.appendQueryParameter("now_index_video_status", str4);
                            builderBuildUpon.appendQueryParameter("page_index", String.valueOf(c331440CsF.b.getCurrentPosition()));
                            HeaderPendantLynx headerPendantLynx2 = c331440CsF.d;
                            if (headerPendantLynx2 != null && headerPendantLynx2.getLynxData() != null) {
                                String string2 = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                builderBuildUpon.appendQueryParameter("mega_object_id", string2);
                                ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string2, jSONObject);
                            }
                            string = builderBuildUpon.build().toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.pen1.LynxPendant", "bindUI", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                            string = "";
                        }
                        Intrinsics.checkNotNull(string);
                        IECLiveHybridComponent iECLiveHybridComponent2 = c331440CsF.e;
                        if (iECLiveHybridComponent2 != null) {
                            if (C337620D5h.LIZJ(string) && !c331440CsF.g) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("module_param", jSONObject);
                                iECLiveHybridComponent2.updateData(C396401Zf.LIZIZ(jSONObject2));
                            } else {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("module_param", jSONObject);
                                iECLiveHybridComponent2.renderTemplate(string, C396401Zf.LIZIZ(jSONObject3));
                            }
                        } else {
                            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                            Context context4 = c331440CsF.a;
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("module_param", jSONObject);
                            Map<String, Object> mapLIZIZ = C396401Zf.LIZIZ(jSONObject4);
                            LifecycleOwner lifecycleOwner = c331440CsF.b.getAnchorV4VM().C2;
                            LifecycleOwner lifecycleOwner2 = c331440CsF.b.getAnchorV4VM().C2;
                            if (lifecycleOwner2 != null) {
                                lifecycle = lifecycleOwner2.getLifecycle();
                            } else {
                                lifecycle = null;
                            }
                            c331440CsF.e = ECLiveHybridUtil.createLiveHybridComponent(context4, string, mapLIZIZ, null, c331440CsF, ECLiveHybridUtil.HybridType.LYNX, lifecycle, true, false, lifecycleOwner, null);
                        }
                        c331440CsF.LIZ();
                        c331440CsF.g = false;
                    }
                    C1057103y2 c1057103y2 = c331440CsF.f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1057103y2, new ViewGroup.LayoutParams(-1, -1));
                    if (c1057103y2.getChildCount() == 0 && (iECLiveHybridComponent = c331440CsF.e) != null && (hybridView = iECLiveHybridComponent.getHybridView()) != null) {
                        c1057103y2.addView(hybridView, -1, -1);
                    }
                    C0DU9.LIZ(c1057103y2);
                    addView(c1057103y2);
                }
            }
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC331480CsJ) it.next()).LJ(i, z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C331430CsE(Context context, InterfaceC330420Cqb headAbility) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        headAbility.r7().LJIILLIIL(this);
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }
}
