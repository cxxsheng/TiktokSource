package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.036H, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C036H {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(VideoViewHolder viewHolder, final VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        final ViewGroup viewGroup = (ViewGroup) viewHolder.LJJJJZI(R.id.ig__res_0x7f0a3aac);
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.036F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C036H.LIZIZ(params, viewGroup, true, true);
                }
            }, 500L);
        }
        final ViewGroup viewGroup2 = (ViewGroup) viewHolder.LJJJJZI(R.id.ihc);
        if (viewGroup2 != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.036I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<View> listLIZ = ViewExtensionKt.LIZ(viewGroup2);
                    VideoViewHolderProducerParams videoViewHolderProducerParams = params;
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        C036H.LIZIZ(videoViewHolderProducerParams, (View) it.next(), true, true);
                    }
                }
            }, 500L);
        }
        final ViewGroup viewGroup3 = (ViewGroup) viewHolder.LJJJJZI(R.id.fn__res_0x7f0a28f1);
        if (viewGroup3 != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup3, new Runnable() { // from class: X.036G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C036H.LIZIZ(params, viewGroup3, true, false);
                }
            }, 500L);
        }
    }

    public static void LIZIZ(VideoViewHolderProducerParams params, View view, boolean z, boolean z2) {
        float f;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        if (z2) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(params, 564));
        if (z) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        view.setAlpha(f);
        if (view instanceof ViewGroup) {
            Iterator<T> it = ViewExtensionKt.LIZ(view).iterator();
            while (it.hasNext()) {
                LIZIZ(params, (View) it.next(), false, z2);
            }
        }
    }
}
