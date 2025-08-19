package X;

import Y.ACListenerS0S1601000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0duW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072650duW {
    public static List<Float> LIZIZ;
    public static final IVideoSpeedService LIZ = VideoSpeedService.LJIIL();
    public static final int LIZJ = UnitUtils.dp2px(68.0d);

    public static View LIZ(Context context, ActionsManager actionsManager, Aweme aweme, String str) throws Throwable {
        float speed;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ViewGroup viewGroup;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09c9, new FrameLayout(context), false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        float f = 1.0f;
        if (FeedLiveShareServiceImpl.LJIIL().LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            objectRef.element = "call_co_play";
            speed = FeedLiveShareServiceImpl.LJIIL().LJII().LLLILZLLLI();
        } else {
            C1690690tzM.LIZJ().getClass();
            ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
            if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
        }
        List<Float> listLIZ = LIZIZ;
        if (listLIZ == null) {
            listLIZ = LIZ.LIZ();
            LIZIZ = listLIZ;
        }
        if (C1072660duX.LIZ(speed, listLIZ)) {
            speed = 1.0f;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int iIndexOf = listLIZ.indexOf(Float.valueOf(speed));
        intRef.element = iIndexOf;
        if (iIndexOf < 0) {
            intRef.element = 1;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp0)) != null) {
            Iterator<View> it = new C824840WHf(viewGroup).iterator();
            int i2 = 0;
            while (true) {
                C824830WHe c824830WHe = (C824830WHe) it;
                if (!c824830WHe.hasNext()) {
                    break;
                }
                Object next = c824830WHe.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = f;
                if (i2 < listLIZ.size()) {
                    floatRef.element = listLIZ.get(i2).floatValue();
                    view.setVisibility(i);
                } else {
                    view.setVisibility(8);
                }
                boolean z = view instanceof TextView;
                if (z && (textView2 = (TextView) view) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C840710Wri.LIZ(floatRef.element));
                    sb.append('x');
                    textView2.setText(StringBuilderCache.release(sb));
                }
                if (i2 == intRef.element && z) {
                    view.setBackgroundResource(R.drawable.__res_0x7f0815ba);
                    if (z && (textView = (TextView) view) != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0615e0));
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS0S1601000_24(i2, intRef, actionsManager, context, aweme, floatRef, str, objectRef, 0));
                i2 = i3;
                i = 0;
                f = 1.0f;
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static View LIZIZ(Context context, ActionsManager actionsManager, Aweme aweme, String str) throws Throwable {
        float speed;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        ViewGroup viewGroup;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09c8, new FrameLayout(context), false);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        float f = 1.0f;
        if (FeedLiveShareServiceImpl.LJIIL().LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            objectRef.element = "call_co_play";
            speed = FeedLiveShareServiceImpl.LJIIL().LJII().LLLILZLLLI();
        } else {
            C1690690tzM.LIZJ().getClass();
            ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
            if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
        }
        List<Float> listLIZ = LIZIZ;
        if (listLIZ == null) {
            listLIZ = LIZ.LIZ();
            LIZIZ = listLIZ;
        }
        if (C1072660duX.LIZ(speed, listLIZ)) {
            speed = 1.0f;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int iIndexOf = listLIZ.indexOf(Float.valueOf(speed));
        intRef.element = iIndexOf;
        if (iIndexOf < 0) {
            intRef.element = 1;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp0)) != null) {
            Iterator<View> it = new C824860WHh(viewGroup).iterator();
            int i2 = 0;
            while (true) {
                C824850WHg c824850WHg = (C824850WHg) it;
                if (!c824850WHg.hasNext()) {
                    break;
                }
                Object next = c824850WHg.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = f;
                if (i2 < listLIZ.size()) {
                    floatRef.element = listLIZ.get(i2).floatValue();
                    view.setVisibility(i);
                } else {
                    view.setVisibility(8);
                }
                boolean z = view instanceof TextView;
                if (z && (textView2 = (TextView) view) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C840710Wri.LIZ(floatRef.element));
                    sb.append('x');
                    textView2.setText(StringBuilderCache.release(sb));
                }
                if (i2 == intRef.element && z && (textView = (TextView) view) != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06103a));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS0S1601000_24(i2, intRef, actionsManager, context, aweme, floatRef, str, objectRef, 1));
                i2 = i3;
                i = 0;
                f = 1.0f;
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
