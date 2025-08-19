package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832880xgh extends AbstractC1832870xgg<C1832880xgh> implements InterfaceC1832760xgV {
    public final Boolean B;
    public final Boolean C;

    @Override // X.AbstractC1832870xgg
    public final boolean LJJIIJZLJL() {
        return true;
    }

    @Override // X.AbstractC1832870xgg, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1832730xgS
    public final MutableLiveData LJ() {
        return this.z;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return new Pair<>(InterfaceC1832760xgV.class, this);
    }

    @Override // X.AbstractC1832870xgg, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.setInputType(1);
            dmtEditText.setImeOptions(5);
        }
    }

    @Override // X.InterfaceC1832730xgS
    public final void LJI() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null && dmtEditText.hasFocus()) {
            dmtEditText.clearFocus();
            KeyboardUtils.dismissKeyboard(dmtEditText);
        }
    }

    @Override // X.InterfaceC1832730xgS
    public final boolean isRequired() {
        String source = LJIILLIIL().LIZLLL();
        Intrinsics.checkNotNullParameter(source, "source");
        C1832900xgj c1832900xgjLJ = CreatePublicGroupPanelSettings.LJ(source);
        if (c1832900xgjLJ != null) {
            return Intrinsics.areEqual(c1832900xgjLJ.LJ(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.AbstractC1832870xgg
    public final void LJJIIZI() {
        if (Intrinsics.areEqual(this.C, Boolean.TRUE)) {
            IMKevaConfig.Companion.getClass();
            String createGroupPanelGroupName = C1750190vXK.LIZ().getCreateGroupPanelGroupName();
            if (C1748690vUu.LIZ(createGroupPanelGroupName)) {
                DmtEditText dmtEditText = this.y;
                if (dmtEditText != null) {
                    dmtEditText.setText(createGroupPanelGroupName);
                }
                this.z.postValue(createGroupPanelGroupName);
                C1750190vXK.LIZ().setCreateGroupPanelGroupName("");
            }
        }
    }

    @Override // X.AbstractC1832870xgg
    public final C1832900xgj LJJIIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return CreatePublicGroupPanelSettings.LJ(source);
    }

    @Override // X.AbstractC1832870xgg
    public final void LJJIJ(String str) {
        if (Intrinsics.areEqual(this.B, Boolean.TRUE)) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setCreateGroupPanelGroupName(str);
        }
    }

    public C1832880xgh(Boolean bool, Boolean bool2) {
        this.B = bool;
        this.C = bool2;
    }
}
