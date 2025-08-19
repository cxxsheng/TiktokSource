package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.livelink.api.ILiveLinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.config.LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM;
import com.bytedance.android.livesdk.config.LIVE_SEI_UPDATE_INTERVAL;
import com.bytedance.android.livesdk.config.MULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT;
import com.bytedance.android.livesdk.config.TALK_ROOM_RTC_SEI_ENABLE;
import com.bytedance.android.livesdk.config.VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0COv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C317220COv {
    public final Context LIZ;
    public final C259820A0b LIZIZ;
    public final InterfaceC639450Ovs LIZJ;
    public InterfaceC313400CAd LIZLLL;
    public InterfaceC314190CDe LJ;
    public C645020PBp LJFF;
    public final Map<String, Integer> LJI;
    public final C317190COs LJII;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0COs] */
    public C317220COv(Context context, C259820A0b initRtcInfo) {
        InterfaceC639450Ovs value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initRtcInfo, "initRtcInfo");
        this.LIZ = context;
        this.LIZIZ = initRtcInfo;
        this.LJI = new HashMap();
        this.LJII = new C0CLV() { // from class: X.0COs
            @Override // X.C0CLV
            public final String LIZIZ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final void LIZJ(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLV
            public final String LIZLLL(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LJ(C0CAF params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final String LJFF(Map params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "";
            }

            @Override // X.C0CLV
            public final void LIZ(C641020OyP config) {
                Config.InteractMode interactModeLIZ;
                IRoom value2;
                Intrinsics.checkNotNullParameter(config, "config");
                final C317220COv c317220COv = this.LIZ;
                c317220COv.getClass();
                if (VOICE_CHAT_ROOM_INTERACT_MODE_ENABLE.INSTANCE.getValue().booleanValue()) {
                    interactModeLIZ = C314730CFg.LIZ(0);
                } else {
                    interactModeLIZ = Config.InteractMode.FM;
                }
                C645020PBp c645020PBp = new C645020PBp(new InterfaceC645010PBo() { // from class: X.0COu
                    @Override // X.InterfaceC645010PBo
                    public final List<Integer> A() {
                        return null;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final boolean G8() {
                        return false;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final int LJI() {
                        return 0;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final int LJLLILLLL() {
                        return 0;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final void R8(List<C641740OzZ> list) {
                    }

                    @Override // X.InterfaceC645010PBo
                    public final int a3() {
                        return -1;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final String y(String str) {
                        String str2 = c317220COv.LIZIZ.d;
                        if (str2 == null) {
                            return "";
                        }
                        return str2;
                    }

                    @Override // X.InterfaceC645010PBo
                    public final int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map) {
                        String userId;
                        if (map != null) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                C641740OzZ c641740OzZ = (C641740OzZ) it.next();
                                String str = C0C58.LJIIL().LJFF;
                                User user = C309360Bxj.LJIIJ().getUser();
                                if (user == null || (userId = user.getUserId()) == null) {
                                    userId = "";
                                }
                                map.put(c641740OzZ.LIZIZ, 0);
                                if (TextUtils.equals(str, c641740OzZ.LIZIZ)) {
                                    c641740OzZ.LIZ = 1;
                                    c641740OzZ.LJFF = 1.0d;
                                    c641740OzZ.LJI = 1.0d;
                                    c641740OzZ.LIZJ = userId;
                                    c641740OzZ.LIZLLL = 0.0d;
                                    c641740OzZ.LJ = 0.0d;
                                    c641740OzZ.LJII = 0;
                                } else {
                                    c641740OzZ.LIZ = 2;
                                    c641740OzZ.LJFF = 0.1d;
                                    c641740OzZ.LJI = 0.1d;
                                    c641740OzZ.LIZJ = userId;
                                    c641740OzZ.LIZLLL = 1.0d;
                                    c641740OzZ.LJ = 1.0d;
                                }
                            }
                        }
                        return 0;
                    }
                }, c317220COv.LJI);
                c317220COv.LJFF = c645020PBp;
                String str = c317220COv.LIZIZ.b;
                if (str == null) {
                    str = "";
                }
                config.LJJJLL = c645020PBp;
                config.LJJJLZIJ = "#322542";
                config.LIZIZ = c317220COv.LIZ;
                config.LIZLLL = str;
                config.LJJIIZI = 5;
                config.LJIIJ(C640880OyB.LJII);
                config.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
                config.LJIILJJIL = interactModeLIZ;
                config.LJJ = 300;
                config.LJIIJJI = Config.Character.ANCHOR;
                config.LJJJJZI = -1;
                Boolean value3 = TALK_ROOM_RTC_SEI_ENABLE.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                config.LJJIIZ = value3.booleanValue();
                config.LJJIIJZLJL = (int) LIVE_SEI_UPDATE_INTERVAL.INSTANCE.getValue().longValue();
                C645020PBp c645020PBp2 = c317220COv.LJFF;
                Intrinsics.checkNotNull(c645020PBp2);
                c645020PBp2.LIZIZ = config;
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                IBaseStreamUrl streamUrl = null;
                if (room != null) {
                    value2 = room.getValue();
                } else {
                    value2 = null;
                }
                InterfaceC314190CDe interfaceC314190CDe = c317220COv.LJ;
                if (interfaceC314190CDe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnchorVideoClient");
                    interfaceC314190CDe = null;
                }
                interfaceC314190CDe.setOutputFormat(3553);
                if (value2 != null) {
                    streamUrl = value2.getStreamUrl();
                }
                Intrinsics.checkNotNull(streamUrl);
                config.LJJJLIIL = streamUrl.getRtmpPushUrl();
                Config.MixStreamType mixStreamType = Config.MixStreamType.SERVER_MIX;
                config.LJJIJIIJI = mixStreamType;
                config.LJIIJ = Config.Type.VIDEO;
                if (LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM.INSTANCE.getValue().booleanValue()) {
                    Boolean value4 = LIVE_CONTROL_CLIENT_MIX_STREAM_CONFIG.INSTANCE.getValue();
                    config.LJJIJIL = false;
                    if (value4.booleanValue()) {
                        mixStreamType = Config.MixStreamType.CLIENT_MIX;
                    }
                    config.LJJIJIIJI = mixStreamType;
                }
                if (C309450Bxs.LIZ()) {
                    config.LJJIZ = true;
                    C0CB7.LJJJJL(true);
                } else {
                    C0CB7.LJJJJL(false);
                }
                if (MULTI_LINK_AUDIENCE_RTC_RENDER_YUV_OPT.INSTANCE.getValue().booleanValue()) {
                    config.LJJLIIIJJI = 1;
                }
                C645020PBp c645020PBp3 = c317220COv.LJFF;
                Intrinsics.checkNotNull(c645020PBp3);
                c645020PBp3.LIZIZ = config;
            }
        };
        this.LIZLLL = ((ILiveLinkService) ServiceManager.LJIIJ(ILiveLinkService.class)).createMultiLinkService(context, C307660Buz.LIZLLL());
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream = C309360Bxj.LJIIJ().getLiveStream();
        if (liveStream != null) {
            value = liveStream.getValue();
        } else {
            value = null;
        }
        this.LIZJ = value;
    }
}
