package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IIndustryCertification;
import com.bytedance.android.live.base.model.user.IndustryCertificationRoom;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.navi.userinfo.cert.RoomImageLayoutController;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.AudienceCommonNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.DiggHolder;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit.AnchorTabReloadMonitor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit.DiggTemporaryDataMonitor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit.DoubleLikeDataMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612840rxn {
    public static final Map<Class<? extends C1613180ryL>, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(C1613190ryM.class, 1), TuplesKt.to(C1613290ryW.class, 2), TuplesKt.to(C1613280ryV.class, 3), TuplesKt.to(C1613200ryN.class, 8), TuplesKt.to(C1613170ryK.class, 4), TuplesKt.to(C1613220ryP.class, 10));
    public static final Map<Class<? extends C1613180ryL>, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(C1613290ryW.class, 2), TuplesKt.to(C1613280ryV.class, 3), TuplesKt.to(C1613200ryN.class, 8), TuplesKt.to(C1613170ryK.class, 4), TuplesKt.to(C1613260ryT.class, 5), TuplesKt.to(C1613270ryU.class, 9), TuplesKt.to(C1613230ryQ.class, 6), TuplesKt.to(C1613240ryR.class, 7), TuplesKt.to(C1613220ryP.class, 10), TuplesKt.to(C1613250ryS.class, 11));
    public static final C1612930rxw LIZJ = new Object() { // from class: X.0rxw
    };
    public static final List<InterfaceC1612910rxu<C1613040ry7>> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1612910rxu[]{new InterfaceC1612910rxu<C1613040ry7>() { // from class: X.0rxp
        @Override // X.InterfaceC1612910rxu
        public final InterfaceC1613160ryJ LIZ(int i, int i2, DataCenter dataCenter, C1627510sLS c1627510sLS, IRoom iRoom) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            if (DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) || i != 9 || i2 != 2) {
                return null;
            }
            return new DiggTemporaryDataMonitor(i, i2, c1627510sLS, dataCenter, iRoom);
        }
    }, new InterfaceC1612910rxu<C1613040ry7>() { // from class: X.0rxs
        @Override // X.InterfaceC1612910rxu
        public final InterfaceC1613160ryJ LIZ(int i, int i2, DataCenter dataCenter, C1627510sLS c1627510sLS, IRoom iRoom) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            if (i2 == 2) {
                return new DoubleLikeDataMonitor(i, i2, c1627510sLS, dataCenter, iRoom);
            }
            return null;
        }
    }, new InterfaceC1612910rxu<C1613040ry7>() { // from class: X.0rxo
        @Override // X.InterfaceC1612910rxu
        public final InterfaceC1613160ryJ LIZ(int i, int i2, DataCenter dataCenter, C1627510sLS c1627510sLS, IRoom iRoom) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            if (DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false) && new SSettingKey<Boolean>() { // from class: X.0OlH
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return new C1613030ry6(c1627510sLS, dataCenter, iRoom, i2);
            }
            return null;
        }
    }, new InterfaceC1612910rxu<C1613040ry7>() { // from class: X.0rxr
        @Override // X.InterfaceC1612910rxu
        public final InterfaceC1613160ryJ LIZ(int i, int i2, DataCenter dataCenter, C1627510sLS c1627510sLS, IRoom iRoom) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            return new AnchorTabReloadMonitor(c1627510sLS, dataCenter, iRoom);
        }
    }});

    @JvmStatic
    public static final int LIZJ(int i, AbstractC1612870rxq abstractC1612870rxq) {
        Integer num;
        if (abstractC1612870rxq == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabLine:");
            sb.append(i);
            sb.append(",不合法轮播类型");
            ALogger.d("TabHelper", StringBuilderCache.release(sb));
            return 0;
        }
        if (i != 1) {
            if (i == 2) {
                num = LIZIZ.get(abstractC1612870rxq.getClass());
            }
            num = 0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the itemType of tabline:");
            sb2.append(i);
            sb2.append(" is ");
            sb2.append(num);
            ALogger.d("TabHelper", StringBuilderCache.release(sb2));
            return num.intValue();
        }
        num = LIZ.get(abstractC1612870rxq.getClass());
        if (num == null) {
            num = 0;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("the itemType of tabline:");
        sb22.append(i);
        sb22.append(" is ");
        sb22.append(num);
        ALogger.d("TabHelper", StringBuilderCache.release(sb22));
        return num.intValue();
    }

    @JvmStatic
    public static final List LIZLLL(List initDataLoaders, int i, int i2, DataCenter dataCenter) {
        C1613010ry4 c1613010ry4LIZIZ;
        Intrinsics.checkNotNullParameter(initDataLoaders, "initDataLoaders");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        ArrayList arrayList = new ArrayList();
        Iterator it = initDataLoaders.iterator();
        while (it.hasNext()) {
            AbstractC1613300ryX abstractC1613300ryX = (AbstractC1613300ryX) it.next();
            if (abstractC1613300ryX.LIZ(i2, Integer.valueOf(i), zIsMiddlewareAnchor) && (c1613010ry4LIZIZ = abstractC1613300ryX.LIZIZ(Integer.valueOf(i))) != null) {
                c1613010ry4LIZIZ.LIZJ = zIsMiddlewareAnchor;
                c1613010ry4LIZIZ.LIZLLL = i2;
                c1613010ry4LIZIZ.LIZIZ = i;
                arrayList.add(c1613010ry4LIZIZ);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final CommonTabHolder LIZ(final DataCenter dataCenter, final IRoom iRoom, int i, int i2, ViewGroup tabParent) throws Throwable {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(tabParent, "tabParent");
        LIZJ.getClass();
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createHolder,the itemViewType is ");
        sb.append(i2);
        ALogger.d("TabHelper", StringBuilderCache.release(sb));
        switch (i2) {
            case 1:
                int i3 = C1612080rwZ.k;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(tabParent.getContext()), R.layout.__res_0x7f0d4320, tabParent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1612080rwZ(iRoom, dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            case 2:
                return new C1612070rwY(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 3:
                return new C1612210rwm(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 4:
                int i4 = DiggHolder.n;
                return new DiggHolder(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 5:
                int i5 = C1612900rxt.p;
                return new C1612900rxt(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 6:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(tabParent.getContext()), R.layout.__res_0x7f0d431f, tabParent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new CommonTabHolder(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, iRoom) { // from class: X.0rwd
                    public static final /* synthetic */ int i = 0;
                    public RoomImageLayoutController h;

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIJ() {
                        LJIILL("brand_flagship");
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIILJJIL() {
                        super.LJIILJJIL();
                        RoomImageLayoutController roomImageLayoutController = this.h;
                        if (roomImageLayoutController != null) {
                            roomImageLayoutController.LIZIZ();
                        }
                        this.h = null;
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJII(Map<String, String> map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                        LJI(map);
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIILIIL(IRoom iRoom2) {
                        String ownerUserIdString;
                        String idStr;
                        AnchorTabLabel anchorTabLabel;
                        ImageModel imageModel;
                        this.a = iRoom2;
                        if (iRoom2 != null && (anchorTabLabel = iRoom2.getAnchorTabLabel()) != null && (imageModel = anchorTabLabel.label) != null) {
                            RoomImageLayoutController roomImageLayoutController = new RoomImageLayoutController(new InterfaceC1612830rxm() { // from class: X.0rwX
                                @Override // X.InterfaceC1612830rxm
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1612830rxm
                                public final void onUnload() {
                                }

                                @Override // X.InterfaceC1612830rxm
                                public final ViewGroup getContainer() {
                                    View view = this.LIZ.c;
                                    if (view instanceof ViewGroup) {
                                        return (ViewGroup) view;
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC1612830rxm
                                public final void onShow() {
                                    IBaseUser owner;
                                    IIndustryCertification industryCertification;
                                    IndustryCertificationRoom room;
                                    C266480APr roomOwner;
                                    String string;
                                    String ownerUserIdString2;
                                    IRoom iRoom3 = this.LIZ.a;
                                    if (iRoom3 != null && iRoom3.isVipRoom()) {
                                        MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_exclusive_live_show", new C274780Aj3(), IRoom.class);
                                    }
                                    C1612120rwd c1612120rwd = this.LIZ;
                                    IRoom iRoom4 = c1612120rwd.a;
                                    if (iRoom4 != null && (owner = iRoom4.getOwner()) != null && (industryCertification = owner.getIndustryCertification()) != null && (room = industryCertification.getRoom()) != null && (roomOwner = room.getRoomOwner()) != null && roomOwner.LJ == 106) {
                                        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                                        if (filter instanceof IMiddlewarePageFilter) {
                                            String str = filter.getMap().get("enter_from_merge");
                                            String str2 = filter.getMap().get("enter_method");
                                            if (str == null) {
                                                str = "";
                                            }
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            HashMap map = new HashMap();
                                            IRoom iRoom5 = c1612120rwd.a;
                                            if (iRoom5 == null || (string = Long.valueOf(iRoom5.getId()).toString()) == null) {
                                                string = "";
                                            }
                                            map.put("room_id", string);
                                            map.put("EVENT_ORIGIN_FEATUR", "TEMAI");
                                            map.put("enter_from_merge", str);
                                            map.put("enter_method", str2);
                                            IRoom iRoom6 = c1612120rwd.a;
                                            if (iRoom6 == null || (ownerUserIdString2 = iRoom6.getOwnerUserIdString()) == null) {
                                                ownerUserIdString2 = "";
                                            }
                                            map.put("anchor_id", ownerUserIdString2);
                                            map.put("_param_live_platform", "live");
                                            map.put("action_type", c1612120rwd.b.get("log_action_type", ""));
                                            map.put("is_flagship_room", ProfileManager.VERSION);
                                            map.put("is_flash", "0");
                                            MiddlewareLiveLogger.inst().sendLog("livesdk_flagship_label_show", map, new Object[0]);
                                        }
                                    }
                                }

                                @Override // X.InterfaceC1612830rxm
                                public final void LIZIZ(Bitmap bitmap, ImageView certImg, IImageModel imageModel2) {
                                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                    Intrinsics.checkNotNullParameter(certImg, "certImg");
                                    Intrinsics.checkNotNullParameter(imageModel2, "imageModel");
                                    if (bitmap.getHeight() != 0) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(certImg, new FrameLayout.LayoutParams(C1621630sBy.LIZJ((float) ((bitmap.getWidth() * 10.0d) / bitmap.getHeight())), C1621630sBy.LIZJ(10)));
                                    }
                                }
                            });
                            roomImageLayoutController.LIZLLL();
                            roomImageLayoutController.LIZ(imageModel);
                            this.h = roomImageLayoutController;
                            return;
                        }
                        Spm.Companion.getClass();
                        Spm spmLIZ = C1614140rzt.LIZ("a100.c100.d100");
                        IRoom iRoom3 = this.a;
                        String str = "";
                        if (iRoom3 == null || (ownerUserIdString = iRoom3.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "";
                        }
                        spmLIZ.anchorId(ownerUserIdString);
                        IRoom iRoom4 = this.a;
                        if (iRoom4 != null && (idStr = iRoom4.getIdStr()) != null) {
                            str = idStr;
                        }
                        spmLIZ.roomId(str);
                        spmLIZ.aliasAppend("render_cert_failed");
                        spmLIZ.result(-1);
                        spmLIZ.reason("cert info is null");
                        spmLIZ.w();
                        C1614210s00.LIZIZ(spmLIZ, "AudienceImageHolder");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, iRoom);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }
                };
            case 7:
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(tabParent.getContext()), R.layout.__res_0x7f0d431f, tabParent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new CommonTabHolder(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, iRoom) { // from class: X.0rxL
                    public static final /* synthetic */ int j = 0;
                    public C1613580ryz h;
                    public String i;

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIILJJIL() {
                        super.LJIILJJIL();
                        C1613580ryz c1613580ryz = this.h;
                        if (c1613580ryz != null) {
                            c1613580ryz.LIZIZ();
                        }
                        this.h = null;
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJII(Map<String, String> map) {
                        Intrinsics.checkNotNullParameter(map, "map");
                        LJI(map);
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIILIIL(IRoom iRoom2) {
                        AnchorTabLabel anchorTabLabel;
                        this.a = iRoom2;
                        if (iRoom2 != null) {
                            anchorTabLabel = iRoom2.getAnchorTabLabel();
                        } else {
                            anchorTabLabel = null;
                        }
                        LJIILLIIL(anchorTabLabel);
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
                        AnchorTabLabel anchorTabLabel;
                        if (c1613010ry4 == null) {
                            return;
                        }
                        IRoom iRoom2 = this.a;
                        if (iRoom2 != null) {
                            anchorTabLabel = iRoom2.getAnchorTabLabel();
                        } else {
                            anchorTabLabel = null;
                        }
                        LJIILLIIL(anchorTabLabel);
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rxM] */
                    public final void LJIILLIIL(AnchorTabLabel anchorTabLabel) {
                        if (anchorTabLabel != null && !Intrinsics.areEqual(anchorTabLabel.key, this.i)) {
                            String str = anchorTabLabel.key;
                            if (str == null) {
                                str = "";
                            }
                            this.i = str;
                            C1613580ryz c1613580ryz = new C1613580ryz(new InterfaceC1613670rz8() { // from class: X.0rxM
                                @Override // X.InterfaceC1613670rz8
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1613670rz8
                                public final void onShow() {
                                }

                                @Override // X.InterfaceC1613670rz8
                                public final void onUnload() {
                                }

                                @Override // X.InterfaceC1613670rz8
                                public final ViewGroup getContainer() {
                                    View view = this.LIZ.c;
                                    if (view instanceof ViewGroup) {
                                        return (ViewGroup) view;
                                    }
                                    return null;
                                }
                            });
                            c1613580ryz.LIZJ();
                            c1613580ryz.LIZLLL(anchorTabLabel);
                            this.h = c1613580ryz;
                            LJIILL("poi");
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, iRoom);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                        this.i = "";
                    }
                };
            case 8:
                return new C1612220rwn(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 9:
                return new C1612350rx0(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 10:
                return new C1612360rx1(dataCenter, C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent), iRoom);
            case 11:
                final View viewLIZ = C1612400rx5.LIZ(zIsMiddlewareAnchor, i, dataCenter, tabParent);
                return new CommonTabHolder(dataCenter, viewLIZ, iRoom) { // from class: X.0rx4
                    public static final /* synthetic */ int i = 0;
                    public TextView h;

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIJ() {
                        LJIILL("");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._10d_res_0x7f0ab5e8);
                        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
                        String str;
                        AnchorTabLabel anchorTabLabel;
                        TextView textView = this.h;
                        if (textView != null) {
                            IRoom iRoom2 = this.a;
                            if (iRoom2 != null && (anchorTabLabel = iRoom2.getAnchorTabLabel()) != null) {
                                str = anchorTabLabel.content;
                            } else {
                                str = null;
                            }
                            textView.setText(str);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter, viewLIZ, iRoom);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(viewLIZ, "itemView");
                    }
                };
            default:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("不符合预期的itemType：");
                sb2.append(i2);
                sb2.append(", tabLine:");
                sb2.append(i);
                ALogger.e("TabHelper", StringBuilderCache.release(sb2));
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(tabParent.getContext()), R.layout.__res_0x7f0d4321, tabParent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                return new CommonTabHolder(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, iRoom) { // from class: X.0rx3
                    public int h;

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
                    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final int LIZIZ() {
                        return this.h;
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final C1613940rzZ LIZ() {
                        return new C1613940rzZ();
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final boolean LJ() {
                        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false);
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final InterfaceC1613910rzW LJFF() {
                        return new AudienceCommonNextTabExecutor();
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final void LIZJ(int i6) {
                        this.h = i6;
                    }

                    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
                    public final boolean LIZLLL(InterfaceC1613350ryc interfaceC1613350ryc) {
                        return interfaceC1613350ryc instanceof C1613260ryT;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(dataCenter, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, iRoom);
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                    }
                };
        }
    }

    @JvmStatic
    public static final List<InterfaceC1613160ryJ<C1613040ry7>> LIZIZ(int i, int i2, Context context, DataCenter dataCenter, C1627510sLS c1627510sLS, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        List<InterfaceC1612910rxu<C1613040ry7>> list = LIZLLL;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1613160ryJ interfaceC1613160ryJLIZ = ((InterfaceC1612910rxu) it.next()).LIZ(i, i2, dataCenter, c1627510sLS, iRoom);
            if (interfaceC1613160ryJLIZ != null) {
                arrayList.add(interfaceC1613160ryJLIZ);
            }
        }
        return arrayList;
    }
}
