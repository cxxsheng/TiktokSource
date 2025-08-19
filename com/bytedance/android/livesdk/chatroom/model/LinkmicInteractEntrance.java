package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C263540AEj;
import X.C263550AEk;
import X.C263560AEl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.LinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IBannerInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicInteractEntrance")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicInteractEntrance extends FlexModelBase<ILinkmicInteractEntrance> implements Parcelable, ILinkmicInteractEntrance, InterfaceC2508409lX, C07WH {
    public static final InterfaceC21248117ym<LinkmicInteractEntrance> META;
    public static final InterfaceC21252217zR meta_banner_info;
    public static final InterfaceC21252217zR meta_button_infos;
    public static final InterfaceC21252217zR meta_entrance_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_name_color;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("banner_info")
    public IBannerInfo banners;
    public NullableCachedModelProperty<IBannerInfo> bannersDelegate;

    @SerializedName("button_infos")
    public List<IButtonInfo> buttons;

    @SerializedName("entrance_id")
    public long entranceId;

    @SerializedName("name")
    public String name;

    @SerializedName("name_color")
    public String nameColor;

    @SerializedName("source")
    public String source;

    @SerializedName("status")
    public int status;
    public static final C263560AEl Companion = new C263560AEl();
    public static final Parcelable.Creator<LinkmicInteractEntrance> CREATOR = new Parcelable.Creator<LinkmicInteractEntrance>() { // from class: X.0AFs
        @Override // android.os.Parcelable.Creator
        public final LinkmicInteractEntrance[] newArray(int i) {
            return new LinkmicInteractEntrance[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LinkmicInteractEntrance createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new LinkmicInteractEntrance();
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public IBannerInfo getBanners() {
        return this.bannersDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public long getEntranceId() {
        return ((Long) getDataNode().get(meta_entrance_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public String getName() {
        return (String) getDataNode().get(meta_name, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public String getNameColor() {
        return (String) getDataNode().get(meta_name_color, "#ff000000");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public String getSource() {
        return (String) getDataNode().get(meta_source, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    public void setBanners(IBannerInfo iBannerInfo) {
        this.bannersDelegate.setValue(iBannerInfo);
    }

    public void setButtons(List<IButtonInfo> list) {
        if (list == null) {
            list = null;
        }
        getDataNode().set(meta_button_infos, list);
    }

    public void setEntranceId(long j) {
        getDataNode().set(meta_entrance_id, Long.valueOf(j));
    }

    public void setName(String str) {
        getDataNode().set(meta_name, str);
    }

    public void setNameColor(String str) {
        getDataNode().set(meta_name_color, str);
    }

    public void setSource(String str) {
        getDataNode().set(meta_source, str);
    }

    public void setStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @ProtoMessage("webcast.data.LinkmicInteractEntrance.BannerInfo")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class BannerInfo extends FlexModelBase<IBannerInfo> implements IBannerInfo, Parcelable, InterfaceC2508409lX, C07WH {
        public static final InterfaceC21248117ym<BannerInfo> META;
        public static final InterfaceC21252217zR meta_image;
        public static final InterfaceC21252217zR meta_schema;

        @SerializedName("image")
        public IImageModel image;
        public NullableCachedModelProperty<IImageModel> imageDelegate;

        @SerializedName("schema")
        public String schema;
        public static final C263540AEj Companion = new C263540AEj();
        public static final Parcelable.Creator<BannerInfo> CREATOR = new Parcelable.Creator<BannerInfo>() { // from class: X.0AFp
            @Override // android.os.Parcelable.Creator
            public final LinkmicInteractEntrance.BannerInfo[] newArray(int i) {
                return new LinkmicInteractEntrance.BannerInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LinkmicInteractEntrance.BannerInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new LinkmicInteractEntrance.BannerInfo();
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBannerInfo
        public IImageModel getImage() {
            return this.imageDelegate.getValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IBannerInfo
        public String getSchema() {
            return (String) getDataNode().get(meta_schema, "");
        }

        public void setImage(IImageModel iImageModel) {
            this.imageDelegate.setValue(iImageModel);
        }

        public void setSchema(String str) {
            getDataNode().set(meta_schema, str);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public BannerInfo() {
            super(IBannerInfo.class);
            this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(830));
            meta_image = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("schema", 2, C260390A2g.LIZJ, null);
            meta_schema = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BannerInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicInteractEntrance.BannerInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(BannerInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BannerInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
            getDataNode().initWith(reader, META);
        }
    }

    @ProtoMessage("webcast.data.LinkmicInteractEntrance.ButtonInfo")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ButtonInfo extends FlexModelBase<IButtonInfo> implements Parcelable, IButtonInfo, InterfaceC2508409lX, C07WH {
        public static final InterfaceC21248117ym<ButtonInfo> META;
        public static final InterfaceC21252217zR meta_click_to_next;
        public static final InterfaceC21252217zR meta_disable;
        public static final InterfaceC21252217zR meta_image;
        public static final InterfaceC21252217zR meta_schema;
        public static final InterfaceC21252217zR meta_toast;
        public static final InterfaceC21252217zR meta_toast_color;
        public static final InterfaceC21252217zR meta_toast_text_color;

        @SerializedName("click_to_next")
        public Boolean clickToNext;

        @SerializedName("disable")
        public boolean disable;

        @SerializedName("image")
        public IImageModel icon;
        public NullableCachedModelProperty<IImageModel> iconDelegate;

        @SerializedName("schema")
        public String schema;

        @SerializedName("toast")
        public String toast;

        @SerializedName("toast_color")
        public String toastColor;

        @SerializedName("toast_text_color")
        public String toastTextColor;
        public static final C263550AEk Companion = new C263550AEk();
        public static final Parcelable.Creator<ButtonInfo> CREATOR = new Parcelable.Creator<ButtonInfo>() { // from class: X.0AFq
            @Override // android.os.Parcelable.Creator
            public final LinkmicInteractEntrance.ButtonInfo[] newArray(int i) {
                return new LinkmicInteractEntrance.ButtonInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LinkmicInteractEntrance.ButtonInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new LinkmicInteractEntrance.ButtonInfo();
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public Boolean getClickToNext() {
            return (Boolean) getDataNode().get(meta_click_to_next, Boolean.FALSE);
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public boolean getDisable() {
            return ((Boolean) getDataNode().get(meta_disable, Boolean.FALSE)).booleanValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public IImageModel getIcon() {
            return this.iconDelegate.getValue();
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public String getSchema() {
            return (String) getDataNode().get(meta_schema, "");
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public String getToast() {
            return (String) getDataNode().get(meta_toast, "");
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public String getToastColor() {
            return (String) getDataNode().get(meta_toast_color, "#FE2C55");
        }

        @Override // com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo
        public String getToastTextColor() {
            return (String) getDataNode().get(meta_toast_text_color, "#FFFFFF");
        }

        public void setClickToNext(Boolean bool) {
            getDataNode().set(meta_click_to_next, bool);
        }

        public void setDisable(boolean z) {
            getDataNode().set(meta_disable, Boolean.valueOf(z));
        }

        public void setIcon(IImageModel iImageModel) {
            this.iconDelegate.setValue(iImageModel);
        }

        public void setSchema(String str) {
            getDataNode().set(meta_schema, str);
        }

        public void setToast(String str) {
            getDataNode().set(meta_toast, str);
        }

        public void setToastColor(String str) {
            getDataNode().set(meta_toast_color, str);
        }

        public void setToastTextColor(String str) {
            getDataNode().set(meta_toast_text_color, str);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        public ButtonInfo() {
            super(IButtonInfo.class);
            this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("toast", 1, c260390A2g, null);
            meta_toast = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("toast_color", 6, c260390A2g, null);
            meta_toast_color = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("toast_text_color", 7, c260390A2g, null);
            meta_toast_text_color = c21247917yk3;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("disable", 2, c260360A2d, null);
            meta_disable = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("schema", 3, c260390A2g, null);
            meta_schema = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("click_to_next", 4, c260360A2d, null);
            meta_click_to_next = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("image", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(831));
            meta_image = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ButtonInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicInteractEntrance.ButtonInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247817yj(ButtonInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ButtonInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_image, null);
            getDataNode().initWith(reader, META);
        }
    }

    public LinkmicInteractEntrance() {
        super(ILinkmicInteractEntrance.class);
        this.bannersDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_banner_info, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance
    public List<IButtonInfo> getButtons() {
        List<IButtonInfo> list = (List) getDataNode().get(meta_button_infos, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("button_infos", 2, new C1607280rop(new C21247617yh("webcast.data.LinkmicInteractEntrance.ButtonInfo")), AFLambdaS301S0000000_5.get$arr$(833));
        meta_button_infos = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("source", 3, c260390A2g, null);
        meta_source = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 4, c260390A2g, null);
        meta_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("name_color", 6, c260390A2g, null);
        meta_name_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("entrance_id", 5, C0A2Z.LIZJ, null);
        meta_entrance_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("banner_info", 7, new C21247617yh("webcast.data.LinkmicInteractEntrance.BannerInfo"), AFLambdaS301S0000000_5.get$arr$(832));
        meta_banner_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicInteractEntrance.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicInteractEntrance");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkmicInteractEntrance.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicInteractEntrance(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.bannersDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_banner_info, null);
        getDataNode().initWith(reader, META);
    }
}
