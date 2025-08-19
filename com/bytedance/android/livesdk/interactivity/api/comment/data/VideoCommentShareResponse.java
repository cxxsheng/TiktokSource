package com.bytedance.android.livesdk.interactivity.api.comment.data;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class VideoCommentShareResponse implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("msg_id")
    public Long b;

    @SerializedName("user")
    public IBaseUser c;

    @SerializedName("item_id")
    public Long d;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String e;

    @SerializedName("item_type")
    public Long f;

    @SerializedName("display_text")
    public IText g;

    @SerializedName("item_id_str")
    public String h;

    @SerializedName("item_type_str")
    public String i;

    @SerializedName("author_id")
    public Long j;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public VideoCommentShareResponse() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = 0L;
        this.d = 0L;
        this.e = "";
        this.f = 0L;
        this.h = "";
        this.i = "";
        this.j = 0L;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS330S0000000_32.get$arr$(244));
        C21247917yk c21247917yk3 = new C21247917yk("item_id", 3, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("item_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("display_text", 6, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(243));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, new C21247917yk("item_id_str", 7, c260390A2g, null), c21247917yk, c21247917yk4, new C21247917yk("author_id", 9, c0a2z, null), c21247917yk2, c21247917yk6, new C21247917yk("item_type_str", 8, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VideoCommentShareResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.VideoShareResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(VideoCommentShareResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoCommentShareResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = 0L;
        this.d = 0L;
        this.e = "";
        this.f = 0L;
        this.h = "";
        this.i = "";
        this.j = 0L;
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
