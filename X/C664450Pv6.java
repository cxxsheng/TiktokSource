package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.avframework.mixer.VideoMixer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664450Pv6 {
    public static final /* synthetic */ int LJI = 0;
    public final C0CHZ LIZ;
    public LinkWindowLayoutConfig LIZIZ;
    public final C0C8C LIZJ;
    public List<C666830Pyw> LIZLLL;
    public C0CHK LJ;
    public C0CHL LJFF;

    public final boolean LJFF(String str) {
        C0CI3 c0ci3;
        C0CI6 c0ci6LIZ = LIZ(str);
        if (c0ci6LIZ != null && (c0ci3 = c0ci6LIZ.LIZIZ) != null && !c0ci3.LIZJ && LJI(str)) {
            return true;
        }
        return false;
    }

    public final Pair<Double, Double> LJ(C666830Pyw c666830Pyw) {
        if (this.LIZIZ.LIZLLL() != null && c666830Pyw != null) {
            return new Pair<>(Double.valueOf(c666830Pyw.LIZJ() / r2.LJFF()), Double.valueOf(c666830Pyw.LIZIZ() / r2.LIZLLL()));
        }
        return new Pair<>(Double.valueOf(0.0d), Double.valueOf(0.0d));
    }

    public static List LIZIZ(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        ArrayList arrayList;
        List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfig.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                arrayList.add(((C666830Pyw) it.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        if ((linkWindowLayoutConfig.LJIJJ() == 7 || linkWindowLayoutConfig.LJIJJ() == 110 || linkWindowLayoutConfig.LJIJJ() == 109 || linkWindowLayoutConfig.LJIJJ() == 111) && arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C666830Pyw c666830Pyw = (C666830Pyw) it2.next();
                if (c666830Pyw.getPosition() > 0) {
                    c666830Pyw.LJIIJ(c666830Pyw.LJ() - 41);
                }
            }
        }
        return arrayList;
    }

    public final C641740OzZ LIZJ(C666830Pyw c666830Pyw) {
        C668650Q4m c668650Q4mLJ = this.LIZIZ.LJ();
        C668670Q4o c668670Q4oLIZLLL = this.LIZIZ.LIZLLL();
        if (c666830Pyw != null && c668650Q4mLJ != null && c668670Q4oLIZLLL != null) {
            C641740OzZ c641740OzZ = new C641740OzZ();
            Pair<Double, Double> pairLJ = LJ(c666830Pyw);
            Pair<Double, Double> pairLIZLLL = LIZLLL(c666830Pyw);
            double dDoubleValue = pairLJ.getFirst().doubleValue();
            double dDoubleValue2 = pairLJ.getSecond().doubleValue();
            c641740OzZ.LJFF = dDoubleValue;
            c641740OzZ.LJI = dDoubleValue2;
            double dDoubleValue3 = pairLIZLLL.getFirst().doubleValue();
            double dDoubleValue4 = pairLIZLLL.getSecond().doubleValue();
            c641740OzZ.LIZLLL = dDoubleValue3;
            c641740OzZ.LJ = dDoubleValue4;
            c641740OzZ.LJIIL = -1;
            return c641740OzZ;
        }
        return null;
    }

    public final Pair<Double, Double> LIZLLL(C666830Pyw c666830Pyw) {
        C668650Q4m c668650Q4mLJ = this.LIZIZ.LJ();
        C668670Q4o c668670Q4oLIZLLL = this.LIZIZ.LIZLLL();
        if (c666830Pyw != null && c668650Q4mLJ != null && c668670Q4oLIZLLL != null) {
            return new Pair<>(Double.valueOf(c666830Pyw.LIZLLL() / c668670Q4oLIZLLL.LJFF()), Double.valueOf((c666830Pyw.LJ() + c668650Q4mLJ.LJ()) / c668670Q4oLIZLLL.LIZLLL()));
        }
        return new Pair<>(Double.valueOf(0.0d), Double.valueOf(0.0d));
    }

    public final boolean LJI(String str) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Integer numValueOf;
        if (!C0Q6Z.LIZJ().supportMixStreamOpt() && !((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode() && !((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsAudienceSingEnable()) {
            return true;
        }
        C0CI6 c0ci6LIZ = LIZ(str);
        if (c0ci6LIZ != null && (iLinkPlayerInfoBridge = c0ci6LIZ.LIZ) != null && (numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType())) != null) {
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C0CI6 LIZ(String str) {
        C0CI6 c0ci6;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        List<C0CI6> value;
        BehaviorSubject<List<C0CI6>> behaviorSubject2;
        List<C0CI6> value2;
        Object next;
        List<C0CI6> value3 = this.LIZ.LJI.getValue();
        Object obj = null;
        if (value3 != null) {
            Iterator<T> it = value3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0CI6) next).LIZ.getInteractId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c0ci6 = (C0CI6) next;
            if (c0ci6 != null) {
                return c0ci6;
            }
        } else {
            c0ci6 = null;
        }
        if (C311630C3i.LJ(this.LIZIZ.LJIJJ())) {
            C0CHK c0chk = this.LJ;
            if (c0chk == null || (behaviorSubject2 = c0chk.LJI) == null || (value2 = behaviorSubject2.getValue()) == null) {
                return null;
            }
            Iterator<T> it2 = value2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C0CI6) next2).LIZ.getInteractId(), str)) {
                    obj = next2;
                    break;
                }
            }
            return (C0CI6) obj;
        }
        if (C651750Pac.LIZJ()) {
            C0CHL c0chl = this.LJFF;
            if (c0chl == null || (behaviorSubject = c0chl.LJI) == null || (value = behaviorSubject.getValue()) == null) {
                return null;
            }
            Iterator<T> it3 = value.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (Intrinsics.areEqual(((C0CI6) next3).LIZ.getInteractId(), str)) {
                    obj = next3;
                    break;
                }
            }
            return (C0CI6) obj;
        }
        return c0ci6;
    }

    public C664450Pv6(C0CHZ dataMergeCenter, LinkWindowLayoutConfig layoutConfig, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LIZ = dataMergeCenter;
        this.LIZIZ = layoutConfig;
        this.LIZJ = c0c8c;
        this.LIZLLL = LIZIZ(layoutConfig);
    }

    public final void LJII(List<C641740OzZ> list, Map<String, Integer> map, InterfaceC664470Pv8 interfaceC664470Pv8) {
        C666830Pyw c666830Pyw;
        InterfaceC664460Pv7 interfaceC664460Pv7;
        String strLIZ;
        String strLIZLLL;
        InterfaceC664460Pv7 interfaceC664460Pv72;
        Object next;
        String strLIZ2;
        String strLIZLLL2;
        Number numberValueOf;
        Number numberValueOf2;
        Number numberValueOf3;
        Number numberValueOf4;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZJ;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZJ2;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZJ3;
        VideoMixer.VideoMixerDescription videoMixerDescriptionLIZJ4;
        Object next2;
        boolean z;
        IRoomLinkerContentBridge iRoomLinkerContentBridge;
        boolean zLJFF;
        C666830Pyw c666830Pyw2;
        String idString;
        int size;
        double dDoubleValue;
        double dDoubleValue2;
        int i;
        String ownerUserIdString;
        IRoom value;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        Object next3;
        for (C641740OzZ c641740OzZ : list) {
            if (C309430Bxq.LJIIL() && Intrinsics.areEqual(c641740OzZ.LIZIZ, C0C58.LJIIL().LJFF)) {
                String str = c641740OzZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "getInteractId(...)");
                zLJFF = LJI(str);
            } else {
                String str2 = c641740OzZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "getInteractId(...)");
                zLJFF = LJFF(str2);
            }
            int iLIZ = interfaceC664470Pv8.LIZ(c641740OzZ.LIZIZ);
            c641740OzZ.LJIIJJI = !zLJFF;
            if (iLIZ >= 0) {
                map.put(c641740OzZ.LIZIZ, Integer.valueOf(iLIZ));
                List<C666830Pyw> listLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
                if (listLJIIIIZZ != null) {
                    Iterator<T> it = listLJIIIIZZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = it.next();
                            if (((C666830Pyw) next3).getPosition() == iLIZ) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    c666830Pyw2 = (C666830Pyw) next3;
                } else {
                    c666830Pyw2 = null;
                }
                String str3 = c641740OzZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str3, "getInteractId(...)");
                C0CI6 c0ci6LIZ = LIZ(str3);
                if (c0ci6LIZ == null || (iLinkPlayerInfoBridge = c0ci6LIZ.LIZ) == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                if (c666830Pyw2 != null) {
                    Pair<Double, Double> pairLJ = LJ(c666830Pyw2);
                    Pair<Double, Double> pairLIZLLL = LIZLLL(c666830Pyw2);
                    double dDoubleValue3 = pairLJ.getFirst().doubleValue();
                    double dDoubleValue4 = pairLJ.getSecond().doubleValue();
                    c641740OzZ.LJFF = dDoubleValue3;
                    c641740OzZ.LJI = dDoubleValue4;
                    if (zLJFF) {
                        dDoubleValue = pairLIZLLL.getFirst().doubleValue();
                        dDoubleValue2 = pairLIZLLL.getSecond().doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                        dDoubleValue2 = 1.0d;
                    }
                    c641740OzZ.LIZLLL = dDoubleValue;
                    c641740OzZ.LJ = dDoubleValue2;
                    if (zLJFF) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c641740OzZ.LIZ = i;
                    c641740OzZ.LIZJ = idString;
                    c641740OzZ.LJIIIZ = true;
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value = room.getValue()) != null) {
                        ownerUserIdString = value.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    if (Intrinsics.areEqual(ownerUserIdString, idString)) {
                        C0POF.LIZ(c641740OzZ);
                    }
                }
                List<C0CI6> value2 = this.LIZ.LJI.getValue();
                if (value2 != null) {
                    size = value2.size();
                } else {
                    size = 0;
                }
                C0PP1.LJFF(c641740OzZ, size, this.LIZIZ.LJIILJJIL(), iLIZ);
            } else {
                c641740OzZ.LJFF = 0.1d;
                c641740OzZ.LJI = 0.1d;
                c641740OzZ.LIZLLL = 1.0d;
                c641740OzZ.LJ = 1.0d;
                c641740OzZ.LJIIIZ = false;
            }
        }
        for (C641740OzZ region : list) {
            C651630PaQ.f.getClass();
            Intrinsics.checkNotNullParameter(region, "region");
            C0C58 c0c58LJIIL = C0C58.LJIIL();
            String str4 = region.LIZIZ;
            c0c58LJIIL.getClass();
            Map.Entry entryLIZ = C309440Bxr.LIZ(str4, c0c58LJIIL.LJIILJJIL);
            if (entryLIZ != null && (iRoomLinkerContentBridge = (IRoomLinkerContentBridge) entryLIZ.getValue()) != null && iRoomLinkerContentBridge.getRoomLinkSilenceStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            region.LJIIJ = z;
        }
        int iLIZ2 = C651750Pac.LIZ(this.LIZIZ.LJIJJ());
        List<C666830Pyw> listLJIIIIZZ2 = this.LIZIZ.LJIIIIZZ();
        if (listLJIIIIZZ2 != null) {
            Iterator<T> it2 = listLJIIIIZZ2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((C666830Pyw) next2).getPosition() == iLIZ2) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            c666830Pyw = (C666830Pyw) next2;
        } else {
            c666830Pyw = null;
        }
        Pair<Double, Double> pairLJ2 = LJ(c666830Pyw);
        Pair<Double, Double> pairLIZLLL2 = LIZLLL(c666830Pyw);
        C641740OzZ c641740OzZ2 = new C641740OzZ();
        c641740OzZ2.LIZ = 1;
        double dDoubleValue5 = pairLJ2.getFirst().doubleValue();
        double dDoubleValue6 = pairLJ2.getSecond().doubleValue();
        c641740OzZ2.LJFF = dDoubleValue5;
        c641740OzZ2.LJI = dDoubleValue6;
        double dDoubleValue7 = pairLIZLLL2.getFirst().doubleValue();
        double dDoubleValue8 = pairLIZLLL2.getSecond().doubleValue();
        c641740OzZ2.LIZLLL = dDoubleValue7;
        c641740OzZ2.LJ = dDoubleValue8;
        c641740OzZ2.LJIIIZ = false;
        c641740OzZ2.LJIIL = 0;
        C315230CHe c315230CHe = C0C3A.LIZ;
        if (C0C3A.LJFF(Integer.valueOf(this.LIZIZ.LJIILIIL()), Integer.valueOf(this.LIZIZ.LJIJJ()))) {
            Intrinsics.checkNotNull(c641740OzZ2);
            if (C309430Bxq.LJIIL() && (interfaceC664460Pv72 = C314380CDx.LIZ) != null && interfaceC664460Pv72.LIZIZ()) {
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    ((C641740OzZ) it3.next()).LJIIL = 2;
                }
                Iterator<T> it4 = list.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((C641740OzZ) next).LIZIZ, C0C58.LJIIL().LJFF)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C641740OzZ c641740OzZ3 = (C641740OzZ) next;
                if (c641740OzZ3 != null && !c641740OzZ3.LJIIJJI) {
                    InterfaceC664460Pv7 interfaceC664460Pv73 = C314380CDx.LIZ;
                    if (interfaceC664460Pv73 != null && (videoMixerDescriptionLIZJ4 = interfaceC664460Pv73.LIZJ()) != null) {
                        numberValueOf = Float.valueOf(videoMixerDescriptionLIZJ4.left);
                    } else {
                        numberValueOf = Double.valueOf(0.0d);
                    }
                    double dDoubleValue9 = numberValueOf.doubleValue();
                    InterfaceC664460Pv7 interfaceC664460Pv74 = C314380CDx.LIZ;
                    if (interfaceC664460Pv74 != null && (videoMixerDescriptionLIZJ3 = interfaceC664460Pv74.LIZJ()) != null) {
                        numberValueOf2 = Float.valueOf(videoMixerDescriptionLIZJ3.top);
                    } else {
                        numberValueOf2 = Double.valueOf(0.0d);
                    }
                    double dDoubleValue10 = numberValueOf2.doubleValue();
                    InterfaceC664460Pv7 interfaceC664460Pv75 = C314380CDx.LIZ;
                    if (interfaceC664460Pv75 != null && (videoMixerDescriptionLIZJ2 = interfaceC664460Pv75.LIZJ()) != null) {
                        numberValueOf3 = Float.valueOf(videoMixerDescriptionLIZJ2.right);
                    } else {
                        numberValueOf3 = Double.valueOf(0.0d);
                    }
                    double dDoubleValue11 = numberValueOf3.doubleValue();
                    InterfaceC664460Pv7 interfaceC664460Pv76 = C314380CDx.LIZ;
                    if (interfaceC664460Pv76 != null && (videoMixerDescriptionLIZJ = interfaceC664460Pv76.LIZJ()) != null) {
                        numberValueOf4 = Float.valueOf(videoMixerDescriptionLIZJ.bottom);
                    } else {
                        numberValueOf4 = Double.valueOf(0.0d);
                    }
                    double dDoubleValue12 = numberValueOf4.doubleValue();
                    c641740OzZ3.LIZLLL = dDoubleValue9;
                    c641740OzZ3.LJ = dDoubleValue10;
                    c641740OzZ3.LJFF = dDoubleValue11 - dDoubleValue9;
                    c641740OzZ3.LJI = dDoubleValue12 - dDoubleValue10;
                    c641740OzZ3.LJIIL = 1;
                }
                InterfaceC664460Pv7 interfaceC664460Pv77 = C314380CDx.LIZ;
                if (interfaceC664460Pv77 != null) {
                    strLIZ2 = interfaceC664460Pv77.LIZ();
                } else {
                    strLIZ2 = null;
                }
                c641740OzZ2.LJIJI = strLIZ2;
                InterfaceC664460Pv7 interfaceC664460Pv78 = C314380CDx.LIZ;
                if (interfaceC664460Pv78 != null) {
                    strLIZLLL2 = interfaceC664460Pv78.LIZLLL();
                } else {
                    strLIZLLL2 = null;
                }
                c641740OzZ2.LIZIZ = strLIZLLL2;
                c641740OzZ2.LJIIL = 0;
                list.add(0, c641740OzZ2);
                return;
            }
            return;
        }
        if (C0C3A.LJI(Integer.valueOf(this.LIZIZ.LJIILIIL()), Integer.valueOf(this.LIZIZ.LJIJJ()))) {
            Intrinsics.checkNotNull(c641740OzZ2);
            if (C309430Bxq.LJIIL() && (interfaceC664460Pv7 = C314380CDx.LIZ) != null && interfaceC664460Pv7.LIZIZ()) {
                InterfaceC664460Pv7 interfaceC664460Pv79 = C314380CDx.LIZ;
                if (interfaceC664460Pv79 != null) {
                    strLIZ = interfaceC664460Pv79.LIZ();
                } else {
                    strLIZ = null;
                }
                c641740OzZ2.LJIJI = strLIZ;
                InterfaceC664460Pv7 interfaceC664460Pv710 = C314380CDx.LIZ;
                if (interfaceC664460Pv710 != null) {
                    strLIZLLL = interfaceC664460Pv710.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                c641740OzZ2.LIZIZ = strLIZLLL;
                list.add(0, c641740OzZ2);
            }
        }
    }

    public final void LJIIIIZZ(List<C641740OzZ> list, Map<String, Integer> map, Map<String, ? extends Object> map2, InterfaceC664470Pv8 interfaceC664470Pv8) {
        boolean zAreEqual;
        C666830Pyw c666830Pyw;
        String idString;
        int size;
        double dDoubleValue;
        double dDoubleValue2;
        int i;
        String ownerUserIdString;
        IRoom value;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        C666830Pyw next;
        for (C641740OzZ c641740OzZ : list) {
            String str = c641740OzZ.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getInteractId(...)");
            boolean zLJFF = LJFF(str);
            int iLIZ = interfaceC664470Pv8.LIZ(c641740OzZ.LIZIZ);
            c641740OzZ.LJIIJJI = !zLJFF;
            if (C311630C3i.LIZIZ(interfaceC664470Pv8.LIZ(c641740OzZ.LIZIZ), this.LIZIZ.LJIJJ())) {
                c641740OzZ.LJJIFFI = true;
            }
            if (iLIZ >= 0) {
                map.put(c641740OzZ.LIZIZ, Integer.valueOf(iLIZ));
                List<C666830Pyw> list2 = this.LIZLLL;
                if (list2 != null) {
                    Iterator<C666830Pyw> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.getPosition() == iLIZ) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c666830Pyw = next;
                } else {
                    c666830Pyw = null;
                }
                String str2 = c641740OzZ.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "getInteractId(...)");
                C0CI6 c0ci6LIZ = LIZ(str2);
                if (c0ci6LIZ == null || (iLinkPlayerInfoBridge = c0ci6LIZ.LIZ) == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                if (c666830Pyw != null) {
                    Pair<Double, Double> pairLJ = LJ(c666830Pyw);
                    Pair<Double, Double> pairLIZLLL = LIZLLL(c666830Pyw);
                    double dDoubleValue3 = pairLJ.getFirst().doubleValue();
                    double dDoubleValue4 = pairLJ.getSecond().doubleValue();
                    c641740OzZ.LJFF = dDoubleValue3;
                    c641740OzZ.LJI = dDoubleValue4;
                    if (zLJFF) {
                        dDoubleValue = pairLIZLLL.getFirst().doubleValue();
                        dDoubleValue2 = pairLIZLLL.getSecond().doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                        dDoubleValue2 = 1.0d;
                    }
                    c641740OzZ.LIZLLL = dDoubleValue;
                    c641740OzZ.LJ = dDoubleValue2;
                    if (zLJFF) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c641740OzZ.LIZ = i;
                    c641740OzZ.LIZJ = idString;
                    c641740OzZ.LJIIIZ = true;
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value = room.getValue()) != null) {
                        ownerUserIdString = value.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    if (Intrinsics.areEqual(ownerUserIdString, idString)) {
                        C0POF.LIZ(c641740OzZ);
                    }
                }
                List<C0CI6> value2 = this.LIZ.LJI.getValue();
                if (value2 != null) {
                    size = value2.size();
                } else {
                    size = 0;
                }
                C0PP1.LJFF(c641740OzZ, size, this.LIZIZ.LJIILJJIL(), iLIZ);
            } else {
                c641740OzZ.LJFF = 0.1d;
                c641740OzZ.LJI = 0.1d;
                c641740OzZ.LIZLLL = 1.0d;
                c641740OzZ.LJ = 1.0d;
                c641740OzZ.LJIIIZ = false;
            }
            if (map2 != null) {
                zAreEqual = Intrinsics.areEqual(map2.get("mcu_client_mix"), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            LinkRoomFightContext.i.getClass();
            C308710Bwg.LIZJ(c641740OzZ, zAreEqual);
        }
    }
}
