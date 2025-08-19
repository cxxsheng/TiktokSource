package X;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.apt.ActionType;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0OXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C625310OXu extends AbstractC347600DdD {

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("btmId")
    public final String LIZLLL;

    @SerializedName("roomID")
    public final String LJ;

    @SerializedName("roomAnchorID")
    public final String LJFF;

    @SerializedName("roomAnchorSecID")
    public final String LJI;

    @SerializedName("isAnchor")
    public final Boolean LJII;

    @SerializedName("isFollowed")
    public final Boolean LJIIIIZZ;

    @SerializedName("ecomLiveParams")
    public final Map<String, String> LJIIIZ;

    @SerializedName("reportParams")
    public final Map<String, String> LJIIJ;

    @Override // X.AbstractC347600DdD
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC347600DdD
    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C625310OXu() {
        this(null);
    }

    public C625310OXu(ECRoomState eCRoomState) {
        String strName;
        String roomId;
        String roomAnchorId;
        String roomAnchorSecId;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Map<String, String> enterRoomParams;
        super(ActionType.EnterPage);
        ActionType actionTypeLIZJ = LIZJ();
        if (actionTypeLIZJ != null) {
            strName = actionTypeLIZJ.name();
        } else {
            strName = null;
        }
        this.LIZJ = strName;
        this.LIZLLL = "a1128.b3295";
        if (eCRoomState != null) {
            roomId = eCRoomState.getRoomId();
        } else {
            roomId = null;
        }
        this.LJ = roomId;
        if (eCRoomState != null) {
            roomAnchorId = eCRoomState.getRoomAnchorId();
        } else {
            roomAnchorId = null;
        }
        this.LJFF = roomAnchorId;
        if (eCRoomState != null) {
            roomAnchorSecId = eCRoomState.getRoomAnchorSecId();
        } else {
            roomAnchorSecId = null;
        }
        this.LJI = roomAnchorSecId;
        if (eCRoomState != null) {
            boolValueOf = Boolean.valueOf(eCRoomState.isAnchor());
        } else {
            boolValueOf = null;
        }
        this.LJII = boolValueOf;
        if (eCRoomState != null) {
            boolValueOf2 = Boolean.valueOf(eCRoomState.isFollowed());
        } else {
            boolValueOf2 = null;
        }
        this.LJIIIIZZ = boolValueOf2;
        if (eCRoomState != null) {
            enterRoomParams = eCRoomState.getEnterRoomParams();
        } else {
            enterRoomParams = null;
        }
        this.LJIIIZ = enterRoomParams;
        this.LJIIJ = eCRoomState != null ? eCRoomState.getReportParams() : null;
    }
}
