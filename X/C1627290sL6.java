package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.ITempShortTermManager;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0sL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627290sL6 implements ITempShortTermManager {
    public IIconModel<?> LIZ;
    public int LIZIZ;
    public Integer LIZJ;
    public C1627300sL7 LIZLLL;
    public C1627300sL7 LJ;
    public long LJFF;
    public Map<Integer, ? extends ShortTermIndicatorConfig.TempStateStrategy> LJI;
    public Map<Integer, ? extends C265190AKs> LJII;
    public List<String> LJIIIIZZ;
    public final C1627350sLC LJIIIZ;
    public final HashMap<Integer, IIconModel<?>> LJIIJ;
    public final TransmitHandler LJIIJJI;
    public final HashMap<Integer, Map<Integer, Long>> LJIIL;
    public final HashMap<Integer, ArrayList<C1627330sLA>> LJIILIIL;
    public boolean LJIILJJIL;
    public final RunnableC1627310sL8 LJIILL;
    public final RunnableC1627320sL9 LJIILLIIL;

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILLIIL);
        this.LJIIJJI.postDelayed(this.LJIILLIIL, 2000L);
    }

    public final void LJIILLIIL() {
        LJI();
        C1627300sL7 c1627300sL7 = this.LJ;
        if (c1627300sL7 != null) {
            LJIJI(c1627300sL7.LIZ, c1627300sL7.LIZIZ, c1627300sL7.LIZJ);
            this.LJ = null;
        }
    }

    public final boolean LJIIZILJ() {
        List list;
        C1627350sLC c1627350sLC = this.LJIIIZ;
        if (c1627350sLC != null && (list = (List) c1627350sLC.a) != null) {
            for (Object obj : list) {
                if (((C1627370sLE) obj).LJ) {
                    if (obj != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("temp icon suppressed by enhanced style icon: ");
                        sb.append(obj);
                        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LIZLLL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Map<Integer, ShortTermIndicatorConfig.TempStateStrategy> map;
        Map<Integer, C265190AKs> map2;
        boolean zEnableTempShortTouch;
        List<String> list = null;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null) {
            ShortTermIndicatorConfig shortTermIndicatorConfig = value.getShortTermIndicatorConfig();
            if (shortTermIndicatorConfig != null) {
                map = shortTermIndicatorConfig.LIZLLL;
            } else {
                map = null;
            }
            this.LJI = map;
            ShortTermIndicatorConfig shortTermIndicatorConfig2 = value.getShortTermIndicatorConfig();
            if (shortTermIndicatorConfig2 != null) {
                map2 = shortTermIndicatorConfig2.LIZJ;
            } else {
                map2 = null;
            }
            this.LJII = map2;
            ShortTermIndicatorConfig shortTermIndicatorConfig3 = value.getShortTermIndicatorConfig();
            if (shortTermIndicatorConfig3 != null) {
                list = shortTermIndicatorConfig3.LJ;
            }
            this.LJIIIIZZ = list;
            IRoomAuthStatus roomAuthStatus = value.getRoomAuthStatus();
            if (roomAuthStatus != null) {
                zEnableTempShortTouch = roomAuthStatus.enableTempShortTouch();
            } else {
                zEnableTempShortTouch = false;
            }
            this.LJIILJJIL = zEnableTempShortTouch;
        }
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LJI() {
        List<C1627370sLE> list;
        IIconModel<?> iIconModel = this.LIZ;
        if (iIconModel != null) {
            iIconModel.LIZIZ();
            LJIIJ(iIconModel.LJIILJJIL(), -1);
            C1627350sLC c1627350sLC = this.LJIIIZ;
            if (c1627350sLC != null && (list = (List) c1627350sLC.a) != null) {
                for (C1627370sLE c1627370sLE : list) {
                    if (c1627370sLE.LIZ == iIconModel.LJIILJJIL()) {
                        c1627370sLE.LIZIZ.getLayoutParams().width = iIconModel.getIconWidth();
                        LJIJ(c1627370sLE.LIZIZ);
                    }
                }
            }
            C1627350sLC c1627350sLC2 = this.LJIIIZ;
            if (c1627350sLC2 != null) {
                c1627350sLC2.Zk1(CollectionsKt___CollectionsKt.toList(c1627350sLC2.c));
            }
        }
        this.LIZ = null;
        this.LIZJ = null;
        this.LIZIZ = 1000;
        this.LJFF = 0L;
    }

    public final void LJIIJJI() {
        List list;
        List list2;
        C1627370sLE c1627370sLE;
        IIconModel<?> iIconModel;
        if (!this.LJIILJJIL) {
            return;
        }
        if (!LJIIL(1)) {
            ALogger.i("TempShortTermManager", "setting not enable");
            return;
        }
        if (this.LIZ == null && this.LJ == null) {
            C1627350sLC c1627350sLC = this.LJIIIZ;
            if (c1627350sLC != null && (list = (List) c1627350sLC.a) != null && list.size() == 1) {
                ALogger.i("TempShortTermManager", "icons size is 1");
                C1627350sLC c1627350sLC2 = this.LJIIIZ;
                if (c1627350sLC2 != null && (list2 = (List) c1627350sLC2.a) != null && (c1627370sLE = (C1627370sLE) list2.get(0)) != null && (iIconModel = this.LJIIJ.get(Integer.valueOf(c1627370sLE.LIZ))) != null) {
                    if (LJIIIZ(c1627370sLE.LIZ, 1)) {
                        LJIJI(iIconModel, 1, 0L);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("STRATEGY_SINGLE occurred,current typeId is ");
                        sb.append(c1627370sLE.LIZ);
                        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("STRATEGY_SINGLE cant occurred,current typeId is ");
                    sb2.append(c1627370sLE.LIZ);
                    ALogger.i("TempShortTermManager", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            ALogger.i("TempShortTermManager", " current icons size is not 1");
            return;
        }
        ALogger.i("TempShortTermManager", " checkSinglePlay,hava temp shorttouch");
    }

    public static boolean LJIIL(int i) {
        return new SSettingKey<List<? extends Integer>>() { // from class: X.01j5
            {
                new TypeToken<List<? extends Integer>>() { // from class: X.01j4
                }.getType();
                CollectionsKt__CollectionsKt.mutableListOf(1, 2, 3, 4, 5, 6, 7);
            }
        }.getValue().contains(Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LIZJ(IIconModel<?> iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        this.LJIIJ.put(Integer.valueOf(iconModel.LJIILJJIL()), iconModel);
    }

    public static void LJIJ(View view) {
        int iLJIIJ;
        int iLJIIJ2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            iLJIIJ = layoutParams.width;
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(36);
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            iLJIIJ2 = layoutParams2.height;
        } else {
            iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(36);
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(UtilityKotlinExtentionsKt.LJIIJ(36), Integer.MIN_VALUE), 0, iLJIIJ), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(UtilityKotlinExtentionsKt.LJIIJ(36), Integer.MIN_VALUE), 0, iLJIIJ2));
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LJFF(IIconModel<?> iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        this.LJIIJ.remove(Integer.valueOf(iconModel.LJIILJJIL()));
        if (Intrinsics.areEqual(iconModel, this.LIZ)) {
            LJIILLIIL();
        }
        LJIIJJI();
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LJII(IIconModel<?> iconModel) {
        IIconModel<?> iIconModel;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        if (Intrinsics.areEqual(iconModel, this.LIZ)) {
            QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILL);
            this.LJIIJJI.postDelayed(this.LJIILL, 0L);
        }
        C1627300sL7 c1627300sL7 = this.LJ;
        if (c1627300sL7 != null) {
            iIconModel = c1627300sL7.LIZ;
        } else {
            iIconModel = null;
        }
        if (Intrinsics.areEqual(iconModel, iIconModel)) {
            this.LJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0sL8] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0sL9] */
    public C1627290sL6(MiddlewareRoomContext roomContext) {
        Object value;
        InterfaceC1702406ep<? extends Object> interfaceC1702406epLJIJJLI;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZIZ = 1000;
        this.LJIIJ = new HashMap<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TempShortTermManager_<init>_mHandler");
        this.LJIIJJI = transmitHandler;
        this.LJIIL = new HashMap<>();
        this.LJIILIIL = new HashMap<>();
        this.LJIILJJIL = true;
        LIZLLL();
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(roomContext);
        if (interfaceC1613830rzOLIZLLL != null && (interfaceC1702406epLJIJJLI = interfaceC1613830rzOLIZLLL.LJIJJLI()) != null) {
            value = interfaceC1702406epLJIJJLI.getValue();
        } else {
            value = null;
        }
        this.LJIIIZ = value instanceof C1627350sLC ? (C1627350sLC) value : null;
        this.LJIILL = new Runnable() { // from class: X.0sL8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILLIIL();
            }
        };
        this.LJIILLIIL = new Runnable() { // from class: X.0sL9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJJI();
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final long LIZIZ(IIconModel<?> iconModel, int i) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        return LJIILL(iconModel.LJIILJJIL(), i);
    }

    public final void LJIIJ(int i, int i2) {
        C1627350sLC c1627350sLC = this.LJIIIZ;
        if (c1627350sLC != null) {
            ShortTermIndicatorConfig shortTermIndicatorConfig = new ShortTermIndicatorConfig();
            HashMap map = new HashMap();
            shortTermIndicatorConfig.LIZ = map;
            Integer numValueOf = Integer.valueOf(i);
            C265240AKx c265240AKx = new C265240AKx();
            c265240AKx.LIZ = i;
            c265240AKx.LIZIZ = i2;
            map.put(numValueOf, c265240AKx);
            c1627350sLC.OL0(shortTermIndicatorConfig);
        }
    }

    public final int LJIILJJIL(int i, int i2) {
        ShortTermIndicatorConfig.TempStateStrategy tempStateStrategy;
        Map<Integer, ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> map;
        ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo tempStateStrategyInfo;
        ShortTermIndicatorConfig.TempStateType tempStateType;
        Map<Integer, ? extends ShortTermIndicatorConfig.TempStateStrategy> map2 = this.LJI;
        if (map2 != null && (tempStateStrategy = map2.get(Integer.valueOf(i))) != null && (map = tempStateStrategy.LIZIZ) != null && (tempStateStrategyInfo = map.get(Integer.valueOf(i2))) != null && (tempStateType = tempStateStrategyInfo.LIZ) != null) {
            return tempStateType.LIZ;
        }
        return 1000;
    }

    public final long LJIILL(int i, int i2) {
        long j;
        ShortTermIndicatorConfig.TempStateStrategy tempStateStrategy;
        Map<Integer, ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> map;
        ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo tempStateStrategyInfo;
        Map<Integer, ? extends ShortTermIndicatorConfig.TempStateStrategy> map2 = this.LJI;
        if (map2 != null && (tempStateStrategy = map2.get(Integer.valueOf(i))) != null && (map = tempStateStrategy.LIZIZ) != null && (tempStateStrategyInfo = map.get(Integer.valueOf(i2))) != null) {
            j = tempStateStrategyInfo.LIZIZ;
        } else {
            j = 5;
        }
        return j * 1000;
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo hasStrategyType(String key, int i) {
        Map<Integer, ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> map;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<Integer, ? extends ShortTermIndicatorConfig.TempStateStrategy> map2 = this.LJI;
        if (map2 != null) {
            Intrinsics.checkNotNull(map2);
            ShortTermIndicatorConfig.TempStateStrategy tempStateStrategy = map2.get(Integer.valueOf(i));
            if (tempStateStrategy != null && (map = tempStateStrategy.LIZIZ) != null) {
                for (Map.Entry<Integer, ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(key) && TextUtils.equals(key, entry.getValue().strategy)) {
                        return entry.getValue();
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final boolean LJIIIZ(int i, int i2) {
        Map<Integer, ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo> map;
        Map<Integer, ? extends C265190AKs> map2;
        C265190AKs c265190AKs;
        long jLongValue;
        Long l;
        if (LJIIZILJ()) {
            return false;
        }
        Map<Integer, ? extends ShortTermIndicatorConfig.TempStateStrategy> map3 = this.LJI;
        if (map3 != null && this.LJII != null) {
            ShortTermIndicatorConfig.TempStateStrategy tempStateStrategy = map3.get(Integer.valueOf(i));
            if (tempStateStrategy == null || (map = tempStateStrategy.LIZIZ) == null || map.get(Integer.valueOf(i2)) == null || (map2 = this.LJII) == null || (c265190AKs = map2.get(Integer.valueOf(i2))) == null) {
                return false;
            }
            Map<Integer, Long> map4 = this.LJIIL.get(Integer.valueOf(i));
            if (map4 != null && (l = map4.get(Integer.valueOf(i2))) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (System.currentTimeMillis() - jLongValue <= c265190AKs.LIZIZ * 1000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("typId ");
                sb.append(i);
                sb.append(" ,strategy ");
                sb.append(i2);
                sb.append(",match the minimumGap");
                ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
                return false;
            }
            return LJIILIIL(i, i2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("typId ");
        sb2.append(i);
        sb2.append(" ,strategy ");
        sb2.append(i2);
        sb2.append(", not register on server platform");
        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LJIIIIZZ(IIconModel<?> iconModel, View view) {
        IIconModel<?> iIconModel;
        LinkedList<C1627370sLE> linkedList;
        C1627350sLC c1627350sLC;
        LinkedList<C1627370sLE> linkedList2;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeTempWidth, typeId is ");
        sb.append(iconModel.LJIILJJIL());
        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
        C1627300sL7 c1627300sL7 = this.LIZLLL;
        C1627370sLE c1627370sLE = null;
        if (c1627300sL7 != null) {
            iIconModel = c1627300sL7.LIZ;
        } else {
            iIconModel = null;
        }
        if (Intrinsics.areEqual(iconModel, iIconModel)) {
            view.getLayoutParams().width = UtilityKotlinExtentionsKt.LJIIJ(104);
            LJIJ(view);
            C1627300sL7 c1627300sL72 = this.LIZLLL;
            if (c1627300sL72 != null) {
                int i = c1627300sL72.LIZIZ;
                long j = c1627300sL72.LIZJ;
                this.LIZ = iconModel;
                this.LIZIZ = LJIILJJIL(iconModel.LJIILJJIL(), i);
                this.LIZJ = Integer.valueOf(i);
                this.LJFF = System.currentTimeMillis();
                int iLJIILJJIL = iconModel.LJIILJJIL();
                long j2 = this.LJFF;
                if (this.LJIIL.get(Integer.valueOf(iLJIILJJIL)) == null) {
                    this.LJIIL.put(Integer.valueOf(iLJIILJJIL), new HashMap());
                }
                Map<Integer, Long> map = this.LJIIL.get(Integer.valueOf(iLJIILJJIL));
                if (map != null) {
                    map.put(Integer.valueOf(i), Long.valueOf(j2));
                }
                LJIIJ(iconModel.LJIILJJIL(), -2);
                C1627350sLC c1627350sLC2 = this.LJIIIZ;
                if (c1627350sLC2 != null && (linkedList = c1627350sLC2.c) != null) {
                    Iterator<C1627370sLE> it = linkedList.iterator();
                    while (it.hasNext()) {
                        C1627370sLE next = it.next();
                        if (next.LIZ == iconModel.LJIILJJIL()) {
                            c1627370sLE = next;
                        }
                    }
                    if (c1627370sLE != null && (c1627350sLC = this.LJIIIZ) != null && (linkedList2 = c1627350sLC.c) != null) {
                        linkedList2.remove(c1627370sLE);
                        linkedList2.add(0, c1627370sLE);
                    }
                }
                C1627350sLC c1627350sLC3 = this.LJIIIZ;
                if (c1627350sLC3 != null) {
                    c1627350sLC3.Zk1(CollectionsKt___CollectionsKt.toList(c1627350sLC3.c));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("temp short touch shows, typeId is ");
                sb2.append(iconModel.LJIILJJIL());
                ALogger.i("TempShortTermManager", StringBuilderCache.release(sb2));
                long jLJIILL = LJIILL(iconModel.LJIILJJIL(), i);
                if (jLJIILL > 0) {
                    if (j > 0) {
                        jLJIILL = RangesKt___RangesKt.coerceAtMost(jLJIILL, j);
                    }
                } else {
                    if (j <= 0) {
                        j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    }
                    jLJIILL = j;
                }
                QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILL);
                this.LJIIJJI.postDelayed(this.LJIILL, jLJIILL);
                return;
            }
            return;
        }
        ALogger.i("TempShortTermManager", "iconModel not same");
    }

    public final boolean LJIILIIL(int i, int i2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int i3;
        int i4;
        int size;
        ShortTermIndicatorConfig.TempStateGlobalCondition tempStateGlobalCondition;
        ShortTermIndicatorConfig.TempStateGlobalCondition tempStateGlobalCondition2;
        if (!new SSettingKey<Boolean>() { // from class: X.0Ol1
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        if (this.LJIILIIL.get(Integer.valueOf(i)) == null) {
            ArrayList<C1627330sLA> arrayList = new ArrayList<>();
            arrayList.add(new C1627330sLA(System.currentTimeMillis()));
            this.LJIILIIL.put(Integer.valueOf(i), arrayList);
            return true;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF == null || (room = interfaceC1591810rPsLJFF.getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        ShortTermIndicatorConfig shortTermIndicatorConfig = value.getShortTermIndicatorConfig();
        if (shortTermIndicatorConfig != null && (tempStateGlobalCondition2 = shortTermIndicatorConfig.LJFF) != null) {
            i3 = tempStateGlobalCondition2.allowCount;
        } else {
            i3 = 0;
        }
        ShortTermIndicatorConfig shortTermIndicatorConfig2 = value.getShortTermIndicatorConfig();
        if (shortTermIndicatorConfig2 != null && (tempStateGlobalCondition = shortTermIndicatorConfig2.LJFF) != null) {
            i4 = tempStateGlobalCondition.durationGap;
        } else {
            i4 = 0;
        }
        ArrayList<C1627330sLA> arrayList2 = this.LJIILIIL.get(Integer.valueOf(i));
        if (arrayList2 != null) {
            ArrayList<C1627330sLA> arrayList3 = new ArrayList<>();
            Iterator<C1627330sLA> it = arrayList2.iterator();
            while (it.hasNext()) {
                C1627330sLA next = it.next();
                if (System.currentTimeMillis() - next.LIZ < i4 * 1000) {
                    arrayList3.add(next);
                }
            }
            this.LJIILIIL.put(Integer.valueOf(i), arrayList3);
        }
        if (i3 > 0) {
            ArrayList<C1627330sLA> arrayList4 = this.LJIILIIL.get(Integer.valueOf(i));
            if (arrayList4 != null) {
                size = arrayList4.size();
            } else {
                size = 0;
            }
            if (size >= i3) {
                ALogger.i("TempShortTermManager", "超额，不展示此次临态");
                return false;
            }
            if (this.LJIILIIL.get(Integer.valueOf(i)) == null) {
                this.LJIILIIL.put(Integer.valueOf(i), new ArrayList<>());
            }
            C1627330sLA c1627330sLA = new C1627330sLA(System.currentTimeMillis());
            ArrayList<C1627330sLA> arrayList5 = this.LJIILIIL.get(Integer.valueOf(i));
            if (arrayList5 != null) {
                arrayList5.add(c1627330sLA);
            }
            ALogger.i("TempShortTermManager", "频控通过，展示此次临态");
        }
        return true;
    }

    public final void LJIJI(IIconModel<?> iIconModel, int i, long j) {
        if (LJIIZILJ()) {
            return;
        }
        if (!LJIIL(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("typId ");
            sb.append(iIconModel.LJIILJJIL());
            sb.append(" ,strategy ");
            sb.append(i);
            sb.append(",not enable");
            ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
            return;
        }
        if (!this.LJIIJ.containsKey(Integer.valueOf(iIconModel.LJIILJJIL()))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("typId ");
            sb2.append(iIconModel.LJIILJJIL());
            sb2.append(" ,strategy ");
            sb2.append(i);
            sb2.append(", not in currentShortTermMap");
            ALogger.i("TempShortTermManager", StringBuilderCache.release(sb2));
            return;
        }
        LJIILJJIL(iIconModel.LJIILJJIL(), i);
        this.LIZLLL = new C1627300sL7(iIconModel, i, j);
        iIconModel.LJIJ(i);
    }

    @Override // com.bytedance.android.livesdkapi.sti.ITempShortTermManager
    public final void LJ(IIconModel iconModel, int i, long j) {
        IIconModel<?> iIconModel;
        C1627300sL7 c1627300sL7;
        Integer num;
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        if (!this.LJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("typId ");
            sb.append(iconModel.LJIILJJIL());
            sb.append(" ,room auth not enable");
            ALogger.i("TempShortTermManager", StringBuilderCache.release(sb));
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Okx
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (!LJIIL(i)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("typId ");
                sb2.append(iconModel.LJIILJJIL());
                sb2.append(" ,strategy ");
                sb2.append(i);
                sb2.append(",not enable");
                ALogger.i("TempShortTermManager", StringBuilderCache.release(sb2));
                return;
            }
            if (!Intrinsics.areEqual(iconModel, this.LIZ) || (num = this.LIZJ) == null || i != num.intValue()) {
                C1627300sL7 c1627300sL72 = this.LJ;
                if (c1627300sL72 != null) {
                    iIconModel = c1627300sL72.LIZ;
                } else {
                    iIconModel = null;
                }
                if (!Intrinsics.areEqual(iconModel, iIconModel) || (c1627300sL7 = this.LJ) == null || i != c1627300sL7.LIZIZ) {
                    if (!LJIIIZ(iconModel.LJIILJJIL(), i)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("typId ");
                        sb3.append(iconModel.LJIILJJIL());
                        sb3.append(" ,strategy ");
                        sb3.append(i);
                        sb3.append(",cant show");
                        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb3));
                        return;
                    }
                    LJIILIIL(iconModel.LJIILJJIL(), i);
                }
            }
            ALogger.i("TempShortTermManager", "typId " + iconModel.LJIILJJIL() + " ,strategy " + i + ",alread has this strategy");
            return;
        }
        if (this.LIZ == null) {
            LJIJI(iconModel, i, j);
            return;
        }
        if (LJIILJJIL(iconModel.LJIILJJIL(), i) < this.LIZIZ) {
            this.LJ = new C1627300sL7(iconModel, i, j);
        }
        if (LJIILJJIL(iconModel.LJIILJJIL(), i) < this.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            if (jCurrentTimeMillis >= 5000) {
                LJIILLIIL();
                return;
            } else {
                QmiHandler.removeCallbacks2(this.LJIIJJI, this.LJIILL);
                this.LJIIJJI.postDelayed(this.LJIILL, 5000 - jCurrentTimeMillis);
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("typId ");
        sb4.append(iconModel.LJIILJJIL());
        sb4.append(" ,strategy ");
        sb4.append(i);
        sb4.append(", priority not higher than ");
        sb4.append(this.LIZJ);
        ALogger.i("TempShortTermManager", StringBuilderCache.release(sb4));
    }
}
