package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiCreator;
import com.bytedance.android.live.liveinteract.api.utils.StringEscapeUtils;
import com.bytedance.android.live.liveinteract.plantform.spatial.SpatialAudioStrategyManager;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.model.SpatialPosition;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0PBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645020PBp implements InterfaceC641520OzD {
    public InterfaceC645010PBo LIZ;
    public Config LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final CheckLinkIdUtils LIZLLL;
    public boolean LJ;
    public final Map<String, Integer> LJFF;
    public Integer LJI;

    public C645020PBp(InterfaceC645010PBo interfaceC645010PBo, Map<String, Integer> map) {
        ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        CheckLinkIdUtils checkLinkIdUtils = new CheckLinkIdUtils();
        this.LIZLLL = checkLinkIdUtils;
        this.LJ = false;
        this.LJFF = new HashMap();
        this.LJI = 5;
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        KtvCommonSettingHelper.LIZ(null);
        this.LIZ = interfaceC645010PBo;
        checkLinkIdUtils.LIZLLL("rtc_init");
        this.LIZJ = map;
    }

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        if (!C0PP1.LJ(this.LIZ.LJLLILLLL())) {
            return false;
        }
        C314360CDv c314360CDv = SpatialAudioStrategyManager.LIZIZ;
        SpatialPosition spatialPositionLIZ = c314360CDv.LIZ().LIZ(this.LIZ.LJLLILLLL());
        c641810Ozg.LIZ = spatialPositionLIZ.getX();
        c641810Ozg.LIZIZ = spatialPositionLIZ.getY();
        c641810Ozg.LIZJ = spatialPositionLIZ.getZ();
        C641880Ozn c641880OznLIZIZ = c314360CDv.LIZ().LIZIZ(this.LIZ.LJLLILLLL());
        c641880Ozn.LIZ = c641880OznLIZIZ.LIZ;
        c641880Ozn.LIZIZ = c641880OznLIZIZ.LIZIZ;
        c641880Ozn.LIZJ = c641880OznLIZIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMixSpatialAudio SpatialStrategyId : ");
        sb.append(this.LIZ.LJLLILLLL());
        sb.append(" listenerPos :");
        sb.append(spatialPositionLIZ.toString());
        ALogger.d("SpatialAudio_RadioStreamMixer", StringBuilderCache.release(sb));
        return true;
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<C641740OzZ> list) {
        Map<String, Integer> map;
        C0C58.LJIIL();
        int iLJI = this.LIZ.LJI();
        if (ArraysKt___ArraysKt.contains((Integer[]) C0Q6W.LLLZL.getValue(null, C0Q6W.LIZ[214]), Integer.valueOf(C309430Bxq.LJ()))) {
            map = new HashMap<>();
        } else {
            map = this.LJFF;
        }
        if (map != null) {
            map.clear();
        }
        boolean zLJIJI = C309430Bxq.LJIJI();
        C309430Bxq.LJIILIIL();
        String strLJFF = C309430Bxq.LJFF();
        String strY = this.LIZ.y(strLJFF);
        if (zLJIJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mixStream singer:");
            sb.append(strLJFF);
            sb.append(" ");
            sb.append(strY);
            sb.append(" w=");
            sb.append(i);
            sb.append(" h=");
            sb.append(i2);
            ALogger.i("ttlive_link_rtc", StringBuilderCache.release(sb));
        }
        if (C0CBY.Zk1() != null && C0CBY.Zk1().al1() != null && C0CBY.Zk1().al1().getValue() != null && C0CBY.Zk1().al1().getValue().intValue() != this.LIZ.LJLLILLLL()) {
            C0CBY.Zk1().al1().setValue(Integer.valueOf(this.LIZ.LJLLILLLL()));
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsPushingExternalVideo = ((IKtvService) ServiceManager.getService(IKtvService.class)).isPushingExternalVideo();
        if (interfaceC1162204ZtIsPushingExternalVideo != null) {
            interfaceC1162204ZtIsPushingExternalVideo.getValue().booleanValue();
        }
        if (this.LJI.intValue() > 0) {
            this.LJI = Integer.valueOf(this.LJI.intValue() - 1);
        }
        this.LIZ.LJJJJLI(list, map);
        this.LIZ.R8(list);
        this.LIZLLL.LIZ(list);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveSeiCreator.LIZIZ(list, this.LIZJ, this.LIZIZ, map, C0C58.LJIIL().getChannelId(), iLJI, this.LIZ.G8(), this.LIZ.a3(), this.LIZ.A(), -1));
        if (StringEscapeUtils.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).length() >= 950 && !this.LJ) {
            HashMap map2 = new HashMap();
            map2.put("sei", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C0CF8.LJIJJ("sei_too_long", map2, C0C58.LJIIL(), true);
            this.LJ = true;
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
