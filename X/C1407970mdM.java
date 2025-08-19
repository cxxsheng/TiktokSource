package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0mdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1407970mdM implements InterfaceC1416290mqm {
    public final HybridFragment LIZ;

    @Override // X.InterfaceC1416290mqm
    public final void LIZ() {
    }

    @Override // X.InterfaceC1416300mqn
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1416290mqm
    public final HybridFragment getFragment() {
        HybridFragment hybridFragment = this.LIZ;
        if (hybridFragment != null) {
            return hybridFragment;
        }
        return null;
    }

    @Override // X.InterfaceC1416290mqm
    public final void onBackPressed() {
        HybridFragment hybridFragment = this.LIZ;
        if (hybridFragment != null && hybridFragment.canBackPresse()) {
            if (this.LIZ.canBack()) {
                this.LIZ.back();
            } else {
                this.LIZ.close();
            }
        }
    }

    public C1407970mdM(Bundle bundle) {
        Uri uriCreateH5SchemeByUrl;
        BaseHybridParamVo baseHybridParamVo = (BaseHybridParamVo) bundle.getParcelable("hybrid_pop_vo");
        if (baseHybridParamVo != null && !TextUtils.isEmpty(baseHybridParamVo.H)) {
            uriCreateH5SchemeByUrl = Uri.parse(baseHybridParamVo.H);
        } else {
            String string = bundle.getString("url");
            if (new SSettingKey<Boolean>() { // from class: X.0OqC
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Uri.Builder builderCreateH5SchemeBuilderByUrl = AnnieHelper.createH5SchemeBuilderByUrl(string);
                if (bundle.getBoolean("use_anniex_container", false)) {
                    builderCreateH5SchemeBuilderByUrl.appendQueryParameter("mix_container_type", "annie");
                }
                if (bundle.getBoolean("disable_bounces", false)) {
                    builderCreateH5SchemeBuilderByUrl.appendQueryParameter("disable_bounces", ProfileManager.VERSION);
                }
                uriCreateH5SchemeByUrl = builderCreateH5SchemeBuilderByUrl.build();
            } else {
                uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(string);
            }
        }
        this.LIZ = ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).getHybridFragment(C442650HHg.LIZ(), uriCreateH5SchemeByUrl, null, bundle);
    }
}
