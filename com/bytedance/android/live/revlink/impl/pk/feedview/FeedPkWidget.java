package com.bytedance.android.live.revlink.impl.pk.feedview;

import X.AbstractC21034217Cv;
import X.AnonymousClass1703;
import X.AnonymousClass1721;
import X.C04QN;
import X.C1621630sBy;
import X.C1638160scd;
import X.C172M;
import X.C17AW;
import X.C17B2;
import X.C17BI;
import X.C17C3;
import X.C17CJ;
import X.C17CU;
import X.C17CX;
import X.C17D3;
import X.C17E6;
import X.C20911216lX;
import X.C21028217An;
import X.C21028317Ao;
import X.InterfaceC20910516lQ;
import X.InterfaceC20956616sr;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class FeedPkWidget implements C04QN, InterfaceC20956616sr, C172M {
    public final C17C3 a;
    public final boolean b;
    public final C17BI c;
    public final C21028317Ao d;
    public final C21028217An e;
    public final C17B2 f;
    public final AObjectS180S0100000_43 g;
    public final C17AW h;
    public boolean i;
    public C17E6 j;
    public final CompositeDisposable k;
    public final FeedPkLynxWidget l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS180S0100000_43 f6110m;

    @Override // X.C04QN
    public final void LIZ() {
    }

    @Override // X.C04QN
    public final String LIZIZ() {
        return "";
    }

    @Override // X.C04QN
    public final C21028317Ao LIZLLL() {
        return this.d;
    }

    @Override // X.InterfaceC20956616sr
    public final boolean LIZJ() {
        C17CU c17cu;
        InterfaceC20910516lQ interfaceC20910516lQ;
        IBattleConfigSetting battleConfigSetting;
        IBattleShellConfig shellConfig;
        AbstractC21034217Cv abstractC21034217Cv = this.d.LJ;
        if (abstractC21034217Cv == null || !(abstractC21034217Cv instanceof C17D3) || (c17cu = ((C17D3) abstractC21034217Cv).LIZJ) == null || (interfaceC20910516lQ = c17cu.LIZLLL) == null || (battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting()) == null || (shellConfig = battleConfigSetting.getShellConfig()) == null || shellConfig.getType() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20956616sr
    public final boolean qi() {
        InterfaceC20910516lQ interfaceC20910516lQ;
        IBattleConfigSetting battleConfigSetting;
        List<Long> giftIds;
        AbstractC21034217Cv abstractC21034217Cv = this.d.LJ;
        if (abstractC21034217Cv == null || !(abstractC21034217Cv instanceof C17D3) || (interfaceC20910516lQ = ((C17D3) abstractC21034217Cv).LIZJ.LIZLLL) == null || (battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting()) == null) {
            return false;
        }
        IBattleShellConfig shellConfig = battleConfigSetting.getShellConfig();
        if (shellConfig != null && shellConfig.getType() != 0) {
            return false;
        }
        IBattleSelfSettingRate selfSettingRate = battleConfigSetting.getSelfSettingRate();
        if (selfSettingRate != null && ((int) selfSettingRate.getPkValueType()) != 0) {
            return false;
        }
        ISpecifyGiftConfig specifyGiftConfig = battleConfigSetting.getSpecifyGiftConfig();
        if (specifyGiftConfig != null && (giftIds = specifyGiftConfig.getGiftIds()) != null && giftIds.size() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C172M
    public final void F6(C20911216lX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C17B2 c17b2 = this.f;
        String str = params.LIZ;
        String str2 = params.LIZIZ;
        C17CJ c17cj = (C17CJ) c17b2.LJFF.getValue();
        c17cj.getClass();
        AnonymousClass1703 anonymousClass1703 = AnonymousClass1703.LIZ;
        anonymousClass1703.getClass();
        if (((Boolean) AnonymousClass1703.LJIIJJI.getValue(anonymousClass1703, AnonymousClass1703.LIZIZ[9])).booleanValue()) {
            c17cj.LIZ(str, str2);
            c17cj.LIZJ = str;
            c17cj.LIZLLL = str2;
        }
    }

    @Override // X.C172M
    public final void G6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "pve_bar")) {
            this.d.LJ();
            this.d.LJFF(0);
        }
        this.f.LIZIZ().LIZJ();
    }

    @Override // X.C172M
    public final void H6(String tag) {
        String str;
        C17B2 c17b2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        int iHashCode = tag.hashCode();
        if (iHashCode != -524189039) {
            if (iHashCode != -204359949) {
                if (iHashCode == 1759912825) {
                    str = "pk_guest_info";
                } else {
                    return;
                }
            } else {
                if (!tag.equals("pve_bar") || (c17b2 = this.d.LIZ) == null) {
                    return;
                }
                c17b2.LIZLLL(null);
                return;
            }
        } else {
            str = "pk_time";
        }
        tag.equals(str);
    }

    public final void LJ(C17CX c17cx) throws JSONException {
        boolean z;
        String channelId;
        String channelId2;
        C17B2 c17b2 = this.f;
        c17b2.LJIIJ.LIZJ(c17cx);
        c17b2.LIZIZ().LIZIZ(new AObjectS332S0100000_43(c17cx, 429));
        C17AW c17aw = this.h;
        if (c17aw != null) {
            c17aw.LIZJ = c17cx;
            if (c17aw.LJ()) {
                c17aw.LIZLLL();
            }
        }
        FeedPkLynxWidget feedPkLynxWidget = this.l;
        feedPkLynxWidget.x = c17cx;
        FrameLayout frameLayout = feedPkLynxWidget.a;
        if (c17cx != null && c17cx.LIZJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1638160scd.LJFF(frameLayout, z);
        AnonymousClass1721 anonymousClass1721 = feedPkLynxWidget.l;
        anonymousClass1721.getClass();
        if (c17cx != null) {
            channelId = c17cx.getChannelId();
        } else {
            channelId = null;
        }
        if (!Intrinsics.areEqual(channelId, anonymousClass1721.LJ.getValue())) {
            MutableLiveData<String> mutableLiveData = anonymousClass1721.LJ;
            if (c17cx != null) {
                channelId2 = c17cx.getChannelId();
            } else {
                channelId2 = null;
            }
            mutableLiveData.setValue(channelId2);
        }
        if (c17cx != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            ResUtil resUtil = ResUtil.INSTANCE;
            jSONObject2.put("screen_width", resUtil.getScreenWidth());
            jSONObject2.put("screen_height", resUtil.getScreenHeight());
            jSONObject2.put("container_width", anonymousClass1721.LIZ.getWidth());
            jSONObject2.put("container_height", anonymousClass1721.LIZ.getHeight());
            jSONObject2.put("player_width", anonymousClass1721.LIZLLL.invoke().getFirst().intValue());
            jSONObject2.put("player_height", anonymousClass1721.LIZLLL.invoke().getSecond().intValue());
            jSONObject.put("extra_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("anchor_interact_info", (Object) null);
            jSONObject3.put("canvas", c17cx.getCanvas());
            jSONObject3.put("grids", c17cx.LIZLLL());
            jSONObject3.put("channel_id", c17cx.getChannelId());
            jSONObject.put("app_data", jSONObject3);
            jSONObject.put("meta_sei", c17cx);
            anonymousClass1721.LJFF.setValue(jSONObject);
        }
    }

    public FeedPkWidget(C17C3 scope, FrameLayout container, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = scope;
        this.b = z;
        Context context = container.getContext();
        context = context == null ? C1621630sBy.LJI() : context;
        C17BI c17bi = new C17BI(new AObjectS332S0100000_43(this, 319));
        this.c = c17bi;
        C21028317Ao c21028317Ao = new C21028317Ao();
        this.d = c21028317Ao;
        C21028217An c21028217An = new C21028217An(c21028317Ao, c17bi);
        this.e = c21028217An;
        C17B2 c17b2 = new C17B2(container, z, z2, z3);
        this.f = c17b2;
        this.g = new AObjectS180S0100000_43(this, 101);
        this.k = new CompositeDisposable();
        FrameLayout frameLayout = c17b2.LIZJ().LJIIIIZZ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
            frameLayout = null;
        }
        FeedPkLynxWidget feedPkLynxWidget = new FeedPkLynxWidget(frameLayout, c21028317Ao, c21028217An, this, z, z2, new FeedPkWidget$lynxWidget$1(this), c17b2);
        this.l = feedPkLynxWidget;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.h = new C17AW(context, feedPkLynxWidget);
        this.f6110m = new AObjectS180S0100000_43(this, 10);
    }
}
