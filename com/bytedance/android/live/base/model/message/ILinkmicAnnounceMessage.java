package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicAnnounceMessage extends FlexModel<ILinkmicAnnounceMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAnnounceMessageType();

    LinkmicAnnounceInfo getShowingAnnounce();

    void setAnnounceMessageType(int i);

    void setShowingAnnounce(LinkmicAnnounceInfo linkmicAnnounceInfo);

    public static final class LinkmicAnnounceInfo implements InterfaceC2508409lX {
        public static final C21247717yi l;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String b;

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String c;

        @SerializedName("state")
        public int d;

        @SerializedName("show_state")
        public int e;

        @SerializedName("announce_id")
        public long f;

        @SerializedName("updated_time")
        public long g;

        @SerializedName("announce_snapshot_id")
        public String h;

        @SerializedName("image_list")
        public List<? extends IImageModel> i;

        @SerializedName("audit_reason")
        public String j;

        @SerializedName("image_list_thumb")
        public List<? extends IImageModel> k;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicAnnounceInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, l);
            if (this.i == null) {
                this.i = new ArrayList();
            }
            if (this.k == null) {
                this.k = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public LinkmicAnnounceInfo() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("state", 3, c260330A2a, null);
            C21247917yk c21247917yk4 = new C21247917yk("show_state", 4, c260330A2a, null);
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk5 = new C21247917yk("announce_id", 5, c0a2z, null);
            C21247917yk c21247917yk6 = new C21247917yk("updated_time", 6, c0a2z, null);
            C21247917yk c21247917yk7 = new C21247917yk("announce_snapshot_id", 7, c260390A2g, null);
            C21247917yk c21247917yk8 = new C21247917yk("image_list", 8, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(268));
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, new C21247917yk("image_list_thumb", 10, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(269)), c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk, new C21247917yk("audit_reason", 9, c260390A2g, null), c21247917yk2, c21247917yk8};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicAnnounceInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.AnnounceInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 10);
            l = new C21247717yi(LinkmicAnnounceInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        public static C21247817yj LIZ() {
            return LJ;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("showing_announce", 3, new C21247617yh("webcast.data.AnnounceInfo"), AFLambdaS301S0000000_5.get$arr$(267));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(266));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicAnnounceMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicAnnounceMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(ILinkmicAnnounceMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
