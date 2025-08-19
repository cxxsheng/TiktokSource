package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16YK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YK extends PublishGeneralAnchorSettingItem implements InterfaceC20786616Fp {
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4299t;
    public C16YZ u;
    public ExtensionDataRepo v;
    public String w;
    public DmtToast x;

    private final void setChoose(boolean z) {
    }

    public final String getBrandName() {
        return this.f4299t;
    }

    public final C16YZ getPublishExtensionDataContainer() {
        return this.u;
    }

    public String getStarAtlasContent() {
        return this.s;
    }

    public String getStarAtlasHashTag() {
        return this.r;
    }

    public final String getStarTaskId() {
        return this.w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x015a, code lost:
    
        if (r3.size() == 0) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0261  */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(org.json.JSONObject r45) {
        /*
            Method dump skipped, instructions count: 2080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16YK.LJI(org.json.JSONObject):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C20786716Fq.LIZ = this;
    }

    public final ExtensionDataRepo getExtensionDataRepo() {
        ExtensionDataRepo extensionDataRepo = this.v;
        if (extensionDataRepo != null) {
            return extensionDataRepo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Intrinsics.areEqual(C20786716Fq.LIZ, this)) {
            C20786716Fq.LIZ = null;
        }
    }

    public final void LJIIIIZZ() {
        DmtToast dmtToastMakeNegativeToast = DmtToast.makeNegativeToast(getContext(), getContext().getString(R.string.__res_0x7f1185b2));
        this.x = dmtToastMakeNegativeToast;
        if (dmtToastMakeNegativeToast != null) {
            dmtToastMakeNegativeToast.show();
        }
    }

    public final boolean getHasStarAtlasOrder() {
        CommerceModel commerceModel;
        C16YZ c16yz = this.u;
        if (c16yz != null && (commerceModel = c16yz.getCommerceModel()) != null) {
            return commerceModel.isStarAtlas();
        }
        return false;
    }

    public final long getStarAtlasOrderId() {
        CommerceModel commerceModel;
        C16YZ c16yz = this.u;
        if (c16yz != null && (commerceModel = c16yz.getCommerceModel()) != null) {
            return commerceModel.getStarAtlasOrderId();
        }
        return 0L;
    }

    public final void setBrandName(String str) {
        this.f4299t = str;
    }

    public final void setPublishExtensionDataContainer(C16YZ c16yz) {
        this.u = c16yz;
    }

    @Override // X.InterfaceC20786616Fp
    public void setStarAtlasHashTag(String str) {
        this.r = str;
    }

    public final void setExtensionDataRepo(ExtensionDataRepo extensionDataRepo) {
        Intrinsics.checkNotNullParameter(extensionDataRepo, "<set-?>");
        this.v = extensionDataRepo;
    }

    public final void setStarTaskId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.w = str;
    }

    public C16YK(Context context) {
        super(context);
        setDrawableLeft(R.drawable.__res_0x7f082a3a);
        setSubtitleRightMargin(0.0d);
        ViewExKt.LIZ(0, getTitleText());
        this.w = "";
    }

    public static long LJII(JSONObject jSONObject) {
        if (jSONObject.has("order_id")) {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "order_id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return Long.parseLong(string);
        }
        if (jSONObject.has("star_atlas_id")) {
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "star_atlas_id");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return Long.parseLong(string2);
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.sta27", "com_ss_android_ugc_aweme_commercialize_star_StarAtlasPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20786616Fp
    public void setStarAtlasContent(String str) {
        boolean z;
        this.s = str;
        String strOptString = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("brand_name", null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sta8.sta79", "gbrana", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.f4299t = strOptString;
        if (strOptString != null) {
            z = true;
        } else {
            z = false;
        }
        setHasStarAtlasOrder(z);
    }

    public final void setHasStarAtlasOrder(boolean z) {
        setChoose(z);
        C16YZ c16yz = this.u;
        if (c16yz != null) {
            CommerceModel commerceModel = c16yz.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            commerceModel.setStarAtlas(z);
            commerceModel.setStarAtlasContent(getStarAtlasContent());
            c16yz.setCommerceModel(commerceModel);
        }
        if (z && !TextUtils.isEmpty(getStarAtlasHashTag())) {
            getExtensionDataRepo().getAddStarAtlasTag().invoke();
        }
    }

    public final void setStarAtlasOrderId(long j) {
        boolean z;
        C16YZ c16yz = this.u;
        if (c16yz != null) {
            CommerceModel commerceModel = c16yz.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            commerceModel.setStarAtlasOrderId(j);
            c16yz.setCommerceModel(commerceModel);
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        setChoose(z);
    }
}
