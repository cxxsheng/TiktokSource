package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C0AIY;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MicPosTagInfo extends FlexModelBase<IMicPosTagInfo> implements IMicPosTagInfo, InterfaceC2508409lX, C07WH {
    public static final C0AIY Companion = new C0AIY();
    public static final InterfaceC21248117ym<MicPosTagInfo> META;
    public static final InterfaceC21252217zR meta_bg_color_img;
    public static final InterfaceC21252217zR meta_bg_color_value;
    public static final InterfaceC21252217zR meta_open_tag_desc_page;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_tag_name;
    public static final InterfaceC21252217zR meta_tag_type_id;
    public static final InterfaceC21252217zR meta_text_color_value;
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color_value")
    public String bgColor;

    @SerializedName("bg_color_img")
    public IImageModel bgColorImg;
    public NullableCachedModelProperty<IImageModel> bgColorImgDelegate;

    @SerializedName("open_tag_desc_page")
    public boolean openTagDescPage;

    @SerializedName("tag_name")
    public String positionTagName;

    @SerializedName("schema")
    public String schema;

    @SerializedName("tag_type")
    @IgnoreProtoDecode
    public long tagType;

    @SerializedName("tag_type_id")
    public long tagTypeId;

    @SerializedName("text_color_value")
    public String textColor;

    public static final Type meta_bg_color_img$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public String getBgColor() {
        return (String) getDataNode().get(meta_bg_color_value, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public IImageModel getBgColorImg() {
        return this.bgColorImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public boolean getOpenTagDescPage() {
        return ((Boolean) getDataNode().get(meta_open_tag_desc_page, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public String getPositionTagName() {
        return (String) getDataNode().get(meta_tag_name, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public String getSchema() {
        return (String) getDataNode().get(meta_schema, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public long getTagTypeId() {
        return ((Long) getDataNode().get(meta_tag_type_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public String getTextColor() {
        return (String) getDataNode().get(meta_text_color_value, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setBgColor(String str) {
        getDataNode().set(meta_bg_color_value, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setBgColorImg(IImageModel iImageModel) {
        this.bgColorImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setOpenTagDescPage(boolean z) {
        getDataNode().set(meta_open_tag_desc_page, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setPositionTagName(String str) {
        getDataNode().set(meta_tag_name, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setSchema(String str) {
        getDataNode().set(meta_schema, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setTagTypeId(long j) {
        getDataNode().set(meta_tag_type_id, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setTextColor(String str) {
        getDataNode().set(meta_text_color_value, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public long getTagType() {
        return getTagTypeId();
    }

    public MicPosTagInfo() {
        super(IMicPosTagInfo.class);
        this.bgColorImgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg_color_img, null);
    }

    public final boolean isAnchorLabel() {
        if (getTagType() != 3 && getTagTypeId() != 3) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        long tagType = getTagType();
        int i = ((int) (tagType ^ (tagType >>> 32))) * 37;
        String positionTagName = getPositionTagName();
        int iHashCode3 = 0;
        if (positionTagName != null) {
            iHashCode = positionTagName.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 37;
        String textColor = getTextColor();
        if (textColor != null) {
            iHashCode2 = textColor.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 37;
        String bgColor = getBgColor();
        if (bgColor != null) {
            iHashCode3 = bgColor.hashCode();
        }
        return i3 + iHashCode3;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("tag_name", 2, c260390A2g, null);
        meta_tag_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text_color_value", 3, c260390A2g, null);
        meta_text_color_value = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bg_color_value", 4, c260390A2g, null);
        meta_bg_color_value = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag_type_id", 5, C0A2Z.LIZJ, null);
        meta_tag_type_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bg_color_img", 6, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(76));
        meta_bg_color_img = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_tag_desc_page", 7, C260360A2d.LIZJ, null);
        meta_open_tag_desc_page = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("schema", 8, c260390A2g, null);
        meta_schema = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MicPosTagInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MicPosTagInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(MicPosTagInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo
    public void setTagType(long j) {
        this.tagType = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MicPosTagInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.bgColorImgDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_bg_color_img, null);
        getDataNode().initWith(reader, META);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(MicPosTagInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo");
        MicPosTagInfo micPosTagInfo = (MicPosTagInfo) obj;
        if (getTagType() == micPosTagInfo.getTagType() && getTagTypeId() == micPosTagInfo.getTagTypeId() && TextUtils.equals(getPositionTagName(), micPosTagInfo.getPositionTagName()) && TextUtils.equals(getTextColor(), micPosTagInfo.getTextColor()) && TextUtils.equals(getBgColor(), micPosTagInfo.getBgColor())) {
            return true;
        }
        return false;
    }
}
