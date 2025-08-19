package com.bytedance.android.gamecp.host_api.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2548409rz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameImageBundler")
/* loaded from: classes51.dex */
public final class GameImageBundler implements InterfaceC2508409lX {
    public static final C2548409rz Companion = new Object() { // from class: X.09rz
    };
    public static final InterfaceC21248117ym<GameImageBundler> META;
    public static final InterfaceC21252217zR meta_origin_image;
    public static final InterfaceC21252217zR meta_thumb_heif_image;
    public static final InterfaceC21252217zR meta_thumb_image;

    @SerializedName("origin_image")
    public ImageModel _originImage;

    @SerializedName("thumb_heif_image")
    public ImageModel _thumbHeifImage;

    @SerializedName("thumb_image")
    public ImageModel _thumbImage;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameImageBundler(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel getOriginImage() {
        return this._originImage;
    }

    public final ImageModel getThumbHeifImage() {
        return this._thumbHeifImage;
    }

    public final ImageModel getThumbImage() {
        return this._thumbImage;
    }

    public final ImageModel get_originImage() {
        return this._originImage;
    }

    public final ImageModel get_thumbHeifImage() {
        return this._thumbHeifImage;
    }

    public final ImageModel get_thumbImage() {
        return this._thumbImage;
    }

    public final void setOriginImage(ImageModel imageModel) {
        this._originImage = imageModel;
    }

    public final void setThumbHeifImage(ImageModel imageModel) {
        this._thumbHeifImage = imageModel;
    }

    public final void setThumbImage(ImageModel imageModel) {
        this._thumbImage = imageModel;
    }

    public final void set_originImage(ImageModel imageModel) {
        this._originImage = imageModel;
    }

    public final void set_thumbHeifImage(ImageModel imageModel) {
        this._thumbHeifImage = imageModel;
    }

    public final void set_thumbImage(ImageModel imageModel) {
        this._thumbImage = imageModel;
    }

    public GameImageBundler() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String getOriginImageUrl() {
        List<String> urls;
        String str;
        ImageModel originImage = getOriginImage();
        if (originImage == null || (urls = originImage.getUrls()) == null || !(!urls.isEmpty()) || (str = urls.get(0)) == null) {
            return "";
        }
        return str;
    }

    public final String getThumbHeifImageUrl() {
        List<String> urls;
        String str;
        ImageModel thumbHeifImage = getThumbHeifImage();
        if (thumbHeifImage == null || (urls = thumbHeifImage.getUrls()) == null || !(!urls.isEmpty()) || (str = urls.get(0)) == null) {
            return "";
        }
        return str;
    }

    public final String getThumbImageUrl() {
        List<String> urls;
        String str;
        ImageModel thumbImage = getThumbImage();
        if (thumbImage == null || (urls = thumbImage.getUrls()) == null || !(!urls.isEmpty()) || (str = urls.get(0)) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09rz] */
    static {
        C21247917yk c21247917yk = new C21247917yk("origin_image", 1, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(94));
        meta_origin_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("thumb_image", 2, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(96));
        meta_thumb_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("thumb_heif_image", 3, new C21247617yh("webcast.data.GameImage"), AFLambdaS301S0000000_5.get$arr$(95));
        meta_thumb_heif_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameImageBundler.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameImageBundler");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(GameImageBundler.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
