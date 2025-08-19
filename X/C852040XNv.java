package X;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUsersComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.liveanim.LiveAnimatorManager;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.setting.RecentUserInteractStrategyExper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852040XNv extends C0XF0<RecentlyUser, C852050XNw> {
    public static final /* synthetic */ int g = 0;
    public final InterfaceC829820Wa9 b;
    public final boolean c;
    public final C0XO0 d;
    public final Lazy e;
    public final Lazy f;

    public static int LJII() {
        int i;
        if (HomeSideBarUiStyle.LIZ()) {
            i = 56;
        } else {
            i = 48;
        }
        return (int) (i + C849930XFs.LIZ.LIZJ().LIZIZ() + 5);
    }

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        C852050XNw holder = (C852050XNw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        FrameLayout liveContainer = holder.a;
        Intrinsics.checkNotNullExpressionValue(liveContainer, "liveContainer");
        holder.i2();
        if (RecentUserInteractStrategyExper.LIZ()) {
            C140R c140r = C140R.b;
            Object listener = holder.l.getValue();
            c140r.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) C140R.c).remove(listener);
        }
    }

    @Override // X.C0XF0
    public final void LJ(RecyclerView.ViewHolder viewHolder) {
        Lifecycle.State currentState;
        LifecycleRegistry lifecycleRegistry;
        C852050XNw holder = (C852050XNw) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getClass();
        if (RecentUserInteractStrategyExper.LIZ()) {
            C140R c140r = C140R.b;
            final RecentlyUsersComponent lifeCycleOwner = holder.f2438m.d.getLifeCycleOwner();
            final C852070XNy listener = (C852070XNy) holder.l.getValue();
            c140r.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (lifeCycleOwner != null && (lifecycleRegistry = lifeCycleOwner.g) != null) {
                currentState = lifecycleRegistry.getCurrentState();
            } else {
                currentState = null;
            }
            if (currentState != Lifecycle.State.DESTROYED) {
                ArrayList arrayList = (ArrayList) C140R.c;
                if (!arrayList.contains(listener)) {
                    arrayList.add(listener);
                }
                if (lifeCycleOwner != null) {
                    lifeCycleOwner.g.addObserver(new LifecycleEventObserver(lifeCycleOwner, listener) { // from class: X.0XNx
                        public final LifecycleOwner a;
                        public final C034Q b;

                        {
                            Intrinsics.checkNotNullParameter(lifeCycleOwner, "mOwner");
                            Intrinsics.checkNotNullParameter(listener, "mWrapped");
                            this.a = lifeCycleOwner;
                            this.b = listener;
                        }

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            Intrinsics.checkNotNullParameter(source, "source");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                                C140R c140r2 = C140R.b;
                                C034Q listener2 = this.b;
                                c140r2.getClass();
                                Intrinsics.checkNotNullParameter(listener2, "listener");
                                ((ArrayList) C140R.c).remove(listener2);
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (HomeSideBarUiStyle.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15b5, parent, false);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams.height = DuxUnitExtensionKt.dp2px(LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15b4, parent, false);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            layoutParams2.height = DuxUnitExtensionKt.dp2px(LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C852050XNw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, RecentlyUser recentlyUser) {
        List<String> urlList;
        Object parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iDp2px;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i;
        C852050XNw holder = (C852050XNw) viewHolder;
        RecentlyUser recentlyUser2 = recentlyUser;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(recentlyUser2, "recentlyUser");
        holder.getClass();
        holder.j = recentlyUser2;
        holder.f.setText(recentlyUser2.getNickname());
        UrlModel avatarThumb = recentlyUser2.getAvatarThumb();
        View view = null;
        if (avatarThumb != null) {
            urlList = avatarThumb.getUrlList();
        } else {
            urlList = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        C0WY7.LIZ(lightenImageRequestBuilderLoad, "RecentlyUserViewBinder", holder.f2438m.d.LIZ().LIZJ);
        lightenImageRequestBuilderLoad.into(holder.e);
        lightenImageRequestBuilderLoad.placeholder(((Number) holder.f2438m.e.getValue()).intValue());
        lightenImageRequestBuilderLoad.display();
        if (C0XO6.LIZ(recentlyUser2)) {
            holder.j2(false);
            holder.a.setVisibility(0);
            FrameLayout frameLayout = holder.a;
            if (frameLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bfb)) != null) {
                if (HomeSideBarUiStyle.LIZ()) {
                    i = R.drawable.__res_0x7f084ef2;
                } else {
                    i = R.drawable.__res_0x7f084ef1;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(i);
            }
            FrameLayout frameLayout2 = holder.a;
            if (frameLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id.avatar_live_tag)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f0813f1);
            }
            FrameLayout liveContainer = holder.a;
            Intrinsics.checkNotNullExpressionValue(liveContainer, "liveContainer");
            holder.i = true;
            if (holder.d == null) {
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C10930049d c10930049d = new C10930049d(context);
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR);
                Paint paint = c10930049d.a;
                if (paint != null) {
                    paint.setShader(linearGradient);
                }
                Paint paint2 = c10930049d.l;
                if (paint2 != null) {
                    paint2.setShader(linearGradient);
                }
                int iDp2px2 = UnitUtils.dp2px(2.0d);
                c10930049d.setPadding(iDp2px2, iDp2px2, iDp2px2, iDp2px2);
                c10930049d.setId(R.id.ya3);
                SceneContextHookUtil.setViewInvokePoint(c10930049d, "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUserViewBinder$ViewHolder.prepareLiveAnimation()");
                holder.d = c10930049d;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                if (HomeSideBarUiStyle.LIZ()) {
                    iDp2px = UnitUtils.dp2px(56.0d);
                } else {
                    iDp2px = UnitUtils.dp2px(48.0d);
                }
                layoutParams.width = iDp2px;
                layoutParams.height = iDp2px;
                layoutParams.gravity = 17;
                liveContainer.addView(holder.d, layoutParams);
            }
            FrameLayout frameLayout3 = holder.a;
            if (frameLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.bfb)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            LiveAnimatorManager liveAnimatorManagerH2 = holder.h2();
            FrameLayout frameLayout4 = holder.a;
            if (frameLayout4 != null) {
                parent = frameLayout4.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                view = (View) parent;
            }
            liveAnimatorManagerH2.getClass();
            if (view != null) {
                liveAnimatorManagerH2.LIZ = new C0XO3((C10930049d) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ya3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_live_tag), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.an7));
            }
            holder.h2().LIZIZ();
            InterfaceC829820Wa9 interfaceC829820Wa9 = holder.f2438m.b;
            if (interfaceC829820Wa9 != null) {
                interfaceC829820Wa9.LJLJJLL((C852080XNz) holder.k.getValue());
                return;
            }
            return;
        }
        if (!recentlyUser2.getFromSideBarCache() && recentlyUser2.getHasRedDot()) {
            holder.j2(true);
            FrameLayout liveContainer2 = holder.a;
            Intrinsics.checkNotNullExpressionValue(liveContainer2, "liveContainer");
            holder.i2();
            holder.a.setVisibility(8);
            return;
        }
        FrameLayout liveContainer3 = holder.a;
        Intrinsics.checkNotNullExpressionValue(liveContainer3, "liveContainer");
        holder.i2();
        holder.a.setVisibility(8);
        holder.j2(false);
    }

    public C852040XNv(InterfaceC829820Wa9 interfaceC829820Wa9, boolean z, C0XG2 bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.b = interfaceC829820Wa9;
        this.c = z;
        this.d = bridge;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 767));
    }
}
