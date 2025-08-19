package com.bytedance.android.gamecp.host_api.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2552509se;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameImage")
/* loaded from: classes51.dex */
public class ImageModel implements IImageModel, InterfaceC2508409lX {
    public static final InterfaceC21248117ym<ImageModel> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_rotation;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;

    @SerializedName("height")
    public long __height;

    @SerializedName("rotation")
    public long __rotation;

    @SerializedName("width")
    public long __width;

    @SerializedName("uri")
    public String _uri;

    @SerializedName("url_list")
    public List<String> _urls;
    public transient FlexDataNode dataNode;
    public boolean isLoaded;
    public static final C2552509se Companion = new Object() { // from class: X.09se
    };
    public static final Parcelable.Creator<ImageModel> CREATOR = new Parcelable.Creator<ImageModel>() { // from class: X.0AGi
        @Override // android.os.Parcelable.Creator
        public final ImageModel[] newArray(int i) {
            return new ImageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImageModel();
        }
    };

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageModel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._urls == null) {
            this._urls = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    private final long get_height() {
        return this.__height;
    }

    private final long get_rotation() {
        return this.__rotation;
    }

    private final long get_width() {
        return this.__width;
    }

    private final void set_height(long j) {
        this.__height = j;
    }

    private final void set_rotation(long j) {
        this.__rotation = j;
    }

    private final void set_width(long j) {
        this.__width = j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getUri() {
        return this._uri;
    }

    public final List<String> getUrls() {
        return this._urls;
    }

    public final long get__height() {
        return this.__height;
    }

    public final long get__rotation() {
        return this.__rotation;
    }

    public final long get__width() {
        return this.__width;
    }

    public final String get_uri() {
        return this._uri;
    }

    public final List<String> get_urls() {
        return this._urls;
    }

    public final void setUri(String str) {
        this._uri = str;
    }

    public final void setUrls(List<String> list) {
        this._urls = list;
    }

    public final void set__height(long j) {
        this.__height = j;
    }

    public final void set__rotation(long j) {
        this.__rotation = j;
    }

    public final void set__width(long j) {
        this.__width = j;
    }

    public final void set_uri(String str) {
        this._uri = str;
    }

    public final void set_urls(List<String> list) {
        this._urls = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final int getHeight() {
        return (int) get_height();
    }

    public final int getRotation() {
        return (int) get_rotation();
    }

    public List<String> getUrlList() {
        return getUrls();
    }

    public final int getWidth() {
        return (int) get_width();
    }

    public ImageModel() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09se] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("uri", 2, c260390A2g, null);
        meta_uri = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("width", 4, c0a2z, null);
        meta_width = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("height", 3, c0a2z, null);
        meta_height = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rotation", 5, c0a2z, null);
        meta_rotation = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImageModel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameImage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ImageModel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    public final void setHeight(int i) {
        set_height(i);
    }

    public final void setRotation(int i) {
        set_rotation(i);
    }

    public final void setWidth(int i) {
        set_width(i);
    }
}
