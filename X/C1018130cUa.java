package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.textview.AlwaysMarqueeTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018130cUa extends AbstractC874350YBq implements InterfaceC926540a6r, InterfaceC1012830cM2, InterfaceC926550a6s, InterfaceC1008010cEG {
    public final TextView A;
    public final ImageView B;
    public final ViewGroup C;
    public final FrameLayout D;
    public final Lazy E;
    public boolean F;
    public InterfaceC926570a6u G;
    public final View H;
    public final AlwaysMarqueeTextView I;

    /* renamed from: J, reason: collision with root package name */
    public final AppCompatImageView f2810J;
    public final Lazy K;
    public boolean L;
    public final C930170aCi M;
    public final String i;
    public final InterfaceC1477705jg j;
    public final DmtTextView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f2811m;
    public final ImageView n;
    public final SmartAvatarImageView o;
    public final View p;
    public final DmtTextView q;
    public final View r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f2812t;
    public final ImageView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final View y;
    public final ViewGroup z;

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void LJJLJ() {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void LJLLI() {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void setAttached(boolean z) {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.AbstractC874350YBq
    public final void u2() {
        this.F = true;
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void w0() {
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
    }

    @Override // X.InterfaceC926580a6v
    public final InterfaceC926570a6u A0() {
        return this.G;
    }

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    @Override // X.InterfaceC926570a6u
    public final void LLLILZ() {
        C926560a6t.LIZ(this);
    }

    @Override // X.InterfaceC1012830cM2
    public final View LLZZZIL() {
        return this.l;
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return this.F;
    }

    @Override // X.InterfaceC1012830cM2
    public final DmtTextView v0() {
        return this.k;
    }

    @Override // X.InterfaceC1012830cM2
    public final boolean LLILIL() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1008010cEG
    public final void u() {
        InterfaceC1477705jg interfaceC1477705jg = this.j;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClick(this.itemView, (Aweme) this.a, this.i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        String aid;
        T t2 = this.a;
        if (t2 == 0 || TextUtils.isEmpty(((Aweme) t2).getAid()) || (aid = ((Aweme) this.a).getAid()) == null) {
            return "";
        }
        return aid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4 A[PHI: r2
      0x00d4: PHI (r2v3 float) = (r2v2 float), (r2v4 float) binds: [B:34:0x00cb, B:36:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC874350YBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2() {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1018130cUa.p2():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x066f  */
    @Override // X.AbstractC874350YBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1018130cUa.q2():void");
    }

    @Override // X.InterfaceC926570a6u
    public final void LLJZ(Room room) {
        C926560a6t.LIZJ(this, room);
    }

    @Override // X.InterfaceC926570a6u
    public final void U0(Aweme aweme) {
        C926560a6t.LIZIZ(this, aweme);
    }

    @Override // X.InterfaceC926580a6v
    public final void H1(C1477205jb dislikeImpl) {
        Intrinsics.checkNotNullParameter(dislikeImpl, "dislikeImpl");
        this.G = dislikeImpl;
    }

    public static void A2(String str) {
        String str2;
        if (AnonymousClass0113.LIZ > 1) {
            str2 = "all";
        } else {
            str2 = "key";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("into_type", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    @Override // X.InterfaceC1012830cM2
    public final void m1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Schedulers.io().scheduleDirect(new RunnableC1013330cMq(aweme));
    }

    public final int C2(String str, int i) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.sta89", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(int i, Aweme aweme, boolean z) {
        int i2;
        if ((this.h instanceof FragmentActivity) && !this.L) {
            this.L = true;
        }
        if (aweme != 0) {
            this.a = aweme;
            this.F = true;
            q2();
            ImageView imageView = this.f2812t;
            if (C1699130uCy.LJIIIIZZ(aweme) && !C1699130uCy.LJIILL(aweme) && C1699130uCy.LIZJ()) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            ImageView imageView2 = this.u;
            if (C21629519e6.LJJJJI(aweme) && !aweme.isMixAweme()) {
                PhotosService.LIZIZ.LJJIJL(imageView2, aweme);
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v75, types: [X.0aCi] */
    public C1018130cUa(final View itemView, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = str;
        this.j = interfaceC1477705jg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o0_res_0x7f0ac0b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o2_res_0x7f0ac0b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f2811m = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k___res_0x7f0a4c63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.o = (SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vxi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kkr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h_v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.s = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p0o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f2812t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tbn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.u = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2y0_res_0x7f0abbf9);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2yz_res_0x7f0abbf8);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2yy_res_0x7f0abbf7);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t45);
        this.z = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_j_res_0x7f0a8522);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2yx_res_0x7f0abbf6);
        this.B = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k0_);
        this.C = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_h_res_0x7f0a8520);
        this.D = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kst);
        this.E = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS859S0100000_28(this, 474));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.I = (AlwaysMarqueeTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r0v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.f2810J = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 425));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this, itemView, 840));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS16S0200000_2(this, itemView, 841));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new View.OnLongClickListener() { // from class: X.051F
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051F.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051F c051f, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051f.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.StaggeredGridTimelineV2ViewHolder$dislikeLongClickListener$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_StaggeredGridTimelineV2ViewHolder$dislikeLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Boolean boolValueOf = Boolean.valueOf(itemView.performLongClick());
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        RoundedLinearLayout roundedLinearLayout = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mmm);
        roundedLinearLayout.setRadius(0);
        if (C1003020c6D.LIZ()) {
            roundedLinearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1D1F2A"));
        }
        this.M = new DummyImageDisplayListener() { // from class: X.0aCi
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null) {
                    this.LIZIZ.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("width", imageInfo.getWidth());
                    eventMapBuilderNewBuilder.appendParam("height", imageInfo.getHeight());
                    eventMapBuilderNewBuilder.appendParam("whratio", Float.valueOf(imageInfo.getWidth() / imageInfo.getHeight()));
                    eventMapBuilderNewBuilder.appendParam("picture_size", ((imageInfo.getWidth() * imageInfo.getHeight()) * 2) / 1024);
                    eventMapBuilderNewBuilder.appendParam("is_cache", 0);
                    eventMapBuilderNewBuilder.appendParam("is_super_resolution", 0);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("homepage_fresh_cover_show", mapBuilder);
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z2(C1018130cUa c1018130cUa, SmartImageView smartImageView, UrlModel urlModel, boolean z, int i, int i2, boolean z2, boolean z3, int i3) {
        String str;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Aweme aweme;
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i = -1;
        }
        if ((i3 & 16) != 0) {
            i2 = -1;
        }
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        if ((i3 & 64) != 0) {
            z3 = false;
        }
        c1018130cUa.getClass();
        if (z2) {
            str = "StaggeredGridTimelineV2ViewHolderAvatar";
        } else {
            str = "StaggeredGridTimelineV2ViewHolder";
        }
        if (C1003020c6D.LIZ()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#242630");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1018130cUa.h, R.color.__res_0x7f060128);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.resize(i, i2);
        lightenImageRequestBuilderLoad.callerId(str);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        if (z3) {
            lightenImageRequestBuilderLoad.display(c1018130cUa.M);
        } else {
            lightenImageRequestBuilderLoad.display();
        }
        if (z && (aweme = (Aweme) c1018130cUa.a) != null && aweme.getVideo() != null) {
            Video video = ((Aweme) c1018130cUa.a).getVideo();
            Intrinsics.checkNotNull(video);
            video.setCachedOuterCoverUrl(urlModel);
            if (i > 0 && i2 > 0) {
                Video video2 = ((Aweme) c1018130cUa.a).getVideo();
                Intrinsics.checkNotNull(video2);
                video2.setCachedOuterCoverSize(new int[]{i, i2});
            }
        }
    }
}
