package com.bytedance.android.livesdk.arch.data;

import X.AbstractC1622840sDv;
import X.C1888507Lc;
import android.content.Context;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TbRoomDataPsContext extends AbstractC1622840sDv {
    public TbDataFromType LJ;
    public ILiveToolbarData LJFF;
    public PipeType LJI;
    public final List<C1888507Lc> LJII;
    public final List<C1888507Lc> LJIIIIZZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PipeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PipeType[] $VALUES;
        public static final PipeType EnterMorePanel;
        public static final PipeType EnterRoomToolbar;
        public static final PipeType Unknown;

        public static EnumEntries<PipeType> getEntries() {
            return $ENTRIES;
        }

        public static PipeType[] values() {
            return (PipeType[]) $VALUES.clone();
        }

        static {
            PipeType pipeType = new PipeType("Unknown", 0);
            Unknown = pipeType;
            PipeType pipeType2 = new PipeType("EnterRoomToolbar", 1);
            EnterRoomToolbar = pipeType2;
            PipeType pipeType3 = new PipeType("EnterMorePanel", 2);
            EnterMorePanel = pipeType3;
            PipeType[] pipeTypeArr = {pipeType, pipeType2, pipeType3};
            $VALUES = pipeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pipeTypeArr);
        }

        public static PipeType valueOf(String str) {
            return (PipeType) Enum.valueOf(PipeType.class, str);
        }

        public PipeType(String str, int i) {
        }
    }

    @Override // X.AbstractC1622840sDv
    public final AbstractC1622840sDv LIZIZ() {
        TbRoomDataPsContext tbRoomDataPsContext = new TbRoomDataPsContext(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
        tbRoomDataPsContext.LJ(this.LJIIIIZZ);
        return tbRoomDataPsContext;
    }

    public final void LJ(List<C1888507Lc> newToolbarModels) {
        Intrinsics.checkNotNullParameter(newToolbarModels, "newToolbarModels");
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(newToolbarModels);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TbRoomDataPsContext(Context context, MiddlewareRoomContext middlewareRoomContext, IRoom iRoom, DataCenter dataCenter, TbDataFromType fromType, ILiveToolbarData iLiveToolbarData, PipeType pipeType) {
        super(context, middlewareRoomContext, iRoom, dataCenter);
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(pipeType, "pipeType");
        this.LJ = fromType;
        this.LJFF = iLiveToolbarData;
        this.LJI = pipeType;
        ArrayList arrayList = new ArrayList();
        this.LJII = arrayList;
        this.LJIIIIZZ = arrayList;
    }
}
