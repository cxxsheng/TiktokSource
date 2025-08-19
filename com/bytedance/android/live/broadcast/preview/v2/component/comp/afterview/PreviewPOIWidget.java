package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview;

import X.AbstractC1444290nZw;
import X.C04P1;
import X.C1408680meV;
import X.C1440660nU5;
import X.C1441520nVT;
import X.C1443400nYV;
import X.C1444350na2;
import X.C1444370na4;
import X.C2359291HGy;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewPOIWidget extends AbsPreviewWidget {
    public final String p = "PreviewPOIWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final boolean zh() {
        AbstractC1444290nZw abstractC1444290nZwLIZLLL;
        C1444370na4 c1444370na4;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c1444370na4 = (C1444370na4) interfaceC1445080nbD.getAbility(C1444370na4.class)) != null) {
            abstractC1444290nZwLIZLLL = c1444370na4.getValue();
        } else {
            abstractC1444290nZwLIZLLL = null;
        }
        if ((abstractC1444290nZwLIZLLL instanceof C1444350na2) && C1440660nU5.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void Bh() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (viewFindViewById5 = interfaceC1445080nbD.findViewById(R.id._5z_res_0x7f0a0552)) != null) {
            viewFindViewById5.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null && (viewFindViewById4 = interfaceC1445080nbD2.findViewById(R.id._1b0_res_0x7f0ab210)) != null) {
            viewFindViewById4.setVisibility(0);
        }
        InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
        if (interfaceC1445080nbD3 != null && (viewFindViewById3 = interfaceC1445080nbD3.findViewById(R.id._5x_res_0x7f0a0550)) != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (zh()) {
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (viewFindViewById2 = interfaceC1445080nbD4.findViewById(R.id.fl6)) != null) {
                viewFindViewById2.setVisibility(8);
            }
            InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
            if (interfaceC1445080nbD5 != null && (viewFindViewById = interfaceC1445080nbD5.findViewById(R.id.fl2)) != null) {
                viewFindViewById.setVisibility(0);
            }
        }
    }

    public final void Ch() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (viewFindViewById5 = interfaceC1445080nbD.findViewById(R.id._5z_res_0x7f0a0552)) != null) {
            viewFindViewById5.setVisibility(0);
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null && (viewFindViewById4 = interfaceC1445080nbD2.findViewById(R.id._1b0_res_0x7f0ab210)) != null) {
            viewFindViewById4.setVisibility(8);
        }
        InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
        if (interfaceC1445080nbD3 != null && (viewFindViewById3 = interfaceC1445080nbD3.findViewById(R.id._5x_res_0x7f0a0550)) != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (zh()) {
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (viewFindViewById2 = interfaceC1445080nbD4.findViewById(R.id.fl6)) != null) {
                viewFindViewById2.setVisibility(0);
            }
            InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
            if (interfaceC1445080nbD5 != null && (viewFindViewById = interfaceC1445080nbD5.findViewById(R.id.fl2)) != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (!C1408680meV.LIZ.getValue().booleanValue()) {
            Bh();
        }
        Disposable disposableSubscribe = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().observeCurrentUser().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 229), 129));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    public final void Ah() {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            User user = (User) currentUser;
            if ((user.getPoiInfo() != null && user.getPoiInfo().isPoiPermission() && user.getSecret() != 1) || ((C1441520nVT.LIZJ().booleanValue() || C1443400nYV.LIZ.getValue().booleanValue()) && user.getPoiInfo() != null && user.getPoiInfo().isFollowPermission() && user.getSecret() != 1)) {
                Ch();
                if (C1441520nVT.LJIIIZ(false, true)) {
                    String idString = user.getIdString();
                    HashMap map = new HashMap();
                    if (idString == null) {
                        idString = "";
                    }
                    map.put("anchor_id", idString);
                    map.put("event_page", "live_take_entrance");
                    C2359291HGy.LIZLLL().sendLog("livesdk_poi_icon_show", map, new Object[0]);
                    return;
                }
                return;
            }
            Bh();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode != null) {
            int i = C04P1.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            Ah();
                            return;
                        }
                    } else {
                        Ah();
                        return;
                    }
                } else {
                    Bh();
                    return;
                }
            } else {
                Ah();
                return;
            }
        }
        Ah();
    }
}
