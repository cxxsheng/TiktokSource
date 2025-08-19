package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface ITogetherLiveAnchorChangeMessage extends FlexModel<ITogetherLiveAnchorChangeMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAvatarTitle();

    long getEntranceScene();

    long getLiveTogetherStatus();

    String getSchemaUrl();

    List<IBaseUser> getTogetherAnchor();

    void setAvatarTitle(String str);

    void setEntranceScene(long j);

    void setLiveTogetherStatus(long j);

    void setSchemaUrl(String str);

    void setTogetherAnchor(List<IBaseUser> list);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247817yj LJII;

        public static C21247817yj LIZ() {
            return LJII;
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("is_together_live", 2, c0a2z, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk(Scene.SCENE_SERVICE, 6, c0a2z, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("user_list", 3, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(276));
            LIZLLL = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("schema_url", 5, c260390A2g, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(275));
            LJI = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ITogetherLiveAnchorChangeMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.TogetherLiveChangeMemberMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            LJII = new C21247817yj(ITogetherLiveAnchorChangeMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
