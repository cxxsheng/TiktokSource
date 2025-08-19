package X;

import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.profit.redpacket.RedPacketDressType;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.live.profit.redpacket.RedPacketUtilsKt;
import com.bytedance.android.live.profit.redpacket.model.ILuckyBoxResponseData;
import com.bytedance.android.live.profit.redpacket.model.IMetaDescription;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revenue.model.extension.IMainUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17SS, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SS {
    public static final void LIZJ(C17SA iconState, C17QR redPacketDressService, RedPacketDressType dressType) {
        Intrinsics.checkNotNullParameter(iconState, "iconState");
        Intrinsics.checkNotNullParameter(redPacketDressService, "redPacketDressService");
        Intrinsics.checkNotNullParameter(dressType, "dressType");
    }

    public static final List<IImageModel> LIZ(List<String> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(obj));
                arrayList.add(iImageModel);
            }
            return arrayList;
        }
        return null;
    }

    public static final void LIZLLL(ViewGroup viewGroup, C17SA state, C17QR redPacketDressService) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(redPacketDressService, "redPacketDressService");
        if (viewGroup != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ao2)) != null) {
            LIZJ(state, redPacketDressService, RedPacketDressType.ShortTouchWaitingPng);
            ImageUtil.LJ(imageView, null, 0);
        }
    }

    public static final Uri LIZIZ(IRoom iRoom, C17SY c17sy, Long l, String openTime) {
        LiveMode streamType;
        String str;
        Long lValueOf;
        Integer numValueOf;
        ArrayList arrayList;
        Boolean boolValueOf;
        String str2;
        Long lValueOf2;
        Integer numValueOf2;
        String str3;
        Long lValueOf3;
        Long lValueOf4;
        Long lValueOf5;
        ILuckyBoxResponseData iLuckyBoxResponseData;
        int iLIZ;
        IBaseUser iBaseUser;
        C21075617St c21075617St;
        C21075617St c21075617St2;
        List<C21074517Si> list;
        IMainRoom iMainRoomLIZJ;
        Intrinsics.checkNotNullParameter(openTime, "openTime");
        Object obj = C0C7G.LIZIZ(iRoom).get("interact_function");
        String str4 = "";
        if (obj == null) {
            obj = "";
        }
        Pair[] pairArr = new Pair[4];
        if (iRoom != null) {
            streamType = iRoom.getStreamType();
        } else {
            streamType = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
        pairArr[1] = TuplesKt.to("interact_function", obj);
        if (iRoom == null || (iMainRoomLIZJ = C1647210srE.LIZJ(iRoom)) == null || iMainRoomLIZJ.getOfficialChannelInfo() == null) {
            str = "";
        } else {
            str = "carousel";
        }
        pairArr[2] = TuplesKt.to("room_type", str);
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        pairArr[3] = TuplesKt.to("from_room_id", String.valueOf(lValueOf));
        Map m2 = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNullParameter(m2, "m");
        Pair[] pairArr2 = new Pair[11];
        if (c17sy != null) {
            numValueOf = Integer.valueOf(c17sy.LJIIIZ);
        } else {
            numValueOf = null;
        }
        pairArr2[0] = TuplesKt.to("diamond_count", String.valueOf(numValueOf));
        Gson gson = GsonHelper.get();
        if (c17sy != null && (list = c17sy.LJIIJ) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(RedPacketUtilsKt.LJII((C21074517Si) it.next()));
            }
        } else {
            arrayList = null;
        }
        pairArr2[1] = TuplesKt.to("description_list", GsonProtectorUtils.toJson(gson, arrayList));
        if (c17sy != null) {
            boolValueOf = Boolean.valueOf(c17sy.LJIIL);
        } else {
            boolValueOf = null;
        }
        pairArr2[2] = TuplesKt.to("is_risky_owner", String.valueOf(boolValueOf));
        if (c17sy == null || (str2 = c17sy.LJIILIIL) == null) {
            str2 = "";
        }
        pairArr2[3] = TuplesKt.to("activity_id", str2);
        if (c17sy != null) {
            lValueOf2 = Long.valueOf(c17sy.LJIIIIZZ);
        } else {
            lValueOf2 = null;
        }
        pairArr2[4] = TuplesKt.to("business_type", String.valueOf(lValueOf2));
        if (c17sy != null) {
            numValueOf2 = Integer.valueOf(c17sy.LJII);
        } else {
            numValueOf2 = null;
        }
        pairArr2[5] = TuplesKt.to("box_type", String.valueOf(numValueOf2));
        if (c17sy != null) {
            str3 = c17sy.LIZ;
        } else {
            str3 = null;
        }
        pairArr2[6] = TuplesKt.to("box_id", String.valueOf(str3));
        pairArr2[7] = TuplesKt.to("count_down", String.valueOf(l));
        if (c17sy != null && (c21075617St2 = c17sy.LIZJ) != null) {
            lValueOf3 = Long.valueOf(c21075617St2.a);
        } else {
            lValueOf3 = null;
        }
        pairArr2[8] = TuplesKt.to("send_time", String.valueOf(lValueOf3));
        if (c17sy != null && (c21075617St = c17sy.LIZLLL) != null) {
            lValueOf4 = Long.valueOf(c21075617St.a / C21075617St.c);
        } else {
            lValueOf4 = null;
        }
        pairArr2[9] = TuplesKt.to("delay_time", String.valueOf(lValueOf4));
        if (iRoom != null) {
            lValueOf5 = Long.valueOf(iRoom.getRoomId());
        } else {
            lValueOf5 = null;
        }
        pairArr2[10] = TuplesKt.to("room_id", String.valueOf(lValueOf5));
        m2.putAll(MapsKt__MapsKt.mutableMapOf(pairArr2));
        if (c17sy != null && (iBaseUser = c17sy.LJI) != null) {
            String idString = iBaseUser.getIdString();
            if (idString == null) {
                idString = "";
            }
            m2.put("sender_id", idString);
            String secUid = iBaseUser.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            m2.put("sender_sec_uid", secUid);
            String nickName = iBaseUser.getNickName();
            if (nickName != null) {
                str4 = nickName;
            }
            m2.put("sender_nick_name", str4);
            m2.put("sender_avtar_url", RedPacketUtilsKt.LJFF(iBaseUser.getAvatarThumb()));
        }
        Gson gson2 = GsonHelper.get();
        if (c17sy != null) {
            iLuckyBoxResponseData = (ILuckyBoxResponseData) ((FlexModel) C21248617yr.LIZLLL(ILuckyBoxResponseData.class));
            IBaseUser sender = c17sy.LJI;
            Intrinsics.checkNotNullParameter(sender, "sender");
            IBaseUser iBaseUser2 = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
            IMainUser iMainUser = (IMainUser) iBaseUser2.castToOrNull(IMainUser.class);
            IMainUser iMainUser2 = (IMainUser) sender.castToOrNull(IMainUser.class);
            if (iMainUser != null && iMainUser2 != null) {
                iMainUser.setId(iMainUser2.getId());
            }
            iBaseUser2.setIdString(sender.getIdString());
            iBaseUser2.setNickName(sender.getNickName());
            iBaseUser2.setAvatarThumbImplicit(sender.getAvatarThumb());
            iBaseUser2.setSecUid(sender.getSecUid());
            iBaseUser2.setFollowInfoExt(sender.getFollowInfo());
            iLuckyBoxResponseData.setUser(iBaseUser2);
            iLuckyBoxResponseData.setSendTime(c17sy.LIZJ.a);
            iLuckyBoxResponseData.setDelayTime(c17sy.LIZLLL.a / C21075617St.c);
            iLuckyBoxResponseData.setBoxType(c17sy.LJII);
            iLuckyBoxResponseData.setDiamondCount(c17sy.LJIIIZ);
            List<C21074517Si> list2 = c17sy.LJIIJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (C21074517Si description : list2) {
                Intrinsics.checkNotNullParameter(description, "description");
                IMetaDescription iMetaDescription = (IMetaDescription) ((FlexModel) C21248617yr.LIZLLL(IMetaDescription.class));
                iMetaDescription.setImage(description.LIZ);
                iMetaDescription.setText(description.LIZIZ);
                arrayList2.add(iMetaDescription);
            }
            iLuckyBoxResponseData.setDescriptionList(arrayList2);
            iLuckyBoxResponseData.setDisplayDuration(c17sy.LJFF.LIZJ(c17sy.LJ).a / C21075617St.c);
            iLuckyBoxResponseData.setRiskyOwner(c17sy.LJIIL);
        } else {
            iLuckyBoxResponseData = null;
        }
        m2.put("boxData", GsonProtectorUtils.toJson(gson2, iLuckyBoxResponseData));
        if (c17sy != null && c17sy.LJIIL) {
            m2.put("riskyAvatarUrl", C1430400nDX.LIZ((String) ((List) C17ST.LIZLLL.getValue(null, C17ST.LIZ[2])).get(Math.abs(c17sy.LJI.getIdString().hashCode()) % 10)));
            m2.put("riskyNickName", c17sy.LJI.getNickName());
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && !interfaceC1642330sjM.LJJJJZI()) {
            iLIZ = C1539540q3Z.LIZ(350.0f);
        } else {
            iLIZ = -1;
        }
        Uri uriBuild = Uri.parse(C1636420sZp.LIZIZ(RedPacketHybridService.f, m2)).buildUpon().appendQueryParameter("hybrid_type", "lynx").appendQueryParameter("open_time", openTime).appendQueryParameter("preset_width_px", String.valueOf(iLIZ)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
