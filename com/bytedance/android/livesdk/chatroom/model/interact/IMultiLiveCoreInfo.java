package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMultiLiveCoreInfo extends InterfaceC21248217yn<IMultiLiveCoreInfoBridge>, IMultiLiveCoreInfoBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    IKTVLiveCoreInfo getKtvLiveCoreInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    /* synthetic */ IMultiAnchorLinkmicLiveCoreInfoBridge getMultiAnchorLiveCoreInfo();

    int getScene();

    IVideoDuoBattleLiveCoreInfo getVideoDuoBattleLiveCoreInfo();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge
    void setKtvLiveCoreInfo(IKTVLiveCoreInfo iKTVLiveCoreInfo);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("ktv_live_core_info", 3, new C21247617yh("webcast.data.KTVLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(913));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("video_duo_battle_live_core_info", 6, new C21247617yh("webcast.data.VideoDUOBattleLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(914));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiLiveCoreInfoExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiLiveCoreInfo");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IMultiLiveCoreInfoBridge.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(IMultiLiveCoreInfoExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
