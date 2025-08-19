package com.bytedance.android.live.broadcast.preview;

import X.C062K;
import X.C1440740nUD;
import X.C1442240nWd;
import X.C1445510nbu;
import X.C1445680ncB;
import X.C1445810ncO;
import X.C1446400ndL;
import X.C1463560o51;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C303170Bnk;
import X.C941030aUE;
import X.C945150aas;
import X.C951570alE;
import X.C966100b8f;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445660nc9;
import X.InterfaceC1447000neJ;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.Game;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.model.GameDisplayRatio;
import com.bytedance.android.live.broadcast.model.VideoInteractMode;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.model.RoomTag;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.model.XTCategory;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class StartLiveViewModel extends PreviewDataContext implements InterfaceC1445660nc9 {
    public static final C1445680ncB A4;
    public static final /* synthetic */ KProperty<Object>[] B4;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE C1;
    public final C951570alE C2;
    public final C951570alE C3;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final C951570alE G;
    public final C951570alE G2;
    public final C951570alE G3;
    public final C951570alE H;
    public final C951570alE H0;
    public final C951570alE H1;
    public final C951570alE H2;
    public final C951570alE H3;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f5614J;
    public final C951570alE K;
    public final C951570alE L;
    public final C951570alE L0;
    public final C951570alE L1;
    public final C951570alE M;
    public final C951570alE N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f5615O;
    public final C951570alE P;
    public final C951570alE P0;
    public final C951570alE P1;
    public final C951570alE P2;
    public final C951570alE P3;
    public final C951570alE Q;
    public final C951570alE R;
    public final Lazy S;
    public final C951570alE T;
    public final C951570alE T1;
    public final C951570alE T2;
    public final C951570alE U;
    public final C951570alE V;
    public final C951570alE V0;
    public final C951570alE V1;
    public final C951570alE V2;
    public final C951570alE V3;
    public final C951570alE W;

    /* renamed from: X, reason: collision with root package name */
    public final C951570alE f5616X;

    /* renamed from: Y, reason: collision with root package name */
    public final C951570alE f5617Y;
    public final C951570alE Z;
    public final C951570alE b1;
    public final C951570alE b2;
    public final C951570alE b4;
    public final InterfaceC1445660nc9 e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE g1;
    public final C951570alE g2;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE k4;
    public final C951570alE l;
    public final C951570alE l4;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5618m;
    public final C951570alE m4;
    public final C951570alE n;
    public final C951570alE n4;
    public final C951570alE o;
    public final C951570alE o3;
    public final C951570alE o4;
    public final C951570alE p;
    public final C951570alE p1;
    public final C951570alE p2;
    public final C951570alE p4;
    public final C951570alE q;
    public final C951570alE q4;
    public final C951570alE r;
    public final C951570alE r4;
    public final C951570alE s;
    public final C951570alE s4;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5619t;
    public final C951570alE t4;
    public final C951570alE u;
    public final C951570alE u1;
    public final C951570alE u2;
    public final C951570alE u4;
    public final C951570alE v;
    public final C951570alE v1;
    public final C951570alE v2;
    public final C951570alE v4;
    public final C951570alE w;
    public final C951570alE w4;
    public final C951570alE x;
    public final C951570alE x1;
    public final C951570alE x2;
    public final C951570alE x4;
    public final C951570alE y;
    public final C951570alE y1;
    public final C951570alE y2;
    public final C951570alE y4;
    public final C951570alE z;
    public final C951570alE z4;

    @Override // X.InterfaceC1445660nc9
    public final void B51() {
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.B51();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void Jh() {
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.Jh();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void mc1() {
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.mc1();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void mk1() {
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.mk1();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void u10() {
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.u10();
        }
    }

    public final InterfaceC1162204Zt<Long> Al1() {
        return (InterfaceC1162204Zt) this.w4.LIZ(this, B4[96]);
    }

    public final InterfaceC1162204Zt<List<Integer>> Bl1() {
        return (InterfaceC1162204Zt) this.P3.LIZ(this, B4[81]);
    }

    public final InterfaceC1162204Zt<Integer> Cl1() {
        return (InterfaceC1162204Zt) this.H3.LIZ(this, B4[80]);
    }

    public final InterfaceC1162704Zy<String> Dl1() {
        return (InterfaceC1162704Zy) this.o4.LIZ(this, B4[88]);
    }

    public final InterfaceC1162204Zt<Integer> El1() {
        return (InterfaceC1162204Zt) this.T2.LIZ(this, B4[75]);
    }

    public final InterfaceC1162204Zt<Integer> Fl1() {
        return (InterfaceC1162204Zt) this.H2.LIZ(this, B4[73]);
    }

    public final InterfaceC1162704Zy<ArrayList<Integer>> Gl1() {
        return (InterfaceC1162704Zy) this.g1.LIZ(this, B4[52]);
    }

    public final InterfaceC1162204Zt<C1442240nWd> Hl1() {
        return (InterfaceC1162204Zt) this.q.LIZ(this, B4[11]);
    }

    public final InterfaceC1162704Zy<C1445810ncO> Il1() {
        return (InterfaceC1162704Zy) this.f5615O.LIZ(this, B4[36]);
    }

    public final InterfaceC1162704Zy<Boolean> Jl1() {
        return (InterfaceC1162704Zy) this.K.LIZ(this, B4[32]);
    }

    public final InterfaceC1162204Zt<Integer> Kl1() {
        return (InterfaceC1162204Zt) this.M.LIZ(this, B4[34]);
    }

    public final InterfaceC1162704Zy<Long> Ll1() {
        return (InterfaceC1162704Zy) this.L.LIZ(this, B4[33]);
    }

    public final InterfaceC1162704Zy<C1463560o51> Ml1() {
        return (InterfaceC1162704Zy) this.f5614J.LIZ(this, B4[31]);
    }

    public final InterfaceC1162204Zt<Integer> Nl1() {
        return (InterfaceC1162204Zt) this.C1.LIZ(this, B4[58]);
    }

    public final InterfaceC1162204Zt<String> Ol1() {
        return (InterfaceC1162204Zt) this.x1.LIZ(this, B4[56]);
    }

    public final InterfaceC1162204Zt<String> Pl1() {
        return (InterfaceC1162204Zt) this.Q.LIZ(this, B4[38]);
    }

    public final InterfaceC1162204Zt<Boolean> Ql1() {
        return (InterfaceC1162204Zt) this.l4.LIZ(this, B4[85]);
    }

    public final InterfaceC1162204Zt<Integer> Rl1() {
        return (InterfaceC1162204Zt) this.P1.LIZ(this, B4[61]);
    }

    public final InterfaceC1162204Zt<VideoInteractMode> Sl1() {
        return (InterfaceC1162204Zt) this.x4.LIZ(this, B4[97]);
    }

    public final InterfaceC1162204Zt<Boolean> Tl1() {
        return (InterfaceC1162204Zt) this.V3.LIZ(this, B4[82]);
    }

    public final InterfaceC1162204Zt<String> Ul1() {
        return (InterfaceC1162204Zt) this.A.LIZ(this, B4[22]);
    }

    public final InterfaceC1702406ep<PreviewSourceParam> Vl1() {
        return (InterfaceC1702406ep) this.B.LIZ(this, B4[23]);
    }

    public final InterfaceC1162204Zt<C966100b8f> Wl1() {
        return (InterfaceC1162204Zt) this.y1.LIZ(this, B4[57]);
    }

    public final InterfaceC1162204Zt<Message> Xl1() {
        return (InterfaceC1162204Zt) this.T.LIZ(this, B4[40]);
    }

    public final InterfaceC1162204Zt<String> Yl1() {
        return (InterfaceC1162204Zt) this.G3.LIZ(this, B4[79]);
    }

    public final InterfaceC1162704Zy<Boolean> Zl1() {
        return (InterfaceC1162704Zy) this.k4.LIZ(this, B4[84]);
    }

    public final InterfaceC1702406ep<PreviewAudioInteractModeViewModel> al1() {
        return (InterfaceC1702406ep) this.H.LIZ(this, B4[29]);
    }

    public final InterfaceC1162204Zt<Long> am1() {
        return (InterfaceC1162204Zt) this.V2.LIZ(this, B4[76]);
    }

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.V0.LIZ(this, B4[50]);
    }

    public final InterfaceC1162204Zt<String> bm1() {
        return (InterfaceC1162204Zt) this.C3.LIZ(this, B4[78]);
    }

    public final InterfaceC1162704Zy<Challenge> cl1() {
        return (InterfaceC1162704Zy) this.E.LIZ(this, B4[26]);
    }

    public final InterfaceC1162204Zt<String> cm1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, B4[4]);
    }

    public final InterfaceC1162204Zt<C1440740nUD> dl1() {
        return (InterfaceC1162204Zt) this.V1.LIZ(this, B4[63]);
    }

    public final InterfaceC1162204Zt<Pair<LiveMode, List<RoomCreateInfo.ConfigItem>>> dm1() {
        return (InterfaceC1162204Zt) this.o3.LIZ(this, B4[77]);
    }

    public final InterfaceC1162204Zt<String> el1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, B4[2]);
    }

    public final InterfaceC1162704Zy<String> em1() {
        return (InterfaceC1162704Zy) this.p1.LIZ(this, B4[53]);
    }

    public final InterfaceC1162204Zt<C945150aas> fl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, B4[6]);
    }

    public final InterfaceC1162204Zt<HashMap<String, String>> fm1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, B4[20]);
    }

    public final InterfaceC1162204Zt<Room> getRoom() {
        return (InterfaceC1162204Zt) this.U.LIZ(this, B4[41]);
    }

    public final InterfaceC1162204Zt<Integer> gl1() {
        return (InterfaceC1162204Zt) this.f5618m.LIZ(this, B4[7]);
    }

    public final InterfaceC1162204Zt<Integer> gm1() {
        return (InterfaceC1162204Zt) this.b1.LIZ(this, B4[51]);
    }

    public final InterfaceC1162204Zt<Long> hl1() {
        return (InterfaceC1162204Zt) this.t4.LIZ(this, B4[93]);
    }

    public final InterfaceC1162704Zy<C1445810ncO> hm1() {
        return (InterfaceC1162704Zy) this.P.LIZ(this, B4[37]);
    }

    public final InterfaceC1162204Zt<CategoryNode> il1() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, B4[10]);
    }

    public final InterfaceC1162204Zt<Integer> im1() {
        return (InterfaceC1162204Zt) this.P0.LIZ(this, B4[49]);
    }

    public final InterfaceC1162204Zt<C062K> jl1() {
        return (InterfaceC1162204Zt) this.v1.LIZ(this, B4[55]);
    }

    public final InterfaceC1162204Zt<Long> jm1() {
        return (InterfaceC1162204Zt) this.G2.LIZ(this, B4[72]);
    }

    public final InterfaceC1162204Zt<CategoryNode> kl1() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, B4[18]);
    }

    public final InterfaceC1162204Zt<Long> km1() {
        return (InterfaceC1162204Zt) this.u2.LIZ(this, B4[67]);
    }

    public final InterfaceC1162704Zy<Challenge> ll1() {
        return (InterfaceC1162704Zy) this.G.LIZ(this, B4[28]);
    }

    public final InterfaceC1162204Zt<Boolean> lm1() {
        return (InterfaceC1162204Zt) this.f5617Y.LIZ(this, B4[45]);
    }

    public final InterfaceC1162204Zt<GameDisplayRatio> ml1() {
        return (InterfaceC1162204Zt) this.u.LIZ(this, B4[16]);
    }

    public final InterfaceC1162204Zt<Boolean> mm1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, B4[5]);
    }

    public final InterfaceC1162204Zt<Integer> nl1() {
        return (InterfaceC1162204Zt) this.f5619t.LIZ(this, B4[15]);
    }

    public final InterfaceC1162204Zt<Boolean> nm1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, B4[13]);
    }

    public final InterfaceC1162204Zt<Boolean> om1() {
        return (InterfaceC1162204Zt) this.b2.LIZ(this, B4[64]);
    }

    public final InterfaceC1162204Zt<Integer> pl1() {
        return (InterfaceC1162204Zt) this.x2.LIZ(this, B4[69]);
    }

    public final InterfaceC1162204Zt<Boolean> pm1() {
        return (InterfaceC1162204Zt) this.T1.LIZ(this, B4[62]);
    }

    public final InterfaceC1162204Zt<Boolean> ql1() {
        return (InterfaceC1162204Zt) this.g2.LIZ(this, B4[65]);
    }

    public final InterfaceC1162704Zy<Pair<Integer, Integer>> rl1() {
        return (InterfaceC1162704Zy) this.u1.LIZ(this, B4[54]);
    }

    public final InterfaceC1702406ep<String> sl1() {
        return (InterfaceC1702406ep) this.N.LIZ(this, B4[35]);
    }

    public final InterfaceC1162204Zt<Integer> tl1() {
        return (InterfaceC1162204Zt) this.H0.LIZ(this, B4[47]);
    }

    public final MutableLiveData<HashMap<String, String>> ul1() {
        return (MutableLiveData) this.S.getValue();
    }

    public final InterfaceC1162204Zt<Boolean> xl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, B4[1]);
    }

    public final InterfaceC1162204Zt<Long> yl1() {
        return (InterfaceC1162204Zt) this.C.LIZ(this, B4[24]);
    }

    public final InterfaceC1162204Zt<C1445510nbu> zl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, B4[0]);
    }

    public final InterfaceC1162204Zt<LiveMode> vl1() {
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null) {
            return previewWidgetContextLIZ.gl1();
        }
        return null;
    }

    public final String wl1() {
        if (mm1().getValue().booleanValue()) {
            return "daily";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    public static int ol1() {
        Integer numLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN.LIZ();
        if (numLIZ != null) {
            if (numLIZ.intValue() == 2) {
                return 3;
            }
            if (numLIZ != null && numLIZ.intValue() != 3 && numLIZ.intValue() == 1 && !LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ().booleanValue()) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StartLiveViewModel.class, "obsAuditStatusInfo", "getObsAuditStatusInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StartLiveViewModel.class, "locationChoose", "getLocationChoose()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StartLiveViewModel.class, "continueRoomStatus", "getContinueRoomStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StartLiveViewModel.class, "currentGame", "getCurrentGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StartLiveViewModel.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StartLiveViewModel.class, "isDailyType", "isDailyType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StartLiveViewModel.class, "cover", "getCover()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StartLiveViewModel.class, "coverStatus", "getCoverStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StartLiveViewModel.class, "roomTag", "getRoomTag()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StartLiveViewModel.class, "xtCategory", "getXtCategory()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StartLiveViewModel.class, "dyCategory", "getDyCategory()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StartLiveViewModel.class, "poiInfo", "getPoiInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(StartLiveViewModel.class, "currentOperationToolbarItem", "getCurrentOperationToolbarItem()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(StartLiveViewModel.class, "isLivePreviewPageShowing", "isLivePreviewPageShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(StartLiveViewModel.class, "enterPreviewPageTime", "getEnterPreviewPageTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(StartLiveViewModel.class, "gameOrientation", "getGameOrientation()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(StartLiveViewModel.class, "gameDiaplayRatio", "getGameDiaplayRatio()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(StartLiveViewModel.class, "enableGameRatio", "getEnableGameRatio()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(StartLiveViewModel.class, "gameCategory", "getGameCategory()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(StartLiveViewModel.class, "isCommodity", "isCommodity()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(StartLiveViewModel.class, "verifyParams", "getVerifyParams()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(StartLiveViewModel.class, "startLiveTime", "getStartLiveTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(StartLiveViewModel.class, "sourceParams", "getSourceParams()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(StartLiveViewModel.class, "sourceParamsV2", "getSourceParamsV2()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(StartLiveViewModel.class, "mAutoCover", "getMAutoCover()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(StartLiveViewModel.class, "coverUpload", "getCoverUpload()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(StartLiveViewModel.class, "challenge", "getChallenge()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(StartLiveViewModel.class, "liveCircle", "getLiveCircle()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(StartLiveViewModel.class, "gameChallenge", "getGameChallenge()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(StartLiveViewModel.class, "audioInteractModeViewModel", "getAudioInteractModeViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(StartLiveViewModel.class, "audioInteractModeViewModelIsReady", "getAudioInteractModeViewModelIsReady()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(StartLiveViewModel.class, "previewStreamInfo", "getPreviewStreamInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(StartLiveViewModel.class, "preScheduleByCdn", "getPreScheduleByCdn()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(StartLiveViewModel.class, "preScheduleNumber", "getPreScheduleNumber()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(StartLiveViewModel.class, "preScheduleErrorCode", "getPreScheduleErrorCode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(StartLiveViewModel.class, "lastResolutionKey", "getLastResolutionKey()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(StartLiveViewModel.class, "preBwProbeStreamInfo", "getPreBwProbeStreamInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(StartLiveViewModel.class, "videoProbeResult", "getVideoProbeResult()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(StartLiveViewModel.class, "resolutionSourceResult", "getResolutionSourceResult()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(StartLiveViewModel.class, "isLiveBroadcastActivity", "isLiveBroadcastActivity()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(StartLiveViewModel.class, "startLiveStatus", "getStartLiveStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(StartLiveViewModel.class, "room", "getRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(StartLiveViewModel.class, "banUserInfoResult", "getBanUserInfoResult()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(StartLiveViewModel.class, "continueRoom", "getContinueRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(StartLiveViewModel.class, "isContinueRoomFetched", "isContinueRoomFetched()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl45);
        PropertyReference1Impl propertyReference1Impl46 = new PropertyReference1Impl(StartLiveViewModel.class, "isCreateRoomChainRunning", "isCreateRoomChainRunning()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl46);
        PropertyReference1Impl propertyReference1Impl47 = new PropertyReference1Impl(StartLiveViewModel.class, "customGameName", "getCustomGameName()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl47);
        PropertyReference1Impl propertyReference1Impl48 = new PropertyReference1Impl(StartLiveViewModel.class, "linkMicScene", "getLinkMicScene()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl48);
        PropertyReference1Impl propertyReference1Impl49 = new PropertyReference1Impl(StartLiveViewModel.class, "linkMicPreviewInitApiException", "getLinkMicPreviewInitApiException()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl49);
        PropertyReference1Impl propertyReference1Impl50 = new PropertyReference1Impl(StartLiveViewModel.class, "videolinkMicUILayout", "getVideolinkMicUILayout()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl50);
        PropertyReference1Impl propertyReference1Impl51 = new PropertyReference1Impl(StartLiveViewModel.class, "audioLinkMicUILayout", "getAudioLinkMicUILayout()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl51);
        PropertyReference1Impl propertyReference1Impl52 = new PropertyReference1Impl(StartLiveViewModel.class, "videoLinkMicScene", "getVideoLinkMicScene()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl52);
        PropertyReference1Impl propertyReference1Impl53 = new PropertyReference1Impl(StartLiveViewModel.class, "playModes", "getPlayModes()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl53);
        PropertyReference1Impl propertyReference1Impl54 = new PropertyReference1Impl(StartLiveViewModel.class, "userType", "getUserType()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl54);
        PropertyReference1Impl propertyReference1Impl55 = new PropertyReference1Impl(StartLiveViewModel.class, "landScapeRatio", "getLandScapeRatio()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl55);
        PropertyReference1Impl propertyReference1Impl56 = new PropertyReference1Impl(StartLiveViewModel.class, "focusZoomRatio", "getFocusZoomRatio()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl56);
        PropertyReference1Impl propertyReference1Impl57 = new PropertyReference1Impl(StartLiveViewModel.class, "resolutionKey", "getResolutionKey()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl57);
        PropertyReference1Impl propertyReference1Impl58 = new PropertyReference1Impl(StartLiveViewModel.class, "starGraphTaskArgs", "getStarGraphTaskArgs()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl58);
        PropertyReference1Impl propertyReference1Impl59 = new PropertyReference1Impl(StartLiveViewModel.class, "propsActivityType", "getPropsActivityType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl59);
        PropertyReference1Impl propertyReference1Impl60 = new PropertyReference1Impl(StartLiveViewModel.class, "blockDetailInfo", "getBlockDetailInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl60);
        PropertyReference1Impl propertyReference1Impl61 = new PropertyReference1Impl(StartLiveViewModel.class, "previewToolbarItemState", "getPreviewToolbarItemState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl61);
        PropertyReference1Impl propertyReference1Impl62 = new PropertyReference1Impl(StartLiveViewModel.class, "selectedStartLiveVisibility", "getSelectedStartLiveVisibility()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl62);
        PropertyReference1Impl propertyReference1Impl63 = new PropertyReference1Impl(StartLiveViewModel.class, "isSchemaToTryLiveSuccess", "isSchemaToTryLiveSuccess()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl63);
        PropertyReference1Impl propertyReference1Impl64 = new PropertyReference1Impl(StartLiveViewModel.class, "completedVisibleData", "getCompletedVisibleData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl64);
        PropertyReference1Impl propertyReference1Impl65 = new PropertyReference1Impl(StartLiveViewModel.class, "isNoneVipTrailOpen", "isNoneVipTrailOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl65);
        PropertyReference1Impl propertyReference1Impl66 = new PropertyReference1Impl(StartLiveViewModel.class, "hasVIP", "getHasVIP()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl66);
        PropertyReference1Impl propertyReference1Impl67 = new PropertyReference1Impl(StartLiveViewModel.class, "vipCount", "getVipCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl67);
        PropertyReference1Impl propertyReference1Impl68 = new PropertyReference1Impl(StartLiveViewModel.class, "welfareProjectId", "getWelfareProjectId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl68);
        PropertyReference1Impl propertyReference1Impl69 = new PropertyReference1Impl(StartLiveViewModel.class, "groupPurchasePermission", "getGroupPurchasePermission()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl69);
        PropertyReference1Impl propertyReference1Impl70 = new PropertyReference1Impl(StartLiveViewModel.class, "groupPurchaseCount", "getGroupPurchaseCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl70);
        PropertyReference1Impl propertyReference1Impl71 = new PropertyReference1Impl(StartLiveViewModel.class, "pcLivePermissionStatus", "getPcLivePermissionStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl71);
        PropertyReference1Impl propertyReference1Impl72 = new PropertyReference1Impl(StartLiveViewModel.class, "pcLivePermissionButtonText", "getPcLivePermissionButtonText()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl72);
        PropertyReference1Impl propertyReference1Impl73 = new PropertyReference1Impl(StartLiveViewModel.class, "welfareProjectCardShowFrequency", "getWelfareProjectCardShowFrequency()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl73);
        PropertyReference1Impl propertyReference1Impl74 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveType", "getPaidLiveType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl74);
        PropertyReference1Impl propertyReference1Impl75 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveStatus", "getPaidLiveStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl75);
        PropertyReference1Impl propertyReference1Impl76 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveTryDuration", "getPaidLiveTryDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl76);
        PropertyReference1Impl propertyReference1Impl77 = new PropertyReference1Impl(StartLiveViewModel.class, "ticketId", "getTicketId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl77);
        PropertyReference1Impl propertyReference1Impl78 = new PropertyReference1Impl(StartLiveViewModel.class, "toolbarItemUpdate", "getToolbarItemUpdate()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl78);
        PropertyReference1Impl propertyReference1Impl79 = new PropertyReference1Impl(StartLiveViewModel.class, "ticketType", "getTicketType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl79);
        PropertyReference1Impl propertyReference1Impl80 = new PropertyReference1Impl(StartLiveViewModel.class, "ticketFrom", "getTicketFrom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl80);
        PropertyReference1Impl propertyReference1Impl81 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveTicketSaleCount", "getPaidLiveTicketSaleCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl81);
        PropertyReference1Impl propertyReference1Impl82 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveCreateRights", "getPaidLiveCreateRights()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl82);
        PropertyReference1Impl propertyReference1Impl83 = new PropertyReference1Impl(StartLiveViewModel.class, "skipTicketList", "getSkipTicketList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl83);
        PropertyReference1Impl propertyReference1Impl84 = new PropertyReference1Impl(StartLiveViewModel.class, "ownerIdOfSellTicket", "getOwnerIdOfSellTicket()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl84);
        PropertyReference1Impl propertyReference1Impl85 = new PropertyReference1Impl(StartLiveViewModel.class, "ticketGenReplay", "getTicketGenReplay()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl85);
        PropertyReference1Impl propertyReference1Impl86 = new PropertyReference1Impl(StartLiveViewModel.class, "selectMediaXigua", "getSelectMediaXigua()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl86);
        PropertyReference1Impl propertyReference1Impl87 = new PropertyReference1Impl(StartLiveViewModel.class, "coverForXigua", "getCoverForXigua()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl87);
        PropertyReference1Impl propertyReference1Impl88 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveCover", "getPaidLiveCover()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl88);
        PropertyReference1Impl propertyReference1Impl89 = new PropertyReference1Impl(StartLiveViewModel.class, "paidLiveTitle", "getPaidLiveTitle()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl89);
        PropertyReference1Impl propertyReference1Impl90 = new PropertyReference1Impl(StartLiveViewModel.class, "anchorTopicParams", "getAnchorTopicParams()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl90);
        PropertyReference1Impl propertyReference1Impl91 = new PropertyReference1Impl(StartLiveViewModel.class, "replayEnable", "getReplayEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl91);
        PropertyReference1Impl propertyReference1Impl92 = new PropertyReference1Impl(StartLiveViewModel.class, "desireId", "getDesireId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl92);
        PropertyReference1Impl propertyReference1Impl93 = new PropertyReference1Impl(StartLiveViewModel.class, "enableHealthScoreCheck", "getEnableHealthScoreCheck()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl93);
        PropertyReference1Impl propertyReference1Impl94 = new PropertyReference1Impl(StartLiveViewModel.class, "createInfoRespTimeDiff", "getCreateInfoRespTimeDiff()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl94);
        PropertyReference1Impl propertyReference1Impl95 = new PropertyReference1Impl(StartLiveViewModel.class, "toolbarComponentList", "getToolbarComponentList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl95);
        PropertyReference1Impl propertyReference1Impl96 = new PropertyReference1Impl(StartLiveViewModel.class, "cancelPaidLiveByVisibility", "getCancelPaidLiveByVisibility()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl96);
        PropertyReference1Impl propertyReference1Impl97 = new PropertyReference1Impl(StartLiveViewModel.class, "p0LoadTime", "getP0LoadTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl97);
        PropertyReference1Impl propertyReference1Impl98 = new PropertyReference1Impl(StartLiveViewModel.class, "selectedVideoMode", "getSelectedVideoMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl98);
        PropertyReference1Impl propertyReference1Impl99 = new PropertyReference1Impl(StartLiveViewModel.class, "isEnterPageDygamePromoted", "isEnterPageDygamePromoted()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl99);
        PropertyReference1Impl propertyReference1Impl100 = new PropertyReference1Impl(StartLiveViewModel.class, "bubbleDotListData", "getBubbleDotListData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl100);
        B4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45, propertyReference1Impl46, propertyReference1Impl47, propertyReference1Impl48, propertyReference1Impl49, propertyReference1Impl50, propertyReference1Impl51, propertyReference1Impl52, propertyReference1Impl53, propertyReference1Impl54, propertyReference1Impl55, propertyReference1Impl56, propertyReference1Impl57, propertyReference1Impl58, propertyReference1Impl59, propertyReference1Impl60, propertyReference1Impl61, propertyReference1Impl62, propertyReference1Impl63, propertyReference1Impl64, propertyReference1Impl65, propertyReference1Impl66, propertyReference1Impl67, propertyReference1Impl68, propertyReference1Impl69, propertyReference1Impl70, propertyReference1Impl71, propertyReference1Impl72, propertyReference1Impl73, propertyReference1Impl74, propertyReference1Impl75, propertyReference1Impl76, propertyReference1Impl77, propertyReference1Impl78, propertyReference1Impl79, propertyReference1Impl80, propertyReference1Impl81, propertyReference1Impl82, propertyReference1Impl83, propertyReference1Impl84, propertyReference1Impl85, propertyReference1Impl86, propertyReference1Impl87, propertyReference1Impl88, propertyReference1Impl89, propertyReference1Impl90, propertyReference1Impl91, propertyReference1Impl92, propertyReference1Impl93, propertyReference1Impl94, propertyReference1Impl95, propertyReference1Impl96, propertyReference1Impl97, propertyReference1Impl98, propertyReference1Impl99, propertyReference1Impl100};
        A4 = new C1445680ncB();
    }

    public StartLiveViewModel() {
        StartLiveViewModelHelper startLiveViewModelHelperLJII;
        InterfaceC1447000neJ broadcastStartLiveService = new BroadcastService().getBroadcastStartLiveService();
        if (broadcastStartLiveService != null) {
            startLiveViewModelHelperLJII = broadcastStartLiveService.LJII(this);
        } else {
            startLiveViewModelHelperLJII = null;
        }
        this.e = startLiveViewModelHelperLJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init ");
        sb.append(this);
        ALogger.i("StartLiveViewModel", StringBuilderCache.release(sb));
        this.f = C1606420rnR.LIZ(this, new C1445510nbu(), AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.g = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, new Game(), AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, new C945150aas(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5618m = C1606420rnR.LIZ(this, 2, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, new RoomTag(), AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, new XTCategory(), AFLambdaS390S0000000_32.get$arr$(332));
        this.p = C1606420rnR.LIZ(this, new CategoryNode(), AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606420rnR.LIZ(this, new C1442240nWd(), AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.r = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5619t = C1606420rnR.LIZ(this, 1, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZ(this, GameDisplayRatio.RATIO_ORIGINAL, AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, new CategoryNode(), AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.z = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.A = C1606420rnR.LIZ(this, new String(), AFLambdaS390S0000000_32.get$arr$(332));
        this.B = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.C = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.D = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.F = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.G = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.I = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5614J = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.K = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.M = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.N = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f5615O = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.Q = C1606420rnR.LIZ(this, "0", AFLambdaS390S0000000_32.get$arr$(332));
        this.R = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.S = LazyKt__LazyJVMKt.lazy((StartLiveViewModel$liveBroadcastParams$2) new Function0<MutableLiveData<HashMap<String, String>>>() { // from class: com.bytedance.android.live.broadcast.preview.StartLiveViewModel$liveBroadcastParams$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ MutableLiveData<HashMap<String, String>> invoke() {
                MutableLiveData<HashMap<String, String>> mutableLiveData = new MutableLiveData<>();
                mutableLiveData.setValue(new HashMap<>());
                return mutableLiveData;
            }
        });
        this.T = C1606420rnR.LIZ(this, new Message(), AFLambdaS390S0000000_32.get$arr$(332));
        this.U = C1606420rnR.LIZ(this, new Room(), AFLambdaS390S0000000_32.get$arr$(332));
        this.V = C1606420rnR.LIZ(this, new C941030aUE(), AFLambdaS390S0000000_32.get$arr$(332));
        this.W = C1606420rnR.LIZ(this, new Room(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5616X = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5617Y = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Z = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.H0 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.L0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P0 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.V0 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.b1 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.g1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v1 = C1606420rnR.LIZ(this, new C062K(1.0f), AFLambdaS390S0000000_32.get$arr$(332));
        this.x1 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.y1 = C1606420rnR.LIZ(this, new C966100b8f(false, MapsKt__MapsKt.emptyMap()), AFLambdaS390S0000000_32.get$arr$(332));
        this.C1 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.H1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L1 = C1606420rnR.LIZ(this, new LinkedHashSet(), AFLambdaS390S0000000_32.get$arr$(332));
        this.P1 = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.T1 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.V1 = C1606420rnR.LIZ(this, C1440740nUD.LIZJ, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool2 = Boolean.TRUE;
        this.b2 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.g2 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p2 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.u2 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.v2 = C1606420rnR.LIZ(this, "2", AFLambdaS390S0000000_32.get$arr$(332));
        this.x2 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.y2 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.C2 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.G2 = C1606420rnR.LIZ(this, Long.valueOf(LIVE_WELFARE_CONFIG.INSTANCE.getValue().getWelfareCardDefaultFrequency()), AFLambdaS390S0000000_32.get$arr$(332));
        this.H2 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.P2 = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.T2 = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.V2 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.o3 = C1606420rnR.LIZ(this, new Pair(LiveMode.VIDEO, new ArrayList()), AFLambdaS390S0000000_32.get$arr$(332));
        this.C3 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.G3 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.H3 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.P3 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.V3 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.b4 = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.k4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.l4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.m4 = C1606420rnR.LIZ(this, new C945150aas(), AFLambdaS390S0000000_32.get$arr$(332));
        this.n4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p4 = ConstantKt.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(328));
        this.q4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.r4 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.s4 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.t4 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.u4 = C1606420rnR.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.v4 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.w4 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.x4 = C1606420rnR.LIZ(this, VideoInteractMode.NONE, AFLambdaS390S0000000_32.get$arr$(332));
        this.y4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.z4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }

    @Override // X.InterfaceC1445660nc9
    public final void Ov(Room room, C1446400ndL c1446400ndL) {
        Intrinsics.checkNotNullParameter(room, "room");
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.Ov(room, c1446400ndL);
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final boolean jY0(HashMap params, C1446400ndL chain) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(chain, "chain");
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            return interfaceC1445660nc9.jY0(params, chain);
        }
        return true;
    }

    @Override // X.InterfaceC1445660nc9
    public final void ri1(Context context, StartLiveEventViewModel eventViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.ri1(context, eventViewModel);
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void uB0(Context context, StartLiveEventViewModel eventViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        InterfaceC1445660nc9 interfaceC1445660nc9 = this.e;
        if (interfaceC1445660nc9 != null) {
            interfaceC1445660nc9.uB0(context, eventViewModel);
        }
    }
}
