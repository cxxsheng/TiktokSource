package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.16pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20937816pp {
    public final InterfaceC20923716nY LIZ;
    public final AnchorRtcConnectManager LIZIZ;
    public final C20937516pm LIZJ;
    public final C20937616pn LIZLLL;

    public final void LIZ() {
        InterfaceC20923716nY interfaceC20923716nY = this.LIZ;
        if (interfaceC20923716nY != null) {
            interfaceC20923716nY.LLIZ(this.LIZLLL);
        }
    }

    public static void LIZJ(String linkId) {
        C20923916na c20923916naLJJJZ;
        if (!C20982016wx.LIZIZ() && (c20923916naLJJJZ = C20901916k2.LJJJZ()) != null) {
            Intrinsics.checkNotNullParameter(linkId, "linkId");
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZLLL(jSONObject, "frame_uid", linkId);
            C20939316q4 c20939316q4LJIILL = c20923916naLJJJZ.LJIILL();
            if (c20939316q4LJIILL != null) {
                c20939316q4LJIILL.LJJJJJ("unexpected_first_frame_render", jSONObject, true);
            }
        }
    }

    public final boolean LIZIZ(String str) {
        if (!C20982016wx.LIZIZ()) {
            return false;
        }
        Map<Long, IPreRTCLinkUserInfo> value = this.LIZJ.al1().getValue();
        if (value != null) {
            Iterator<Map.Entry<Long, IPreRTCLinkUserInfo>> it = value.entrySet().iterator();
            while (it.hasNext()) {
                IPreRTCLinkUserInfo value2 = it.next().getValue();
                if (Intrinsics.areEqual(value2.getLinkmicIdStr(), str)) {
                    return C20940616qH.LIZLLL(value2);
                }
            }
        }
        if (C20936416pb.LIZ(str)) {
            return true;
        }
        if (!C20864816e3.LIZ() || C20905316ka.LIZ(str) == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.16pn] */
    public C20937816pp(InterfaceC20923716nY interfaceC20923716nY, AnchorRtcConnectManager rtcConnectionManager, C20937516pm rtcConnectModel) {
        Intrinsics.checkNotNullParameter(rtcConnectionManager, "rtcConnectionManager");
        Intrinsics.checkNotNullParameter(rtcConnectModel, "rtcConnectModel");
        this.LIZ = interfaceC20923716nY;
        this.LIZIZ = rtcConnectionManager;
        this.LIZJ = rtcConnectModel;
        this.LIZLLL = new C20914716m6() { // from class: X.16pn
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJFF() {
                String idStr;
                String string;
                String strLLJJIJI;
                InterfaceC1162204Zt<Long> channelId;
                IRoom room;
                InterfaceC20923716nY interfaceC20923716nY2 = this.a.LIZ;
                if (interfaceC20923716nY2 != null) {
                    interfaceC20923716nY2.LJFF();
                }
                PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIZ;
                Pair[] pairArr = new Pair[4];
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                String str = "";
                if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                pairArr[0] = TuplesKt.to("room_id", idStr);
                InterfaceC20893416if interfaceC20893416ifLJIJJ = C20901916k2.LJIJJ();
                if (interfaceC20893416ifLJIJJ != null && (channelId = interfaceC20893416ifLJIJJ.getChannelId()) != null) {
                    string = Long.valueOf(channelId.getValue().longValue()).toString();
                } else {
                    string = null;
                }
                pairArr[1] = TuplesKt.to("channel_id", string);
                pairArr[2] = TuplesKt.to("module", "MULTI_LINKER");
                InterfaceC20923716nY interfaceC20923716nY3 = this.a.LIZ;
                if (interfaceC20923716nY3 != null && (strLLJJIJI = interfaceC20923716nY3.LLJJIJI()) != null) {
                    str = strLLJJIJI;
                }
                pairArr[3] = TuplesKt.to("linker_session_id", str);
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, mapHashMapOf);
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void onUserJoined(String interactId) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                C20937516pm c20937516pm = this.a.LIZJ;
                ((InterfaceC1616790s4A) c20937516pm.i.LIZ(c20937516pm, C20937516pm.p[3])).LIZ(interactId);
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJII(long j, Exception exc) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rtc start failed ");
                sb.append(j);
                sb.append(' ');
                sb.append(exc);
                C21223317um.LIZJ(4, "ttlive_anchor_connect_mgr", StringBuilderCache.release(sb), null);
                this.a.LIZIZ.LJIILLIIL("startFailed", false);
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJJIL(String str, long j) {
                C20937716po c20937716po = this.a.LIZJ.e;
                c20937716po.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave ");
                sb.append(str);
                C21223317um.LJ("ttlive_anchor_connect_frame", StringBuilderCache.release(sb), null);
                TypeIntrinsics.asMutableMap(c20937716po.LIZJ).remove(str);
                c20937716po.LIZLLL();
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJIJI(String str, TextureView textureView, int i, int i2) {
                if (str != null && textureView != null) {
                    this.a.LIZJ.cl1(str, new C20938616px(textureView, this.a.LIZIZ(str)));
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) {
                if (str != null && surfaceView != null) {
                    this.a.LIZJ.cl1(str, new C20938416pv(surfaceView, this.a.LIZIZ(str)));
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJJIFFI(String str, TextureView textureView, int i, int i2) {
                if (str != null && textureView != null) {
                    this.a.LIZJ.dl1(str, new C20938616px(textureView, this.a.LIZIZ(str)));
                    this.a.getClass();
                    C20937816pp.LIZJ(str);
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
                if (str != null && surfaceView != null) {
                    this.a.LIZJ.dl1(str, new C20938416pv(surfaceView, this.a.LIZIZ(str)));
                    this.a.getClass();
                    C20937816pp.LIZJ(str);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LLLZLL(String str, C20993716yq c20993716yq, int i, int i2) {
                InterfaceC637280OsN interfaceC637280OsN = null;
                if (c20993716yq != null) {
                    Object obj = c20993716yq.LIZ;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (obj instanceof InterfaceC637280OsN) {
                            interfaceC637280OsN = obj;
                        }
                        interfaceC637280OsN = interfaceC637280OsN;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC637280OsN.class), c20993716yq.LIZIZ);
                        if (objLJ instanceof InterfaceC637280OsN) {
                            interfaceC637280OsN = objLJ;
                        }
                        interfaceC637280OsN = interfaceC637280OsN;
                    }
                }
                if (str != null && interfaceC637280OsN != null) {
                    this.a.LIZJ.cl1(str, new C20938516pw(interfaceC637280OsN, this.a.LIZIZ(str)));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LLLZZIL(String str, C20993716yq c20993716yq, int i, int i2) {
                InterfaceC637280OsN interfaceC637280OsN = null;
                if (c20993716yq != null) {
                    Object obj = c20993716yq.LIZ;
                    if (obj instanceof InterfaceC406280Fpf) {
                        if (obj instanceof InterfaceC637280OsN) {
                            interfaceC637280OsN = obj;
                        }
                        interfaceC637280OsN = interfaceC637280OsN;
                    } else {
                        Object objLJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LJ(Reflection.getOrCreateKotlinClass(InterfaceC637280OsN.class), c20993716yq.LIZIZ);
                        if (objLJ instanceof InterfaceC637280OsN) {
                            interfaceC637280OsN = objLJ;
                        }
                        interfaceC637280OsN = interfaceC637280OsN;
                    }
                }
                if (str != null && interfaceC637280OsN != null) {
                    this.a.LIZJ.dl1(str, new C20938516pw(interfaceC637280OsN, this.a.LIZIZ(str)));
                    this.a.getClass();
                    C20937816pp.LIZJ(str);
                }
            }
        };
    }
}
