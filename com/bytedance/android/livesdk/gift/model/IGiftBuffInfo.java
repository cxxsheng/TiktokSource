package com.bytedance.android.livesdk.gift.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftBuffInfo extends FlexModel<IGiftBuffInfo> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImg();

    IImageModel getBgImgV2();

    IImageModel getBuffDescribeImg();

    long getBuffDiamondCount();

    long getBuffGiftId();

    int getBuffLevel();

    long getDefaultChose();

    Map<Integer, IGiftTextInfo> getDefaultGiftTextMap();

    IImageModel getDynamicGiftIcon();

    BuffLockInfo getLockInfo();

    String getLockToast();

    Map<Integer, Long> getPageTypeToDefaultChoseActionMap();

    long getStartTime();

    IImageModel getSweepLightImg();

    String getText();

    String getTextColor();

    void setBgImg(IImageModel iImageModel);

    void setBgImgV2(IImageModel iImageModel);

    void setBuffDescribeImg(IImageModel iImageModel);

    void setBuffDiamondCount(long j);

    void setBuffGiftId(long j);

    void setBuffLevel(int i);

    void setDefaultChose(long j);

    void setLockInfo(BuffLockInfo buffLockInfo);

    void setLockToast(String str);

    void setStartTime(long j);

    void setSweepLightImg(IImageModel iImageModel);

    void setText(String str);

    void setTextColor(String str);

    /* loaded from: classes51.dex */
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
        public static final C21247817yj LJIIZILJ;

        public static C21247817yj LIZIZ() {
            return LJIIZILJ;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("text_color", 2, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("bg_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(175));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("sweep_light_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(177));
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("buff_gift_describe_img", 5, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(181));
            LJFF = c21247917yk5;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk6 = new C21247917yk("buff_gift_id", 6, c0a2z, null);
            LJI = c21247917yk6;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk7 = new C21247917yk("buff_level", 7, c260330A2a, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("buff_diamond_count", 9, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("default_chose_action", 11, c0a2z, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("tab_chose_action", 15, new C1607300ror(c260330A2a, c0a2z), null);
            LJIIJ = c21247917yk10;
            C21247917yk c21247917yk11 = new C21247917yk("lock_toast", 10, c260390A2g, null);
            LJIIJJI = c21247917yk11;
            C21247917yk c21247917yk12 = new C21247917yk("buff_lock_info", 13, new C21247617yh("webcast.data.BuffLockInfo"), new AObjectS15S0000000_5(185));
            LJIIL = c21247917yk12;
            C21247917yk c21247917yk13 = new C21247917yk("start_time", 12, c0a2z, null);
            LJIILIIL = c21247917yk13;
            C21247917yk c21247917yk14 = new C21247917yk("bg_img_v2", 14, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(189));
            LJIILJJIL = c21247917yk14;
            C21247917yk c21247917yk15 = new C21247917yk("gift_icon_asset_img", 19, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(191));
            LJIILL = c21247917yk15;
            C21247917yk c21247917yk16 = new C21247917yk("default_gift_text", 20, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.GiftTextInfo")), new AObjectS15S0000000_5(196));
            LJIILLIIL = c21247917yk16;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk12, c21247917yk10, c21247917yk14, c21247917yk16, c21247917yk7, c21247917yk15, c21247917yk13, c21247917yk8, c21247917yk9, c21247917yk3, c21247917yk11, c21247917yk, c21247917yk2, c21247917yk6};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGiftBuffInfoFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftBuffInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 16);
            LJIIZILJ = new C21247817yj(IGiftBuffInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        public static boolean LIZJ(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 64) != 64) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelIconAfterSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 4) != 4) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelIconBeforeSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 1) != 1) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelIconNoCareSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 16) != 16) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelNameAfterSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 8) != 8) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelNameBeforeSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 2) != 2) {
                return false;
            }
            return true;
        }

        public final boolean enableChangePanelNameNoCareSendCard(int i, IGiftBuffInfo iGiftBuffInfo) {
            if (iGiftBuffInfo == null || (LIZ(i, iGiftBuffInfo) & 32) != 32) {
                return false;
            }
            return true;
        }

        public static int LIZ(int i, IGiftBuffInfo iGiftBuffInfo) {
            Map<Integer, Long> pageTypeToDefaultChoseActionMap;
            Long l;
            if (iGiftBuffInfo != null && (pageTypeToDefaultChoseActionMap = iGiftBuffInfo.getPageTypeToDefaultChoseActionMap()) != null && (l = pageTypeToDefaultChoseActionMap.get(Integer.valueOf(i))) != null) {
                return (int) l.longValue();
            }
            return 0;
        }
    }
}
