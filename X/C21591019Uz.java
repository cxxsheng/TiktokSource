package X;

import Y.ACListenerS0S0401000_2;
import Y.ACListenerS1S0201000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.19Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21591019Uz extends AbstractC21590819Ux<C19UQ> {
    public final C19V1 e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxImageView i;
    public final LottieAnimationView j;
    public final ViewGroup k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4511m;
    public final View n;
    public final int o;
    public final int p;

    public final void o2(boolean z) {
        ImageView imageView;
        int i;
        View view = this.n;
        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            if (z) {
                imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156)));
                return;
            }
            Context context = this.itemView.getContext();
            if (TiktokSkinHelper.isNightMode()) {
                i = R.color.white;
            } else {
                i = R.color.TextSecondary;
            }
            imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21591019Uz(View itemView, C19V1 chapterListAdapter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(chapterListAdapter, "chapterListAdapter");
        this.e = chapterListAdapter;
        this.o = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.p = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.k = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.elh);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ers);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.err);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eri);
        this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.epj);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_play);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divide_line);
        this.f4511m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp_);
        if (ChapterReplayExp.LIZ()) {
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp__res_0x7f0a55b8);
        }
    }

    @Override // X.AbstractC21590819Ux
    public final void m2(C19UR c19ur, C21590619Uv c21590619Uv, int i) {
        C19UQ chapterItemBean = (C19UQ) c19ur;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        ViewGroup viewGroup = this.k;
        if (viewGroup != null && viewGroup.isSelected()) {
            p2(i, chapterItemBean, c21590619Uv);
        }
    }

    public final void p2(final int i, final C19UQ c19uq, final C21590619Uv c21590619Uv) {
        ImageView imageView;
        DuxTextView duxTextView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String aid = null;
        if (l2(c21590619Uv)) {
            if (!ChapterReplayExp.LIZ()) {
                String str = c19uq.LJIIIIZZ;
                if (str != null && str.length() != 0) {
                    duxTextView = this.h;
                } else {
                    duxTextView = this.f;
                }
                if (duxTextView != null) {
                    layoutParams = duxTextView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.rightMargin = (int) DuxUnitExtensionKt.dp2px(44.0f);
                }
                TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0XVa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        int height2 = this.a.itemView.getHeight();
                        View view = this.a.f4511m;
                        if (view != null) {
                            height = view.getHeight();
                        } else {
                            height = 0;
                        }
                        int paddingTop = ((height2 - height) / 2) - this.a.itemView.getPaddingTop();
                        View view2 = this.a.f4511m;
                        ViewGroup.LayoutParams layoutParams2 = null;
                        if (view2 != null) {
                            layoutParams2 = view2.getLayoutParams();
                        }
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams2.topMargin = paddingTop;
                        }
                        View view3 = this.a.f4511m;
                        if (view3 != null) {
                            view3.requestLayout();
                        }
                        View view4 = this.a.f4511m;
                        if (view4 != null) {
                            view4.setAlpha(1.0f);
                        }
                        View view5 = this.a.f4511m;
                        if (view5 != null) {
                            view5.setVisibility(0);
                        }
                        C1065250dia.LIZ(this.a.f4511m, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                });
            } else {
                View view = this.f4511m;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                View view2 = this.f4511m;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                C1065250dia.LIZ(this.f4511m, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (TiktokSkinHelper.isNightMode()) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), android.R.color.white);
                View view3 = this.f4511m;
                if ((view3 instanceof ImageView) && (imageView = (ImageView) view3) != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                }
            }
            View view4 = this.f4511m;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS0S0401000_2(i, view4, this, c19uq, c21590619Uv, 2));
            }
        }
        if (ChapterReplayExp.LIZ()) {
            ChapterService chapterService = ChapterService.Companion.get();
            Aweme aweme = c19uq.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (chapterService.LJFF(c19uq.LJFF, aid)) {
                o2(true);
            } else {
                o2(false);
            }
            View view5 = this.n;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            C1065250dia.LIZ(this.n, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            final View view6 = this.n;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new View.OnClickListener() { // from class: X.19Uy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view7) {
                        ViewEventTracker.onViewClick(view7);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view7);
                        } else {
                            OperateMonitor.onClick(view7, ViewOnClickListenerC21590919Uy.class.getName());
                            LIZ(this, view7);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC21590919Uy viewOnClickListenerC21590919Uy, View view7) {
                        String aid2;
                        DuxToastLocation duxToastTopLocation;
                        boolean z;
                        String str2;
                        String aid3;
                        String str3;
                        String authorUid;
                        String aid4;
                        String str4;
                        DuxToastLocation duxToastTopLocation2;
                        String simpleName = null;
                        if (!NoDoubleClickUtils.isDoubleClick(view6)) {
                            ChapterService.Companion companion = ChapterService.Companion;
                            ChapterService chapterService2 = companion.get();
                            Aweme aweme2 = c19uq.LIZ;
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            boolean zLJFF = chapterService2.LJFF(c19uq.LJFF, aid2);
                            Activity activityLIZ = C1220130hkO.LIZ(this.itemView.getContext());
                            if (activityLIZ == null) {
                                activityLIZ = ActivityStack.getValidTopActivity();
                            }
                            boolean z2 = false;
                            if (zLJFF) {
                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                Intrinsics.checkNotNull(activityLIZ);
                                DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent("已退出循环播放");
                                C21590619Uv c21590619Uv2 = c21590619Uv;
                                if (c21590619Uv2 != null && c21590619Uv2.LIZ()) {
                                    duxToastTopLocation2 = new DuxToastCenterLocation(0, 0);
                                } else {
                                    duxToastTopLocation2 = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                }
                                duxToastV2.LJFF(activityLIZ, duxToastTextContent, null, duxToastTopLocation2, 3000, true, false, false);
                                this.o2(false);
                                companion.get().LIZJ("click_button");
                            } else {
                                DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                                Intrinsics.checkNotNull(activityLIZ);
                                DuxToastContent.DuxToastTextContent duxToastTextContent2 = new DuxToastContent.DuxToastTextContent("已开启循环播放");
                                C21590619Uv c21590619Uv3 = c21590619Uv;
                                if (c21590619Uv3 != null && c21590619Uv3.LIZ()) {
                                    duxToastTopLocation = new DuxToastCenterLocation(0, 0);
                                } else {
                                    duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                }
                                duxToastV22.LJFF(activityLIZ, duxToastTextContent2, null, duxToastTopLocation, 3000, true, false, false);
                                this.o2(true);
                                C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                                Aweme aweme3 = c19uq.LIZ;
                                C21591019Uz c21591019Uz = this;
                                int i2 = i;
                                if (c21591019Uz.e.getItemViewType(0) == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int iIntValue = ((Number) AbstractC21590819Ux.i2(i2, aweme3, z).getThird()).intValue() + 1;
                                String str5 = c19uq.LJ;
                                String str6 = "";
                                if (str5 == null) {
                                    str5 = "";
                                }
                                C21590619Uv c21590619Uv4 = c21590619Uv;
                                if (c21590619Uv4 != null) {
                                    str2 = c21590619Uv4.LIZIZ;
                                } else {
                                    str2 = null;
                                }
                                boolean zJ2 = this.j2();
                                c21588019Tv.getClass();
                                C21588019Tv.LJIIZILJ(iIntValue, aweme3, str5, str2, zJ2);
                                ChapterService chapterService3 = companion.get();
                                Aweme aweme4 = c19uq.LIZ;
                                if (aweme4 != null) {
                                    aid3 = aweme4.getAid();
                                } else {
                                    aid3 = null;
                                }
                                C19UQ c19uq2 = c19uq;
                                int i3 = c19uq2.LJFF;
                                int i4 = c19uq2.LJI;
                                HashMap map = new HashMap();
                                C21590619Uv c21590619Uv5 = c21590619Uv;
                                if (c21590619Uv5 == null || (str3 = c21590619Uv5.LIZIZ) == null) {
                                    str3 = "";
                                }
                                map.put("enter_from", str3);
                                Aweme aweme5 = c19uq.LIZ;
                                if (aweme5 == null || (authorUid = aweme5.getAuthorUid()) == null) {
                                    authorUid = "";
                                }
                                map.put("author_id", authorUid);
                                Aweme aweme6 = c19uq.LIZ;
                                if (aweme6 == null || (aid4 = aweme6.getAid()) == null) {
                                    aid4 = "";
                                }
                                map.put("group_id", aid4);
                                C21591019Uz c21591019Uz2 = this;
                                Aweme aweme7 = c19uq.LIZ;
                                int i5 = i;
                                if (c21591019Uz2.e.getItemViewType(0) == 2) {
                                    z2 = true;
                                }
                                map.put("chapter_index", Integer.valueOf(((Number) AbstractC21590819Ux.i2(i5, aweme7, z2).getThird()).intValue() + 1));
                                String str7 = c19uq.LJ;
                                if (str7 != null) {
                                    str6 = str7;
                                }
                                map.put("chapter_title", str6);
                                if (this.j2()) {
                                    str4 = ProfileManager.VERSION;
                                } else {
                                    str4 = "0";
                                }
                                map.put("is_landscape_status", str4);
                                chapterService3.LJIILJJIL(i3, i4, aid3, map);
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC21590919Uy.toString());
                                sb.append(',');
                                if (view7 != null) {
                                    simpleName = view7.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterDetailViewHolder$updateRightIconWhenSelected$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterDetailViewHolder$updateRightIconWhenSelected$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    @Override // X.AbstractC21590819Ux
    public final void h2(C19UR c19ur, C21590619Uv c21590619Uv, int i, C05GK c05gk, boolean z) {
        View view;
        DuxTextView duxTextView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        float f;
        DisplayMetrics displayMetrics;
        Video video;
        C19UQ chapterItemBean = (C19UQ) c19ur;
        Intrinsics.checkNotNullParameter(chapterItemBean, "chapterItemBean");
        super.h2(chapterItemBean, c21590619Uv, i, c05gk, z);
        ViewGroup.LayoutParams layoutParams = null;
        if (j2()) {
            C21620319cc c21620319cc = C21620319cc.LIZIZ;
            if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_115) {
                View view2 = this.n;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 != null) {
                        float f2 = 23;
                        layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
                DuxTextView duxTextView2 = this.f;
                if (duxTextView2 != null) {
                    ViewExKt.updateMarginRight(duxTextView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_130) {
                View view3 = this.n;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 != null) {
                        float f3 = 26;
                        layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
                }
                DuxTextView duxTextView3 = this.f;
                if (duxTextView3 != null) {
                    ViewExKt.updateMarginRight(duxTextView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 37, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
        } else {
            C21620319cc c21620319cc2 = C21620319cc.LIZIZ;
            if (c21620319cc2.LIZIZ() == FeedFontMode.SCALE_115) {
                View view4 = this.n;
                if (view4 != null) {
                    ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                    if (layoutParams4 != null) {
                        float f4 = 28;
                        layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams4 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams4);
                }
                View view5 = this.f4511m;
                if (view5 != null) {
                    ViewGroup.LayoutParams layoutParams5 = view5.getLayoutParams();
                    if (layoutParams5 != null) {
                        float f5 = 28;
                        layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams5 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams5);
                }
                DuxTextView duxTextView4 = this.f;
                if (duxTextView4 != null) {
                    ViewExKt.updateMarginRight(duxTextView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 87, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else if (c21620319cc2.LIZIZ() == FeedFontMode.SCALE_130) {
                View view6 = this.n;
                if (view6 != null) {
                    ViewGroup.LayoutParams layoutParams6 = view6.getLayoutParams();
                    if (layoutParams6 != null) {
                        float f6 = 31;
                        layoutParams6.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams6.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams6);
                }
                View view7 = this.f4511m;
                if (view7 != null) {
                    ViewGroup.LayoutParams layoutParams7 = view7.getLayoutParams();
                    if (layoutParams7 != null) {
                        float f7 = 31;
                        layoutParams7.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams7.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams7 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams7);
                }
                DuxTextView duxTextView5 = this.f;
                if (duxTextView5 != null) {
                    ViewExKt.updateMarginRight(duxTextView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            if (c21620319cc2.LIZIZ() == FeedFontMode.SCALE_130) {
                DuxTextView duxTextView6 = this.g;
                if (duxTextView6 != null) {
                    duxTextView6.setTextSize(1, 20.0f);
                }
                DuxTextView duxTextView7 = this.f;
                if (duxTextView7 != null) {
                    duxTextView7.setTextSize(1, 20.0f);
                }
                DuxTextView duxTextView8 = this.h;
                if (duxTextView8 != null) {
                    duxTextView8.setTextSize(1, 20.0f);
                }
            }
        }
        DuxTextView duxTextView9 = this.f;
        if (duxTextView9 != null) {
            duxTextView9.setText(chapterItemBean.LJ);
        }
        DuxTextView duxTextView10 = this.g;
        if (duxTextView10 != null) {
            duxTextView10.setText(C568660MBx.LIZ(C568660MBx.LJ(chapterItemBean.LJFF)));
        }
        DuxTextView duxTextView11 = this.g;
        if (duxTextView11 != null) {
            Aweme aweme = chapterItemBean.LIZ;
            if (aweme != null && (video = aweme.getVideo()) != null && video.getDuration() >= 6000000) {
                f = 44;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 36;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            duxTextView11.setMinWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, displayMetrics)));
        }
        String str = chapterItemBean.LJIIIIZZ;
        if (str != null && str.length() != 0) {
            DuxTextView duxTextView12 = this.h;
            if (duxTextView12 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView12);
            }
            DuxTextView duxTextView13 = this.f;
            if (duxTextView13 != null) {
                ViewExKt.LIZJ(this.o, duxTextView13);
            }
            View view8 = this.l;
            if (view8 != null) {
                ViewExKt.LIZJ(this.o, view8);
            }
            if (ChapterReplayExp.LIZ()) {
                View view9 = this.n;
                if (view9 != null) {
                    ViewExKt.LIZJ(this.o - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view9);
                }
                View view10 = this.f4511m;
                if (view10 != null) {
                    ViewExKt.LIZJ(this.o - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view10);
                }
            }
            DuxTextView duxTextView14 = this.h;
            if (duxTextView14 != null) {
                duxTextView14.setText(chapterItemBean.LJIIIIZZ);
            }
        } else {
            DuxTextView duxTextView15 = this.h;
            if (duxTextView15 != null) {
                ViewExtensionsKt.makeGone(duxTextView15);
            }
            DuxTextView duxTextView16 = this.f;
            if (duxTextView16 != null) {
                ViewExKt.LIZJ(this.p, duxTextView16);
            }
            View view11 = this.l;
            if (view11 != null) {
                ViewExKt.LIZJ(this.p, view11);
            }
            if (ChapterReplayExp.LIZ()) {
                View view12 = this.n;
                if (view12 != null) {
                    ViewExKt.LIZJ(this.p - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view12);
                }
                View view13 = this.f4511m;
                if (view13 != null) {
                    ViewExKt.LIZJ(this.p - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view13);
                }
            }
        }
        if (!j2() && i == this.e.getItemCount() - 1) {
            View view14 = this.l;
            if (view14 != null) {
                ViewExtensionsKt.LJII(view14);
            }
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), itemView);
        } else {
            View view15 = this.l;
            if (view15 != null) {
                ViewExtensionsKt.LJIIIIZZ(view15);
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewExKt.LIZ(0, itemView2);
        }
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS1S0201000_2(i, c05gk, chapterItemBean, 24));
        }
        if (!z && !chapterItemBean.LIZIZ(this.e.hashCode())) {
            ViewGroup viewGroup2 = this.k;
            if (viewGroup2 != null) {
                viewGroup2.setSelected(false);
            }
            DuxTextView duxTextView17 = this.f;
            int i3 = R.color.__res_0x7f0601ad;
            if (duxTextView17 != null) {
                Context context = this.itemView.getContext();
                if (j2()) {
                    i2 = R.color.__res_0x7f0601ad;
                } else {
                    i2 = R.color.TextPrimary;
                }
                duxTextView17.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
            }
            DuxTextView duxTextView18 = this.g;
            if (duxTextView18 != null) {
                Context context2 = this.itemView.getContext();
                if (!j2()) {
                    i3 = R.color.TextPrimary;
                }
                duxTextView18.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i3));
            }
            DuxImageView duxImageView = this.i;
            if (duxImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxImageView);
            }
            LottieAnimationView lottieAnimationView = this.j;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView2 = this.j;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView3 = this.j;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setProgress(0.0f);
            }
            if (l2(c21590619Uv)) {
                if (!ChapterReplayExp.LIZ()) {
                    String str2 = chapterItemBean.LJIIIIZZ;
                    if (str2 != null && str2.length() != 0) {
                        duxTextView = this.h;
                    } else {
                        duxTextView = this.f;
                    }
                    if (duxTextView != null) {
                        layoutParams = duxTextView.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.rightMargin = 0;
                    }
                }
                View view16 = this.f4511m;
                if (view16 != null) {
                    view16.setAlpha(0.0f);
                }
                View view17 = this.f4511m;
                if (view17 != null) {
                    view17.setVisibility(4);
                }
            }
            if (ChapterReplayExp.LIZ() && (view = this.n) != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.k;
        if (viewGroup3 != null) {
            viewGroup3.setSelected(true);
        }
        DuxTextView duxTextView19 = this.f;
        if (duxTextView19 != null) {
            duxTextView19.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
        }
        DuxTextView duxTextView20 = this.g;
        if (duxTextView20 != null) {
            duxTextView20.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
        }
        DuxImageView duxImageView2 = this.i;
        if (duxImageView2 != null) {
            ViewExtensionsKt.makeGone(duxImageView2);
        }
        LottieAnimationView lottieAnimationView4 = this.j;
        if (lottieAnimationView4 != null) {
            ColorUtilsKt.LIZ(lottieAnimationView4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
        }
        LottieAnimationView lottieAnimationView5 = this.j;
        if (lottieAnimationView5 != null) {
            lottieAnimationView5.setVisibility(0);
        }
        if (!this.e.i) {
            LottieAnimationView lottieAnimationView6 = this.j;
            if (lottieAnimationView6 != null) {
                lottieAnimationView6.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView7 = this.j;
            if (lottieAnimationView7 != null) {
                lottieAnimationView7.playAnimation();
            }
        } else {
            LottieAnimationView lottieAnimationView8 = this.j;
            if (lottieAnimationView8 != null) {
                lottieAnimationView8.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView9 = this.j;
            if (lottieAnimationView9 != null) {
                lottieAnimationView9.setProgress(0.0f);
            }
        }
        p2(i, chapterItemBean, c21590619Uv);
    }
}
