package com.bytedance.android.live.liveinteract.linkpanel.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface InteractiveScreenCastOpenResponse extends FlexModel<InteractiveScreenCastOpenResponse> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkScreenCastInfo getCastInfo();

    String getLiveCoreExtInfo();

    String getRtcExtInfo();

    long getTargetUiLayout();

    void setCastInfo(ILinkScreenCastInfo iLinkScreenCastInfo);

    void setLiveCoreExtInfo(String str);

    void setRtcExtInfo(String str);

    void setTargetUiLayout(long j);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247817yj LJFF;

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("target_ui_layout", 4, C0A2Z.LIZJ, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("screen_cast_info", 1, new C21247617yh("webcast.data.InteractiveScreenCastInfo"), AFLambdaS301S0000000_5.get$arr$(585));
            LJ = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractiveScreenCastOpenResponseFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.InteractiveScreenCastOpenResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            LJFF = new C21247817yj(InteractiveScreenCastOpenResponseFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
