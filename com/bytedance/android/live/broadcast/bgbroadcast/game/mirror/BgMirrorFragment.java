package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror;

import X.AbstractBinderC1450780nkP;
import X.C04YA;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C301360Bkp;
import X.C301380Bkr;
import X.C301420Bkv;
import X.C301560Bl9;
import X.InterfaceC301470Bl0;
import X.InterfaceC819210Vy8;
import X.InterfaceC918970Zue;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateError;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateErrorNetwork;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateMirroring;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateRequest;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateScan;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.StopMirrorDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class BgMirrorFragment extends C04YA implements InterfaceC819210Vy8, InterfaceC301470Bl0 {
    public static final /* synthetic */ int q = 0;
    public IMirrorState e;
    public Disposable f;
    public Fragment g;
    public AbstractBinderC1450780nkP j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5588m;
    public long n;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ArrayList<IMirrorState> d = new ArrayList<>();
    public int h = -1;
    public final TokenCert o = TokenCert.Companion.with("bpea-live_anchor_preview_camera_and_audio_permission");
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 19));

    @Override // X.InterfaceC819210Vy8
    public final void finish() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/mirror/BgMirrorFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BgMirrorFragment";
    }

    @Override // X.InterfaceC819210Vy8
    public final boolean onBackPressed() {
        hg(true);
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Iterator<IMirrorState> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final void zV() {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment fragment = this.g;
        if (fragment != null && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.attach(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.n = SystemClock.elapsedRealtime();
        xV("wireless_qrscan_show", "", "", "");
    }

    @Override // X.InterfaceC301470Bl0
    public final void IF(AbstractBinderC1450780nkP abstractBinderC1450780nkP) {
        this.j = abstractBinderC1450780nkP;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static HashMap uV(C301420Bkv c301420Bkv) {
        HashMap map = new HashMap();
        map.put("width", Integer.valueOf(c301420Bkv.LIZIZ));
        map.put("height", Integer.valueOf(c301420Bkv.LIZJ));
        map.put("audioEnable", Boolean.valueOf(c301420Bkv.LIZLLL));
        map.put("ip", c301420Bkv.LJIIL);
        map.put("portMirror", Integer.valueOf(c301420Bkv.LJIILIIL));
        map.put("fps", Integer.valueOf(c301420Bkv.LJ));
        map.put("bitrate", Integer.valueOf(c301420Bkv.LJIIIIZZ));
        map.put("serverMode", Integer.valueOf(c301420Bkv.LJIIIZ));
        return map;
    }

    public final void AV(int i) {
        this.h = i;
        ArrayList<IMirrorState> arrayList = this.d;
        ArrayList arrayList2 = new ArrayList();
        Iterator<IMirrorState> it = arrayList.iterator();
        while (it.hasNext()) {
            IMirrorState next = it.next();
            if (next.getType() != i) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((IMirrorState) it2.next()).hide();
        }
        ArrayList<IMirrorState> arrayList3 = this.d;
        ArrayList arrayList4 = new ArrayList();
        Iterator<IMirrorState> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            IMirrorState next2 = it3.next();
            if (next2.getType() == i) {
                arrayList4.add(next2);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            IMirrorState iMirrorState = (IMirrorState) it4.next();
            iMirrorState.show();
            this.e = iMirrorState;
        }
    }

    public final void onMirrorEvent(C301380Bkr c301380Bkr) {
        boolean z = false;
        switch (c301380Bkr.LIZ) {
            case 1:
                AV(2);
                if (!this.k) {
                    xV("wireless_onconnect", "", "old", String.valueOf(SystemClock.elapsedRealtime() - this.n));
                    break;
                }
                break;
            case 2:
                this.l = 0;
                AV(3);
                if (!this.k) {
                    xV("wireless_ondisconnect", "passive_disconnect", "old", String.valueOf(SystemClock.elapsedRealtime() - this.n));
                    break;
                }
                break;
            case 3:
                this.l = 0;
                AV(0);
                zV();
                break;
            case 4:
                this.l = 0;
                AV(0);
                zV();
                break;
            case 5:
                Bundle bundle = c301380Bkr.LIZIZ;
                if (bundle != null) {
                    z = bundle.getBoolean("by_user");
                }
                hg(z);
                break;
            case 6:
                this.l = 0;
                AV(4);
                break;
        }
    }

    public static C301420Bkv vV(JSONObject jSONObject) throws NumberFormatException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        C301420Bkv c301420Bkv = new C301420Bkv(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        c301420Bkv.LIZJ = JSONObjectProtectorUtils.getInt(jSONObject, "height");
        c301420Bkv.LIZIZ = JSONObjectProtectorUtils.getInt(jSONObject, "width");
        c301420Bkv.LJ = JSONObjectProtectorUtils.getInt(jSONObject, "fps");
        c301420Bkv.LJIIIIZZ = jSONObject.optInt("bitrate", 0);
        c301420Bkv.LJIIIZ = jSONObject.optInt("serverMode", 1);
        int i = JSONObjectProtectorUtils.getInt(jSONObject, "audio");
        if (i > 0) {
            c301420Bkv.LIZLLL = true;
        } else if (i == 0) {
            c301420Bkv.LIZLLL = false;
        }
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "urlList");
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) jSONArray.get(i2).toString(), Constants.COLON_SEPARATOR, 0, false, 6, (Object) null);
            String strSubstring = StringsKt__StringsKt.substring(jSONArray.get(i2).toString(), RangesKt___RangesKt.until(0, iIndexOf$default));
            int i3 = Integer.parseInt(StringsKt__StringsKt.substring(jSONArray.get(i2).toString(), RangesKt___RangesKt.until(iIndexOf$default + 1, jSONArray.get(i2).toString().length())));
            if (!TextUtils.isEmpty(strSubstring)) {
                c301420Bkv.LJIIL.add(strSubstring);
            }
            c301420Bkv.LJIILIIL = i3;
        }
        return c301420Bkv;
    }

    public final void hg(boolean z) {
        String str;
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        if (this.h == 2 && z) {
            StopMirrorDialog.Builder builder = new StopMirrorDialog.Builder(getContext(), 2);
            builder.setLayouId(R.layout.__res_0x7f0d3a2b);
            builder.setContentGravity(17);
            builder.setContent(C1621630sBy.LJJIII(R.string.__res_0x7f11b38c));
            builder.setCanceledOnTouchOutside(false);
            builder.setLeftButtonStyle(R.style.__res_0x7f120c12);
            builder.setLeftButton(C1621630sBy.LJJIII(R.string.__res_0x7f11b38d), new DialogInterface.OnClickListener() { // from class: X.0Bl2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.setRightButton(C1621630sBy.LJJIII(R.string.__res_0x7f11b38e), new ACListenerS535S0100000_6(this, 5));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
            C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_end_confirm_show");
            return;
        }
        if (this.k) {
            if (C301360Bkp.LIZ.getValue().booleanValue()) {
                if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                    iBroadcastService2.stopWirelessMirror("new");
                }
            } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService.stopWirelessMirror("old");
            }
        } else {
            AbstractBinderC1450780nkP abstractBinderC1450780nkP = this.j;
            if (abstractBinderC1450780nkP != null) {
                abstractBinderC1450780nkP.stopStream(1);
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str = "";
                        } else {
                            str = "cast_fail_different_network";
                        }
                    } else {
                        str = "cast_fail";
                    }
                } else {
                    str = "cast_success";
                }
            } else {
                str = "loading";
            }
        } else {
            str = "scan_code";
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_page_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_page", str)), new Object[0]);
    }

    public final C301420Bkv wV(String str) throws NumberFormatException {
        String path;
        String queryParameter;
        boolean z;
        Uri uri = Uri.parse(str);
        C301420Bkv c301420Bkv = null;
        if (uri != null && (path = uri.getPath()) != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "page/mirror_guide", false, 2, (Object) null) && (queryParameter = uri.getQueryParameter("url")) != null) {
            c301420Bkv = new C301420Bkv(queryParameter);
            String queryParameter2 = uri.getQueryParameter("landscape");
            if (queryParameter2 != null) {
                if (Integer.parseInt(queryParameter2) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c301420Bkv.LJIIJJI = z;
            }
            String queryParameter3 = uri.getQueryParameter("width");
            if (queryParameter3 != null) {
                c301420Bkv.LIZIZ = Integer.parseInt(queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("height");
            if (queryParameter4 != null) {
                c301420Bkv.LIZJ = Integer.parseInt(queryParameter4);
            }
            if (queryParameter3 == null || queryParameter4 == null) {
                DisplayMetrics displayMetricsLJIILL = C1621630sBy.LJIILL(getContext());
                c301420Bkv.LIZIZ = RangesKt___RangesKt.coerceAtLeast(displayMetricsLJIILL.heightPixels, displayMetricsLJIILL.widthPixels);
                c301420Bkv.LIZJ = RangesKt___RangesKt.coerceAtMost(displayMetricsLJIILL.heightPixels, displayMetricsLJIILL.widthPixels);
            }
            String queryParameter5 = uri.getQueryParameter("fps");
            if (queryParameter5 != null) {
                c301420Bkv.LJ = Integer.parseInt(queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("audio");
            if (queryParameter6 != null) {
                int i = Integer.parseInt(queryParameter6);
                if (i > 0) {
                    c301420Bkv.LIZLLL = true;
                } else if (i == 0) {
                    c301420Bkv.LIZLLL = false;
                    return c301420Bkv;
                }
            }
        }
        return c301420Bkv;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0219  */
    @Override // X.InterfaceC819210Vy8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle Fn(android.os.Bundle r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgMirrorFragment.Fn(android.os.Bundle):android.os.Bundle");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.add(new StateScan(this, view));
        this.d.add(new StateRequest(this, view));
        this.d.add(new StateMirroring(this, view));
        this.d.add(new StateError(view));
        this.d.add(new StateErrorNetwork(view));
        AV(0);
        this.f = ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C301380Bkr.class).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 13), 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rcv), new ACListenerS43S0100000_6(this, 31));
        float screenWidth = UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext());
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && iUserService.user() != null && iUserService.user().getCurrentUser() != null) {
            ImageModel avatarMedium = iUserService.user().getCurrentUser().getAvatarMedium();
            if (avatarMedium == null) {
                String avatarUrl = iUserService.user().getCurrentUser().getAvatarUrl();
                if (!TextUtils.isEmpty(avatarUrl)) {
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(avatarUrl);
                    arrayList.add(avatarUrl);
                    avatarMedium = new ImageModel(null, arrayList);
                }
            }
            ImageLoader.LJIIIZ((HSImageView) _$_findCachedViewById(R.id.rcs), avatarMedium, new LiveBlurProcessor(5, screenWidth, null));
        }
        this.n = SystemClock.elapsedRealtime();
        xV("wireless_qrscan_show", "", "", "");
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.tryInitWirelessCastService((C301560Bl9) this.p.getValue());
                return;
            }
            return;
        }
        if (!LiveFlavorUtils.isDouyinOnly || (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) == null) {
            return;
        }
        iBroadcastService.tryInitCastService(null, (C301560Bl9) this.p.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3839, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x019d  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r23, int r24, android.content.Intent r25) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgMirrorFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    public static void xV(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "wireless");
        linkedHashMap.put("action_name", str);
        linkedHashMap.put("version", str3);
        linkedHashMap.put("result", str2);
        linkedHashMap.put("duration", str4);
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }
}
