package X;

import Y.ACListenerS545S0100000_18;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.setting.StoragePermissionUseTimonOpt;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TCW extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public final C0TA9 LJIIL;
    public final C0TCW LJIILIIL;
    public final C745430T5u LJIILJJIL;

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
        String strRelease;
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a45);
        if (C746210T8u.LIZ()) {
            i = R.string.__res_0x7f117756;
        } else {
            i = R.string.__res_0x7f117755;
        }
        C0TEZ c0tez = new C0TEZ(new C747570TEa(i), null, 6);
        C746990TBu c746990TBu2 = new C746990TBu(R.drawable.__res_0x7f082a47);
        C747570TEa c747570TEa = new C747570TEa(R.string.__res_0x7f117764);
        boolean zLIZ = C0TCX.LIZ(this.LIZIZ.getActivity());
        if (C746210T8u.LIZ()) {
            strRelease = this.LIZIZ.getActivity().getString(R.string.__res_0x7f1100dc);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1100db));
            if (C0TCX.LIZ(this.LIZIZ.getActivity())) {
                activity = this.LIZIZ.getActivity();
                i2 = R.string.__res_0x7f11871c;
            } else {
                activity = this.LIZIZ.getActivity();
                i2 = R.string.__res_0x7f118713;
            }
            sb.append(activity.getString(i2));
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNull(strRelease);
        return new C0TEX(c746990TBu, c0tez, c746990TBu2, c747570TEa, zLIZ, new C747580TEb(strRelease), false, 64);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0T5u] */
    public C0TCW(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = new C0TA9(PublishSettingName.SAVE_LOCAL_AFTER_PUBLISH, new C0TB8() { // from class: X.0TBV
            {
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILIIL = this;
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0T5u
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return C0TCX.LIZ(this.LIZLLL.LIZIZ.getActivity());
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(C0TCX.LIZ(this.LIZLLL.LIZIZ.getActivity())), null);
            }
        };
    }

    public static final void LJJIJIIJI(FragmentActivity fragmentActivity) {
        RecordPermissionMob.LIZIZ("3");
        RecordPermissionMob.LIZJ("deny");
        RecordPermissionMob.LJ();
        String string = fragmentActivity.getString(R.string.__res_0x7f11745f, fragmentActivity.getString(R.string.__res_0x7f11746d));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f117469, fragmentActivity.getString(R.string.__res_0x7f11746d), fragmentActivity.getString(R.string.__res_0x7f117776));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C1DRD c1drd = new C1DRD();
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string;
        c2260271DSc.LIZ = string2;
        c1drd.LIZ(fragmentActivity.getString(R.string.__res_0x7f11745b), null);
        c1drd.LIZIZ(fragmentActivity.getString(R.string.__res_0x7f11745e), new ACListenerS545S0100000_18(fragmentActivity, 11));
        c1drd.LIZ.LJIILL = false;
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(fragmentActivity, 1811, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null) {
            buttonLIZLLL.setContentDescription(fragmentActivity.getString(R.string.__res_0x7f11745d));
        }
        interfaceC428000GjbLIZ.show();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        FragmentActivity activity;
        int i;
        FragmentActivity activity2;
        int i2;
        Intrinsics.checkNotNullParameter(position, "position");
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ()) {
            StoragePermissionUseTimonOpt storagePermissionUseTimonOpt = StoragePermissionUseTimonOpt.INSTANCE;
            if (!storagePermissionUseTimonOpt.isSdkSupport() && !CreativePermissionManager.LJFF(9, this.LIZIZ.getActivity())) {
                FragmentActivity activity3 = this.LIZIZ.getActivity();
                Lazy lazy = RecordPermissionMob.LIZ;
                RecordPermissionMob.LIZLLL(Boolean.FALSE);
                if (storagePermissionUseTimonOpt.isOpen()) {
                    CheckStoragePermissionKt.LIZ(activity3, AFLambdaS316S0000000_18.get$arr$(468), AFLambdaS316S0000000_18.get$arr$(469), new ALambdaS849S0100000_18(activity3, 275));
                    return false;
                }
                CreativePermissionManager.LJJII(activity3, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, AFLambdaS375S0000000_18.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), AFLambdaS375S0000000_18.get$arr$(148), new ALambdaS902S0100000_18(activity3, 359));
                return false;
            }
        }
        if (z) {
            C749650TMa c749650TMa = C749650TMa.LIZ;
            this.LIZIZ.getActivity();
            c749650TMa.getClass();
            C749650TMa.LIZIZ("need_new_save_local");
            LightningMobKt.LIZIZ("publish_share_confirm", new ALambdaS902S0100000_18(this, 357));
        } else {
            LightningMobKt.LIZIZ("publish_share_cancel", new ALambdaS902S0100000_18(this, 358));
        }
        C2317371Fga.LJIIL.getClass();
        new C0TCY().LIZIZ(Boolean.valueOf(z));
        StringBuilder sb = StringBuilderCache.get();
        if (C746210T8u.LIZ()) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f1100dc;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f1100db;
        }
        sb.append(activity.getString(i));
        if (C0TCX.LIZ(this.LIZIZ.getActivity())) {
            activity2 = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f11871c;
        } else {
            activity2 = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f118713;
        }
        sb.append(activity2.getString(i2));
        BasePublishSwitchSettingItem.LJJIII(this, null, false, new C747580TEb(StringBuilderCache.release(sb)), 95);
        return true;
    }
}
