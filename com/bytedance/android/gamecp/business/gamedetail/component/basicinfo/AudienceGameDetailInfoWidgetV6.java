package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C1002930c64;
import X.C19619511ig;
import X.C19664911q0;
import X.C19670511qu;
import X.C19672711rG;
import X.C19682011sl;
import X.C2190008bH;
import X.C2192808bj;
import X.C2199608cp;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailDescListView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget;
import com.bytedance.android.gamecp.business.view.GameDetailTitleTextView;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class AudienceGameDetailInfoWidgetV6 extends BaseGameDetailWidget<C19682011sl> {
    public View A;
    public TextView B;
    public TextView C;
    public View D;
    public View E;
    public HSImageView F;
    public TextView G;
    public TextView H;
    public final Lazy H0;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f5420J;
    public TextView K;
    public TextView L;
    public final Lazy L0;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public C2192808bj f5421O;
    public final Lazy P;
    public View P0;
    public GameDetailDescListView Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f5422X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f5423Y;
    public final Lazy Z;
    public final Lazy b1;
    public final Lazy g1;
    public final C19619511ig n;
    public final C19664911q0 o;
    public final String p;
    public final Lazy p1;
    public View q;
    public HSImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5424t;
    public FlowLayout u;
    public final int u1;
    public FlowLayout v;
    public final Lazy v1;
    public View w;
    public TextView x;
    public final Lazy x1;
    public TextView y;
    public final Lazy y1;
    public TextView z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d1;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        GameCPLogger.LIZJ(this.p, "Game_Head_V6 onMount");
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juu);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju6);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju8);
        this.s = textView;
        if (textView != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView);
        }
        TextView textView2 = this.s;
        if (textView2 instanceof GameDetailTitleTextView) {
            Intrinsics.checkNotNull(textView2, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.view.GameDetailTitleTextView");
            GameDetailTitleTextView gameDetailTitleTextView = (GameDetailTitleTextView) textView2;
            int iLJ = UtilityKotlinExtentionsKt.LJ(14);
            int iLJ2 = UtilityKotlinExtentionsKt.LJ(20);
            gameDetailTitleTextView.getClass();
            if (iLJ2 >= iLJ && iLJ > 0) {
                gameDetailTitleTextView.a = iLJ;
                gameDetailTitleTextView.b = iLJ2;
            }
        }
        this.f5424t = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvh);
        FlowLayout flowLayout = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvl);
        this.u = flowLayout;
        if (flowLayout != null) {
            flowLayout.setSingleLineLimitChildNumber(true);
        }
        FlowLayout flowLayout2 = this.u;
        if (flowLayout2 != null) {
            flowLayout2.setSingleLine(true);
        }
        FlowLayout flowLayout3 = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juy);
        this.v = flowLayout3;
        if (flowLayout3 != null) {
            flowLayout3.setSingleLine(true);
        }
        FlowLayout flowLayout4 = this.v;
        if (flowLayout4 != null) {
            flowLayout4.setSingleLineLimitChildNumber(true);
        }
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvf);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jve);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvg);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juv);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju3);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju2);
        this.C = textView3;
        if (textView3 != null) {
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            C2199608cp.LIZ(400, textView3);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvd);
        this.B = textView4;
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
            C2199608cp.LIZ(400, textView4);
        }
        this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju0);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ju1);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jr5);
        this.F = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4ia_res_0x7f0ac5f9);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4id_res_0x7f0ac5fc);
        this.G = textView5;
        if (textView5 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView5);
        }
        TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._4ic_res_0x7f0ac5fb);
        this.H = textView6;
        if (textView6 != null) {
            C2199608cp.LIZ(400, textView6);
        }
    }

    public final void Kh(SpannableStringBuilder spannableStringBuilder) {
        if (this.p1.getValue() != null) {
            Drawable drawable = (Drawable) this.p1.getValue();
            Intrinsics.checkNotNull(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            drawableMutate.setBounds(0, 0, this.u1, ((Number) this.v1.getValue()).intValue());
            spannableStringBuilder.append("|", new C2190008bH(drawableMutate, 0, 6, 0), 33);
        }
    }

    public final void Jh(SpannableStringBuilder spannableStringBuilder) {
        if (this.V0.getValue() != null) {
            Drawable drawable = (Drawable) this.V0.getValue();
            Intrinsics.checkNotNull(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            drawableMutate.setBounds(0, 0, ((Number) this.b1.getValue()).intValue(), ((Number) this.g1.getValue()).intValue());
            spannableStringBuilder.append("|", new C2190008bH(drawableMutate, 0, 6, 0), 33);
            return;
        }
        spannableStringBuilder.append(" | ");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [X.08bj, java.lang.Object] */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19682011sl props) {
        final boolean z;
        final boolean z2;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LIZLLL;
            }
        }, new ALambdaS923S0100000_39(this, 91));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LIZJ;
            }
        }, new ALambdaS923S0100000_39(this, 92));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJI;
            }
        }, new ALambdaS923S0100000_39(this, 93));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJ;
            }
        }, new ALambdaS888S0100000_4(this, 22));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJFF;
            }
        }, new ALambdaS923S0100000_39(this, 86));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJIIIIZZ;
            }
        }, new ALambdaS923S0100000_39(this, 87));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJII;
            }
        }, new ALambdaS923S0100000_39(this, 88));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJIIIZ;
            }
        }, new ALambdaS923S0100000_39(this, 89));
        BaseMonitorRecyclerItemWidget.Dh(this, props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19682011sl) obj).LJIIJ;
            }
        }, new ALambdaS923S0100000_39(this, 90));
        try {
            FlowLayout flowLayout = this.u;
            if (flowLayout != null && flowLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            FlowLayout flowLayout2 = this.v;
            if (flowLayout2 != null && flowLayout2.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ?? r2 = new Object(z, z2) { // from class: X.08bj
                public final boolean LIZ;
                public final boolean LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C2192808bj) {
                        return CheckNpe.checkEqual(((C2192808bj) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("AudienceGameDetailInfoWidgetV6$GameNameTagsDescStatus:%s,%s", LIZ());
                }

                {
                    this.LIZ = z;
                    this.LIZIZ = z2;
                }
            };
            if (!Intrinsics.areEqual((Object) r2, this.f5421O)) {
                FlowLayout flowLayout3 = this.u;
                if (flowLayout3 != null) {
                    flowLayout3.setTranslationY(0.0f);
                }
                FlowLayout flowLayout4 = this.u;
                if (flowLayout4 != null) {
                    C19670511qu.LJII(0, flowLayout4);
                }
                FlowLayout flowLayout5 = this.u;
                if (flowLayout5 != null) {
                    C19670511qu.LJ(flowLayout5, 0);
                }
                FlowLayout flowLayout6 = this.v;
                if (flowLayout6 != null) {
                    C19670511qu.LJII(0, flowLayout6);
                }
                FlowLayout flowLayout7 = this.v;
                if (flowLayout7 != null) {
                    C19670511qu.LJ(flowLayout7, 0);
                }
                if (z) {
                    if (!z2) {
                        if (this.M) {
                            FlowLayout flowLayout8 = this.u;
                            if (flowLayout8 != null) {
                                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(2), flowLayout8);
                            }
                            FlowLayout flowLayout9 = this.u;
                            if (flowLayout9 != null) {
                                C19670511qu.LJ(flowLayout9, UtilityKotlinExtentionsKt.LIZJ(4));
                            }
                        } else if (this.N) {
                            FlowLayout flowLayout10 = this.u;
                            if (flowLayout10 != null) {
                                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(5), flowLayout10);
                            }
                        } else {
                            FlowLayout flowLayout11 = this.u;
                            if (flowLayout11 != null) {
                                C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(5), flowLayout11);
                            }
                            FlowLayout flowLayout12 = this.u;
                            if (flowLayout12 != null) {
                                C19670511qu.LJ(flowLayout12, UtilityKotlinExtentionsKt.LIZJ(1));
                            }
                        }
                    } else if (this.M) {
                        FlowLayout flowLayout13 = this.u;
                        if (flowLayout13 != null) {
                            flowLayout13.setTranslationY(UtilityKotlinExtentionsKt.LIZIZ(-3));
                        }
                        FlowLayout flowLayout14 = this.v;
                        if (flowLayout14 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(2), flowLayout14);
                        }
                        FlowLayout flowLayout15 = this.v;
                        if (flowLayout15 != null) {
                            C19670511qu.LJ(flowLayout15, UtilityKotlinExtentionsKt.LIZJ(3));
                        }
                    } else if (this.N) {
                        FlowLayout flowLayout16 = this.u;
                        if (flowLayout16 != null) {
                            flowLayout16.setTranslationY(UtilityKotlinExtentionsKt.LIZIZ(-1));
                        }
                        FlowLayout flowLayout17 = this.v;
                        if (flowLayout17 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(5), flowLayout17);
                        }
                        FlowLayout flowLayout18 = this.v;
                        if (flowLayout18 != null) {
                            C19670511qu.LJ(flowLayout18, UtilityKotlinExtentionsKt.LIZJ(4));
                        }
                    } else {
                        FlowLayout flowLayout19 = this.u;
                        if (flowLayout19 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(1), flowLayout19);
                        }
                        FlowLayout flowLayout20 = this.v;
                        if (flowLayout20 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(8), flowLayout20);
                        }
                        FlowLayout flowLayout21 = this.v;
                        if (flowLayout21 != null) {
                            C19670511qu.LJ(flowLayout21, UtilityKotlinExtentionsKt.LIZJ(2));
                        }
                    }
                } else if (z2) {
                    if (this.M) {
                        FlowLayout flowLayout22 = this.v;
                        if (flowLayout22 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(5), flowLayout22);
                        }
                        FlowLayout flowLayout23 = this.v;
                        if (flowLayout23 != null) {
                            C19670511qu.LJ(flowLayout23, UtilityKotlinExtentionsKt.LIZJ(4));
                        }
                    } else if (this.N) {
                        FlowLayout flowLayout24 = this.v;
                        if (flowLayout24 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(6), flowLayout24);
                        }
                    } else {
                        FlowLayout flowLayout25 = this.v;
                        if (flowLayout25 != null) {
                            C19670511qu.LJII(UtilityKotlinExtentionsKt.LIZJ(4), flowLayout25);
                        }
                    }
                }
            }
            this.f5421O = r2;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV6", "updateGameNameTagsDescSpace", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        sendIntent(C19672711rG.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static int Mh(int i, String str) {
        if (UtilsKt.LIZIZ(str)) {
            try {
                Intrinsics.checkNotNull(str);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C1002930c64.LIZ(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.basicinfo.AudienceGameDetailInfoWidgetV6", "safeConvertColor", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return i;
    }

    public AudienceGameDetailInfoWidgetV6(C19619511ig c19619511ig, C19664911q0 c19664911q0) {
        boolean z;
        super(null, null, null, 4);
        this.n = c19619511ig;
        this.o = c19664911q0;
        this.p = "GameDetailInfoWidgetV6";
        if (HostProxy.getHostService().getHostAppService().getFontScale() >= 1.3f) {
            z = true;
        } else {
            z = false;
        }
        this.M = z;
        this.N = HostProxy.getHostService().getHostAppService().getFontScale() >= 1.15f;
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(83));
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(78));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(71));
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(89));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(91));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 82));
        this.W = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(90));
        this.f5422X = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(84));
        this.f5423Y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(88));
        this.Z = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(85));
        this.H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(87));
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(86));
        this.V0 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(81));
        this.b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(80));
        this.g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(79));
        this.p1 = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(82));
        this.u1 = 1;
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 9));
        this.x1 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(12));
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(72));
    }
}
