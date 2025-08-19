package com.bytedance.android.live.liveinteract.revenue.paid.widget;

import X.AbstractC307930BvQ;
import X.C0BZ6;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C294920BaR;
import X.C294930BaS;
import X.C297730Bey;
import X.C306940Btp;
import X.C307420Bub;
import X.C307490Bui;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310440BzT;
import X.InterfaceC1702406ep;
import X.InterfaceC294680Ba3;
import X.InterfaceC294910BaQ;
import Y.AObjectS146S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.liveinteract.revenue.paid.viewmodel.PaidLinkMicViewModel;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class BasePaidLinkMicWidget extends AbstractC307930BvQ {
    public IRoom a;
    public PaidLinkMicViewModel b;
    public final CompositeDisposable c = new CompositeDisposable();
    public boolean d;
    public Integer e;
    public int f;

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
    }

    public final PaidLinkMicViewModel Ig() {
        PaidLinkMicViewModel paidLinkMicViewModel = this.b;
        if (paidLinkMicViewModel != null) {
            return paidLinkMicViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        return Ig().Cf();
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a97a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(11, strLJJIII);
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
        return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 5), new C307490Bui(incompatibleTag, 7, ""), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 17, ""), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 29, ""), new C307490Bui(IncompatibleTag.SCENE, 9, C1621630sBy.LJJIII(R.string.__res_0x7f11a336)));
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf()) {
            C306940Btp c306940Btp = C306940Btp.LIZ;
            if (this.d) {
                int iLJ = C309430Bxq.LJ();
                c306940Btp.getClass();
                C306940Btp.LIZJ(iLJ, null);
            } else {
                int iLJ2 = C309430Bxq.LJ();
                c306940Btp.getClass();
                C306940Btp.LJFF(iLJ2, null);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_paid_link_profile_show", Boolean.FALSE);
        }
        if (!this.c.isDisposed()) {
            this.c.clear();
        }
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        boolean zBooleanValue;
        DataCenter dataCenter;
        List<Long> playModes;
        C310440BzT value;
        super.onCreate();
        Object obj = this.dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.a = (IRoom) obj;
        Boolean bool = (Boolean) this.dataCenter.get("data_is_anchor");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        this.e = C309430Bxq.LJI();
        this.f = C309430Bxq.LJ();
        Pair pairLIZ = C183P.LIZ(BasePaidLinkMicWidget$onCreate$pair$1.INSTANCE);
        this.b = new PaidLinkMicViewModel();
        ((C297730Bey) pairLIZ.getFirst()).al1().LIZLLL(Ig());
        C183Q.LIZ(InterfaceC294680Ba3.class, (C1627510sLS) pairLIZ.getFirst());
        this.c.add((Disposable) pairLIZ.getSecond());
        DataCenter dataCenter2 = this.dataCenter;
        Boolean bool2 = Boolean.TRUE;
        dataCenter2.lambda$put$1("cmd_paid_linkmic_widget_ready", bool2);
        if (C294920BaR.LJ()) {
            IRoom iRoom = this.a;
            IRoom iRoom2 = null;
            if (iRoom == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                iRoom = null;
            }
            ILinkerDetail linkerDetail = iRoom.getLinkerDetail();
            if (linkerDetail != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(11L)) {
                InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
                if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null) {
                    value.Zk1(11);
                }
                if (!this.d) {
                    PaidLinkMicViewModel paidLinkMicViewModelIg = Ig();
                    IRoom iRoom3 = this.a;
                    if (iRoom3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("room");
                        iRoom3 = null;
                    }
                    paidLinkMicViewModelIg.Zk1(iRoom3.getId());
                }
                PaidLinkMicViewModel paidLinkMicViewModelIg2 = Ig();
                IRoom iRoom4 = this.a;
                if (iRoom4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                } else {
                    iRoom2 = iRoom4;
                }
                paidLinkMicViewModelIg2.Yk1(iRoom2.getId());
            }
            if (!this.d && C0Q6W.LJLIL()) {
                C297730Bey.h.getClass();
                InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
                if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf() && (dataCenter = this.dataCenter) != null) {
                    dataCenter.lambda$put$1("data_paid_link_profile_show", bool2);
                }
            }
        }
        Ig().f.observe(this, new AObjectS146S0100000_6(this, 149));
        Ig().d.observe(this, new AObjectS146S0100000_6(this, 150));
        Ig().b.observe(this, new AObjectS146S0100000_6(this, 151));
    }

    public void Jg(C294930BaS state) {
        DataCenter dataCenter;
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ) {
            if (!this.d && C0Q6W.LJLIL() && state.LIZLLL && (dataCenter2 = this.dataCenter) != null) {
                dataCenter2.lambda$put$1("data_paid_link_profile_show", Boolean.TRUE);
                return;
            }
            return;
        }
        if (this.d || !C0Q6W.LJLIL() || (dataCenter = this.dataCenter) == null) {
            return;
        }
        dataCenter.lambda$put$1("data_paid_link_profile_show", Boolean.FALSE);
    }

    public final void Kg(int i, int i2) {
        Integer num;
        C297730Bey.h.getClass();
        InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
        if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf() && ((num = this.e) == null || num.intValue() != i2)) {
            if (this.d) {
                C306940Btp c306940Btp = C306940Btp.LIZ;
                C306940Btp.LIZJ(this.f, this.e);
                C306940Btp.LJII(c306940Btp, "function_switch", null, 6);
            } else {
                C306940Btp.LJFF(this.f, this.e);
                C306940Btp.LJ(null);
            }
        }
        this.e = Integer.valueOf(i2);
        this.f = i;
    }
}
