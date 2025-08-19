package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLChannelGuidePinTopExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0amf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952460amf {
    public static final C952460amf LIZ = new C952460amf();

    public static void LIZ(Context context, final String isMediumVideoPage) {
        InterfaceC1009050cFw pinTopAbility;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isMediumVideoPage, "isMediumVideoPage");
        if (((Boolean) MLChannelGuidePinTopExp.LIZ.getValue()).booleanValue() && (pinTopAbility = EzHomePage.getPinTopAbility()) != null) {
            InterfaceC2208541BPd interfaceC2208541BPd = new InterfaceC2208541BPd() { // from class: X.0amd
                @Override // X.InterfaceC2208541BPd
                public final void onSuccess() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("tab_order", 1);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_tab_sort_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelPinTopHelper", "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelPinTopHelper$showDialog$1", "onSuccess", "()V", "0");
                }

                @Override // X.InterfaceC2208541BPd
                public final void LJ(PinTopFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (reason == PinTopFailedReason.ALREADY_IN_RIGHT_POSITION) {
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "当前已在常看位置");
                    }
                }
            };
            InterfaceC1223740hqD interfaceC1223740hqD = new InterfaceC1223740hqD() { // from class: X.0amc
                @Override // X.InterfaceC1223740hqD
                public final void LJFF(PinTopDismissReason reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // X.InterfaceC1223740hqD
                public final void onShow() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
                    eventMapBuilderNewBuilder.appendParam("is_medium_video_page", isMediumVideoPage);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_tab_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelPinTopHelper", "com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelPinTopHelper$showDialog$2", "onShow", "()V", "0");
                }
            };
            RelativeLayout relativeLayout = new RelativeLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 122, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            final DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
            Lighten.load("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/ml_video_channel_tab_guide.webp").loadBitmap(new ImageLoadListener() { // from class: X.0L3G
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    duxImageView.setImageBitmap(bitmap);
                }
            });
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.addRule(14, -1);
            layoutParams.addRule(12, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
            relativeLayout.addView(duxImageView);
            pinTopAbility.Mo0(new C1013230cMg("mediumvideo_normal_pin_top_bottom_window", "homepage_mediumvideo", interfaceC2208541BPd, interfaceC1223740hqD, null, new C1BYP("确定", "下次再说", (CharSequence) "将长视频频道向右移动，使用更顺手", (CharSequence) "你可以更便捷地找到感兴趣的长视频", (View) relativeLayout, (Integer) 0, 16), 16));
        }
    }
}
