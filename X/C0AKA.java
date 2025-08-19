package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKA implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("type")
    public int a;

    @SerializedName("photo_jump_detail")
    public GroupPhotoJumpDetail b;

    @SerializedName("template_photo_jump_detail")
    public TemplatePhotoJumpDetail c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C0AKA() {
        this.a = 1;
        this.d = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggJumpDetail(type=");
        sb.append(this.a);
        sb.append(", photoJumpDetail=");
        sb.append(this.b);
        sb.append(", templatePhotoJumpDetail=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("photo_jump_detail", 2, new C21247617yh("webcast.im.GroupPhotoJumpDetail"), new AObjectS15S0000000_5(462)), new C21247917yk("template_photo_jump_detail", 3, new C21247617yh("webcast.im.TemplatePhotoJumpDetail"), new AObjectS15S0000000_5(463)), new C21247917yk("type", 1, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AKA.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LikeEggJumpDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C0AKA.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AKA(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = 1;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }
}
