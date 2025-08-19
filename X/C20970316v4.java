package X;

import Y.AObjectS180S0100000_43;
import Y.AObjectS521S0100000_43;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20970316v4 implements InterfaceC20873516fS {
    public final InterfaceC20901816k1 a;
    public final boolean b;
    public final IRoom c;
    public final InterfaceC20912116lg d;
    public final InterfaceC20951616s3 e;
    public final InterfaceC20896516jA f;
    public final CompositeDisposable g;
    public final InterfaceC1641590siA h;
    public C20970416v5 i;
    public final AObjectS180S0100000_43 j;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.16v5, X.16v6, java.lang.Object] */
    public final void LIZJ(long j) {
        MutableLiveData<Long> mutableLiveDataBJ;
        if (j <= 0) {
            return;
        }
        InterfaceC20912116lg interfaceC20912116lg = this.d;
        if (interfaceC20912116lg != null && (mutableLiveDataBJ = interfaceC20912116lg.BJ()) != null) {
            mutableLiveDataBJ.setValue(Long.valueOf(j));
        }
        C20970416v5 c20970416v5 = this.i;
        if (c20970416v5 != null) {
            c20970416v5.LIZ();
        }
        final long j2 = j * 1000;
        ?? r2 = new AbstractC20970516v6(j2) { // from class: X.16v5
            @Override // X.AbstractC20970516v6
            public final void LIZJ() {
            }

            @Override // X.AbstractC20970516v6
            public final void LIZLLL(long j3) {
                MutableLiveData<Long> mutableLiveDataBJ2;
                long j4 = j3 / 1000;
                InterfaceC20912116lg interfaceC20912116lg2 = this.LIZLLL.d;
                if (interfaceC20912116lg2 != null && (mutableLiveDataBJ2 = interfaceC20912116lg2.BJ()) != null) {
                    mutableLiveDataBJ2.setValue(Long.valueOf(j4));
                }
            }
        };
        this.i = r2;
        synchronized (r2) {
            r2.LIZJ = false;
            if (j2 <= 0) {
                return;
            }
            Intrinsics.checkNotNullParameter(C20968716uo.LIZ, "<this>");
            r2.LIZIZ = SystemClock.elapsedRealtime() + j2;
            C21120817eF.LIZ(0L, false, true, new AObjectS521S0100000_43(r2, 95), 3);
        }
    }

    public final void LIZ(IAudioPunishInfo iAudioPunishInfo) {
        String strLIZ;
        NextLiveData<Boolean> nextLiveDataMf0;
        NextLiveData<Boolean> nextLiveDataYK0;
        InterfaceC20971716vI interfaceC20971716vILJJLIIIJ;
        InterfaceC20912116lg interfaceC20912116lg;
        List<String> listQ30;
        InterfaceC20951616s3 interfaceC20951616s3;
        InterfaceC20912116lg interfaceC20912116lg2;
        List<String> listQ302;
        InterfaceC20912116lg interfaceC20912116lg3;
        List<String> listQ303;
        List<String> list;
        List<String> listQ304;
        InterfaceC20912116lg interfaceC20912116lg4;
        List<String> listQ305;
        boolean zBooleanValue;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
        LiveData<Boolean> liveDataTe0;
        Boolean value;
        InterfaceC20912116lg interfaceC20912116lg5;
        MutableLiveData<IAudioPunishInfo> mutableLiveDataOa1;
        IBaseUser owner;
        String userId = iAudioPunishInfo.getUserId();
        IRoom iRoom = this.c;
        String linkMicIdStr = null;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner);
        } else {
            strLIZ = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(String.valueOf(userId), String.valueOf(strLIZ));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePunish isSelfPunish = ");
        sb.append(zAreEqual);
        sb.append(", punishUserId = ");
        sb.append(userId);
        sb.append(", sec = ");
        sb.append(iAudioPunishInfo.getRemainSeconds());
        C21223317um.LIZLLL("audio_punish", StringBuilderCache.release(sb));
        if (zAreEqual && (interfaceC20912116lg5 = this.d) != null && (mutableLiveDataOa1 = interfaceC20912116lg5.Oa1()) != null) {
            mutableLiveDataOa1.postValue(iAudioPunishInfo);
        }
        boolean z = this.b;
        String str = ProfileManager.VERSION;
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handlePunishForAnchor isSelfPunish = ");
            sb2.append(zAreEqual);
            sb2.append(", remainSeconds = ");
            sb2.append(iAudioPunishInfo.getRemainSeconds());
            sb2.append(", ");
            C21223317um.LIZLLL("audio_punish", StringBuilderCache.release(sb2));
            if (zAreEqual) {
                if (iAudioPunishInfo.getRemainSeconds() > 0) {
                    String schemaUrl = iAudioPunishInfo.getSchemaUrl();
                    if (schemaUrl != null && schemaUrl.length() > 0) {
                        C17MR.LIZ(schemaUrl);
                    }
                    LIZJ(iAudioPunishInfo.getRemainSeconds());
                    InterfaceC20923716nY interfaceC20923716nYLJIIJJI = C20900316jm.LJIIJJI(this);
                    if (interfaceC20923716nYLJIIJJI != null) {
                        interfaceC20923716nYLJIIJJI.LJLJLJ(true, "start punish");
                    }
                } else {
                    C21198317qk.LIZIZ(iAudioPunishInfo.getContent(), 0);
                    C20970416v5 c20970416v5 = this.i;
                    if (c20970416v5 != null) {
                        c20970416v5.LIZ();
                    }
                    InterfaceC20923716nY interfaceC20923716nYLJIIJJI2 = C20900316jm.LJIIJJI(this);
                    if (interfaceC20923716nYLJIIJJI2 != null) {
                        interfaceC20923716nYLJIIJJI2.LJLJLJ(false, "end punish");
                    }
                }
            } else {
                InterfaceC20901816k1 interfaceC20901816k1 = this.a;
                if (interfaceC20901816k1 != null && (interfaceC20932116ouLJLLLLLL = interfaceC20901816k1.LJLLLLLL()) != null && (liveDataTe0 = interfaceC20932116ouLJLLLLLL.Te0()) != null && (value = liveDataTe0.getValue()) != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (iAudioPunishInfo.getRemainSeconds() > 0 && !zBooleanValue) {
                    C21198317qk.LIZIZ(iAudioPunishInfo.getContent(), 0);
                }
                if (iAudioPunishInfo.getRemainSeconds() <= 0) {
                    InterfaceC20971716vI interfaceC20971716vILJJLIIIJ2 = C20900316jm.LJJLIIIJ(this);
                    if (interfaceC20971716vILJJLIIIJ2 != null) {
                        if (!zBooleanValue) {
                            str = "0";
                        }
                        interfaceC20971716vILJJLIIIJ2.LIZ("double_mute_status", str);
                    }
                } else {
                    InterfaceC20971716vI interfaceC20971716vILJJLIIIJ3 = C20900316jm.LJJLIIIJ(this);
                    if (interfaceC20971716vILJJLIIIJ3 != null) {
                        interfaceC20971716vILJJLIIIJ3.LIZ("double_mute_status", "2");
                    }
                }
            }
        } else if (iAudioPunishInfo.getRemainSeconds() > 0) {
            C21198317qk.LIZIZ(iAudioPunishInfo.getContent(), 0);
            if (!zAreEqual && (interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(this)) != null) {
                interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", "2");
            }
        } else {
            InterfaceC20896516jA interfaceC20896516jA = this.f;
            if (interfaceC20896516jA != null && (nextLiveDataMf0 = interfaceC20896516jA.mf0()) != null && Intrinsics.areEqual(nextLiveDataMf0.getValue(), Boolean.TRUE)) {
                InterfaceC20896516jA interfaceC20896516jA2 = this.f;
                if (interfaceC20896516jA2 == null || (nextLiveDataYK0 = interfaceC20896516jA2.YK0()) == null || !Intrinsics.areEqual(nextLiveDataYK0.getValue(), Boolean.TRUE)) {
                    str = "0";
                }
                InterfaceC20971716vI interfaceC20971716vILJJLIIIJ4 = C20900316jm.LJJLIIIJ(this);
                if (interfaceC20971716vILJJLIIIJ4 != null) {
                    interfaceC20971716vILJJLIIIJ4.LIZ("double_mute_status", str);
                }
            }
        }
        InterfaceC20941316qO interfaceC20941316qOI0 = this.a.I0();
        if (interfaceC20941316qOI0 != null) {
            String userId2 = iAudioPunishInfo.getUserId();
            if (userId2 == null) {
                userId2 = null;
            }
            IAnchorLinkUser guestInfo = interfaceC20941316qOI0.getGuestInfo(userId2, null);
            if (guestInfo != null) {
                linkMicIdStr = guestInfo.getLinkMicIdStr();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handlePunishUsersLinkmicId punishUserLinkmicId = ");
        sb3.append(linkMicIdStr);
        C21223317um.LIZLLL("audio_punish", StringBuilderCache.release(sb3));
        if (iAudioPunishInfo.getRemainSeconds() > 0) {
            List<String> punishedLinkmicIdStrList = iAudioPunishInfo.getPunishedLinkmicIdStrList();
            if (punishedLinkmicIdStrList != null && (list = CollectionsKt___CollectionsKt.toList(punishedLinkmicIdStrList)) != null) {
                for (String str2 : list) {
                    InterfaceC20912116lg interfaceC20912116lg6 = this.d;
                    if (interfaceC20912116lg6 != null && (listQ304 = interfaceC20912116lg6.q30()) != null && !listQ304.contains(str2) && str2.length() > 0 && (interfaceC20912116lg4 = this.d) != null && (listQ305 = interfaceC20912116lg4.q30()) != null) {
                        listQ305.add(str2);
                    }
                }
            }
            if (linkMicIdStr != null && (interfaceC20912116lg2 = this.d) != null && (listQ302 = interfaceC20912116lg2.q30()) != null && !listQ302.contains(linkMicIdStr) && linkMicIdStr.length() > 0 && (interfaceC20912116lg3 = this.d) != null && (listQ303 = interfaceC20912116lg3.q30()) != null) {
                listQ303.add(linkMicIdStr);
            }
        } else if (linkMicIdStr != null && (interfaceC20912116lg = this.d) != null && (listQ30 = interfaceC20912116lg.q30()) != null) {
            listQ30.remove(linkMicIdStr);
        }
        if (this.b && !zAreEqual && (interfaceC20951616s3 = this.e) != null) {
            interfaceC20951616s3.LIZ();
        }
        InterfaceC20923716nY interfaceC20923716nYLJIIJJI3 = C20900316jm.LJIIJJI(this);
        if (interfaceC20923716nYLJIIJJI3 != null) {
            interfaceC20923716nYLJIIJJI3.LIZLLL();
        }
    }

    public C20970316v4(InterfaceC20901616jz linkInstanceService, boolean z, IRoom iRoom, PkBaseDataContext pkBaseDataContext, InterfaceC20951616s3 interfaceC20951616s3, InterfaceC20896516jA interfaceC20896516jA) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = linkInstanceService;
        this.b = z;
        this.c = iRoom;
        this.d = pkBaseDataContext;
        this.e = interfaceC20951616s3;
        this.f = interfaceC20896516jA;
        this.g = new CompositeDisposable();
        InterfaceC15980067j.LJJLIL.getClass();
        this.h = (InterfaceC1641590siA) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641590siA.class);
        this.j = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 97);
    }
}
