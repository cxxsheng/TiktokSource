package com.bytedance.android.livesdk.castscreen.padandpc;

import X.C04MP;
import X.C06TY;
import X.C07DZ;
import X.C07HB;
import X.C07HE;
import X.C07HJ;
import X.C07HK;
import X.C1163004a1;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702406ep;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.castscreen.guide.PadAndPcPlayGuideNew;
import com.bytedance.android.livesdk.castscreen.padandpc.adapter.PadAndPcDeviceListAdapter;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.castscreen.views.CastScreenBaseLiveDialog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.widget.MaxHeightRecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class PadAndPcPlayDeviceListDialog extends CastScreenBaseLiveDialog implements Observer<KVData> {
    public PadAndPcDeviceListAdapter adapter;
    public final CompositeDisposable cd;
    public DataCenter dataCenter;
    public ViewGroup flDeviceNotFound;
    public FrameLayout flGuideContainer;
    public ViewGroup flLoading;
    public FrameLayout flScanQrCode;
    public C07HJ guidePage;
    public final Lazy isPortrait$delegate;
    public HSImageView ivQrCode;
    public ImageView ivRefreshIcon;
    public LiveDoubleColorBallAnimationView loadingProgress;
    public C07HB padAndPcPlayVm;
    public final Lazy padGuideSetting$delegate;
    public RoomContext roomContext;
    public final Lazy roomLogger$delegate;
    public ViewGroup rootView;
    public RecyclerView rvList;
    public final int schemaType;
    public TextView tvQrCodeTitle;
    public TextView tvTitle;

    @Override // com.bytedance.android.livesdk.castscreen.views.CastScreenBaseLiveDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        release();
        super.dismiss();
    }

    private final C07DZ getPadGuideSetting() {
        return (C07DZ) this.padGuideSetting$delegate.getValue();
    }

    private final C04MP getRoomLogger() {
        return (C04MP) this.roomLogger$delegate.getValue();
    }

    private final void hideListView() {
        RecyclerView recyclerView = this.rvList;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(recyclerView);
        }
    }

    private final boolean isPortrait() {
        return ((Boolean) this.isPortrait$delegate.getValue()).booleanValue();
    }

    private final void obDataCenter() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_on_live_end_fragment_show", this);
        }
    }

    private final void hideEmptyView() {
        ViewGroup viewGroup = this.flDeviceNotFound;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        FrameLayout frameLayout = this.flScanQrCode;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        }
    }

    @Override // com.bytedance.android.livesdk.castscreen.views.CastScreenBaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_castscreen_padandpc_PadAndPcPlayDeviceListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        C07HB c07hb = this.padAndPcPlayVm;
        if (c07hb != null) {
            c07hb.prepare();
        }
        scanDevices();
    }

    private final void hideLoadingView() {
        ViewGroup viewGroup = this.flLoading;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingProgress;
        if (liveDoubleColorBallAnimationView != null && liveDoubleColorBallAnimationView.isAnimating()) {
            liveDoubleColorBallAnimationView.stopAnimate();
        }
        ImageView imageView = this.ivRefreshIcon;
        if (imageView != null && imageView.getVisibility() != 0) {
            UtilityKotlinExtentionsKt.LJIL(imageView);
        }
    }

    private final void initRv() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        PadAndPcDeviceListAdapter padAndPcDeviceListAdapter = new PadAndPcDeviceListAdapter(this.dataCenter);
        padAndPcDeviceListAdapter.c = this.padAndPcPlayVm;
        RecyclerView recyclerView = this.rvList;
        if (recyclerView != null) {
            recyclerView.setAdapter(padAndPcDeviceListAdapter);
        }
        this.adapter = padAndPcDeviceListAdapter;
        if (LivePadAndPcPlayUtil.LJII()) {
            RecyclerView recyclerView2 = this.rvList;
            if (recyclerView2 != null) {
                recyclerView2.setMinimumHeight(0);
            }
            RecyclerView recyclerView3 = this.rvList;
            if ((recyclerView3 instanceof MaxHeightRecyclerView) && (maxHeightRecyclerView = (MaxHeightRecyclerView) recyclerView3) != null) {
                maxHeightRecyclerView.setMaxHeight(-1);
            }
        }
    }

    private final void release() {
        this.cd.clear();
        C07HJ c07hj = this.guidePage;
        if (c07hj != null) {
            c07hj.release();
        }
        PadAndPcDeviceListAdapter padAndPcDeviceListAdapter = this.adapter;
        if (padAndPcDeviceListAdapter != null) {
            padAndPcDeviceListAdapter.f.clear();
        }
        C07HB c07hb = this.padAndPcPlayVm;
        if (c07hb != null) {
            c07hb.release();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    private final void showListView() {
        boolean z;
        Property<List<C07HE>> propertyEm0;
        List<C07HE> value;
        C07HB c07hb = this.padAndPcPlayVm;
        if (c07hb != null && (propertyEm0 = c07hb.Em0()) != null && (value = propertyEm0.getValue()) != null && value.size() > 3) {
            z = true;
        } else {
            z = false;
        }
        changeRootViewHeight(z);
        hideLoadingView();
        hideEmptyView();
        RecyclerView recyclerView = this.rvList;
        if (recyclerView != null && recyclerView.getVisibility() != 0) {
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
        }
    }

    private final void showLoadingView() {
        changeRootViewHeight(false);
        hideListView();
        hideEmptyView();
        ViewGroup viewGroup = this.flLoading;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingProgress;
        if (liveDoubleColorBallAnimationView != null && (!liveDoubleColorBallAnimationView.isAnimating())) {
            liveDoubleColorBallAnimationView.startAnimate();
        }
        ImageView imageView = this.ivRefreshIcon;
        if (imageView != null && imageView.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
    }

    private final void initGuideView() {
        Object next;
        PadAndPcPlayGuideNew padAndPcPlayGuideNew = new PadAndPcPlayGuideNew(this.dataCenter, this.padAndPcPlayVm);
        padAndPcPlayGuideNew.LJIJ = new ALambdaS887S0100000_3(this, 168);
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new C07HJ[]{new C06TY(), padAndPcPlayGuideNew}).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C07HJ) next).canShowGuide()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C07HJ c07hj = (C07HJ) next;
        if (c07hj != null) {
            this.guidePage = c07hj;
            c07hj.LIZ(this.flGuideContainer);
        }
    }

    private final void showEmptyView() {
        changeRootViewHeight(false);
        hideLoadingView();
        hideListView();
        if (getPadGuideSetting().LIZ()) {
            FrameLayout frameLayout = this.flScanQrCode;
            if (frameLayout != null && frameLayout.getVisibility() != 0) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout);
            }
            ViewGroup viewGroup = this.flDeviceNotFound;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.flScanQrCode;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout2);
        }
        ViewGroup viewGroup2 = this.flDeviceNotFound;
        if (viewGroup2 == null || viewGroup2.getVisibility() == 0) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup2);
    }

    private final void initView() throws JSONException {
        this.rootView = (ViewGroup) findViewById(R.id.c7n);
        this.ivRefreshIcon = (ImageView) findViewById(R.id.mh1);
        this.tvTitle = (TextView) findViewById(R.id._2qm_res_0x7f0abaaa);
        this.rvList = (RecyclerView) findViewById(R.id.wlx);
        this.flLoading = (ViewGroup) findViewById(R.id.ito);
        this.loadingProgress = (LiveDoubleColorBallAnimationView) findViewById(R.id.pww);
        this.flDeviceNotFound = (ViewGroup) findViewById(R.id.iti);
        this.flGuideContainer = (FrameLayout) findViewById(R.id.itn);
        this.flScanQrCode = (FrameLayout) findViewById(R.id.itu);
        this.ivQrCode = (HSImageView) findViewById(R.id.mh0);
        this.tvQrCodeTitle = (TextView) findViewById(R.id._1kg_res_0x7f0ab365);
        adaptStyle();
        initGuideView();
        initRv();
        initQrCodeView();
        ImageView imageView = this.ivRefreshIcon;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 540));
        }
    }

    private final void initVm() {
        C07HB c07hb = this.padAndPcPlayVm;
        if (c07hb != null) {
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.vt0()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 170), 82)), this.cd);
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.getPanelTitle()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 171), 82)), this.cd);
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.Em0()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c07hb, 24), 82)), this.cd);
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.Hf1().onEvent()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 172), 82)), this.cd);
            RxUtilKt.LIZIZ(RxUtilKt.LJ(c07hb.H10().onEvent()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 175), 82)), this.cd);
        }
    }

    public final void scanDevices() {
        Room room;
        Room room2;
        String ownerUserIdString;
        String strLJII;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            long id = room.getId();
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (room2 = DataCenterExtensionsKt.room(dataCenter2)) != null && (ownerUserIdString = room2.getOwnerUserIdString()) != null) {
                LivePadPcLogger.LIZ("livesdk_screen_share_search_start", this.dataCenter, AFLambdaS355S0000000_3.get$arr$(84));
                LivePadPcLogger.LIZJ("continued_broadcast_searching", this.dataCenter, AFLambdaS355S0000000_3.get$arr$(85));
                JSONObject jSONObject = new JSONObject();
                C04MP roomLogger = getRoomLogger();
                String previousPage = null;
                if (roomLogger != null) {
                    strLJII = roomLogger.LJII();
                } else {
                    strLJII = null;
                }
                jSONObject.put("enter_from_on_cellphone", strLJII);
                C04MP roomLogger2 = getRoomLogger();
                if (roomLogger2 != null) {
                    previousPage = roomLogger2.getPreviousPage();
                }
                jSONObject.put("previous_page_on_cellphone", previousPage);
                DataCenter dataCenter3 = this.dataCenter;
                int i = 0;
                if (dataCenter3 != null && !DataCenterExtensionsKt.isPortrait(dataCenter3, true)) {
                    i = 1;
                }
                jSONObject.put("is_landscape_status_on_cellphone", i);
                jSONObject.put("enter_method_on_cellphone", "more_pannel");
                jSONObject.put(Scene.SCENE_SERVICE, "live");
                jSONObject.put("room_id", id);
                jSONObject.put("from_device_id", DeviceRegisterManager.getDeviceId());
                jSONObject.put("from_user_id", UserIdCompat.Companion.toUserIdCompatibleType(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()));
                C07HB c07hb = this.padAndPcPlayVm;
                if (c07hb != null) {
                    c07hb.AO0(id, ownerUserIdString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        }
    }

    private final void adaptStyle() {
        boolean z;
        int i;
        C07HK c07hk;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        int i3;
        C07HK c07hk2;
        int i4;
        TextPaint paint;
        int i5;
        int i6;
        if (!LivePadAndPcPlayUtil.LJII()) {
            return;
        }
        if (LivePadAndPcPlayUtil.LJII() && isPortrait()) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            if (z) {
                i6 = R.color.__res_0x7f061d6e;
            } else {
                i6 = R.color.__res_0x7f0603d9;
            }
            viewGroup.setBackgroundColor(C1621630sBy.LJ(i6));
        }
        ImageView imageView = this.ivRefreshIcon;
        if (imageView != null) {
            if (z) {
                i5 = R.drawable.__res_0x7f086abd;
            } else {
                i5 = R.drawable.__res_0x7f086abc;
            }
            imageView.setBackground(C1621630sBy.LJIIJJI(i5));
        }
        TextView textView = this.tvTitle;
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.getFlags();
        }
        View viewFindViewById = findViewById(R.id._34s_res_0x7f0ac335);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        UtilityKotlinExtentionsKt.LJIJI(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id._34h_res_0x7f0ac32a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
        LivePadAndPcPlayUtil.LJ((TextView) findViewById(R.id._2qm_res_0x7f0abaaa), z);
        TextView textView2 = (TextView) findViewById(R.id._1kp_res_0x7f0ab36e);
        textView2.setText("搜索设备...");
        int i7 = R.color.__res_0x7f061d63;
        if (z) {
            i = R.color.__res_0x7f061d63;
        } else {
            i = R.color.__res_0x7f061d61;
        }
        textView2.setTextColor(C1621630sBy.LJ(i));
        LivePadAndPcPlayUtil.LJ((TextView) findViewById(R.id._1kg_res_0x7f0ab365), z);
        View viewFindViewById3 = findViewById(R.id.mg2);
        if (viewFindViewById3 != null) {
            if (z) {
                i4 = R.drawable.__res_0x7f086ab7;
            } else {
                i4 = R.drawable.__res_0x7f086ab6;
            }
            viewFindViewById3.setBackground(C1621630sBy.LJIIJJI(i4));
        }
        findViewById(R.id.pb0).setAlpha(1.0f);
        TextView textView3 = (TextView) findViewById(R.id._1i4_res_0x7f0ab32c);
        if (!z) {
            i7 = R.color.__res_0x7f061d61;
        }
        int iLJ = C1621630sBy.LJ(i7);
        if (textView3 != null) {
            textView3.setTextColor(iLJ);
        }
        if (isPortrait()) {
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
            ViewParent viewParent = this.rootView;
            if ((viewParent instanceof C07HK) && (c07hk2 = (C07HK) viewParent) != null) {
                c07hk2.updateRadius(iLJIIJ, 0, iLJIIJ, 0);
            }
        } else {
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 != null && (layoutParams = viewGroup2.getLayoutParams()) != null) {
                layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(375);
                layoutParams.height = -1;
            }
            ViewParent viewParent2 = this.rootView;
            if ((viewParent2 instanceof C07HK) && (c07hk = (C07HK) viewParent2) != null) {
                c07hk.updateRadius(0, 0, 0, 0);
            }
        }
        updateLp(this.flLoading, -3, -2);
        View view = this.flLoading;
        if (isPortrait()) {
            i2 = 56;
        } else {
            i2 = 27;
        }
        updateMargin(view, -3, UtilityKotlinExtentionsKt.LJIIJ(i2), -3, -3);
        updateMargin(textView2, -3, UtilityKotlinExtentionsKt.LJIIJ(8), -3, -3);
        updateLp(this.flDeviceNotFound, -3, -2);
        View view2 = this.flDeviceNotFound;
        if (isPortrait()) {
            i3 = 36;
        } else {
            i3 = 20;
        }
        updateMargin(view2, -3, UtilityKotlinExtentionsKt.LJIIJ(i3), -3, -3);
        if (textView3 != null) {
            updateMargin(textView3, -3, UtilityKotlinExtentionsKt.LJIIJ(10), -3, -3);
        }
    }

    private final void initQrCodeView() throws JSONException {
        Room room;
        Map<String, String> map;
        TextView textView;
        if (!getPadGuideSetting().LIZ()) {
            return;
        }
        String strLJ = getPadGuideSetting().LJ();
        String str = null;
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLJ) && strLJ != null && (textView = this.tvQrCodeTitle) != null) {
            textView.setText(strLJ);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            JSONObject jSONObject = new JSONObject();
            String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
            serverDeviceId.toString();
            jSONObject.put("from_device_id", serverDeviceId);
            jSONObject.put("from_user_id", interfaceC1485280oe3User.getCurrentUserIdStr());
            long roomId = room.getRoomId();
            Pair[] pairArr = new Pair[2];
            if (filter != null && (map = filter.getMap()) != null) {
                str = map.get("action_type");
            }
            int i = 0;
            pairArr[0] = TuplesKt.to("action_type", str);
            pairArr[1] = TuplesKt.to("extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            ArrayList<String> arrayList = C1163004a1.LIZ;
            Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
            String strValueOf = String.valueOf(roomId);
            if (strValueOf == null) {
                strValueOf = "";
            }
            builderBuildUpon.appendQueryParameter("room_id", strValueOf);
            builderBuildUpon.appendQueryParameter("enter_from_merge", "scan_share_to_pad");
            builderBuildUpon.appendQueryParameter("enter_method", "scan");
            do {
                Pair pair = pairArr[i];
                Object second = pair.getSecond();
                if (second != null) {
                    builderBuildUpon.appendQueryParameter((String) pair.getFirst(), second.toString());
                }
                i++;
            } while (i < 2);
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            int i2 = this.schemaType;
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            iLiveShareService.getQrCodeFromUrl(i2, strEncodeToString, "", new ALambdaS887S0100000_3(this, 169));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_castscreen_padandpc_PadAndPcPlayDeviceListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CastScreenBaseLiveDialog castScreenBaseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(castScreenBaseLiveDialog);
        }
        super.onStart();
    }

    public final void changeTitle(String str) {
        TextView textView;
        if (LivePadAndPcPlayUtil.LJII() && (textView = this.tvTitle) != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        String key;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -170252752 && key.equals("cmd_on_live_end_fragment_show")) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setContentView(R.layout.__res_0x7f0d3e26);
        initView();
        initVm();
        obDataCenter();
    }

    private final void changeRootViewHeight(boolean z) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (LivePadAndPcPlayUtil.LJII()) {
            return;
        }
        if (z) {
            i = 483;
        } else {
            i = 430;
        }
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(i);
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null && layoutParams.height != iLJIIJ) {
            layoutParams.height = iLJIIJ;
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
    }

    public final void handleLoadingChange(boolean z) {
        Property<List<C07HE>> propertyEm0;
        List<C07HE> value;
        if (z) {
            showLoadingView();
            return;
        }
        ViewGroup viewGroup = this.flLoading;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        C07HB c07hb = this.padAndPcPlayVm;
        if (c07hb != null && (propertyEm0 = c07hb.Em0()) != null && (value = propertyEm0.getValue()) != null && value.isEmpty()) {
            showEmptyView();
        } else {
            showListView();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleListChange(C07HB c07hb, List<C07HE> list) {
        if (!((Boolean) c07hb.vt0().c).booleanValue()) {
            if (list.isEmpty()) {
                showEmptyView();
            } else {
                showListView();
            }
        }
        if (LivePadAndPcPlayUtil.LJII() && list.size() >= 4) {
            PadAndPcDeviceListAdapter padAndPcDeviceListAdapter = this.adapter;
            if (padAndPcDeviceListAdapter != null) {
                C07HE c07he = new C07HE(null, null, 3);
                c07he.LIZJ = 3;
                C07HE c07he2 = new C07HE(null, null, 3);
                c07he2.LIZJ = 4;
                padAndPcDeviceListAdapter.submitList(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new C07HE[]{c07he, c07he2})));
                return;
            }
            return;
        }
        PadAndPcDeviceListAdapter padAndPcDeviceListAdapter2 = this.adapter;
        if (padAndPcDeviceListAdapter2 == null) {
            return;
        }
        padAndPcDeviceListAdapter2.submitList(list);
    }

    private final View updateLp(View view, int i, int i2) {
        if (view != null) {
            UIUtils.updateLayout(view, i, i2);
            return view;
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PadAndPcPlayDeviceListDialog(Context context, RoomContext roomContext, DataCenter dataCenter) {
        boolean zBooleanValue;
        Object obj;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epLm1;
        Boolean bool;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        super(context, zBooleanValue, Integer.valueOf(R.style.__res_0x7f120b7c));
        this.cd = new CompositeDisposable();
        this.padGuideSetting$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(78));
        this.roomLogger$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 64));
        this.schemaType = 11;
        this.isPortrait$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 63));
        this.dataCenter = dataCenter;
        this.roomContext = roomContext;
        if (roomContext != null && (interfaceC1702406epLm1 = roomContext.lm1()) != null) {
            obj = (C1627510sLS) interfaceC1702406epLm1.getValue();
        } else {
            obj = null;
        }
        this.padAndPcPlayVm = obj instanceof C07HB ? (C07HB) obj : null;
    }

    public final View updateMargin(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            UIUtils.updateLayoutMargin(view, i, i2, i3, i4);
            return view;
        }
        return null;
    }
}
