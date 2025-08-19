package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggAudioView;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggDialogHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797130wl2 implements StyleController {
    public ThanksDiggAudioView LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToDialog(DuxAlertDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // com.bytedance.dux.dialog.alert.StyleController
    public final void attachToParent(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d054b, (ViewGroup) null);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ce1);
        SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.npi);
        this.LIZ = (ThanksDiggAudioView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4sx_res_0x7f0ac7a3);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(this.LIZIZ));
        lightenImageRequestBuilderLoad.callerId("thanks digg avatar");
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        ThanksDiggDialogHelper.LIZ.getClass();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((String) ThanksDiggDialogHelper.LIZIZ.getValue());
        lightenImageRequestBuilderLoad2.callerId("thanks digg icon");
        lightenImageRequestBuilderLoad2.into(smartImageView2);
        lightenImageRequestBuilderLoad2.display();
        ThanksDiggAudioView thanksDiggAudioView = this.LIZ;
        if (thanksDiggAudioView != null) {
            thanksDiggAudioView.setAuthorUid(this.LIZLLL);
        }
        ThanksDiggAudioView thanksDiggAudioView2 = this.LIZ;
        if (thanksDiggAudioView2 != null) {
            String str = this.LIZJ;
            thanksDiggAudioView2.getDtvPlayTime().setText("--''");
            thanksDiggAudioView2.f = str;
            if (str != null) {
                TTVideoEngine player = thanksDiggAudioView2.getPlayer();
                VideoRef videoRef = new VideoRef();
                try {
                    videoRef.extractFields(new JSONObject(str));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.v.diy.tha.tha2", "gvimod", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog.e("thanks digg dialog play error", th);
                }
                VideoModel videoModel = new VideoModel();
                videoModel.setVideoRef(videoRef);
                player.setVideoModel(videoModel);
                thanksDiggAudioView2.getPlayer().prepare();
            }
        }
        parent.addView(viewInflate);
    }

    public C1797130wl2(UrlModel urlModel, String str, FragmentActivity activity, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ = urlModel;
        this.LIZJ = str;
        this.LIZLLL = str2;
        try {
            activity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0wl1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    ThanksDiggAudioView thanksDiggAudioView = this.a.LIZ;
                    if (thanksDiggAudioView != null && thanksDiggAudioView.LIZ()) {
                        thanksDiggAudioView.getPlayer().pause();
                        thanksDiggAudioView.getIvAudioSwitch().setSelected(false);
                        thanksDiggAudioView.LIZIZ();
                    }
                }
            });
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tha.tha1", "<i", "java/lang/ClassCastException", ProfileManager.VERSION);
            IMLog.LIZJ("convert class exception: " + e);
        }
    }
}
