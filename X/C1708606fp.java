package X;

import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.palette.graphics.Palette;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ToolbarBackgroundConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1708606fp extends ReplayPortraitBottomToolbarPresenter {
    public final ViewGroup r;
    public final ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f1214t;

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter
    public final void LJIILJJIL() {
    }

    static {
        new LinkedHashMap();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter, com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final void LJIIIZ() {
        super.LJIIIZ();
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.setBackground(null);
        }
        ImageView imageView2 = this.s;
        if (imageView2 != null) {
            imageView2.setBackgroundColor(0);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter
    public final void LJIILIIL() {
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            ToolbarButton config = (ToolbarButton) it.next();
            ExtendedToolbarButton.g.getClass();
            C1673606aB c1673606aBLIZ = C1673706aC.LIZ(config);
            View view = LIZJ().get(c1673606aBLIZ);
            if (view != null) {
                Intrinsics.checkNotNullParameter(config, "config");
                ViewGroup viewGroup = this.r;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                LIZIZ().LJJIFFI(view, c1673606aBLIZ);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter
    public final ViewGroup LJIIJ(ToolbarButton config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.r;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter, com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter
    public final void LJII(Object[] objArr) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        Episode episodeLIZ;
        ToolbarBackgroundConfig toolbarBackgroundConfig;
        Long lValueOf;
        IImageModel iImageModel;
        int width;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        InterfaceC1162304Zu interfaceC1162304Zu;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.LJII(objArr);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class);
        ViewGroup viewGroup = this.f1214t;
        DataCenter dataCenter = this.b;
        abstractC1711206gFLIZ.getClass();
        GenericDraweeHierarchy genericDraweeHierarchy = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            C1666106Xo c1666106XoLIZ = C06Y0.LIZ(dataCenter);
            marginLayoutParams.leftMargin = C1621630sBy.LIZJ(6.0f);
            c1666106XoLIZ.getClass();
            marginLayoutParams.rightMargin = C1621630sBy.LIZJ(6 + 12.0f);
        }
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter2)) != null && (toolbarBackgroundConfig = episodeLIZ.toolbarBackgroundConfig) != null && (lValueOf = Long.valueOf(toolbarBackgroundConfig.needSwitch)) != null) {
            if (lValueOf.longValue() == 1) {
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter3 = this.b;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter3);
                if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.s.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[17])) != null && interfaceC1162304Zu.getValue() != null) {
                    Bitmap bitmap = (Bitmap) interfaceC1162304Zu.getValue();
                    if (bitmap != null) {
                        new Palette.Builder(bitmap).LIZJ(new C1678460tfd(this));
                        return;
                    }
                    return;
                }
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.b);
                if (replayDataContextLIZIZ2 == null || (interfaceC1162704Zy = (InterfaceC1162704Zy) replayDataContextLIZIZ2.s.LIZ(replayDataContextLIZIZ2, ReplayDataContext.R[17])) == null || (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) == null) {
                    return;
                }
                observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 381), 198));
                return;
            }
            if (lValueOf.longValue() == 2) {
                String str = toolbarBackgroundConfig.color;
                if (str == null) {
                    return;
                }
                try {
                    ImageView imageView = this.s;
                    if (imageView == null) {
                        return;
                    }
                    imageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.pre.rep55", "utoo2ba", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("VSPortraitVideoBottomToolbarWidget", e.getMessage());
                    return;
                }
            }
            if (lValueOf.longValue() != 3 || (iImageModel = toolbarBackgroundConfig.background) == null) {
                return;
            }
            ImageView imageView2 = this.s;
            if (imageView2 instanceof HSImageView) {
                DraweeView draweeView = (DraweeView) imageView2;
                GenericDraweeHierarchy genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView.getHierarchy();
                if (genericDraweeHierarchy2 != null) {
                    genericDraweeHierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
                    genericDraweeHierarchy2.setActualImageFocusPoint(new PointF(0.5f, 0.0f));
                    HSImageView hSImageView = (HSImageView) this.s;
                    ImageLoader.LJI(hSImageView, iImageModel, hSImageView.getWidth(), this.s.getHeight());
                    genericDraweeHierarchy = genericDraweeHierarchy2;
                }
                draweeView.setHierarchy(genericDraweeHierarchy);
                return;
            }
            int height = 0;
            if (imageView2 != null) {
                width = imageView2.getWidth();
            } else {
                width = 0;
            }
            ImageView imageView3 = this.s;
            if (imageView3 != null) {
                height = imageView3.getHeight();
            }
            LiveImageUtils.LJIIL(imageView2, iImageModel, width, height);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1708606fp(ViewGroup viewGroup, ImageView imageView, ViewGroup viewGroup2, View view, FragmentActivity context, LifecycleOwner owner, DataCenter dataCenter) {
        super(view, context, owner, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.r = viewGroup;
        this.s = imageView;
        this.f1214t = viewGroup2;
    }
}
