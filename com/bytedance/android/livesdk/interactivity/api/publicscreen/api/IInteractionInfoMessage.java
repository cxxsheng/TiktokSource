package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IInteractionInfoMessage extends FlexModel<IInteractionInfoMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ChatEmojiGuideInfo getChatEmojiGuideInfo();

    ChatImageGuideInfo getChatImageGuideInfo();

    LikeIconInfo getLikeIconInfo();

    List<Integer> getUpdateInfoType();

    void setChatEmojiGuideInfo(ChatEmojiGuideInfo chatEmojiGuideInfo);

    void setChatImageGuideInfo(ChatImageGuideInfo chatImageGuideInfo);

    void setLikeIconInfo(LikeIconInfo likeIconInfo);

    void setUpdateInfoType(List<Integer> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247817yj LJI;

        static {
            C21247917yk c21247917yk = new C21247917yk("like_icon_info", 2, new C21247617yh("webcast.data.LikeIconInfo"), AFLambdaS330S0000000_32.get$arr$(264));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("chat_emoji_guide_info", 3, new C21247617yh("webcast.data.ChatEmojiGuideInfo"), AFLambdaS330S0000000_32.get$arr$(261));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("chat_image_guide_info", 4, new C21247617yh("webcast.data.ChatImageGuideInfo"), AFLambdaS330S0000000_32.get$arr$(262));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("update_info_type", 50, new C1607280rop(C260330A2a.LIZJ), null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(263));
            LJFF = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IInteractionInfoMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractionInfoMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            LJI = new C21247817yj(IInteractionInfoMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
