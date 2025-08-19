package com.bytedance.android.live.profit.redpacket.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C17XZ;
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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILuckyBoxResponseData extends FlexModel<ILuckyBoxResponseData> {
    public static final Companion Companion = Companion.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IJumpSchema extends FlexModel<IJumpSchema> {
        public static final C17XZ Companion = C17XZ.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getJumpSchema();

        String getJumpText();

        void setJumpSchema(String str);

        void setJumpText(String str);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityId();

    IImageModel getBackground();

    String getBizExtra();

    IImageModel getBottomCoverImage();

    long getBoxId();

    String getBoxIdStr();

    int getBoxStatus();

    int getBoxType();

    long getBusinessType();

    long getDelayTime();

    List<IMetaDescription> getDescriptionList();

    long getDiamondCount();

    long getDisplayDuration();

    IDressInfo getDressInfo();

    int getFlatDuration();

    long getJoinFrozenDuration();

    boolean getLarge();

    int getPriority();

    int getRushCondition();

    long getSendTime();

    long getStyle();

    String getTitle();

    IImageModel getTopCoverImage();

    int getUnpackType();

    IBaseUser getUser();

    boolean isOfficial();

    boolean isRiskyOwner();

    void setBottomCoverImage(IImageModel iImageModel);

    void setBoxType(int i);

    void setDelayTime(long j);

    void setDescriptionList(List<? extends IMetaDescription> list);

    void setDiamondCount(long j);

    void setDisplayDuration(long j);

    void setDressInfo(IDressInfo iDressInfo);

    void setRiskyOwner(boolean z);

    void setSendTime(long j);

    void setTopCoverImage(IImageModel iImageModel);

    void setUser(IBaseUser iBaseUser);

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IDressInfo extends FlexModel<IDressInfo> {
        public static final Companion Companion = Companion.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getDressId();

        long getDressOfflineTime();

        IJumpSchema getSameBoxJumpSchema();

        void setDressId(String str);

        void setDressOfflineTime(long j);

        void setSameBoxJumpSchema(IJumpSchema iJumpSchema);

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final C21247917yk LIZIZ;
            public static final C21247917yk LIZJ;
            public static final C21247917yk LIZLLL;
            public static final C21247817yj LJ;

            static {
                C21247917yk c21247917yk = new C21247917yk("dress_id", 1, C260390A2g.LIZJ, null);
                LIZIZ = c21247917yk;
                C21247917yk c21247917yk2 = new C21247917yk("dress_offline_time", 2, C0A2Z.LIZJ, null);
                LIZJ = c21247917yk2;
                C21247917yk c21247917yk3 = new C21247917yk("same_box_jump_schema", 3, new C21247617yh("webcast.api.luckybox.BoxListResponse.ResponseData.JumpSchema"), AFLambdaS341S0000000_43.get$arr$(46));
                LIZLLL = c21247917yk3;
                int i = 0;
                InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
                AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseData_IDressInfoFlexImpl.class));
                C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.BoxListResponse.ResponseData.DressInfo");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                do {
                    InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                    if (interfaceC21252217zR instanceof C21247917yk) {
                        arrayList2.add(interfaceC21252217zR);
                    }
                    i++;
                } while (i < 3);
                LJ = new C21247817yj(ILuckyBoxResponseData_IDressInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
            }
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247917yk LJIIJJI;
        public static final C21247917yk LJIIL;
        public static final C21247917yk LJIILIIL;
        public static final C21247917yk LJIILJJIL;
        public static final C21247917yk LJIILL;
        public static final C21247917yk LJIILLIIL;
        public static final C21247917yk LJIIZILJ;
        public static final C21247917yk LJIJ;
        public static final C21247917yk LJIJI;
        public static final C21247917yk LJIJJ;
        public static final C21247917yk LJIJJLI;
        public static final C21247917yk LJIL;
        public static final C21247917yk LJJ;
        public static final C21247917yk LJJI;
        public static final C21247917yk LJJIFFI;
        public static final C21247917yk LJJII;
        public static final C21247917yk LJJIII;
        public static final C21247817yj LJJIIJ;

        static {
            C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS341S0000000_43.get$arr$(45));
            LIZIZ = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("box_id", 2, c0a2z, null);
            LIZJ = c21247917yk2;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("box_id_str", 31, c260390A2g, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("send_time", 3, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("delay_time", 4, c0a2z, null);
            LJFF = c21247917yk5;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk6 = new C21247917yk("box_type", 5, c260330A2a, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 6, c260390A2g, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("diamond_count", 7, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("style", 8, c0a2z, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("background", 9, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(40));
            LJIIJ = c21247917yk10;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk11 = new C21247917yk("is_official", 10, c260360A2d, null);
            LJIIJJI = c21247917yk11;
            C21247917yk c21247917yk12 = new C21247917yk("priority", 11, c260330A2a, null);
            LJIIL = c21247917yk12;
            C21247917yk c21247917yk13 = new C21247917yk("large", 12, c260360A2d, null);
            LJIILIIL = c21247917yk13;
            C21247917yk c21247917yk14 = new C21247917yk("description_list", 13, new C1607280rop(new C21247617yh("webcast.api.luckybox.BoxListResponse.MetaDescription")), AFLambdaS341S0000000_43.get$arr$(42));
            LJIILJJIL = c21247917yk14;
            C21247917yk c21247917yk15 = new C21247917yk("display_duration", 14, c0a2z, null);
            LJIILL = c21247917yk15;
            C21247917yk c21247917yk16 = new C21247917yk("box_status", 15, c260330A2a, null);
            LJIILLIIL = c21247917yk16;
            C21247917yk c21247917yk17 = new C21247917yk("flat_duration", 16, c260330A2a, null);
            LJIIZILJ = c21247917yk17;
            C21247917yk c21247917yk18 = new C21247917yk("unpack_type", 17, c260330A2a, null);
            LJIJ = c21247917yk18;
            C21247917yk c21247917yk19 = new C21247917yk("rush_condition", 19, c260330A2a, null);
            LJIJI = c21247917yk19;
            C21247917yk c21247917yk20 = new C21247917yk("business_type", 20, c0a2z, null);
            LJIJJ = c21247917yk20;
            C21247917yk c21247917yk21 = new C21247917yk("top_cover_image", 21, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(44));
            LJIJJLI = c21247917yk21;
            C21247917yk c21247917yk22 = new C21247917yk("bottom_cover_image", 22, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(41));
            LJIL = c21247917yk22;
            C21247917yk c21247917yk23 = new C21247917yk("is_risky_owner", 23, c260360A2d, null);
            LJJ = c21247917yk23;
            C21247917yk c21247917yk24 = new C21247917yk("dress_info", 24, new C21247617yh("webcast.api.luckybox.BoxListResponse.ResponseData.DressInfo"), AFLambdaS341S0000000_43.get$arr$(43));
            LJJI = c21247917yk24;
            C21247917yk c21247917yk25 = new C21247917yk("activity_id", 30, c260390A2g, null);
            LJJIFFI = c21247917yk25;
            C21247917yk c21247917yk26 = new C21247917yk("join_frozen_duration", 32, c0a2z, null);
            LJJII = c21247917yk26;
            C21247917yk c21247917yk27 = new C21247917yk("biz_extra", 33, c260390A2g, null);
            LJJIII = c21247917yk27;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk18, c21247917yk7, c21247917yk26, c21247917yk27, c21247917yk22, c21247917yk6, c21247917yk15, c21247917yk20, c21247917yk25, c21247917yk5, c21247917yk3, c21247917yk24, c21247917yk13, c21247917yk17, c21247917yk12, c21247917yk11, c21247917yk16, c21247917yk19, c21247917yk4, c21247917yk10, c21247917yk14, c21247917yk21, c21247917yk9, c21247917yk8, c21247917yk, c21247917yk23};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILuckyBoxResponseDataFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.BoxListResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 27);
            LJJIIJ = new C21247817yj(ILuckyBoxResponseDataFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
