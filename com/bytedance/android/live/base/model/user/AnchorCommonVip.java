package com.bytedance.android.live.base.model.user;

import X.C09XO;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MemberEntranceInfo")
/* loaded from: classes51.dex */
public final class AnchorCommonVip implements IAnchorCommonVipInfo, InterfaceC2508409lX {
    public static final C09XO Companion = new C09XO();
    public static final InterfaceC21248117ym<AnchorCommonVip> META;
    public static final InterfaceC21252217zR meta_double_entrance_icon;
    public static final InterfaceC21252217zR meta_is_member;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_show_entrance;
    public static final InterfaceC21252217zR meta_single_entrance_icon;
    public static final InterfaceC21252217zR meta_tracking_params;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("double_entrance_icon")
    public IImageModel _doubleEntranceIcon;

    @SerializedName("is_member")
    public boolean _isMember;

    @SerializedName("tracking_params")
    public Map<String, String> _map;

    @SerializedName("schema")
    public String _schema;

    @SerializedName("show_entrance")
    public boolean _showEntrance;

    @SerializedName("single_entrance_icon")
    public IImageModel _singleEntranceIcon;

    @SerializedName("type")
    public long _type;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final IImageModel getDoubleEntranceIcon() {
        return this._doubleEntranceIcon;
    }

    public final Map<String, String> getMap() {
        return this._map;
    }

    public final String getSchema() {
        return this._schema;
    }

    public final boolean getShowEntrance() {
        return this._showEntrance;
    }

    public final IImageModel getSingleEntranceIcon() {
        return this._singleEntranceIcon;
    }

    public final long getType() {
        return this._type;
    }

    public final IImageModel get_doubleEntranceIcon() {
        return this._doubleEntranceIcon;
    }

    public final boolean get_isMember() {
        return this._isMember;
    }

    public final Map<String, String> get_map() {
        return this._map;
    }

    public final String get_schema() {
        return this._schema;
    }

    public final boolean get_showEntrance() {
        return this._showEntrance;
    }

    public final IImageModel get_singleEntranceIcon() {
        return this._singleEntranceIcon;
    }

    public final long get_type() {
        return this._type;
    }

    public final boolean isMember() {
        return this._isMember;
    }

    public final void setDoubleEntranceIcon(IImageModel iImageModel) {
        this._doubleEntranceIcon = iImageModel;
    }

    public final void setMap(Map<String, String> map) {
        this._map = map;
    }

    public final void setMember(boolean z) {
        this._isMember = z;
    }

    public final void setSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._schema = str;
    }

    public final void setShowEntrance(boolean z) {
        this._showEntrance = z;
    }

    public final void setSingleEntranceIcon(IImageModel iImageModel) {
        this._singleEntranceIcon = iImageModel;
    }

    public final void setType(long j) {
        this._type = j;
    }

    public final void set_doubleEntranceIcon(IImageModel iImageModel) {
        this._doubleEntranceIcon = iImageModel;
    }

    public final void set_isMember(boolean z) {
        this._isMember = z;
    }

    public final void set_map(Map<String, String> map) {
        this._map = map;
    }

    public final void set_schema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._schema = value;
    }

    public final void set_showEntrance(boolean z) {
        this._showEntrance = z;
    }

    public final void set_singleEntranceIcon(IImageModel iImageModel) {
        this._singleEntranceIcon = iImageModel;
    }

    public final void set_type(long j) {
        this._type = j;
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public IImageModel getIconOnDoubleEntrance() {
        return getDoubleEntranceIcon();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public IImageModel getIconOnSingleEntrance() {
        return getSingleEntranceIcon();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public String getJumpSchema() {
        return getSchema();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public Map<String, String> getLogMap() {
        return getMap();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public long getVipType() {
        return getType();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public boolean isJoinCommonVip() {
        return isMember();
    }

    @Override // com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo
    public boolean showVipEntrance() {
        return getShowEntrance();
    }

    public AnchorCommonVip() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._type = -1L;
        this._schema = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("type", 1, C0A2Z.LIZJ, null);
        meta_type = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("show_entrance", 2, c260360A2d, null);
        meta_show_entrance = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("schema", 3, c260390A2g, null);
        meta_schema = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("single_entrance_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(331));
        meta_single_entrance_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("double_entrance_icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(330));
        meta_double_entrance_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_member", 6, c260360A2d, null);
        meta_is_member = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("tracking_params", 50, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tracking_params = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorCommonVip.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MemberEntranceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(AnchorCommonVip.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorCommonVip(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._type = -1L;
        this._schema = "";
        getDataNode().initWith(reader, META);
        if (this._map == null) {
            this._map = new LinkedHashMap();
        }
    }
}
