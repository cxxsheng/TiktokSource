package X;

import Y.AObjectS72S0200000_15;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.vscore_api.multicamera.IMultiCameraView;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1767906pO implements InterfaceC1129404Nd, C07VH, Observer<KVData> {
    public long b;
    public VSCameraInfo c;
    public DataCenter d;
    public long h;
    public InterfaceC1768006pP i;
    public boolean j;
    public MutableLiveData<Boolean> a = new MutableLiveData<>(Boolean.FALSE);
    public final List<AbstractC1129704Ng> e = new ArrayList();
    public final List<InterfaceC1129904Ni> f = new ArrayList();
    public final ArrayList<VSCameraInfo> g = new ArrayList<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1129404Nd
    public final List<VSCameraInfo> LLLILZLLLI() {
        return this.g;
    }

    @Override // X.InterfaceC1129404Nd
    public final VSCameraInfo LLLLII() {
        return this.c;
    }

    @Override // X.InterfaceC1129404Nd
    public final int LLLIIIL() {
        Iterator<VSCameraInfo> it = this.g.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().cameraId != this.b) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLILZJ() {
        if (!this.j) {
            return;
        }
        this.j = false;
        Iterator<AbstractC1129704Ng> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLLIIL(C1129604Nf interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.f).add(interceptor);
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLLJI(AbstractC1129704Ng callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.e).add(callback);
    }

    public final VSCameraInfo LIZ(long j) {
        VSCameraInfo next;
        Iterator<VSCameraInfo> it = this.g.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.cameraId == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        IRoom iRoom = null;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -363428784 && key.equals("data_room")) {
            Object data = kVData.getData();
            if (data instanceof IRoom) {
                iRoom = (IRoom) data;
            }
            LLLLLLIL(iRoom);
        }
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLJ(DataCenter dataCenter) {
        int iHashCode;
        int iHashCode2;
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        DataCenter dataCenter2 = this.d;
        if (dataCenter2 != null) {
            iHashCode2 = dataCenter2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        if (iHashCode != iHashCode2) {
            return;
        }
        DataCenter dataCenter3 = this.d;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver(this);
        }
        this.a = new MutableLiveData<>(Boolean.FALSE);
        this.b = 0L;
        this.c = null;
        this.d = null;
        ((ArrayList) this.e).clear();
        ((ArrayList) this.f).clear();
        this.g.clear();
        this.h = 0L;
        this.i = null;
        this.j = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1129404Nd
    public final void LLLLLLIL(IRoom iRoom) {
        long defaultCameraId;
        MutableLiveData<Boolean> mutableLiveData;
        long j;
        EpisodeExtraInfo episodeExtraInfoLIZ;
        EpisodeExtraInfo episodeExtraInfoLIZ2;
        List<VSCameraInfo> list;
        IEpisodeExtraInfo episodeComponentData;
        this.g.clear();
        if (iRoom == null) {
            DataCenter dataCenter = this.d;
            if (dataCenter != null) {
                iRoom = C1883907Ji.LJ(dataCenter);
            } else {
                iRoom = null;
            }
        }
        long j2 = 0;
        if (iRoom != null && (episodeComponentData = iRoom.getEpisodeComponentData()) != null) {
            defaultCameraId = episodeComponentData.getDefaultCameraId();
        } else {
            defaultCameraId = 0;
        }
        this.h = defaultCameraId;
        if (iRoom != null && (episodeExtraInfoLIZ2 = C1883907Ji.LIZ(iRoom)) != null && (list = episodeExtraInfoLIZ2.cameraInfos) != null) {
            VSCameraInfo vSCameraInfoLIZ = C1883707Jg.LIZ(iRoom);
            if (vSCameraInfoLIZ != null) {
                this.g.add(vSCameraInfoLIZ);
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.g.add(it.next());
            }
        }
        long j3 = this.b;
        if (j3 != 0) {
            this.c = LIZ(j3);
        }
        if (this.c == null) {
            if (iRoom != null && (episodeExtraInfoLIZ = C1883907Ji.LIZ(iRoom)) != null) {
                j = episodeExtraInfoLIZ.defaultCameraId;
            } else {
                j = 0;
            }
            VSCameraInfo vSCameraInfoLIZ2 = LIZ(j);
            this.c = vSCameraInfoLIZ2;
            if (vSCameraInfoLIZ2 != null) {
                j2 = vSCameraInfoLIZ2.cameraId;
            }
            this.b = j2;
        }
        boolean z = true;
        if (this.g.size() <= 1) {
            z = false;
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.a;
        if ((mutableLiveData2 == null || !Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.valueOf(z))) && (mutableLiveData = this.a) != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLIL(LifecycleOwner owner, AObjectS72S0200000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        MutableLiveData<Boolean> mutableLiveData = this.a;
        if (mutableLiveData != null) {
            mutableLiveData.observe(owner, observer);
        }
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLLIL(DataCenter dataCenter, C04NV c04nv, long j) {
        LLLJ(this.d);
        this.d = dataCenter;
        this.i = c04nv;
        this.b = j;
        if (dataCenter != null) {
            dataCenter.observe("data_room", this);
        }
    }

    @Override // X.InterfaceC1129404Nd
    public final void LLLLILI(Long l, Bundle bundle, boolean z, String str, Boolean bool) {
        Long lValueOf;
        long jLongValue;
        VSCameraInfo vSCameraInfoLIZ;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        String str2;
        DataCenter dataCenter;
        C06XK c06xkProvideVSPlayerViewControlService2;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            long j = this.b;
            Iterator<VSCameraInfo> it = this.g.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().cameraId == j) {
                    if (i == -1 || i + 2 > this.g.size()) {
                        break;
                    } else {
                        lValueOf = Long.valueOf(this.g.get(i + 1).cameraId);
                    }
                } else {
                    i++;
                }
            }
            VSCameraInfo vSCameraInfo = (VSCameraInfo) CollectionsKt___CollectionsKt.firstOrNull((List) this.g);
            if (vSCameraInfo != null) {
                lValueOf = Long.valueOf(vSCameraInfo.cameraId);
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        VSCameraInfo vSCameraInfo2 = this.c;
        if ((vSCameraInfo2 != null && vSCameraInfo2.cameraId == jLongValue) || (vSCameraInfoLIZ = LIZ(jLongValue)) == null || vSCameraInfoLIZ.streamUrl == null) {
            return;
        }
        Iterator it2 = ((ArrayList) this.f).iterator();
        while (it2.hasNext()) {
            if (((InterfaceC1129904Ni) it2.next()).LIZ(vSCameraInfoLIZ)) {
                return;
            }
        }
        Iterator it3 = ((ArrayList) this.e).iterator();
        while (it3.hasNext()) {
            ((AbstractC1129704Ng) it3.next()).LIZIZ(vSCameraInfoLIZ, bundle);
        }
        VSCameraInfo vSCameraInfo3 = this.c;
        if (vSCameraInfo3 != null && C1786106sK.LIZ(vSCameraInfo3) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1786106sK.LIZ(vSCameraInfoLIZ) == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 != z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        IBaseStreamUrl iBaseStreamUrl = vSCameraInfoLIZ.streamUrl;
        if (iBaseStreamUrl != null) {
            AnonymousClass0701.LJIILL().LIZIZ(iBaseStreamUrl);
        }
        VSCameraInfo vSCameraInfo4 = this.c;
        if (vSCameraInfo4 != null && vSCameraInfo4.groupId == vSCameraInfoLIZ.groupId && 1 != 0 && vSCameraInfo4 != null && vSCameraInfo4.groupId > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Iterator it4 = ((ArrayList) this.e).iterator();
        while (it4.hasNext()) {
            ((AbstractC1129704Ng) it4.next()).LIZLLL(this.c, vSCameraInfoLIZ);
        }
        VSCameraInfo vSCameraInfo5 = this.c;
        this.c = vSCameraInfoLIZ;
        this.b = vSCameraInfoLIZ.cameraId;
        this.j = true;
        if (C1786106sK.LIZ(vSCameraInfoLIZ) == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        long j2 = vSCameraInfoLIZ.cameraId;
        if (j2 > 0 && j2 != this.h) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (C1786106sK.LIZ(vSCameraInfoLIZ) == 2) {
            z8 = true;
        } else {
            z8 = false;
        }
        InterfaceC1768006pP interfaceC1768006pP = this.i;
        if (interfaceC1768006pP != null && interfaceC1768006pP.isPortraitView()) {
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                InterfaceC1768006pP interfaceC1768006pP2 = this.i;
                if (interfaceC1768006pP2 != null) {
                    interfaceC1768006pP2.changeCameraStream(vSCameraInfoLIZ, z7);
                }
            } else {
                InterfaceC1768006pP interfaceC1768006pP3 = this.i;
                if (interfaceC1768006pP3 != null) {
                    interfaceC1768006pP3.changeCameraStreamWithAnim(vSCameraInfoLIZ, z6, z8, z7);
                }
            }
        } else if (z8) {
            InterfaceC1768006pP interfaceC1768006pP4 = this.i;
            if (interfaceC1768006pP4 != null) {
                interfaceC1768006pP4.changeCameraStream(vSCameraInfoLIZ, z7);
            }
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            InterfaceC1768006pP interfaceC1768006pP5 = this.i;
            if (interfaceC1768006pP5 != null) {
                interfaceC1768006pP5.changeCameraStream(vSCameraInfoLIZ, z7);
            }
        } else {
            InterfaceC1768006pP interfaceC1768006pP6 = this.i;
            if (interfaceC1768006pP6 != null) {
                interfaceC1768006pP6.changeCameraStreamWithAnim(vSCameraInfoLIZ, false, false, z7);
            }
        }
        InterfaceC1768006pP interfaceC1768006pP7 = this.i;
        if (interfaceC1768006pP7 != null && interfaceC1768006pP7.isPortraitView()) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            InterfaceC1768006pP interfaceC1768006pP8 = this.i;
            if (interfaceC1768006pP8 != null) {
                interfaceC1768006pP8.hideWidget(z4, z5, IMultiCameraView.Source.CameraChange);
            }
            InterfaceC1772606q9 interfaceC1772606q9LIZ = C1767306pI.LIZ();
            if (interfaceC1772606q9LIZ != null && (c06xkProvideVSPlayerViewControlService2 = interfaceC1772606q9LIZ.provideVSPlayerViewControlService(this.d)) != null) {
                c06xkProvideVSPlayerViewControlService2.setVisibilityStatus(false);
            }
            if (z4) {
                DataCenter dataCenter2 = this.d;
                if (dataCenter2 != null) {
                    str2 = (String) dataCenter2.get("live_cast_screen_connecting_pannel_change", "");
                } else {
                    str2 = null;
                }
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                if (str2 != null && str2.length() > 0 && (dataCenter = this.d) != null) {
                    dataCenter.lambda$put$1("live_cast_screen_connecting_pannel_change", "");
                }
            }
            InterfaceC1768006pP interfaceC1768006pP9 = this.i;
            if (interfaceC1768006pP9 != null) {
                InterfaceC1772606q9 interfaceC1772606q9LIZ2 = C1767306pI.LIZ();
                if (interfaceC1772606q9LIZ2 != null && (c06xkProvideVSPlayerViewControlService = interfaceC1772606q9LIZ2.provideVSPlayerViewControlService(this.d)) != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null) {
                    c06ybProvideContext.b = false;
                }
                interfaceC1768006pP9.reloadWidget(z4, z5, IMultiCameraView.Source.CameraChange);
            }
        } else if (!z3) {
            InterfaceC1768006pP interfaceC1768006pP10 = this.i;
            if (interfaceC1768006pP10 != null) {
                interfaceC1768006pP10.hideWidget(z4, z5, IMultiCameraView.Source.CameraChange);
            }
            InterfaceC1768006pP interfaceC1768006pP11 = this.i;
            if (interfaceC1768006pP11 != null) {
                interfaceC1768006pP11.reloadWidget(z4, z5, IMultiCameraView.Source.CameraChange);
            }
        } else {
            InterfaceC1768006pP interfaceC1768006pP12 = this.i;
            if (interfaceC1768006pP12 != null) {
                interfaceC1768006pP12.U6();
            }
            DataCenter dataCenter3 = this.d;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("live_cast_screen_connecting_pannel_change", "");
            }
        }
        Iterator it5 = ((ArrayList) this.e).iterator();
        while (it5.hasNext()) {
            ((AbstractC1129704Ng) it5.next()).LIZ(vSCameraInfo5, vSCameraInfoLIZ, bundle, z, str);
        }
    }
}
