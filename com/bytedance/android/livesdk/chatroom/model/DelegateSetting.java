package com.bytedance.android.livesdk.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface DelegateSetting extends FlexModel<DelegateSetting> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getEnableDelegate();

    String getPrompt();

    boolean getShowPanel();

    Integer getStatus();

    IImageModel getTagImageUrl();

    void setEnableDelegate(boolean z);

    void setPrompt(String str);

    void setShowPanel(boolean z);

    void setStatus(Integer num);

    void setTagImageUrl(IImageModel iImageModel);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247817yj LJI;

        static {
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("show_panel", 1, c260360A2d, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("enable_delegate", 2, c260360A2d, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("tag_image_url", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(788));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("prompt", 4, C260390A2g.LIZJ, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("status", 5, C260330A2a.LIZJ, null);
            LJFF = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DelegateSettingFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.JoinChannelResponse.DelegateSetting");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            LJI = new C21247817yj(DelegateSettingFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
