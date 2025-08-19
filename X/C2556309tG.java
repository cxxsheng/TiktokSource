package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2556309tG implements InterfaceC2508409lX {
    public static final C21247717yi u;

    @SerializedName("paid_live_type")
    public int a;

    @SerializedName("paid_live_icon")
    public IImageModel b;

    @SerializedName("paid_live_icon_title")
    public String c;

    @SerializedName("duration")
    public long d;

    @SerializedName("no_right_end_title")
    public String e;

    @SerializedName("no_right_end_sub_title")
    public String f;

    @SerializedName("has_right_end_title")
    public String g;

    @SerializedName("has_right_end_sub_title")
    public String h;

    @SerializedName("paid_conversion_jump_url")
    public String i;

    @SerializedName("panel_six_jump_url")
    public String j;

    @SerializedName("feed_page_purchase_btn_word")
    public String k;

    @SerializedName("purchase_btn_word")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("im_share_top_title")
    public String f1334m;

    @SerializedName("im_share_bottom_title")
    public String n;

    @SerializedName("search_card_top_title")
    public String o;

    @SerializedName("panel_feed_jump_url")
    public String p;

    @SerializedName("panel_im_card_jump_url")
    public String q;

    @SerializedName("panel_in_room_jump_url")
    public String r;

    @SerializedName("panel_search_card_jump_url")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f1335t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2556309tG(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f1335t = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, u);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f1335t;
    }

    public C2556309tG() {
        this.f1335t = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("paid_live_type", 1, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("paid_live_icon", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(413));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("paid_live_icon_title", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("duration", 4, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk5 = new C21247917yk("no_right_end_title", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("no_right_end_sub_title", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("has_right_end_title", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("has_right_end_sub_title", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("paid_conversion_jump_url", 9, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("panel_six_jump_url", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("feed_page_purchase_btn_word", 11, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("purchase_btn_word", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("im_share_top_title", 13, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("im_share_bottom_title", 14, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("search_card_top_title", 15, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("panel_feed_jump_url", 16, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("panel_im_card_jump_url", 17, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk12, new C21247917yk("panel_search_card_jump_url", 19, c260390A2g, null), c21247917yk16, c21247917yk11, c21247917yk6, c21247917yk7, c21247917yk14, c21247917yk10, c21247917yk4, c21247917yk13, c21247917yk3, c21247917yk8, c21247917yk15, c21247917yk2, c21247917yk5, new C21247917yk("panel_in_room_jump_url", 18, c260390A2g, null), c21247917yk17, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2556309tG.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveUIBaseConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        u = new C21247717yi(C2556309tG.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
