package X;

import android.content.Context;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeCalcParamExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeRelativePositionCalcExp;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedItemRightModule;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxFeedRecommendStyle;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderInteractiveStyleExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.1DgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266401DgZ extends C818150VwQ {
    public final Keva a;
    public C04D3 b;
    public final boolean c;
    public boolean d;
    public final ViewOnLayoutChangeListenerC2266411Dga e;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dga] */
    public C2266401DgZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jx_landscape_calc_params", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.a = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.c = ((C816700Vu5) LandscapeCalcParamExp.LIZIZ.getValue()).LIZ();
        this.e = new View.OnLayoutChangeListener() { // from class: X.1Dga
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                View view2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup viewGroup;
                C2266401DgZ c2266401DgZ = this.a;
                c2266401DgZ.getClass();
                if (view != null && view.getTop() > 0 && view.getHeight() > 0) {
                    if (view instanceof ViewGroup) {
                        view2 = view;
                    } else {
                        view2 = null;
                    }
                    int i9 = 0;
                    if (view2 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_3)) != null) {
                        int childCount = viewGroup.getChildCount();
                        int i10 = 0;
                        while (i9 < childCount) {
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i9).getHeight() > 0) {
                                i10++;
                            }
                            i9++;
                        }
                        i9 = i10;
                    }
                    if (i9 == LandscapeRelativePositionCalcExp.LIZ().LJI()) {
                        C372201Px.LIZ("calc_landscape_interaction_height", new ALambdaS573S0200000_48(view, c2266401DgZ, 16));
                        c2266401DgZ.d = true;
                        float top = view.getTop();
                        if (!c2266401DgZ.c) {
                            c2266401DgZ.T();
                        } else {
                            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LandscapeRelativePositionCalcExp.LIZ().LJFF(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LandscapeRelativePositionCalcExp.LIZ().LJIIIIZZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + top;
                            C04D3 c04d3 = c2266401DgZ.b;
                            if (c04d3 != null) {
                                c04d3.LIZIZ(top, "interaction_top", Paint.Align.LEFT);
                            }
                            C04D3 c04d32 = c2266401DgZ.b;
                            if (c04d32 != null) {
                                c04d32.LIZIZ(fRoundToInt, "interaction_icon", Paint.Align.LEFT);
                            }
                            C04D3 c04d33 = c2266401DgZ.b;
                            if (c04d33 != null) {
                                c04d33.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LandscapeRelativePositionCalcExp.LIZ().LJIIIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + fRoundToInt, "safe_bound", Paint.Align.LEFT);
                            }
                        }
                        View rootView = c2266401DgZ.getQContext().getUiManager().getRootView(FeedItemRightModule.class);
                        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ihc)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(c2266401DgZ.e);
                        }
                    }
                }
            }
        };
    }

    public final void T() {
        ViewParent parent;
        ViewGroup viewGroup;
        C04D3 c04d3 = this.b;
        if (c04d3 != null && c04d3.getParent() != null) {
            C04D3 c04d32 = this.b;
            if (c04d32 != null) {
                parent = c04d32.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b);
            }
            this.b = null;
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C04D3 c04d3;
        ViewGroup viewGroup;
        VideoItemParams videoItemParams;
        Aweme aweme;
        String str;
        Aweme aweme2;
        String eventType;
        String strLIZIZ;
        int size;
        Aweme aweme3 = null;
        if (!this.d) {
            C2266421Dgb c2266421Dgb = LandscapeRelativePositionCalcExp.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams3 = this.videoItemParams;
            if (videoItemParams3 != null) {
                strLIZIZ = C1671410tUG.LIZIZ(videoItemParams3);
            } else {
                strLIZIZ = null;
            }
            int i = JxVideoHolderDiffStructExp.LIZ;
            if (JxVideoHolderDiffStructExp.LIZ(Boolean.FALSE, eventType, strLIZIZ, null)) {
                C0IQR c0iqr = JxVideoHolderInteractiveStyleExp.LIZ;
                if (((Boolean) JxFeedRecommendStyle.LIZIZ.getValue()).booleanValue()) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) JxVideoHolderInteractiveStyleExp.LIZ());
                    mutableList.remove("like");
                    size = mutableList.size();
                } else {
                    size = JxVideoHolderInteractiveStyleExp.LIZ().size();
                }
                if (size == LandscapeRelativePositionCalcExp.LIZ().LJI()) {
                    TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.1Dgc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View rootView = this.a.getQContext().getUiManager().getRootView(FeedItemRightModule.class);
                            if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ihc)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.a.e);
                            }
                        }
                    });
                }
            }
        }
        if (!this.c) {
            T();
        } else {
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && !LongerVideoSizeUtils.LIZ(aweme)) {
                C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                VideoItemParams videoItemParams4 = this.videoItemParams;
                if (videoItemParams4 != null) {
                    aweme3 = videoItemParams4.getAweme();
                }
                c1670630tT0.getClass();
                C1670630tT0.LIZJ(aweme3);
            }
            if (this.c && ((c04d3 = this.b) == null || c04d3.getParent() == null)) {
                View viewRootView = getQContext().getUiManager().rootView();
                if ((viewRootView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewRootView) != null) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    int i2 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context = QPresenterKt.getContext(this);
                    c14he.getClass();
                    layoutParams.setMargins(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    Context context2 = viewGroup.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C04D3 c04d32 = new C04D3(context2);
                    this.b = c04d32;
                    viewGroup.addView(c04d32, layoutParams);
                }
            }
            C2266421Dgb c2266421DgbLIZ = LandscapeRelativePositionCalcExp.LIZ();
            C04D3 c04d33 = this.b;
            if (c04d33 != null) {
                c04d33.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "fix_danmaku_bottom", Paint.Align.LEFT);
            }
            C04D3 c04d34 = this.b;
            if (c04d34 != null) {
                float fLJIIJ = 100.0f - (c2266421DgbLIZ.LJIIJ() * 100);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c2266421DgbLIZ.LJIIJ());
                sb.append('%');
                C04D3.LIZ(c04d34, fLJIIJ, StringBuilderCache.release(sb));
            }
            C04D3 c04d35 = this.b;
            if (c04d35 != null) {
                float fLJIIJJI = 100.0f - (c2266421DgbLIZ.LJIIJJI() * 100);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c2266421DgbLIZ.LJIIJJI());
                sb2.append('%');
                C04D3.LIZ(c04d35, fLJIIJJI, StringBuilderCache.release(sb2));
            }
            C04D3 c04d36 = this.b;
            if (c04d36 != null) {
                float fLIZ = 100.0f - (c2266421DgbLIZ.LIZ() * 100);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c2266421DgbLIZ.LIZ());
                sb3.append('%');
                C04D3.LIZ(c04d36, fLIZ, StringBuilderCache.release(sb3));
            }
            C04D3 c04d37 = this.b;
            if (c04d37 != null) {
                c04d37.LIZIZ(this.a.getFloat("16_9_relative_bottom_line", 0.0f), "16_9_relative_bottom_line", Paint.Align.RIGHT);
            }
            C04D3 c04d38 = this.b;
            if (c04d38 != null) {
                c04d38.LIZIZ(this.a.getFloat("16_9_relative_top_line", 0.0f), "16_9_relative_top_line", Paint.Align.RIGHT);
            }
            C04D3 c04d39 = this.b;
            if (c04d39 != null) {
                c04d39.LIZIZ(this.a.getFloat("16_9_relative_video_center", -1.0f), "16_9_relative_video_center", Paint.Align.RIGHT);
            }
        }
        if (!this.c) {
            T();
            return;
        }
        Context context3 = getQContext().context();
        int measuredHeight = getQContext().getUiManager().rootView().getMeasuredHeight();
        int i3 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        int iRoundToInt = measuredHeight - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int screenWidth = (int) (UIUtils.getScreenWidth(context3) * 1.0f * 0.5625f);
        Pair[] pairArr = new Pair[12];
        C2266421Dgb c2266421Dgb2 = LandscapeRelativePositionCalcExp.LIZ;
        if (!IPadUIService.LIZ.getInstance().isPad() && LandscapeRelativePositionCalcExp.LIZ().LIZLLL() == 1) {
            str = "RELATIVE";
        } else {
            str = "ABSOLUTE";
        }
        pairArr[0] = TuplesKt.to("strategy", str);
        VideoItemParams videoItemParams5 = this.videoItemParams;
        if (videoItemParams5 != null) {
            aweme2 = videoItemParams5.getAweme();
        } else {
            aweme2 = null;
        }
        pairArr[1] = TuplesKt.to("valid_data", Boolean.valueOf(C2266391DgY.LJFF(getQContext().getUiManager().rootView(), aweme2)));
        pairArr[2] = TuplesKt.to("interactive_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(this.a.getInt("interaction_top", -1)))));
        pairArr[3] = TuplesKt.to("absolute_video_mid_y_pct", Float.valueOf(this.a.getFloat("absolute_video_mid_y_pct", -1.0f)));
        pairArr[4] = TuplesKt.to("relative_video_mid_y_pct", Float.valueOf(this.a.getFloat("relative_video_mid_y_pct", -1.0f)));
        pairArr[5] = TuplesKt.to("danmaku_bottom_line", Integer.valueOf(LandscapeRelativePositionCalcExp.LIZ().LIZIZ() - LandscapeRelativePositionCalcExp.LIZ().LIZJ()));
        pairArr[6] = TuplesKt.to("video_container_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(iRoundToInt))));
        pairArr[7] = TuplesKt.to("16:9 height via width", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenWidth))));
        pairArr[8] = TuplesKt.to("16:9 height with chapter", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenWidth + C1672480tVz.LIZ))));
        pairArr[9] = TuplesKt.to("16:9 top_line_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(this.a.getFloat("16_9_relative_top_line", 0.0f)))));
        pairArr[10] = TuplesKt.to("16:9 center_line_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(this.a.getFloat("16_9_relative_video_center", 0.0f)))));
        pairArr[11] = TuplesKt.to("16:9 bottom_line_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(this.a.getFloat("16_9_relative_bottom_line", 0.0f)))));
        Map<Object, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C04D3 c04d310 = this.b;
        if (c04d310 == null) {
            return;
        }
        Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any>");
        c04d310.setLogText(mapMapOf);
    }
}
