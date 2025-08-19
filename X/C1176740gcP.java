package X;

import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176740gcP extends AbstractC1178090gea {
    public C1163530gH6 b;
    public ImageView c;
    public WeakReference<InterfaceC1057950dWo> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1176740gcP(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        InterfaceC1057950dWo interfaceC1057950dWo;
        ImageView imageView;
        InterfaceC1057950dWo interfaceC1057950dWo2;
        WeakReference<VideoItemParams> weakReference;
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        View videoView;
        Context context;
        ComponentActivity componentActivity;
        this.b = C880720Ya3.LIZ(this.a);
        this.c = (ImageView) this.a.findViewById(R.id.xei);
        C1163530gH6 c1163530gH6 = this.b;
        View viewUS = null;
        if (c1163530gH6 != null && (weakReference = c1163530gH6.i) != null && (videoItemParams = weakReference.get()) != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null && (videoView = feedPlayerAbility.getVideoView()) != null && (context = videoView.getContext()) != null) {
            Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
            if ((activityByContext instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityByContext) != null) {
                this.d = new WeakReference<>(SearchEntranceService.INSTANCE.getSearchEntranceAbility(componentActivity));
            }
        }
        WeakReference<InterfaceC1057950dWo> weakReference2 = this.d;
        if (weakReference2 != null && (interfaceC1057950dWo = weakReference2.get()) != null && interfaceC1057950dWo.uS() != null) {
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            WeakReference<InterfaceC1057950dWo> weakReference3 = this.d;
            if (weakReference3 != null && (interfaceC1057950dWo2 = weakReference3.get()) != null) {
                viewUS = interfaceC1057950dWo2.uS();
            }
            if ((viewUS instanceof ImageView) && (imageView = (ImageView) viewUS) != null) {
                int[] iArr = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    C864730XpM.LJ(imageView.getWidth(), imageView.getHeight(), imageView3);
                }
                ImageView imageView4 = this.c;
                if (imageView4 != null) {
                    C864730XpM.LJIIJ(iArr[1], imageView4);
                }
                ImageView imageView5 = this.c;
                if (imageView5 != null) {
                    C864730XpM.LJIIIZ((ScreenUtils.getScreenWidth(this.a) - iArr[0]) - imageView.getWidth(), imageView5);
                }
                ImageView imageView6 = this.c;
                if (imageView6 != null) {
                    imageView6.setImageDrawable(imageView.getDrawable());
                }
            }
            ImageView imageView7 = this.c;
            if (imageView7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView7, new ACListenerS42S0100000_4(this, 450));
                return;
            }
            return;
        }
        ImageView imageView8 = this.c;
        if (imageView8 != null) {
            imageView8.setVisibility(8);
        }
    }
}
