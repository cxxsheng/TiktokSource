package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.AwemeCommentCount;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.discuss.comment.CommentJumpUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import defpackage.v2;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Y9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873770Y9k extends C0Y2V<C0YCE> {
    public final View c;

    @Override // X.C0Y2V
    public final void U() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._02k_res_0x7f0aaff8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        final boolean z = true;
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0Y9l
            /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r4
              0x0055: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0052, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getOutline(android.view.View r10, android.graphics.Outline r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "outline"
                    r3 = r11
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    X.0Y9k r0 = r9.LIZ
                    android.view.View r0 = r0.c
                    android.content.Context r1 = r0.getContext()
                    int r0 = r2
                    float r0 = (float) r0
                    float r8 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    int r2 = (int) r8
                    boolean r1 = r3
                    if (r1 != 0) goto L51
                    boolean r0 = r4
                    if (r0 != 0) goto L51
                    int r4 = -r2
                L24:
                    boolean r0 = r5
                    if (r0 != 0) goto L55
                    int r5 = -r2
                L29:
                    boolean r0 = r5
                    if (r0 != 0) goto L4c
                    boolean r0 = r6
                    if (r0 != 0) goto L4c
                    int r6 = r10.getWidth()
                    int r6 = r6 + r2
                L36:
                    boolean r0 = r4
                    if (r0 != 0) goto L47
                    boolean r0 = r6
                    if (r0 != 0) goto L47
                    int r7 = r10.getHeight()
                    int r7 = r7 + r2
                L43:
                    r3.setRoundRect(r4, r5, r6, r7, r8)
                    return
                L47:
                    int r7 = r10.getHeight()
                    goto L43
                L4c:
                    int r6 = r10.getWidth()
                    goto L36
                L51:
                    r4 = 0
                    if (r1 != 0) goto L55
                    goto L24
                L55:
                    r5 = 0
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C873780Y9l.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
    }

    public C873770Y9k(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.c = rootView;
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        final C0YCE c0yce = (C0YCE) qModel;
        if (c0yce != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.c, new View.OnLongClickListener() { // from class: X.0YCG
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0YCG.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0YCG c0ycg, View view) {
                    Comment commentLIZ;
                    String str;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c0ycg.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.ui.TopicCommentRootPresenter$doBind$1", "com_ss_android_ugc_aweme_discover_discuss_ui_TopicCommentRootPresenter$doBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c0ycg.getClass();
                    WeakHashMap<Fragment, Observer<AwemeCommentCount>> weakHashMap = CommentJumpUtils.LIZ;
                    Intrinsics.checkNotNull(view);
                    C0YCE discussParams = c0yce;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(discussParams, "discussParams");
                    C0YQ7 c0yq7 = discussParams.a;
                    if (c0yq7 != null && (commentLIZ = c0yq7.LIZ()) != null) {
                        Map mapLIZ = CommentJumpUtils.LIZ(discussParams);
                        ItemMobParam itemMobParam = discussParams.c;
                        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
                            str = "";
                        }
                        VideoCommentPageParam videoCommentPageParamLIZJ = CommentJumpUtils.LIZJ(view, null, commentLIZ, false, "long_click", str, mapLIZ, null);
                        if (videoCommentPageParamLIZJ != null) {
                            CommentRoot<?> commentRootLIZIZ = CommentJumpUtils.LIZIZ(view, commentLIZ);
                            Fragment fragmentFindFragment = FragmentManager.findFragment(view);
                            Intrinsics.checkNotNullExpressionValue(fragmentFindFragment, "findFragment(...)");
                            FragmentActivity activity = fragmentFindFragment.getActivity();
                            if (activity != null) {
                                CommentService.LIZ.getClass();
                                CommentServiceImpl.LLLL().LLFFF(activity, fragmentFindFragment, commentLIZ, commentRootLIZIZ, videoCommentPageParamLIZJ, 0);
                            }
                        }
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }
}
