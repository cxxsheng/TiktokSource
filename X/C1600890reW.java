package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.live.artist.render.RenderEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0reW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600890reW extends AbstractC1601500rfV implements IHeatChangeController {
    public final boolean LIZ;
    public final ArrayList<AbstractC1600940reb> LIZIZ;
    public final ArrayList<Integer> LIZJ;
    public final C1601170rey LIZLLL;
    public final C1600890reW LJ;
    public IHeatChangeController.DanmakuHeat LJFF;

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController
    public final IHeatChangeController.DanmakuHeat LIZ() {
        return this.LJFF;
    }

    public final void LJI() {
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(1, this.LIZIZ.size()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step > 0) {
            if (first > last) {
                return;
            }
        } else if (step >= 0 || last > first) {
            return;
        }
        while (true) {
            this.LIZIZ.get(first).LIZIZ = false;
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    public final boolean LIZLLL() {
        int size = this.LIZIZ.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            if (this.LIZIZ.get(i).LIZJ() && z) {
                z = true;
            } else {
                z = false;
            }
        }
        int size2 = this.LIZIZ.size();
        boolean z2 = true;
        for (int i2 = 0; i2 < size2; i2++) {
            if (this.LIZIZ.get(i2).LJFF() && z2) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(1, this.LIZIZ.size()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step > 0) {
            if (first > last) {
                return false;
            }
        } else if (step >= 0 || last > first) {
            return false;
        }
        while (this.LIZIZ.get(first).LIZIZ) {
            if (first == last) {
                return false;
            }
            first += step;
        }
        this.LIZIZ.get(first).LIZIZ = true;
        return true;
    }

    public final boolean LJIIIIZZ(int i) {
        if (i >= this.LIZIZ.size()) {
            return true;
        }
        return false;
    }

    public final float LIZIZ(int i) {
        if (LJIIIIZZ(i)) {
            return Float.MAX_VALUE;
        }
        C1600910reY c1600910reYLIZJ = LIZJ(i);
        if (c1600910reYLIZJ != null) {
            return c1600910reYLIZJ.LIZJ();
        }
        return 0.0f;
    }

    public final C1600910reY LIZJ(int i) {
        if (LJIIIIZZ(i)) {
            return null;
        }
        return this.LIZIZ.get(i).LJFF;
    }

    public final void LJFF(int[] locklines) {
        Intrinsics.checkNotNullParameter(locklines, "locklines");
        for (int i : locklines) {
            if (i < this.LIZIZ.size() && !this.LIZIZ.get(i).LIZJ) {
                this.LIZIZ.get(i).LIZJ = true;
            }
        }
    }

    public final void LJIIIZ(int[] locklines) {
        Intrinsics.checkNotNullParameter(locklines, "locklines");
        for (int i : locklines) {
            if (i < this.LIZIZ.size() && this.LIZIZ.get(i).LIZJ) {
                this.LIZIZ.get(i).LIZJ = false;
            }
        }
    }

    public C1600890reW(C1601170rey initialConfig, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        this.LIZ = z;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = initialConfig;
        this.LJ = this;
        this.LJFF = IHeatChangeController.DanmakuHeat.LOW;
        int i = initialConfig.LIZIZ;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList<AbstractC1600940reb> arrayList = this.LIZIZ;
            if (i2 % 2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList.add(new C1600810reO(i2, z2, false, this));
        }
    }

    public final void LJIIJ(int i, C1600910reY danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (!LJIIIIZZ(i) && danmaku.LIZJ() > LIZIZ(i)) {
            this.LIZIZ.get(i).LJFF = danmaku;
        }
    }

    public final void LJ(int i, C1600910reY danmaku) {
        float f;
        String strLJIIIZ;
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        IDynamicStrategyContext value;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        float fLIZLLL;
        IRoom value2;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        boolean zIsMergeVSRoom = false;
        if (i < this.LIZLLL.LIZ.LJI && !LJIIIIZZ(i)) {
            danmaku.LIZLLL = this.LIZLLL.LIZ.LJFF;
            if (danmaku.LJIIIIZZ() == DanmakuType.Privilege && danmaku.LJIIL()) {
                f = 0.0f;
            } else {
                float f2 = this.LIZLLL.LIZ.LIZJ;
                RenderEntity renderEntity = danmaku.LIZJ;
                if (renderEntity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
                }
                f = (f2 - renderEntity.LIZJ.b) / 2;
            }
            C1600930rea c1600930rea = this.LIZLLL.LIZ;
            danmaku.LJ(c1600930rea.LIZ, f + c1600930rea.LIZLLL + ((c1600930rea.LIZJ + r1) * i));
            danmaku.LJFF = i;
            danmaku.LJ = this.LIZIZ.get(i);
            LJIIJ(i, danmaku);
            danmaku.LJI = this.LIZIZ.get(i).LIZ();
            danmaku.LJII = this.LIZIZ.get(i).LIZIZ();
            AbstractC1600940reb abstractC1600940reb = this.LIZIZ.get(i);
            Intrinsics.checkNotNullExpressionValue(abstractC1600940reb, "get(...)");
            AbstractC1600940reb abstractC1600940reb2 = abstractC1600940reb;
            String str = "";
            if (this.LIZ) {
                C1598900rbJ c1598900rbJ = (C1598900rbJ) danmaku.LIZIZ().LJ(C1598900rbJ.class);
                if (c1598900rbJ != null && (strLJIIIZ2 = c1598900rbJ.LJIIIZ()) != null) {
                    str = strLJIIIZ2;
                }
                int length = str.length();
                String str2 = C1600950rec.LIZ;
                float f3 = 1000;
                float fLIZ = C1598740rb3.LIZ.getValue().LIZ() / f3;
                if (!TextUtils.isEmpty(C1600950rec.LIZ) && (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
                    InterfaceC1162204Zt<IRoom> room = roomDataContext.getRoom();
                    if (room != null && (value2 = room.getValue()) != null) {
                        zIsMergeVSRoom = value2.isMergeVSRoom();
                    }
                    InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epDb = roomDataContext.db();
                    if (interfaceC1702406epDb != null && (value = interfaceC1702406epDb.getValue()) != null && (propertyOwnerZK0 = value.ZK0("danmaku_speed_strategy")) != null && (c1594080rTX = propertyOwnerZK0.c) != null) {
                        int iLIZIZ = c1594080rTX.LIZIZ(3);
                        if (zIsMergeVSRoom) {
                            if (iLIZIZ != 1 && iLIZIZ != 2) {
                                if (iLIZIZ != 3) {
                                    if (iLIZIZ != 4) {
                                        if (iLIZIZ != 5) {
                                            fLIZLLL = C1600950rec.LIZIZ.LIZJ();
                                        } else {
                                            fLIZLLL = C1600950rec.LIZIZ.LIZIZ();
                                        }
                                    } else {
                                        fLIZLLL = C1600950rec.LIZIZ.LIZ();
                                    }
                                } else {
                                    fLIZLLL = C1600950rec.LIZIZ.LIZJ();
                                }
                            } else {
                                fLIZLLL = C1600950rec.LIZIZ.LIZLLL();
                            }
                        } else if (iLIZIZ != 1 && iLIZIZ != 2) {
                            if (iLIZIZ != 3) {
                                if (iLIZIZ != 4) {
                                    if (iLIZIZ != 5) {
                                        fLIZLLL = C1600950rec.LIZJ.LIZJ();
                                    } else {
                                        fLIZLLL = C1600950rec.LIZJ.LIZIZ();
                                    }
                                } else {
                                    fLIZLLL = C1600950rec.LIZJ.LIZ();
                                }
                            } else {
                                fLIZLLL = C1600950rec.LIZJ.LIZJ();
                            }
                        } else {
                            fLIZLLL = C1600950rec.LIZJ.LIZLLL();
                        }
                        if (length > 10 && iLIZIZ != 5) {
                            fLIZLLL *= 1.1f;
                        }
                        fLIZ = fLIZLLL / f3;
                    }
                }
                danmaku.LIZLLL = fLIZ;
                return;
            }
            if (this.LJFF != IHeatChangeController.DanmakuHeat.LOW) {
                C1598900rbJ c1598900rbJ2 = (C1598900rbJ) danmaku.LIZIZ().LJ(C1598900rbJ.class);
                if (c1598900rbJ2 != null && (strLJIIIZ = c1598900rbJ2.LJIIIZ()) != null) {
                    str = strLJIIIZ;
                }
                int length2 = str.length();
                if (6 <= length2 && length2 < 11) {
                    danmaku.LIZLLL *= 1.05f;
                } else if (str.length() > 10) {
                    danmaku.LIZLLL *= 1.1f;
                }
            }
            danmaku.LIZLLL *= abstractC1600940reb2.LIZLLL;
        }
    }
}
