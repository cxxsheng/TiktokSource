package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746520T9z extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public String LJIIL;
    public final C0TA9 LJIILIIL;
    public final C746520T9z LJIILJJIL;
    public final C745300T5h LJIILL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() throws UnsupportedBranchException {
        FragmentActivity activity;
        int i;
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a43);
        C0TEZ c0tez = new C0TEZ(new C747570TEa(R.string.__res_0x7f1100ab), null, 6);
        boolean zLJJIJIIJIL = LJJIJIIJIL(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1100ab));
        if (LJJIJIIJIL(this.LIZ)) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        return new C0TEX(c746990TBu, c0tez, null, null, zLJJIJIIJIL, new C747580TEb(StringBuilderCache.release(sb)), false, 76);
    }

    public final String LJJIJIIJI() throws UnsupportedBranchException {
        int i = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME").getInt("USER_HD_VIDEO_SWITCH_SETTING", 0);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDSwitchStatus -> ");
        sb.append(i);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                return "0";
            }
            return null;
        }
        UploadAuthKeyConfig uploadAuthKeyConfig = C746510T9y.LIZ;
        PublishData publishData = this.LIZ;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                boolean zLIZIZ = C746510T9y.LIZIZ(((CreationDataPublishData) publishData).getCreationData());
                if (C3184015f.LIZ() || C705100ReT.LIZ() || zLIZIZ) {
                    return ProfileManager.VERSION;
                }
                return null;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5h] */
    public C746520T9z(C0TDI params) throws UnsupportedBranchException {
        String strLJJIJIIJI;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        if (EditorPerfOptSwitch.LIZ().getPublishHighQualityReasonOpt()) {
            strLJJIJIIJI = null;
        } else {
            strLJJIJIIJI = LJJIJIIJI();
        }
        this.LJIIL = strLJJIJIIJI;
        this.LJIILIIL = new C0TA9(PublishSettingName.HIGH_QUALITY_PUBLISH, new C0TB8() { // from class: X.0TBF
            {
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILJJIL = this;
        this.LJIILL = new SettingUseDataMonitor() { // from class: X.0T5h
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return C746520T9z.LJJIJIIJIL(this.LIZLLL.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(C746520T9z.LJJIJIIJIL(this.LIZLLL.LIZ)), null);
            }
        };
    }

    public static boolean LJJIJIIJIL(PublishData publishData) throws UnsupportedBranchException {
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                return C0TA7.LIZJ(((CreationDataPublishData) publishData).getCreationData());
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        int i;
        FragmentActivity activity;
        int i2;
        Intrinsics.checkNotNullParameter(position, "position");
        Keva repo = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME");
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        repo.storeInt("USER_HD_VIDEO_SWITCH_SETTING", i);
        C2317371Fga.LJIIL.getClass();
        new C0TCZ().LIZ(Boolean.TRUE);
        C749650TMa c749650TMa = C749650TMa.LIZ;
        this.LIZIZ.getActivity();
        c749650TMa.getClass();
        C749650TMa.LIZIZ("need_new_hd");
        if (z) {
            this.LJIIL = "0";
            LightningMobKt.LIZIZ("hd_publish_confirm", new ALambdaS902S0100000_18(this, 347));
        } else {
            LightningMobKt.LIZIZ("hd_publish_cancel", new ALambdaS902S0100000_18(this, 348));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1100ab));
        if (LJJIJIIJIL(this.LIZ)) {
            activity = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i2 = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i2));
        BasePublishSwitchSettingItem.LJJIII(this, null, false, new C747580TEb(StringBuilderCache.release(sb)), 95);
        return true;
    }
}
