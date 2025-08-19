package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1639270seQ;
import X.C1641900sif;
import X.C1642720sjz;
import X.C1649330sue;
import X.C17G4;
import X.C17PT;
import X.C658270Pl8;
import X.C918490Zts;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC21225817vB;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.RefreshPropList;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class PropListService implements InterfaceC21225817vB, C07VH {
    public final GiftScope a;
    public final List<IProp> b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExpirePropShowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExpirePropShowType[] $VALUES;
        public static final ExpirePropShowType RED_DOT;
        public static final ExpirePropShowType TOAST;

        public static EnumEntries<ExpirePropShowType> getEntries() {
            return $ENTRIES;
        }

        public static ExpirePropShowType[] values() {
            return (ExpirePropShowType[]) $VALUES.clone();
        }

        static {
            ExpirePropShowType expirePropShowType = new ExpirePropShowType("TOAST", 0);
            TOAST = expirePropShowType;
            ExpirePropShowType expirePropShowType2 = new ExpirePropShowType("RED_DOT", 1);
            RED_DOT = expirePropShowType2;
            ExpirePropShowType[] expirePropShowTypeArr = {expirePropShowType, expirePropShowType2};
            $VALUES = expirePropShowTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(expirePropShowTypeArr);
        }

        public static ExpirePropShowType valueOf(String str) {
            return (ExpirePropShowType) Enum.valueOf(ExpirePropShowType.class, str);
        }

        public ExpirePropShowType(String str, int i) {
        }
    }

    public final boolean LJFF() {
        HashSet<Long> hashSetLJIJJLI = C1649330sue.LJIJJLI();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            IProp iProp = (IProp) it.next();
            if (iProp.getReddotTip() && !hashSetLJIJJLI.contains(Long.valueOf(iProp.getId()))) {
                return true;
            }
        }
        return C1649330sue.LJJ();
    }

    public final void LIZIZ() {
        HashSet<Long> hashSetLJIJJLI = C1649330sue.LJIJJLI();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            IProp iProp = (IProp) it.next();
            if (iProp.getReddotTip() && !hashSetLJIJJLI.contains(Long.valueOf(iProp.getId()))) {
                hashSetLJIJJLI.add(Long.valueOf(iProp.getId()));
            }
        }
        Intrinsics.checkNotNullParameter(hashSetLJIJJLI, "<set-?>");
        Preference preference = C1649330sue.LJJJJJL;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        preference.setValue(null, kPropertyArr[46], hashSetLJIJJLI);
        C1649330sue.LJJIIZI(false);
        String secUid = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getSecUid();
        HashMap<String, String> mapLJIJ = C1649330sue.LJIJ();
        mapLJIJ.put(secUid, String.valueOf(System.currentTimeMillis()));
        C1649330sue.LJJLIIIJLLLLLLLZ.setValue(null, kPropertyArr[65], mapLJIJ);
    }

    public PropListService(GiftScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = new ArrayList();
        this.c = new CompositeDisposable();
    }

    public final IProp LIZJ(Long l) {
        if (l == null) {
            return null;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            IProp iProp = (IProp) it.next();
            if (iProp.getId() == l.longValue()) {
                return iProp;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(List<? extends IProp> propList) {
        C17G4 roomContext;
        IRoom value;
        String anchorId;
        Intrinsics.checkNotNullParameter(propList, "propList");
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(propList);
        HashMap map = (HashMap) C1649330sue.LJLLJ.getValue(null, C1649330sue.LIZ[90]);
        map.clear();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            String strValueOf = String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser()));
            InterfaceC1162204Zt<IRoom> room = roomContext.getRoom();
            if (room != null && (value = room.getValue()) != null && (anchorId = value.getAnchorId()) != null) {
                for (IProp iProp : propList) {
                    if (iProp.getPropType() == 1 && iProp.getPropDefSubType() == 1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strValueOf);
                        sb.append('-');
                        sb.append(anchorId);
                        map.put(StringBuilderCache.release(sb), Boolean.TRUE);
                    }
                }
                C1649330sue.LJLLJ.setValue(null, C1649330sue.LIZ[90], map);
            }
        }
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new RefreshPropList(propList, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(ExpirePropShowType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String secUid = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getSecUid();
        if (TextUtils.isEmpty(secUid)) {
            return false;
        }
        HashMap<String, String> mapLJIJ = C1649330sue.LJIJ();
        HashMap map = (HashMap) C1649330sue.LJJLIIJ.getValue(null, C1649330sue.LIZ[66]);
        if (!C1649330sue.LJIJ().containsKey(secUid)) {
            mapLJIJ.put(secUid, "0");
            map.put(secUid, "0");
        }
        long j = 0;
        if (type == ExpirePropShowType.RED_DOT) {
            long jLJI = C918490Zts.LJI(mapLJIJ.get(secUid), 0L);
            if (jLJI < 0 || (System.currentTimeMillis() / 86400000) - (jLJI / 86400000) < 1) {
                return false;
            }
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                IProp iProp = (IProp) it.next();
                if (iProp.getNextExpire() > 0) {
                    long nextExpire = (iProp.getNextExpire() - (System.currentTimeMillis() / 1000)) - iProp.getNowTimeDiff();
                    if (iProp.getGift().getDiamondCount() > 0 && nextExpire < 2 * 86400000) {
                        return true;
                    }
                }
            }
        } else {
            long jLJI2 = C918490Zts.LJI((String) map.get(secUid), 0L);
            if (jLJI2 < 0 || (System.currentTimeMillis() / 86400000) - (jLJI2 / 86400000) < 1) {
                return false;
            }
            Iterator it2 = ((ArrayList) this.b).iterator();
            while (it2.hasNext()) {
                IProp iProp2 = (IProp) it2.next();
                if (iProp2.getNextExpire() > j) {
                    long nextExpire2 = (iProp2.getNextExpire() - (System.currentTimeMillis() / 1000)) - iProp2.getNowTimeDiff();
                    if (iProp2.getGift().getDiamondCount() > 0 && nextExpire2 < 2 * 86400000) {
                        map.put(secUid, String.valueOf(System.currentTimeMillis()));
                        C1649330sue.LJJLIIJ.setValue(null, C1649330sue.LIZ[66], map);
                        return true;
                    }
                }
                j = 0;
            }
        }
        return false;
    }

    @Override // X.InterfaceC21225817vB
    public final Observable LIZ(final long j, final long j2, final String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0ssW
            public final /* synthetic */ int LIZJ = 1;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<IProp>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C1648000ssV.LIZIZ(this.LIZJ, j, j2, toUserId);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
