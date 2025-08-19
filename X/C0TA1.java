package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TA1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TA1 extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public final C0TA9 LJIIL;
    public final C0TA1 LJIILIIL;
    public final C745330T5k LJIILJJIL;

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

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() {
        int i;
        FragmentActivity activity;
        int i2;
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a4a);
        boolean zLIZ = C0TA3.LIZ();
        int i3 = R.string.__res_0x7f11b866;
        if (zLIZ) {
            i = R.string.__res_0x7f11b866;
        } else {
            i = R.string.__res_0x7f11b865;
        }
        C0TEZ c0tez = new C0TEZ(new C747570TEa(i), null, 6);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean zIsWaterMarkChecked = privacyPermissionService.isWaterMarkChecked(null);
        StringBuilder sb = StringBuilderCache.get();
        FragmentActivity activity2 = this.LIZIZ.getActivity();
        if (!C0TA3.LIZ()) {
            i3 = R.string.__res_0x7f11b865;
        }
        sb.append(activity2.getString(i3));
        if (privacyPermissionService.isWaterMarkChecked(null)) {
            activity = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i2));
        return new C0TEX(c746990TBu, c0tez, null, null, zIsWaterMarkChecked, new C747580TEb(StringBuilderCache.release(sb)), false, 76);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0T5k] */
    public C0TA1(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = new C0TA9(PublishSettingName.SAVE_MY_CREATION_WITH_WATERMARK, new C0TB8() { // from class: X.0TBI
            {
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILIIL = this;
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0T5k
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return PrivacyPermissionService.LIZIZ.isWaterMarkChecked(null);
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(PrivacyPermissionService.LIZIZ.isWaterMarkChecked(null)), null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        PrivacyPermissionService.LIZIZ.setWaterMarkChecked(z, new ALambdaS88S0110000_18(this, z, 11));
        return false;
    }
}
