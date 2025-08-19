package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BWB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BWB extends C0BW2<AbstractC293610BWa<?>> implements Observer<KVData> {
    public static final /* synthetic */ int k = 0;
    public C294400BZb f;
    public C0BYT g;
    public DataCenter h;
    public IRoom j;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/plantform/dialog/AudienceTypeWithPreApplyFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AudienceTypeWithPreApplyFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        String title;
        C294400BZb c294400BZb = this.f;
        if (c294400BZb == null || (title = c294400BZb.getTitle()) == null) {
            return "";
        }
        return title;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.h;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C0BW2
    public final float vV() {
        float fVV;
        C0BYT c0byt;
        C294400BZb c294400BZb = this.f;
        float f = 0.0f;
        if (c294400BZb != null) {
            Intrinsics.checkNotNull(c294400BZb);
            fVV = c294400BZb.vV();
        } else {
            fVV = 0.0f;
        }
        DataCenter dataCenter = this.h;
        if (dataCenter != null && VideoRoomPreApplyLinkUtils.INSTANCE.videoRoomCanPreApplyEntrance(dataCenter, this.j, true) && (c0byt = this.g) != null) {
            Intrinsics.checkNotNull(c0byt);
            c0byt.getClass();
            f = 240.0f;
        }
        return fVV + f;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C0BUS c0bus;
        KVData kVData = (KVData) obj;
        if (kVData != null && TextUtils.equals(kVData.getKey(), "live_audience_type_dialog_dismiss") && (c0bus = this.c) != null) {
            c0bus.dismiss();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C0BYT c0byt;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        C294400BZb c294400BZb = this.f;
        if (c294400BZb != null && !c294400BZb.isAdded()) {
            C294400BZb c294400BZb2 = this.f;
            Intrinsics.checkNotNull(c294400BZb2);
            fragmentTransactionBeginTransaction.add(R.id.a68, c294400BZb2, "audience_type");
        }
        DataCenter dataCenter = this.h;
        if (dataCenter != null && VideoRoomPreApplyLinkUtils.INSTANCE.videoRoomCanPreApplyEntrance(dataCenter, this.j, true) && (c0byt = this.g) != null && !c0byt.isAdded()) {
            C0BYT c0byt2 = this.g;
            Intrinsics.checkNotNull(c0byt2);
            fragmentTransactionBeginTransaction.add(R.id.ueo, c0byt2, "pre_apply");
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        DataCenter dataCenter2 = this.h;
        if (dataCenter2 != null) {
            dataCenter2.observe("live_audience_type_dialog_dismiss", this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ac1, viewGroup, false);
    }
}
