package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832860xgf extends AbstractC1832870xgg<C1832860xgf> implements InterfaceC1832750xgU {
    public final Boolean B;
    public final Boolean C;

    @Override // X.AbstractC1832870xgg
    public final boolean LJJIIJZLJL() {
        return false;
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
        return new Pair<>(InterfaceC1832750xgU.class, this);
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
        C1832900xgj c1832900xgjLJJIIZ = LJJIIZ(LJIILLIIL().LIZLLL());
        if (c1832900xgjLJJIIZ != null) {
            return Intrinsics.areEqual(c1832900xgjLJJIIZ.LJ(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.AbstractC1832870xgg, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        ViewGroup.LayoutParams layoutParams;
        super.onCreate();
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null && (layoutParams = dmtEditText.getLayoutParams()) != null) {
            layoutParams.height = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 92.0f);
        }
    }

    @Override // X.AbstractC1832870xgg
    public final void LJJIIZI() {
        if (Intrinsics.areEqual(this.C, Boolean.TRUE)) {
            IMKevaConfig.Companion.getClass();
            String createGroupPanelGroupDesc = C1750190vXK.LIZ().getCreateGroupPanelGroupDesc();
            if (C1748690vUu.LIZ(createGroupPanelGroupDesc)) {
                DmtEditText dmtEditText = this.y;
                if (dmtEditText != null) {
                    dmtEditText.setText(createGroupPanelGroupDesc);
                }
                this.z.postValue(createGroupPanelGroupDesc);
                C1750190vXK.LIZ().setCreateGroupPanelGroupDesc("");
            }
        }
    }

    @Override // X.AbstractC1832870xgg
    public final C1832900xgj LJJIIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1832900xgj c1832900xgjLIZJ = CreatePublicGroupPanelSettings.LIZJ(source);
        if (c1832900xgjLIZJ == null) {
            return null;
        }
        return C1832900xgj.LIZ(c1832900xgjLIZJ, Boolean.FALSE);
    }

    @Override // X.AbstractC1832870xgg
    public final void LJJIJ(String str) {
        if (Intrinsics.areEqual(this.B, Boolean.TRUE)) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setCreateGroupPanelGroupDesc(str);
        }
    }

    public C1832860xgf(Boolean bool, Boolean bool2) {
        this.B = bool;
        this.C = bool2;
    }
}
