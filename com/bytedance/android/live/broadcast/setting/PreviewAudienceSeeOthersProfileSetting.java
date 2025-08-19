package com.bytedance.android.live.broadcast.setting;

import X.C07RT;
import X.C1443890nZI;
import X.C1621630sBy;
import X.C1904207Rd;
import X.C1905207Rn;
import X.C289910BHu;
import X.C297850BfA;
import X.InterfaceC1950507dk;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.PreviewSettingItemApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewAudienceSeeOthersProfileSetting extends C1904207Rd {
    public final boolean r;
    public final InterfaceC1950507dk s;

    @Override // X.C1904207Rd
    public final void LJ() {
        if (this.k) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_AUDIENCE_SEE_OTHERS_PROFILE_DOT_SHOW;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        if (C1443890nZI.LIZ) {
            LJIIIIZZ(this.r);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        C1443890nZI.LIZIZ(Boolean.valueOf(z));
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = ((PreviewSettingItemApi) LiveClient.get().getService(PreviewSettingItemApi.class)).updateShowUserCardStatus(z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(66), 149), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 249), 149));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PreviewAudienceSeeOthersProfileSetting(boolean z, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ab7f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ab80);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        Boolean boolLIZ = LivePluginProperties.LIVE_PREVIEW_AUDIENCE_SEE_OTHERS_PROFILE_DOT_SHOW.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        super(z, boolLIZ.booleanValue(), false, strLJJIII, strLJJIII2, null, 112);
        this.r = z;
        this.s = ability;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        holder.getClass();
        C1905207Rn.i2(holder, this);
        LiveSwitchButton liveSwitchButton = holder.e;
        if (z) {
            LJIIIIZZ(true);
            return;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(holder.itemView.getContext(), 0);
        builder.LJFF(R.string.__res_0x7f11ab58);
        builder.LIZIZ(0, R.string.__res_0x7f11ab5b, new ACListenerS257S0200000_30(liveSwitchButton, this, 3));
        builder.LIZIZ(1, R.string.__res_0x7f11ab5a, new ACListenerS554S0100000_30(liveSwitchButton, 16));
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LJIIJ = false;
        builder.LJII();
    }
}
