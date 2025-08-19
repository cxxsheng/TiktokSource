package com.bytedance.android.live.base.model.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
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
public final class TemplatePhotoJumpDetail implements InterfaceC2508409lX {
    public static final C21247717yi c;

    @SerializedName("template_list")
    public List<TemplateInfo> a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("bg_photo")
    public IImageModel bgPhoto;

    @SerializedName("photo_panel_title")
    public String photoPanelTitle;

    @SerializedName("template_panel_title")
    public String templatePanelTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TemplatePhotoJumpDetail(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, c);
        if (this.a == null) {
            this.a = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public static final class TemplateInfo implements InterfaceC2508409lX {
        public static final C21247717yi b;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("author_name")
        public String authorName;

        @SerializedName("replace_content")
        public String replaceContent;

        @SerializedName("support_replace")
        public Boolean supportReplace;

        @SerializedName("template_id")
        public String templateId;

        @SerializedName("template_photo")
        public IImageModel templatePhoto;

        @SerializedName("template_title")
        public String templateTitle;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TemplateInfo(ProtoReader reader) {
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

        public TemplateInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("template_id", 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk("template_photo", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(455));
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("author_name", 3, c260390A2g, null), new C21247917yk("support_replace", 5, C260360A2d.LIZJ, null), new C21247917yk("replace_content", 6, c260390A2g, null), new C21247917yk("template_title", 4, c260390A2g, null), c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TemplateInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TemplateInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            b = new C21247717yi(TemplateInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TemplateInfo(templateId=");
            sb.append(this.templateId);
            sb.append(", templatePhoto=");
            sb.append(this.templatePhoto);
            sb.append(", authorName=");
            sb.append(this.authorName);
            sb.append(", templateTitle=");
            sb.append(this.templateTitle);
            sb.append(", supportReplace=");
            sb.append(this.supportReplace);
            sb.append(", replaceContent=");
            sb.append(this.replaceContent);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
    }

    public TemplatePhotoJumpDetail() {
        this.b = new ReflectiveFlexDataNode(this);
    }

    public final List<TemplateInfo> getValidTemplates() {
        String str;
        List<TemplateInfo> list = this.a;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                TemplateInfo templateInfo = (TemplateInfo) obj;
                IImageModel iImageModel = templateInfo.templatePhoto;
                if (iImageModel != null && iImageModel.isValid() && (str = templateInfo.templateId) != null && str.length() != 0) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplatePhotoJumpDetail(templateList=");
        sb.append(this.a);
        sb.append(", templatePanelTitle=");
        sb.append(this.templatePanelTitle);
        sb.append(", photoPanelTitle=");
        sb.append(this.photoPanelTitle);
        sb.append(", bgPhoto=");
        sb.append(this.bgPhoto);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("template_list", 1, new C1607280rop(new C21247617yh("webcast.im.TemplateInfo")), new AObjectS15S0000000_5(453));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("template_panel_title", 2, c260390A2g, null), c21247917yk, new C21247917yk("photo_panel_title", 3, c260390A2g, null), new C21247917yk("bg_photo", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(454))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TemplatePhotoJumpDetail.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TemplatePhotoJumpDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        c = new C21247717yi(TemplatePhotoJumpDetail.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
