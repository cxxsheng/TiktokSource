package com.bytedance.android.live.broadcast.liveprocast.ui;

import X.C0PLU;
import X.C0PLW;
import X.C2359291HGy;
import X.C651600PaN;
import X.InterfaceC2213031Bcg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiDeviceConnectDialog extends LiveDialogFragment {
    public static final C651600PaN Companion = new Object() { // from class: X.0PaN
    };
    public View btnExit;
    public View btnGuide;
    public View btnIcon;
    public final C0PLW byteCastService;
    public InterfaceC2213031Bcg connectionListener;
    public Function0<Unit> dismissListener;
    public ImageView qrCodeImg;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    public MultiDeviceConnectDialog() {
        this(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        eventShowTrack();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C0PLW c0plw;
        super.onDestroyView();
        InterfaceC2213031Bcg interfaceC2213031Bcg = this.connectionListener;
        if (interfaceC2213031Bcg != null && (c0plw = this.byteCastService) != null) {
            c0plw.LJLIIIL("douyin_screencast", interfaceC2213031Bcg);
        }
        C0PLW c0plw2 = this.byteCastService;
        if (c0plw2 != null) {
            c0plw2.LJJIJLIJ(null);
        }
    }

    private final void eventShowTrack() {
        String str;
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
        Pair[] pairArr = new Pair[2];
        if (C0PLU.LIZIZ("game") != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_live", str);
        pairArr[1] = TuplesKt.to("live_type", "game");
        C2359291HGy.LIZLLL().sendLog("livesdk_multi_device_live_phone_camera_show", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    private final void initListener() {
        View view = this.btnExit;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnExit");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 230));
        View view3 = this.btnGuide;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGuide");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 21));
        C0PLW c0plw = this.byteCastService;
        if (c0plw != null) {
            c0plw.LJJIJLIJ(new ALambdaS846S0100000_15(this, 31));
        }
        InterfaceC2213031Bcg interfaceC2213031Bcg = new InterfaceC2213031Bcg() { // from class: X.0PaL
            @Override // X.InterfaceC2213031Bcg
            public final void LIZ(JsonObject jsonObject) {
            }

            @Override // X.InterfaceC2213031Bcg
            public final void LIZIZ(int i, String deviceName, String disconnectReason) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
            }

            @Override // X.InterfaceC2213031Bcg
            public final void onConnected(String scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("connectionListener, onConnected, isAdded: ");
                sb.append(this.LIZ.isAdded());
                ALogger.i("MultiDeviceConnectDialog", StringBuilderCache.release(sb));
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(this.LIZ, 32));
            }
        };
        C0PLW c0plw2 = this.byteCastService;
        if (c0plw2 != null) {
            c0plw2.LJJLIL("douyin_screencast", interfaceC2213031Bcg);
        }
        this.connectionListener = interfaceC2213031Bcg;
    }

    public final void updateQrCode() {
        String strRelease;
        C0PLW c0plw = this.byteCastService;
        if (c0plw != null) {
            String strF0 = c0plw.f0();
            if (strF0 == null) {
                strF0 = "";
            }
            CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
            if (C0PLU.LIZIZ("game") != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strF0);
                sb.append("&is_live=1");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strF0);
                sb2.append("&is_live=0");
                strRelease = StringBuilderCache.release(sb2);
            }
            Bitmap bitmapLLZZZZ = c0plw.LLZZZZ(strRelease);
            if (bitmapLLZZZZ != null) {
                ImageView imageView = this.qrCodeImg;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeImg");
                    imageView = null;
                }
                imageView.setImageBitmap(bitmapLLZZZZ);
            }
        }
    }

    public MultiDeviceConnectDialog(Function0<Unit> function0) {
        C0PLW liveByteCastSinkService;
        this.dismissListener = function0;
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null) {
            liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService();
        } else {
            liveByteCastSinkService = null;
        }
        this.byteCastService = liveByteCastSinkService;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ALogger.d("MultiDeviceConnectDialog", "onCreate");
        setStyle(1, R.style.__res_0x7f120b79);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ll8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.qrCodeImg = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.chv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.btnExit = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ci__res_0x7f0a14fa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.btnIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ci8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.btnGuide = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        updateQrCode();
    }

    public final void eventTrack(String str) {
        String str2;
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
        Pair[] pairArr = new Pair[3];
        if (C0PLU.LIZIZ("game") != null) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[0] = TuplesKt.to("is_live", str2);
        pairArr[1] = TuplesKt.to("click_area", str);
        pairArr[2] = TuplesKt.to("live_type", "game");
        C2359291HGy.LIZLLL().sendLog("livesdk_multi_device_live_phone_camera_click", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e7c, viewGroup, false);
    }
}
