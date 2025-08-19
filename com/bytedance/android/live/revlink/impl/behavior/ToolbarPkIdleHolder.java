package com.bytedance.android.live.revlink.impl.behavior;

import X.C0Q60;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1757940vjp;
import X.C17A1;
import X.C17A3;
import X.C17A4;
import X.C17A5;
import X.C17A8;
import X.C17A9;
import X.C20868716eg;
import X.C20900016jj;
import X.C20901916k2;
import X.C20936016pX;
import X.C210139175a;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20996416zH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class ToolbarPkIdleHolder {
    public static final C1757940vjp LJI = new C1757940vjp();
    public static final ReadOnlyProperty<Object, Long> LJII;
    public final C17A1 LIZ;
    public final C17A3 LIZIZ;
    public final C17A4 LIZJ;
    public boolean LIZLLL;
    public final CompositeDisposable LJ;
    public PkIconStatus LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PkIconStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PkIconStatus[] $VALUES;
        public static final PkIconStatus ANIMATING;
        public static final PkIconStatus ANIMATING_PASS_LEAD;
        public static final PkIconStatus OTHERS;
        public static final PkIconStatus WAITING_LEAD_PK;
        public static final PkIconStatus WAITING_LINK_TO_PK;
        public static final PkIconStatus WAITING_LINK_TO_PK_AND_PASS_LEAD;
        public static final PkIconStatus WAITING_PK_TO_LINK;
        public static final PkIconStatus WAITING_PK_TO_LINK_AND_PASS_LEAD;

        public static EnumEntries<PkIconStatus> getEntries() {
            return $ENTRIES;
        }

        public static PkIconStatus[] values() {
            return (PkIconStatus[]) $VALUES.clone();
        }

        static {
            PkIconStatus pkIconStatus = new PkIconStatus("WAITING_PK_TO_LINK", 0);
            WAITING_PK_TO_LINK = pkIconStatus;
            PkIconStatus pkIconStatus2 = new PkIconStatus("WAITING_LINK_TO_PK", 1);
            WAITING_LINK_TO_PK = pkIconStatus2;
            PkIconStatus pkIconStatus3 = new PkIconStatus("WAITING_PK_TO_LINK_AND_PASS_LEAD", 2);
            WAITING_PK_TO_LINK_AND_PASS_LEAD = pkIconStatus3;
            PkIconStatus pkIconStatus4 = new PkIconStatus("WAITING_LINK_TO_PK_AND_PASS_LEAD", 3);
            WAITING_LINK_TO_PK_AND_PASS_LEAD = pkIconStatus4;
            PkIconStatus pkIconStatus5 = new PkIconStatus("WAITING_LEAD_PK", 4);
            WAITING_LEAD_PK = pkIconStatus5;
            PkIconStatus pkIconStatus6 = new PkIconStatus("ANIMATING", 5);
            ANIMATING = pkIconStatus6;
            PkIconStatus pkIconStatus7 = new PkIconStatus("ANIMATING_PASS_LEAD", 6);
            ANIMATING_PASS_LEAD = pkIconStatus7;
            PkIconStatus pkIconStatus8 = new PkIconStatus("OTHERS", 7);
            OTHERS = pkIconStatus8;
            PkIconStatus[] pkIconStatusArr = {pkIconStatus, pkIconStatus2, pkIconStatus3, pkIconStatus4, pkIconStatus5, pkIconStatus6, pkIconStatus7, pkIconStatus8};
            $VALUES = pkIconStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pkIconStatusArr);
        }

        public static PkIconStatus valueOf(String str) {
            return (PkIconStatus) Enum.valueOf(PkIconStatus.class, str);
        }

        public PkIconStatus(String str, int i) {
        }
    }

    static {
        C0Q60 c0q60 = new C0Q60("toolbar_pk_entrance_anim_delay_mills", 1500L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C1757940vjp.LIZ[0]);
    }

    public final void LIZ() {
        if (this.LIZLLL) {
            this.LJ.clear();
            this.LIZ.getClass();
            if (C17A1.LJIIIZ()) {
                LIZJ(IvPkId.MAIN);
                C17A8 c17a8LIZLLL = this.LIZ.LIZLLL();
                PkPanelType pkPanelType = c17a8LIZLLL.LIZ;
                String str = c17a8LIZLLL.LIZJ;
                String str2 = c17a8LIZLLL.LIZLLL;
                this.LIZ.getClass();
                C17A1.LJIIIIZZ(pkPanelType, str, str2);
                PkIconStatus pkIconStatus = this.LJFF;
                if (pkIconStatus == PkIconStatus.ANIMATING_PASS_LEAD || pkIconStatus == PkIconStatus.WAITING_PK_TO_LINK_AND_PASS_LEAD || pkIconStatus == PkIconStatus.WAITING_LINK_TO_PK_AND_PASS_LEAD || pkIconStatus == PkIconStatus.WAITING_LEAD_PK) {
                    this.LIZ.getClass();
                    C17A1.LJII();
                }
            }
        }
    }

    public ToolbarPkIdleHolder(C17A9 button) {
        Intrinsics.checkNotNullParameter(button, "button");
        C17A1 c17a1 = new C17A1();
        this.LIZ = c17a1;
        this.LJ = new CompositeDisposable();
        this.LJFF = PkIconStatus.OTHERS;
        this.LIZIZ = new C17A3(button, c17a1);
        this.LIZJ = new C17A4(button, c17a1);
    }

    public final void LIZJ(IvPkId ivPkId) {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        int i;
        C17A8 c17a8LIZLLL = this.LIZ.LIZLLL();
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
            if (c17a8LIZLLL.LIZ == PkPanelType.PK) {
                i = 2;
            } else {
                i = 1;
            }
            nextLiveDataMV.setValue(Integer.valueOf(i));
        }
        InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
        C17A1 c17a1 = this.LIZ;
        PkPanelType pkPanelType = c17a8LIZLLL.LIZ;
        c17a1.getClass();
        interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
            C17A1 c17a12 = this.LIZ;
            PkPanelType pkPanelType2 = c17a8LIZLLL.LIZ;
            c17a12.getClass();
            nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType2));
        }
        Disposable disposableLIZLLL = this.LIZIZ.LIZLLL(c17a8LIZLLL.LIZIZ, ivPkId, false);
        if (disposableLIZLLL != null) {
            this.LJ.add(disposableLIZLLL);
        }
    }

    public static void LIZIZ(ToolbarPkIdleHolder toolbarPkIdleHolder, PkPanelType currentType) {
        String strLIZ;
        toolbarPkIdleHolder.getClass();
        Intrinsics.checkNotNullParameter(currentType, "currentType");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        if (currentType == PkPanelType.PK) {
            c1148680ft9.LIZ("flash_type", "anchorlink_to_pk");
        } else if (currentType == PkPanelType.Anchor) {
            c1148680ft9.LIZ("flash_type", "pk_to_anchorlink");
        } else if (currentType == PkPanelType.GAME) {
            c1148680ft9.LIZ("flash_type", "game_guide");
        }
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        c1148680ft9.LIZ("anchor_connect_status", strLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_interact_icon_change_flash_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZLLL(PkPanelType type, IvPkId ivPkId, boolean z) {
        IAnchorLinkmicEntranceInfo iAnchorLinkmicEntranceInfoLIZJ;
        IImageModel pkIcon;
        IImageModel anchorIcon;
        C17A5 c17a5;
        this.LIZ.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        if (C17A1.LJIIIZ() && (iAnchorLinkmicEntranceInfoLIZJ = C17A1.LIZJ()) != null && (pkIcon = iAnchorLinkmicEntranceInfoLIZJ.getPkIcon()) != null && (anchorIcon = iAnchorLinkmicEntranceInfoLIZJ.getAnchorIcon()) != null) {
            if (type == PkPanelType.Anchor) {
                c17a5 = new C17A5(IconResMode.IMAGE_MODEL, anchorIcon, null);
            } else {
                c17a5 = new C17A5(IconResMode.IMAGE_MODEL, pkIcon, null);
            }
            Disposable disposableLIZLLL = this.LIZIZ.LIZLLL(c17a5, ivPkId, z);
            if (disposableLIZLLL != null) {
                this.LJ.add(disposableLIZLLL);
            }
        }
    }
}
