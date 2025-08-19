package X;

import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TAA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TAA extends BasePublishSettingItem<Object> implements C0TA2 {
    public boolean LJIIJJI;
    public final C0TA9 LJIIL;
    public final C0TAA LJIILIIL;
    public final C745320T5j LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILJJIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0T5j] */
    public C0TAA(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = true;
        this.LJIIL = new C0TA9(PublishSettingName.PUBLISH_EXAMINE, new C0TB8() { // from class: X.0TBH
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILIIL = this;
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0T5j
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                Integer openPublicationExamineType = this.LIZLLL.LIZ.getPublishModel().getOpenPublicationExamineType();
                if (openPublicationExamineType != null && openPublicationExamineType.intValue() == -1) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean z;
                String string;
                Integer openPublicationExamineType = this.LIZLLL.LIZ.getPublishModel().getOpenPublicationExamineType();
                if (openPublicationExamineType != null && openPublicationExamineType.intValue() == -1) {
                    z = false;
                } else {
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                Integer openPublicationExamineType2 = this.LIZLLL.LIZ.getPublishModel().getOpenPublicationExamineType();
                if (openPublicationExamineType2 != null) {
                    string = openPublicationExamineType2.toString();
                } else {
                    string = null;
                }
                return TuplesKt.to(boolValueOf, string);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        PublishData publishData = this.LIZ;
        C0T4E businessType = publishData.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData.getBusinessType().getClass();
            return;
        }
        if (businessType instanceof C0T4G) {
            publishData.getBusinessType().getClass();
            PublicationExamineController.LJ(new ALambdaS955S0100000_18(this, 16));
        } else {
            if (businessType instanceof C0T53) {
                publishData.getBusinessType().getClass();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        boolean z;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), R.layout.__res_0x7f0d2c0b, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.common.views.CommonItemView");
        CommonItemView commonItemView = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        boolean z2 = this.LJIIJJI;
        if (this.LIZIZ.getPageType() != PageApi.PageType.PUBLISH_PAGE) {
            z = true;
        } else {
            z = false;
        }
        if (PublicationExamineController.LJIILJJIL(commonItemView, baseShortVideoContextLIZ, z2, z)) {
            LJJII();
            this.LJIIJJI = false;
            return commonItemView;
        }
        LJJIFFI();
        return commonItemView;
    }
}
