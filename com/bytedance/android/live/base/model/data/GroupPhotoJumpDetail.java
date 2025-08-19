package com.bytedance.android.live.base.model.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GroupPhotoJumpDetail implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("group_photo")
    public IImageModel groupPhoto;

    @SerializedName("height")
    public int height;

    @SerializedName("location_list")
    public List<FieldLocation> locationList;

    @SerializedName("share_content")
    public String shareContent;

    @SerializedName("width")
    public int width;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupPhotoJumpDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
        if (this.locationList == null) {
            this.locationList = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public static final class FieldLocation implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("location_x")
        public int locationX;

        @SerializedName("location_y")
        public int locationY;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FieldLocation(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, b);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public FieldLocation() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("locationX: ");
            sb.append(this.locationX);
            sb.append("; locationY: ");
            sb.append(this.locationY);
            return StringBuilderCache.release(sb);
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("location_x", 1, c260330A2a, null), new C21247917yk("location_y", 2, c260330A2a, null)};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FieldLocation.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.FieldLocation");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            b = new C21247717yi(FieldLocation.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public GroupPhotoJumpDetail() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group: ");
        IImageModel iImageModel = this.groupPhoto;
        String string2 = null;
        if (iImageModel != null) {
            string = iImageModel.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append("; locationList: ");
        List<FieldLocation> list = this.locationList;
        if (list != null) {
            string2 = list.toString();
        }
        sb.append(string2);
        sb.append("; width: ");
        sb.append(this.width);
        sb.append("; height: ");
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("group_photo", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(450));
        C21247917yk c21247917yk2 = new C21247917yk("location_list", 2, new C1607280rop(new C21247617yh("webcast.im.FieldLocation")), new AObjectS15S0000000_5(451));
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("share_content", 6, C260390A2g.LIZJ, null), new C21247917yk("width", 4, c260330A2a, null), c21247917yk, c21247917yk2, new C21247917yk("height", 5, c260330A2a, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupPhotoJumpDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GroupPhotoJumpDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        b = new C21247717yi(GroupPhotoJumpDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
