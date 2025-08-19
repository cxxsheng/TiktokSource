package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C955640arn;
import X.C955650aro;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class GroupInfo implements InterfaceC2508409lX {
    public static final C955650aro Companion = new Object() { // from class: X.0aro
    };
    public static final InterfaceC21248117ym<GroupInfo> META;
    public static final InterfaceC21252217zR meta_bury_point;
    public static final InterfaceC21252217zR meta_content_color;
    public static final InterfaceC21252217zR meta_group_header_info;
    public static final InterfaceC21252217zR meta_group_type;
    public static final InterfaceC21252217zR meta_group_wall_bg;
    public static final InterfaceC21252217zR meta_title_color;

    @SerializedName("bury_point")
    public Map<String, String> _buryPoint;

    @SerializedName("content_color")
    public String _contentColor;

    @SerializedName("group_header_info")
    public GroupHeaderInfo _groupHeaderInfo;

    @SerializedName("group_type")
    public int _groupType;

    @SerializedName("group_wall_bg")
    public WallBg _groupWallBg;

    @SerializedName("title_color")
    public String _titleColor;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._buryPoint == null) {
            this._buryPoint = new LinkedHashMap();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final Map<String, String> getBuryPoint() {
        return this._buryPoint;
    }

    public final String getContentColor() {
        return this._contentColor;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final GroupHeaderInfo getGroupHeaderInfo() {
        return this._groupHeaderInfo;
    }

    public final int getGroupType() {
        return this._groupType;
    }

    public final WallBg getGroupWallBg() {
        return this._groupWallBg;
    }

    public final String getTitleColor() {
        return this._titleColor;
    }

    public final Map<String, String> get_buryPoint() {
        return this._buryPoint;
    }

    public final String get_contentColor() {
        return this._contentColor;
    }

    public final GroupHeaderInfo get_groupHeaderInfo() {
        return this._groupHeaderInfo;
    }

    public final int get_groupType() {
        return this._groupType;
    }

    public final WallBg get_groupWallBg() {
        return this._groupWallBg;
    }

    public final String get_titleColor() {
        return this._titleColor;
    }

    public final void setBuryPoint(Map<String, String> map) {
        this._buryPoint = map;
    }

    public final void setContentColor(String str) {
        this._contentColor = str;
    }

    public final void setGroupHeaderInfo(GroupHeaderInfo groupHeaderInfo) {
        this._groupHeaderInfo = groupHeaderInfo;
    }

    public final void setGroupType(int i) {
        this._groupType = i;
    }

    public final void setGroupWallBg(WallBg wallBg) {
        this._groupWallBg = wallBg;
    }

    public final void setTitleColor(String str) {
        this._titleColor = str;
    }

    public final void set_buryPoint(Map<String, String> map) {
        this._buryPoint = map;
    }

    public final void set_contentColor(String str) {
        this._contentColor = str;
    }

    public final void set_groupHeaderInfo(GroupHeaderInfo groupHeaderInfo) {
        this._groupHeaderInfo = groupHeaderInfo;
    }

    public final void set_groupType(int i) {
        this._groupType = i;
    }

    public final void set_groupWallBg(WallBg wallBg) {
        this._groupWallBg = wallBg;
    }

    public final void set_titleColor(String str) {
        this._titleColor = str;
    }

    public static final class GroupHeaderInfo implements InterfaceC2508409lX {
        public static final C955640arn Companion = new Object() { // from class: X.0arn
        };
        public static final InterfaceC21248117ym<GroupHeaderInfo> META;
        public static final InterfaceC21252217zR meta_goods;
        public static final InterfaceC21252217zR meta_icons;
        public static final InterfaceC21252217zR meta_name;
        public static final InterfaceC21252217zR meta_sale;
        public static final InterfaceC21252217zR meta_url;

        @SerializedName("goods")
        public String _goods;

        @SerializedName("icons")
        public List<? extends IImageModel> _icons;

        @SerializedName("name")
        public String _name;

        @SerializedName("sale")
        public String _sale;

        @SerializedName("url")
        public String _url;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GroupHeaderInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this._icons == null) {
                this._icons = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final String getGoods() {
            return this._goods;
        }

        public final List<IImageModel> getIcons() {
            return this._icons;
        }

        public final String getName() {
            return this._name;
        }

        public final String getSale() {
            return this._sale;
        }

        public final String getUrl() {
            return this._url;
        }

        public final String get_goods() {
            return this._goods;
        }

        public final List<IImageModel> get_icons() {
            return this._icons;
        }

        public final String get_name() {
            return this._name;
        }

        public final String get_sale() {
            return this._sale;
        }

        public final String get_url() {
            return this._url;
        }

        public final void setGoods(String str) {
            this._goods = str;
        }

        public final void setIcons(List<? extends IImageModel> list) {
            this._icons = list;
        }

        public final void setName(String str) {
            this._name = str;
        }

        public final void setSale(String str) {
            this._sale = str;
        }

        public final void setUrl(String str) {
            this._url = str;
        }

        public final void set_goods(String str) {
            this._goods = str;
        }

        public final void set_icons(List<? extends IImageModel> list) {
            this._icons = list;
        }

        public final void set_name(String str) {
            this._name = str;
        }

        public final void set_sale(String str) {
            this._sale = str;
        }

        public final void set_url(String str) {
            this._url = str;
        }

        public GroupHeaderInfo() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0arn] */
        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
            meta_name = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("goods", 2, c260390A2g, null);
            meta_goods = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("sale", 3, c260390A2g, null);
            meta_sale = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("url", 4, c260390A2g, null);
            meta_url = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("icons", 5, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS320S0000000_22.get$arr$(170));
            meta_icons = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupHeaderInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GroupHeaderInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247717yi(GroupHeaderInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public GroupInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0aro] */
    static {
        C21247917yk c21247917yk = new C21247917yk("group_type", 1, C260330A2a.LIZJ, null);
        meta_group_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_header_info", 2, new C21247617yh("webcast.api.user.GroupHeaderInfo"), AFLambdaS320S0000000_22.get$arr$(168));
        meta_group_header_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_wall_bg", 3, new C21247617yh("webcast.api.user.WallBg"), AFLambdaS320S0000000_22.get$arr$(169));
        meta_group_wall_bg = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("title_color", 4, c260390A2g, null);
        meta_title_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("content_color", 5, c260390A2g, null);
        meta_content_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("bury_point", 6, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_bury_point = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GroupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(GroupInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
