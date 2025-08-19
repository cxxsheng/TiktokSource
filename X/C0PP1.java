package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.model.DynamicSpatialAudioPositionContent;
import com.bytedance.android.livesdk.model.NormalSpatialAudioPositionContent;
import com.bytedance.android.livesdk.model.SpatialAudioHumanOrientation;
import com.bytedance.android.livesdk.model.SpatialAudioListenerPositionConfig;
import com.bytedance.android.livesdk.model.SpatialAudioPositionConfig;
import com.bytedance.android.livesdk.model.SpatialAudioSpeakPositionConfig;
import com.bytedance.android.livesdk.model.SpatialOrientation;
import com.bytedance.android.livesdk.model.SpatialPosition;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0PP1, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PP1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final SpatialPosition LIZIZ(int i) {
        SpatialPosition spatialPosition;
        SpatialAudioPositionConfig spatialAudioPositionConfig;
        HashMap<Integer, SpatialAudioPositionConfig> spatialAudioListenerPositionConfigByLayout = ((SpatialAudioListenerPositionConfig) C0Q6W.x0.getValue(null, C0Q6W.LIZ[307])).getSpatialAudioListenerPositionConfigByLayout();
        if (spatialAudioListenerPositionConfigByLayout == null || (spatialAudioPositionConfig = spatialAudioListenerPositionConfigByLayout.get(Integer.valueOf(i))) == null || (spatialPosition = spatialAudioPositionConfig.getPosition()) == null) {
            spatialPosition = new SpatialPosition(0, 0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
        return new SpatialPosition(spatialPosition.getX(), spatialPosition.getY(), spatialPosition.getZ());
    }

    @JvmStatic
    public static final Object LIZJ(int i) {
        HashMap<Integer, HashMap<Integer, SpatialPosition>> spatialAudioSpeakPositionConfigByLayout;
        ReadOnlyProperty readOnlyProperty = C0Q6W.u0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        SpatialAudioSpeakPositionConfig spatialAudioSpeakPositionConfig = (SpatialAudioSpeakPositionConfig) readOnlyProperty.getValue(null, kPropertyArr[304]);
        if (i != 2) {
            if (i != 6) {
                NormalSpatialAudioPositionContent normalSpatialAudioPositionContent = ((SpatialAudioSpeakPositionConfig) readOnlyProperty.getValue(null, kPropertyArr[304])).getNormalSpatialAudioPositionContent();
                if (normalSpatialAudioPositionContent == null || (spatialAudioSpeakPositionConfigByLayout = normalSpatialAudioPositionContent.getSpatialAudioSpeakPositionConfigByLayout()) == null) {
                    return null;
                }
                return spatialAudioSpeakPositionConfigByLayout.get(Integer.valueOf(i));
            }
            DynamicSpatialAudioPositionContent videoDynamicFloatSpatialAudioPositionContent = spatialAudioSpeakPositionConfig.getVideoDynamicFloatSpatialAudioPositionContent();
            if (videoDynamicFloatSpatialAudioPositionContent == null) {
                return null;
            }
            return videoDynamicFloatSpatialAudioPositionContent.getSpatialAudioSpeakPositionConfigByGuestNumber();
        }
        DynamicSpatialAudioPositionContent videoDynamicEqualSpatialAudioPositionContent = spatialAudioSpeakPositionConfig.getVideoDynamicEqualSpatialAudioPositionContent();
        if (videoDynamicEqualSpatialAudioPositionContent == null) {
            return null;
        }
        return videoDynamicEqualSpatialAudioPositionContent.getSpatialAudioSpeakPositionConfigByGuestNumber();
    }

    @JvmStatic
    public static final String LIZLLL(String str) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        IBaseUser iBaseUserO;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter3;
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ == null || (linkUserInfoCenter3 = interfaceC309910BycLIZ.getLinkUserInfoCenter()) == null || (iBaseUserO = linkUserInfoCenter3.O(str)) == null) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if ((interfaceC309820ByTLIZ == null || (linkUserInfoCenter2 = interfaceC309820ByTLIZ.getLinkUserInfoCenter()) == null || (iBaseUserO = linkUserInfoCenter2.O(str)) == null) && ((linkUserInfoCenter = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getLinkUserInfoCenter()) == null || (iBaseUserO = linkUserInfoCenter.O(str)) == null)) {
                return "";
            }
        }
        return iBaseUserO.getIdString();
    }

    @JvmStatic
    public static final C641880Ozn LIZ(int i) {
        SpatialAudioHumanOrientation spatialAudioHumanOrientation;
        float x;
        float y;
        float z;
        float x2;
        float y2;
        float z2;
        float x3;
        SpatialAudioPositionConfig spatialAudioPositionConfig;
        HashMap<Integer, SpatialAudioPositionConfig> spatialAudioListenerPositionConfigByLayout = ((SpatialAudioListenerPositionConfig) C0Q6W.x0.getValue(null, C0Q6W.LIZ[307])).getSpatialAudioListenerPositionConfigByLayout();
        if (spatialAudioListenerPositionConfigByLayout == null || (spatialAudioPositionConfig = spatialAudioListenerPositionConfigByLayout.get(Integer.valueOf(i))) == null || (spatialAudioHumanOrientation = spatialAudioPositionConfig.getOrientation()) == null) {
            spatialAudioHumanOrientation = new SpatialAudioHumanOrientation(new SpatialOrientation(1.0f, 0.0f, 0.0f), new SpatialOrientation(0.0f, 1.0f, 0.0f), new SpatialOrientation(0.0f, 0.0f, 1.0f));
        }
        C641880Ozn c641880Ozn = new C641880Ozn();
        SpatialOrientation forward = spatialAudioHumanOrientation.getForward();
        float z3 = 1.0f;
        if (forward != null) {
            x = forward.getX();
        } else {
            x = 1.0f;
        }
        SpatialOrientation forward2 = spatialAudioHumanOrientation.getForward();
        float y3 = 0.0f;
        if (forward2 != null) {
            y = forward2.getY();
        } else {
            y = 0.0f;
        }
        SpatialOrientation forward3 = spatialAudioHumanOrientation.getForward();
        if (forward3 != null) {
            z = forward3.getZ();
        } else {
            z = 0.0f;
        }
        c641880Ozn.LIZ = new C641800Ozf(x, y, z);
        SpatialOrientation right = spatialAudioHumanOrientation.getRight();
        if (right != null) {
            x2 = right.getX();
        } else {
            x2 = 0.0f;
        }
        SpatialOrientation right2 = spatialAudioHumanOrientation.getRight();
        if (right2 != null) {
            y2 = right2.getY();
        } else {
            y2 = 1.0f;
        }
        SpatialOrientation right3 = spatialAudioHumanOrientation.getRight();
        if (right3 != null) {
            z2 = right3.getZ();
        } else {
            z2 = 0.0f;
        }
        c641880Ozn.LIZIZ = new C641800Ozf(x2, y2, z2);
        SpatialOrientation up = spatialAudioHumanOrientation.getUp();
        if (up != null) {
            x3 = up.getX();
        } else {
            x3 = 0.0f;
        }
        SpatialOrientation up2 = spatialAudioHumanOrientation.getUp();
        if (up2 != null) {
            y3 = up2.getY();
        }
        SpatialOrientation up3 = spatialAudioHumanOrientation.getUp();
        if (up3 != null) {
            z3 = up3.getZ();
        }
        c641880Ozn.LIZJ = new C641800Ozf(x3, y3, z3);
        return c641880Ozn;
    }

    @JvmStatic
    public static final boolean LJ(int i) {
        Integer numValueOf;
        Map<String, String> anchorABMap;
        String str;
        IRoom value;
        String strLIZLLL = null;
        Double d = (Double) ((Map) C0Q6W.w0.getValue(null, C0Q6W.LIZ[306])).get(String.valueOf(i));
        if (d != null) {
            numValueOf = Integer.valueOf((int) d.doubleValue());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    anchorABMap = value.getAnchorABMap();
                } else {
                    anchorABMap = null;
                }
                C0PPB c0ppb = SpatialAudioStrategyManager.LIZIZ.LIZ().LIZ.get(Integer.valueOf(i));
                if (c0ppb != null) {
                    strLIZLLL = c0ppb.LIZLLL();
                }
                if (anchorABMap == null || (str = anchorABMap.get(strLIZLLL)) == null || Integer.parseInt(str) != 1) {
                    return false;
                }
                return true;
            }
            if (numValueOf.intValue() != 1 && numValueOf.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LJFF(C641740OzZ region, int i, int i2, int i3) {
        String value;
        boolean z;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        Intrinsics.checkNotNullParameter(region, "region");
        if (!LJ(i2)) {
            region.LIZ(Boolean.FALSE);
            return;
        }
        String ktvRoomCurrentSingerIdStr = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdStr();
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSpatialAudioInfoToRegionForMixStream singerId ");
        sb.append(ktvRoomCurrentSingerIdStr);
        sb.append(" orderSingerId : ");
        sb.append(value);
        C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
        ktvRoomCurrentSingerIdStr.toString();
        if (!Intrinsics.areEqual(ktvRoomCurrentSingerIdStr, LIZLLL(region.LIZIZ)) && !Intrinsics.areEqual(value, LIZLLL(region.LIZIZ))) {
            z = true;
        } else {
            z = false;
        }
        region.LIZ(Boolean.valueOf(z));
        SpatialPosition spatialPositionLIZJ = SpatialAudioStrategyManager.LIZIZ.LIZ().LIZJ(null, i2, i3, i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mixStream position: ");
        sb2.append(i3);
        sb2.append(" enable ");
        sb2.append(z);
        sb2.append(" posX == ");
        sb2.append(spatialPositionLIZJ.getX());
        sb2.append(" posY == ");
        sb2.append(spatialPositionLIZJ.getY());
        sb2.append(" posZ == ");
        sb2.append(spatialPositionLIZJ.getZ());
        C314710CFe.LIZ("BaseMultiLinkWindowManager", StringBuilderCache.release(sb2));
        region.LIZIZ(spatialPositionLIZJ.getX(), spatialPositionLIZJ.getY(), spatialPositionLIZJ.getZ());
    }
}
