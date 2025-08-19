package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20912816ln implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20923716nY b;
    public final boolean c;
    public final C20908816l9 d;
    public final RevLinkDomainAnchorService e;
    public final String f;
    public final CompositeDisposable g;
    public boolean h;
    public boolean i;
    public final C20888316hq j;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.g.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        C20991716yW c20991716yWLJIIIIZZ = this.b.LJJIFFI().LJIIIIZZ(C20900316jm.LJJLIIIIJ(this).LIZJ());
        if (c20991716yWLJIIIIZZ != null && c20991716yWLJIIIIZZ.LJFF) {
            LJ(true);
        }
    }

    public final void LIZ(Map<String, String> map) {
        String str;
        String str2;
        C20903816kL c20903816kLLJIJJ = C20900316jm.LJIJJ(this);
        if (C20900316jm.LJJLIIIIJ(this).LIZ() == 0) {
            str = "anchor";
        } else if (c20903816kLLJIJJ.LJIIIIZZ() == 0) {
            str = "manual_pk";
        } else if (c20903816kLLJIJJ.LJIIIIZZ() != 1) {
            str = "";
        } else {
            str = "random_pk";
        }
        map.put("pk_time", String.valueOf(C20900316jm.LJJLIIIIJ(this).LIZ()));
        String strLLZLL = this.a.LLZLL();
        strLLZLL.toString();
        map.put("anchor_id", strLLZLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C20900316jm.LJJLIIIIJ(this).LJIIJJI());
        sb.append("");
        map.put("pk_id", StringBuilderCache.release(sb));
        map.put("connection_type", str);
        map.put("anchor_cnt", "2");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C20900316jm.LJJLIIIIJ(this).LIZLLL());
        sb2.append("");
        map.put("right_user_id", StringBuilderCache.release(sb2));
        int iLIZ = C20900316jm.LJJLIIIIJ(this).LIZ();
        String str3 = ProfileManager.VERSION;
        if (iLIZ != 0) {
            if (!C20900316jm.LJJLIIIJJI(this).LJFF()) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_oncemore", str2);
        }
        if (this.a.getRoomID() != -1) {
            map.put("room_id", String.valueOf(this.a.getRoomID()));
        }
        map.put("anchor_connect_status", "2");
        C20908816l9 c20908816l9 = this.d;
        if (c20908816l9 == null || !c20908816l9.h) {
            str3 = "0";
        }
        map.put("if_chorus", str3);
        map.put("room_status", "pk");
    }

    public final void LJ(boolean z) {
        String str;
        C20924716ni c20924716niVv;
        IRoom iRoom;
        int i;
        C20924716ni c20924716niVv2;
        C20924716ni c20924716niVv3;
        String strLIZIZ;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (!this.c) {
            Object[] objArr = new Object[1];
            InterfaceC20905916kg interfaceC20905916kgLJII = C20900316jm.LJJLIIIJJI(this).LJII();
            if (interfaceC20905916kgLJII != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null && (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) != null) {
                strLIZIZ = iBaseUser.getRealNickName();
            } else {
                strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b83, new Object[0]);
            }
            this.j.getClass();
            objArr[0] = C20888316hq.LIZ(strLIZIZ);
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f119aab, objArr), 0);
            return;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OJ0(C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            str = "2";
        } else if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        InterfaceC20971716vI interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(this);
        if (interfaceC20971716vILJJLIIIJ != null) {
            interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", str);
        }
        if (!StringsKt__StringsKt.isBlank(C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            this.b.LJIIIZ(C20900316jm.LJJLIIIIJ(this).LIZJ(), z, "doAnchorMute");
            if (C20900316jm.LJJLL(this).LJ()) {
                this.b.LIZJ(!z);
            }
        }
        this.b.LIZLLL();
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this);
        long id = 0;
        if (iPKLinkBizDataServiceLJJJLL != null && (c20924716niVv2 = iPKLinkBizDataServiceLJJJLL.Vv()) != null && c20924716niVv2.LIZ > 0) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL2 = C20900316jm.LJJJLL(this);
            if (iPKLinkBizDataServiceLJJJLL2 != null && (c20924716niVv3 = iPKLinkBizDataServiceLJJJLL2.Vv()) != null) {
                id = c20924716niVv3.LIZ;
            }
        } else {
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL3 = C20900316jm.LJJJLL(this);
            if (iPKLinkBizDataServiceLJJJLL3 != null && (c20924716niVv = iPKLinkBizDataServiceLJJJLL3.Vv()) != null && (iRoom = c20924716niVv.LIZLLL) != null) {
                id = iRoom.getId();
            }
        }
        C20926316ny c20926316nyLIZJ = this.e.LIZJ(C20900316jm.LJJLIIIIJ(this).LIZLLL(), null);
        if (c20926316nyLIZJ != null) {
            C20949916rm c20949916rm = c20926316nyLIZJ.LJI;
            if (!Intrinsics.areEqual(c20949916rm.LJI.getValue(), Boolean.valueOf(z))) {
                c20949916rm.LJI.setValue(Boolean.valueOf(z));
            }
        }
        InterfaceC20981816wv interfaceC20981816wvLLZ = this.a.LLZ();
        long roomID = this.a.getRoomID();
        String strLIZLLL = C20900316jm.LJJLIIIIJ(this).LIZLLL();
        long channelID = this.a.getChannelID();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        DisposableKt.bind(C17AR.LIZ(interfaceC20981816wvLLZ.LJJIJIIJI(1, roomID, i, channelID, id, strLIZLLL)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(172), 678), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(173), 679)), this.g);
    }

    public final void LIZLLL(boolean z, boolean z2) {
        if (!this.c || this.i == z) {
            return;
        }
        this.i = z;
        C20908816l9 c20908816l9 = this.d;
        boolean z3 = true;
        if (c20908816l9 != null && c20908816l9.i) {
            if (z && !z2 && c20908816l9 != null && c20908816l9.i) {
                AnonymousClass1768.LJJJJI.setValue(null, AnonymousClass1768.LIZ[43], Integer.valueOf(AnonymousClass1768.LJIIL() + 1));
            }
            LIZJ(z, z2, this.h, this.d.i);
            return;
        }
        if (!z2) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa67, 0);
            return;
        }
        boolean z4 = this.h;
        if (c20908816l9 == null || !c20908816l9.i) {
            z3 = false;
        }
        LIZJ(z, z2, z4, z3);
    }

    public C20912816ln(InterfaceC20900716jq context, InterfaceC20923716nY rtcManager, C20908816l9 c20908816l9, RevLinkDomainAnchorService domainService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = rtcManager;
        this.c = true;
        this.d = c20908816l9;
        this.e = domainService;
        this.f = "DoubleMuteBizComponent";
        this.g = new CompositeDisposable();
        this.j = new C20888316hq();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C20924716ni c20924716niVv;
        IRoom iRoom;
        int i;
        C20924716ni c20924716niVv2;
        C20924716ni c20924716niVv3;
        boolean z6;
        if (StringsKt__StringsKt.isBlank(C20900316jm.LJJLIIIIJ(this).LIZJ())) {
            return;
        }
        int i2 = 100;
        if (z2) {
            if (z) {
                C20991716yW c20991716yWLJIIIIZZ = this.b.LJJIFFI().LJIIIIZZ(C20900316jm.LJJLIIIIJ(this).LIZJ());
                if (c20991716yWLJIIIIZZ != null) {
                    z6 = c20991716yWLJIIIIZZ.LJFF;
                } else {
                    z6 = false;
                }
                InterfaceC20923716nY interfaceC20923716nY = this.b;
                String strLIZJ = C20900316jm.LJJLIIIIJ(this).LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                interfaceC20923716nY.LLJZIJLIL(strLIZJ, z6);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("beforeMuteRemoteState: ");
                sb.append(z6);
                C21223317um.LJ("ttlive_pk_link_chorus", StringBuilderCache.release(sb), null);
            }
            InterfaceC20923716nY interfaceC20923716nY2 = this.b;
            String strLIZJ2 = C20900316jm.LJJLIIIIJ(this).LIZJ();
            if (z) {
                z5 = false;
            } else {
                z5 = z3;
            }
            interfaceC20923716nY2.LJIIIZ(strLIZJ2, z5, "syncChorusState");
            this.b.LIZLLL();
            if (!z) {
                InterfaceC20923716nY interfaceC20923716nY3 = this.b;
                String strLIZJ3 = C20900316jm.LJJLIIIIJ(this).LIZJ();
                if (strLIZJ3 == null) {
                    strLIZJ3 = "";
                }
                interfaceC20923716nY3.LJLJI(strLIZJ3, 100, "pkChorusAutoUnMute");
            }
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL = C20900316jm.LJJJLL(this);
            long id = 0;
            if (iPKLinkBizDataServiceLJJJLL != null && (c20924716niVv2 = iPKLinkBizDataServiceLJJJLL.Vv()) != null && c20924716niVv2.LIZ > 0) {
                IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL2 = C20900316jm.LJJJLL(this);
                if (iPKLinkBizDataServiceLJJJLL2 != null && (c20924716niVv3 = iPKLinkBizDataServiceLJJJLL2.Vv()) != null) {
                    id = c20924716niVv3.LIZ;
                }
            } else {
                IPKLinkBizDataService iPKLinkBizDataServiceLJJJLL3 = C20900316jm.LJJJLL(this);
                if (iPKLinkBizDataServiceLJJJLL3 != null && (c20924716niVv = iPKLinkBizDataServiceLJJJLL3.Vv()) != null && (iRoom = c20924716niVv.LIZLLL) != null) {
                    id = iRoom.getId();
                }
            }
            InterfaceC20981816wv interfaceC20981816wvLLZ = this.a.LLZ();
            long roomID = this.a.getRoomID();
            String strLIZLLL = C20900316jm.LJJLIIIIJ(this).LIZLLL();
            long channelID = this.a.getChannelID();
            if (!z && z3) {
                i = 1;
            } else {
                i = 2;
            }
            DisposableKt.bind(C17AR.LIZ(interfaceC20981816wvLLZ.LJJIJIIJI(1, roomID, i, channelID, id, strLIZLLL)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(170), 676), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(171), 677)), this.g);
        }
        if (!z4) {
            return;
        }
        InterfaceC20923716nY interfaceC20923716nY4 = this.b;
        String strLIZJ4 = C20900316jm.LJJLIIIIJ(this).LIZJ();
        if (z) {
            i2 = 0;
        }
        interfaceC20923716nY4.LJLJI(strLIZJ4, i2, "pkChorus");
        if (z) {
            if (z2) {
                if (((Number) AnonymousClass1768.LJJIL.getValue(null, AnonymousClass1768.LIZ[37])).intValue() <= 1) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aa64, 0);
                } else {
                    C21198317qk.LIZ(R.string.__res_0x7f11aa66, 0);
                }
            } else if (AnonymousClass1768.LJIIL() <= 3) {
                C21198317qk.LIZ(R.string.__res_0x7f11aa65, 0);
            }
        }
        C20908816l9 c20908816l9 = this.d;
        if (c20908816l9 != null) {
            String strLIZLLL2 = C20900316jm.LJJLIIIIJ(this).LIZLLL();
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            c20908816l9.LIZJ(strLIZLLL2, C20900316jm.LJJLIIIIJ(this).LIZJ(), z, z2, z3, z4);
        }
    }
}
