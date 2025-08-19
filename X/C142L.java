package X;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.template.SkyLightCenterView;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142L, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142L {
    public static final /* synthetic */ int LIZ = 0;

    public static RecyclerView.ViewHolder LIZ(ViewGroup parent, final int i, C143G c143g, SecType secType, C141R c141r) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RecyclerView.ViewHolder viewHolderLIZJ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            if (i == 1 && c143g != null && (viewHolderLIZJ = c143g.LIZJ(1)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("命中缓存, type = ");
                sb.append(i);
                Log.d("SkyLightPreload", StringBuilderCache.release(sb));
                Task.call(new Callable() { // from class: X.02IZ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("is_hit", 1);
                        eventMapBuilderNewBuilder.appendParam("view_type", i);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_preload_hit_rate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.SkyLightViewHolderFactory", "com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.SkyLightViewHolderFactory$createViewHolder$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                }, Task.BACKGROUND_EXECUTOR);
                return viewHolderLIZJ;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("未命中缓存， type = ");
            sb2.append(i);
            Log.d("SkyLightPreload", StringBuilderCache.release(sb2));
            Task.call(new Callable() { // from class: X.02Ia
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_hit", 0);
                    eventMapBuilderNewBuilder.appendParam("view_type", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_preload_hit_rate", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.SkyLightViewHolderFactory", "com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.SkyLightViewHolderFactory$createViewHolder$2", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
        if (i == 16) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11dc, parent, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
                return new C142N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            final Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new RecyclerView.ViewHolder(context) { // from class: X.142M
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(new View(context));
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.itemView.setVisibility(8);
                }
            };
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (C018A.LIZ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2397141Ilx.LIZIZ.LJJLIIIJJIZ(R.layout.__res_0x7f0d11d9, null, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            Log.d("SkyLightViewHolderFactory", "createCommonContainer fastPath");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d11d9, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ma3);
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        SkyLightCenterView skyLightCenterView = new SkyLightCenterView(context3, null, 6);
        skyLightCenterView.setId(R.id.jb4);
        SceneContextHookUtil.setViewInvokePoint(skyLightCenterView, "com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.base.SkyLightViewHolderFactory.createViewHolder()");
        viewGroup.addView(skyLightCenterView);
        if (c141r != null && secType != null) {
            return new C202436142t(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, secType, c141r);
        }
        ALog.w("SkyLightViewHolderFactory", "should not reach here.");
        final Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        return new RecyclerView.ViewHolder(context4) { // from class: X.142M
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new View(context4));
                Intrinsics.checkNotNullParameter(context4, "context");
                this.itemView.setVisibility(8);
            }
        };
    }
}
