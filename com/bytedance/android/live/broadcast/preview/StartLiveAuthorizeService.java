package com.bytedance.android.live.broadcast.preview;

import X.C1408420me5;
import X.C1449110nhi;
import X.C1485040odf;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C672390QIw;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1446500ndV;
import X.InterfaceC808780VhJ;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.broadcast.preview.StartLiveAuthorizeService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.live.user.authorize.AuthorizeApi;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartLiveAuthorizeService {
    public static final MutableLiveData<C941030aUE<C1449110nhi>> LJ = new MutableLiveData<>();
    public static Disposable LJFF;
    public FragmentActivity LIZ = null;
    public InterfaceC1446500ndV LIZIZ = null;
    public boolean LIZJ;
    public final MutableLiveData<C941030aUE<C1449110nhi>> LIZLLL;

    public StartLiveAuthorizeService() {
        MutableLiveData<C941030aUE<C1449110nhi>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.postValue(null);
        this.LIZLLL = mutableLiveData;
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vcd finish: ");
        sb.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        InterfaceC1446500ndV interfaceC1446500ndV = this.LIZIZ;
        if (interfaceC1446500ndV != null) {
            interfaceC1446500ndV.LIZIZ();
        }
    }

    public final void LIZJ() {
        long id;
        if (this.LIZ != null) {
            Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            AuthorizeApi authorizeApi = (AuthorizeApi) LiveClient.get().getService(AuthorizeApi.class);
            if (currentRoom != null) {
                id = currentRoom.getId();
            } else {
                id = 0;
            }
            Observable<C941030aUE<C1449110nhi>> observableCheckAuthorizationStatus = authorizeApi.checkAuthorizationStatus("room_create", id);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableCheckAuthorizationStatus.compose(new C945080aal()).as(C1634230sWI.LJ(this.LIZ))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 176), 111), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 177), 111));
            return;
        }
        LIZ();
    }

    public final void LIZIZ() {
        long id;
        if (C672390QIw.LIZ.getValue().booleanValue() && !this.LIZJ && this.LIZ != null && this.LIZLLL.getValue() == null) {
            if (C1408420me5.LIZ.getValue().booleanValue()) {
                MutableLiveData<C941030aUE<C1449110nhi>> mutableLiveData = LJ;
                if (mutableLiveData.getValue() != null) {
                    this.LIZLLL.postValue(mutableLiveData.getValue());
                    mutableLiveData.setValue(null);
                    return;
                }
            }
            this.LIZJ = true;
            this.LIZLLL.postValue(null);
            FragmentActivity fragmentActivity = this.LIZ;
            if (fragmentActivity != null) {
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                AuthorizeApi authorizeApi = (AuthorizeApi) LiveClient.get().getService(AuthorizeApi.class);
                if (currentRoom != null) {
                    id = currentRoom.getId();
                } else {
                    id = 0;
                }
                Observable<C941030aUE<C1449110nhi>> observableCheckAuthorizationStatus = authorizeApi.checkAuthorizationStatus("room_create", id);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC918970Zue) observableCheckAuthorizationStatus.compose(new C945080aal()).as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 174), 111), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 175), 111));
            }
        }
    }

    public final void LIZLLL(final C1449110nhi c1449110nhi) {
        String strLIZIZ;
        C1485040odf c1485040odfLIZJ;
        C1485040odf c1485040odfLIZJ2 = c1449110nhi.LIZJ();
        if (c1485040odfLIZJ2 != null) {
            strLIZIZ = c1485040odfLIZJ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (this.LIZ != null && !TextUtils.isEmpty(strLIZIZ) && (c1485040odfLIZJ = c1449110nhi.LIZJ()) != null && c1485040odfLIZJ.LIZJ()) {
            FragmentActivity fragmentActivity = this.LIZ;
            if (fragmentActivity != null) {
                IUserService iUserService = (IUserService) ServiceManager.LJIIJ(IUserService.class);
                Intrinsics.checkNotNull(strLIZIZ);
                iUserService.showVcdContentGrant(fragmentActivity, strLIZIZ, VcdAuthorizationSource.ROOM_CREATE.getSource(), new InterfaceC808780VhJ() { // from class: X.0ndN
                    @Override // X.InterfaceC808780VhJ
                    public final void LIZ() {
                        this.LIZ.LIZ();
                    }

                    @Override // X.InterfaceC808780VhJ
                    public final void LIZIZ() {
                        InterfaceC1446500ndV interfaceC1446500ndV = this.LIZ.LIZIZ;
                        if (interfaceC1446500ndV != null) {
                            interfaceC1446500ndV.LIZ();
                        }
                    }

                    @Override // X.InterfaceC808780VhJ
                    public final void onAuthorized() {
                        String strLIZIZ2;
                        C1485050odg c1485050odgLIZLLL;
                        final StartLiveAuthorizeService startLiveAuthorizeService = this.LIZ;
                        C1449110nhi c1449110nhi2 = c1449110nhi;
                        startLiveAuthorizeService.getClass();
                        C1485050odg c1485050odgLIZLLL2 = c1449110nhi2.LIZLLL();
                        if (c1485050odgLIZLLL2 != null) {
                            strLIZIZ2 = c1485050odgLIZLLL2.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        if (startLiveAuthorizeService.LIZ != null && !TextUtils.isEmpty(strLIZIZ2) && (c1485050odgLIZLLL = c1449110nhi2.LIZLLL()) != null && c1485050odgLIZLLL.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("vcd start: ");
                            sb.append(System.currentTimeMillis());
                            ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
                            FragmentActivity fragmentActivity2 = startLiveAuthorizeService.LIZ;
                            if (fragmentActivity2 != null) {
                                IUserService iUserService2 = (IUserService) ServiceManager.LJIIJ(IUserService.class);
                                Intrinsics.checkNotNull(strLIZIZ2);
                                iUserService2.showVcdRelationshipGrant(fragmentActivity2, strLIZIZ2, VcdAuthorizationSource.ROOM_CREATE.getSource(), new InterfaceC808780VhJ() { // from class: X.0ndS
                                    @Override // X.InterfaceC808780VhJ
                                    public final void LIZ() {
                                        startLiveAuthorizeService.LIZ();
                                    }

                                    @Override // X.InterfaceC808780VhJ
                                    public final void onAuthorized() {
                                        startLiveAuthorizeService.LIZ();
                                    }

                                    @Override // X.InterfaceC808780VhJ
                                    public final void LIZIZ() {
                                        InterfaceC1446500ndV interfaceC1446500ndV = startLiveAuthorizeService.LIZIZ;
                                        if (interfaceC1446500ndV != null) {
                                            interfaceC1446500ndV.LIZ();
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        startLiveAuthorizeService.LIZ();
                    }
                });
                return;
            }
            return;
        }
        LIZ();
    }
}
