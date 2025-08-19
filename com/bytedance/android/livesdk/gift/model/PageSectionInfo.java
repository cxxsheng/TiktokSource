package com.bytedance.android.livesdk.gift.model;

import X.C0AIQ;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class PageSectionInfo implements InterfaceC2508409lX {
    public static final C0AIQ Companion = new C0AIQ();
    public static final InterfaceC21248117ym<PageSectionInfo> META;
    public static final InterfaceC21252217zR meta_entrance_icon_img;
    public static final InterfaceC21252217zR meta_entrance_schema;
    public static final InterfaceC21252217zR meta_entrance_text;
    public static final InterfaceC21252217zR meta_gifts;
    public static final InterfaceC21252217zR meta_section_bg_end_color;
    public static final InterfaceC21252217zR meta_section_bg_start_color;
    public static final InterfaceC21252217zR meta_section_header_img;
    public static final InterfaceC21252217zR meta_section_name;

    @SerializedName("entrance_icon_img")
    public IImageModel _entranceIconImg;

    @SerializedName("entrance_schema")
    public String _entranceSchema;

    @SerializedName("entrance_text")
    public String _entranceText;

    @SerializedName("gifts")
    public List<? extends IGift> _gifts;

    @SerializedName("section_bg_end_color")
    public List<Integer> _sectionBgEndColor;

    @SerializedName("section_bg_start_color")
    public List<Integer> _sectionBgStartColor;

    @SerializedName("section_header_img")
    public IImageModel _sectionHeaderImg;

    @SerializedName("section_name")
    public String _sectionName;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static final Type meta_entrance_icon_img$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_gifts$_anonymous_$1() {
        return C21247217yd.LIZJ(IGift.class);
    }

    public static final Type meta_section_header_img$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final IImageModel getEntranceIconImg() {
        return this._entranceIconImg;
    }

    public final String getEntranceSchema() {
        return this._entranceSchema;
    }

    public final String getEntranceText() {
        return this._entranceText;
    }

    public final List<IGift> getGifts() {
        return this._gifts;
    }

    public final List<Integer> getSectionBgEndColor() {
        return this._sectionBgEndColor;
    }

    public final List<Integer> getSectionBgStartColor() {
        return this._sectionBgStartColor;
    }

    public final IImageModel getSectionHeaderImg() {
        return this._sectionHeaderImg;
    }

    public final String getSectionName() {
        return this._sectionName;
    }

    public final IImageModel get_entranceIconImg() {
        return this._entranceIconImg;
    }

    public final String get_entranceSchema() {
        return this._entranceSchema;
    }

    public final String get_entranceText() {
        return this._entranceText;
    }

    public final List<IGift> get_gifts() {
        return this._gifts;
    }

    public final List<Integer> get_sectionBgEndColor() {
        return this._sectionBgEndColor;
    }

    public final List<Integer> get_sectionBgStartColor() {
        return this._sectionBgStartColor;
    }

    public final IImageModel get_sectionHeaderImg() {
        return this._sectionHeaderImg;
    }

    public final String get_sectionName() {
        return this._sectionName;
    }

    public final void setEntranceIconImg(IImageModel iImageModel) {
        this._entranceIconImg = iImageModel;
    }

    public final void setEntranceSchema(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._entranceSchema = str;
    }

    public final void setEntranceText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._entranceText = str;
    }

    public final void setGifts(List<? extends IGift> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._gifts = list;
    }

    public final void setSectionBgEndColor(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._sectionBgEndColor = list;
    }

    public final void setSectionBgStartColor(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this._sectionBgStartColor = list;
    }

    public final void setSectionHeaderImg(IImageModel iImageModel) {
        this._sectionHeaderImg = iImageModel;
    }

    public final void setSectionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this._sectionName = str;
    }

    public final void set_entranceIconImg(IImageModel iImageModel) {
        this._entranceIconImg = iImageModel;
    }

    public final void set_entranceSchema(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._entranceSchema = value;
    }

    public final void set_entranceText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._entranceText = value;
    }

    public final void set_gifts(List<? extends IGift> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._gifts = value;
    }

    public final void set_sectionBgEndColor(List<Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sectionBgEndColor = value;
    }

    public final void set_sectionBgStartColor(List<Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sectionBgStartColor = value;
    }

    public final void set_sectionHeaderImg(IImageModel iImageModel) {
        this._sectionHeaderImg = iImageModel;
    }

    public final void set_sectionName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._sectionName = value;
    }

    public PageSectionInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._sectionBgStartColor = CollectionsKt__CollectionsKt.emptyList();
        this._sectionBgEndColor = CollectionsKt__CollectionsKt.emptyList();
        this._entranceText = "";
        this._entranceSchema = "";
        this._gifts = new ArrayList();
        this._sectionName = "";
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("section_bg_start_color", 1, new C1607280rop(c260330A2a), null);
        meta_section_bg_start_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("section_bg_end_color", 2, new C1607280rop(c260330A2a), null);
        meta_section_bg_end_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("section_header_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(12));
        meta_section_header_img = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("entrance_text", 4, c260390A2g, null);
        meta_entrance_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("entrance_schema", 5, c260390A2g, null);
        meta_entrance_schema = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("entrance_icon_img", 6, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(14));
        meta_entrance_icon_img = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("gifts", 7, new C1607280rop(new C21247617yh("webcast.data.GiftStruct")), new AObjectS39S0000000_32(16));
        meta_gifts = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("section_name", 8, c260390A2g, null);
        meta_section_name = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PageSectionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.PageSectionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(PageSectionInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageSectionInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._sectionBgStartColor = CollectionsKt__CollectionsKt.emptyList();
        this._sectionBgEndColor = CollectionsKt__CollectionsKt.emptyList();
        this._entranceText = "";
        this._entranceSchema = "";
        this._gifts = new ArrayList();
        this._sectionName = "";
        getDataNode().initWith(reader, META);
    }
}
