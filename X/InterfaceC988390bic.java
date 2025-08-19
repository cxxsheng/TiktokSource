package X;

import X.InterfaceC972330bIi;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2Const$NearbyC2FragmentEvent;

/* renamed from: X.0bic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC988390bic<DATA extends InterfaceC972330bIi, ReqParams> extends InterfaceC972370bIm<DATA, ReqParams>, InterfaceC989530bkS, InterfaceC988490bim {
    C989170bjs Ja1();

    void Jr();

    C989340bk9 Yl0();

    ViewGroup getRootView();

    void he();

    void onDestroy();

    @Override // X.InterfaceC988490bim
    /* synthetic */ void onNearbyFragmentEvent(NearbyC2Const$NearbyC2FragmentEvent nearbyC2Const$NearbyC2FragmentEvent);

    void refreshView();

    BulletContainerView sT(String str, String str2);
}
