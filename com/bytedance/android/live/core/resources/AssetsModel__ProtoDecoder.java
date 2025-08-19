package com.bytedance.android.live.core.resources;

import X.C0A2Z;
import X.C0AL4;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AssetsModel__ProtoDecoder implements IProtoDecoder<AssetsModel> {
    public static final C0AL4 Companion;
    public static final InterfaceC21248117ym<AssetsModel> META;
    public static final InterfaceC21252217zR meta_anchor_guide;
    public static final InterfaceC21252217zR meta_clean_strategy;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_download_type;
    public static final InterfaceC21252217zR meta_face_resource_repel_high_sticker;
    public static final InterfaceC21252217zR meta_format_265_resource;
    public static final InterfaceC21252217zR meta_format_265_super_resource;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_is_test;
    public static final InterfaceC21252217zR meta_loki_extra;
    public static final InterfaceC21252217zR meta_lynx_schema;
    public static final InterfaceC21252217zR meta_md5;
    public static final InterfaceC21252217zR meta_min_play_duration;
    public static final InterfaceC21252217zR meta_model_requirements;
    public static final InterfaceC21252217zR meta_modify_version;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_play_channel;
    public static final InterfaceC21252217zR meta_resource_type;
    public static final InterfaceC21252217zR meta_resource_uri;
    public static final InterfaceC21252217zR meta_resource_url;
    public static final InterfaceC21252217zR meta_size;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AL4 c0al4 = new C0AL4();
        Companion = c0al4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 6, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("describe", 5, c260390A2g, null);
        meta_describe = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("md5", 8, c260390A2g, null);
        meta_md5 = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("resource_type", 7, c260330A2a, null);
        meta_resource_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("resource_uri", 2, c260390A2g, null);
        meta_resource_uri = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("resource_url", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(480));
        meta_resource_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("size", 9, c0a2z, null);
        meta_size = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("download_type", 26, c260330A2a, null);
        meta_download_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("model_requirements", 27, new C1607280rop(c260390A2g), null);
        meta_model_requirements = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("loki_extra", 10, c260390A2g, null);
        meta_loki_extra = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("format_265_resource", 28, new C21247617yh("webcast.data.Format265Resource"), AFLambdaS301S0000000_5.get$arr$(478));
        meta_format_265_resource = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("format_265_super_resource", 30, new C21247617yh("webcast.data.Format265SuperResource"), AFLambdaS301S0000000_5.get$arr$(479));
        meta_format_265_super_resource = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("modify_version", 33, c0a2z, null);
        meta_modify_version = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("min_play_duration", 39, c0a2z, null);
        meta_min_play_duration = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("play_channel", 40, c0a2z, null);
        meta_play_channel = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("anchor_guide", 31, new C21247617yh("webcast.data.AnchorGuide"), AFLambdaS301S0000000_5.get$arr$(476));
        meta_anchor_guide = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("lynx_schema", 29, c260390A2g, null);
        meta_lynx_schema = c21247917yk18;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk19 = new C21247917yk("is_test", 32, c260360A2d, null);
        meta_is_test = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("face_resource_repel_high_sticker", 34, c260360A2d, null);
        meta_face_resource_repel_high_sticker = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("clean_strategy", 38, new C21247617yh("webcast.data.CleanStrategy"), AFLambdaS301S0000000_5.get$arr$(477));
        meta_clean_strategy = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk14, c21247917yk16, c21247917yk21, c21247917yk11, c21247917yk6, c21247917yk5, c21247917yk13, c21247917yk20, c21247917yk8, c21247917yk10, c21247917yk9, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk15, c21247917yk19, c21247917yk17, c21247917yk18, c21247917yk4, c21247917yk12};
        AssetsModel__ProtoDecoder$Companion$META$1 assetsModel__ProtoDecoder$Companion$META$1 = new AssetsModel__ProtoDecoder$Companion$META$1(c0al4);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AssetStruct");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247817yj(AssetsModel.class, c21247617yh, arrayList, arrayList2, assetsModel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AssetsModel decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AL4.LIZ(flexDataNode);
    }
}
