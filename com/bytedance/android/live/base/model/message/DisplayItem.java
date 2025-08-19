package com.bytedance.android.live.base.model.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2529909p0;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class DisplayItem implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("display_item_type")
    public int b;

    @SerializedName("combo_fresh")
    public boolean c;

    @SerializedName("number_roll")
    public boolean d;

    @SerializedName("schema_info")
    public SchemaInfo e;

    @SerializedName("aggregate_info")
    public C2529909p0 f;

    @SerializedName("images_item")
    public ImagesItem g;

    @SerializedName("text_item")
    public TextItem h;

    @SerializedName("format")
    public DisplayItemFormat i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DisplayItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final DisplayItemFormat getFormat() {
        return this.i;
    }

    public final ImagesItem getImagesItem() {
        return this.g;
    }

    public final SchemaInfo getSchemaInfo() {
        return this.e;
    }

    public final TextItem getTextItem() {
        return this.h;
    }

    public final void setDisplayItemType(int i) {
        this.b = i;
    }

    public final void setTextItem(TextItem textItem) {
        this.h = textItem;
    }

    public final boolean isComboFresh() {
        return this.c;
    }

    public DisplayItem() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final boolean isImageItem() {
        if (this.b == 1 && getImagesItem() != null) {
            return true;
        }
        return false;
    }

    public final boolean isTextItem() {
        if (this.b == 2 && getTextItem() != null) {
            return true;
        }
        return false;
    }

    public final boolean isAnimatedImageItem() {
        ImagesItem imagesItem;
        List<IImageModel> images;
        IImageModel iImageModel;
        if (this.b != 1 || (imagesItem = getImagesItem()) == null || (images = imagesItem.getImages()) == null || (iImageModel = (IImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) == null || !iImageModel.isAnimated()) {
            return false;
        }
        return true;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("display_item_type", 1, C260330A2a.LIZJ, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("combo_fresh", 20, c260360A2d, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("aggregate_info", 22, new C21247617yh("webcast.data.AggregateInfo"), AFLambdaS301S0000000_5.get$arr$(243)), c21247917yk, new C21247917yk("images_item", 50, new C21247617yh("webcast.data.ImagesItem"), AFLambdaS301S0000000_5.get$arr$(245)), new C21247917yk("text_item", 51, new C21247617yh("webcast.data.TextItem"), AFLambdaS301S0000000_5.get$arr$(247)), new C21247917yk("format", 100, new C21247617yh("webcast.data.DisplayItemFormat"), AFLambdaS301S0000000_5.get$arr$(244)), new C21247917yk("number_roll", 23, c260360A2d, null), new C21247917yk("schema_info", 21, new C21247617yh("webcast.data.SchemaInfo"), AFLambdaS301S0000000_5.get$arr$(246)), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DisplayItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DisplayItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(DisplayItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean isEqualTypeItem(DisplayItem displayItem) {
        if (displayItem == null) {
            return false;
        }
        if (isTextItem() && displayItem.isTextItem()) {
            return true;
        }
        if (!isImageItem() || !displayItem.isImageItem()) {
            return false;
        }
        return true;
    }
}
