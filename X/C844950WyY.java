package X;

import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* renamed from: X.0WyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844950WyY extends ClassroomBaseFragment {
    public static final /* synthetic */ int j = 0;
    public final String g = String.valueOf(System.identityHashCode(this));
    public final int h = R.layout.__res_0x7f0d0686;

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/lesson/ClassroomLessonListFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ClassroomLessonListFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
    public final int getLayoutId() {
        return this.h;
    }

    public final OrientationType getOrientationType() {
        int i;
        C843590WwM c843590WwM = OrientationType.Companion;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("orientation_type", 1);
        } else {
            i = 1;
        }
        c843590WwM.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return OrientationType.HALF_SCREEN;
                }
                return OrientationType.LANDSCAPE_FULL_SCREEN;
            }
            return OrientationType.PORTRAIT_FULL_SCREEN;
        }
        return OrientationType.HALF_SCREEN;
    }

    public final LessonListSourceType uV() {
        int i;
        C845000Wyd c845000Wyd = LessonListSourceType.Companion;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("source_type", 1);
        } else {
            i = 1;
        }
        c845000Wyd.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return LessonListSourceType.MIXED;
                    }
                    return LessonListSourceType.ONLY_LESSON;
                }
                return LessonListSourceType.FILTER_CATEGORY;
            }
            return LessonListSourceType.ONLY_CATEGORY;
        }
        return LessonListSourceType.MIXED;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonListUIModule> subModules() {
        /*
            r19 = this;
            com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonListUIModule r10 = new com.bytedance.ies.ugc.aweme.classroom.lesson.modules.LessonListUIModule
            r4 = r19
            java.lang.String r11 = r4.g
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType r12 = r4.uV()
            android.os.Bundle r1 = r4.getArguments()
            r3 = 0
            if (r1 == 0) goto L7a
            java.lang.String r0 = "from_filter_category"
            boolean r13 = r1.getBoolean(r0, r3)
        L17:
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r14 = r4.getOrientationType()
            android.os.Bundle r1 = r4.getArguments()
            r15 = 2
            if (r1 == 0) goto L28
            java.lang.String r0 = "anchor_type"
            int r15 = r1.getInt(r0, r15)
        L28:
            android.os.Bundle r5 = r4.getArguments()
            r9 = 0
            r7 = 0
            r0 = -1
            if (r5 == 0) goto L77
            java.lang.String r2 = "anchor_category_id"
            long r5 = r5.getLong(r2, r0)
            java.lang.Long r16 = java.lang.Long.valueOf(r5)
            long r5 = r16.longValue()
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 < 0) goto L77
        L45:
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L74
            java.lang.String r2 = "anchor_lesson_id"
            long r0 = r5.getLong(r2, r0)
            java.lang.Long r17 = java.lang.Long.valueOf(r0)
            long r1 = r17.longValue()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 < 0) goto L74
        L5d:
            android.os.Bundle r1 = r4.getArguments()
            if (r1 == 0) goto L71
            java.lang.String r0 = "is_horizontal_style"
            boolean r18 = r1.getBoolean(r0, r3)
        L69:
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r10)
            return r0
        L71:
            r18 = 0
            goto L69
        L74:
            r17 = r9
            goto L5d
        L77:
            r16 = r9
            goto L45
        L7a:
            r13 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C844950WyY.subModules():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.classroom.ui.fragment.ClassroomBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        C0X2H c0x2h;
        Intrinsics.checkNotNullParameter(view, "view");
        LessonListSourceType lessonListSourceTypeUV = uV();
        LessonListSourceType lessonListSourceType = LessonListSourceType.ONLY_CATEGORY;
        if (lessonListSourceTypeUV == lessonListSourceType && C844980Wyb.LIZ(getOrientationType())) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 336));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f080fe6);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oqe);
        if (constraintLayout != null) {
            boolean z2 = false;
            if (uV() != LessonListSourceType.ONLY_LESSON) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.oqd).setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, 0);
            }
            if (uV() == lessonListSourceType && C844980Wyb.LIZ(getOrientationType())) {
                constraintLayout.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(34));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.oqd).setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12));
            }
            if (!uV().isMixed()) {
                c0x2h = new C0X2H(0, 0, 0);
            } else {
                OrientationType orientationType = getOrientationType();
                Intrinsics.checkNotNullParameter(orientationType, "orientationType");
                if (orientationType == OrientationType.PORTRAIT_FULL_SCREEN) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    c0x2h = new C0X2H(Integer.valueOf(DuxUnitExtensionKt.dp2px(16)), Integer.valueOf(DuxUnitExtensionKt.dp2px(24)), 0);
                } else {
                    OrientationType orientationType2 = getOrientationType();
                    Intrinsics.checkNotNullParameter(orientationType2, "orientationType");
                    if (orientationType2 == OrientationType.LANDSCAPE_FULL_SCREEN) {
                        z2 = true;
                    }
                    if (z2) {
                        c0x2h = new C0X2H(Integer.valueOf(DuxUnitExtensionKt.dp2px(16)), Integer.valueOf(DuxUnitExtensionKt.dp2px(13)), 0);
                    } else {
                        c0x2h = new C0X2H(Integer.valueOf(DuxUnitExtensionKt.dp2px(16)), Integer.valueOf(DuxUnitExtensionKt.dp2px(13)), 0);
                    }
                }
            }
            int iIntValue = ((Number) c0x2h.LIZ).intValue();
            int iIntValue2 = ((Number) c0x2h.LIZIZ).intValue();
            int iIntValue3 = ((Number) c0x2h.LIZJ).intValue();
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.setMargin(R.id.oqd, 6, iIntValue);
            constraintSet.setMargin(R.id.oqd, 7, iIntValue2);
            constraintSet.setMargin(R.id.oqd, 3, iIntValue3);
            if (uV() == lessonListSourceType && C844980Wyb.LIZ(getOrientationType())) {
                constraintSet.clear(R.id.oqd, 4);
                constraintSet.constrainHeight(R.id.oqd, -2);
                constraintSet.constrainMaxHeight(R.id.oqd, DuxUnitExtensionKt.dp2px(375));
            }
            constraintSet.applyTo(constraintLayout);
        }
        super.onViewCreated(view, bundle);
        if (C844980Wyb.LIZ(getOrientationType()) && uV() == lessonListSourceType && (view2 = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.oqd)) != null) {
            TimonTransmit.android_view_View_postOnAnimationDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.03bA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(-r1.getHeight());
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(0.0f).start();
                }
            }, 150L);
        }
        if (C844980Wyb.LIZ(getOrientationType()) && uV() == lessonListSourceType) {
            AbstractC374180Eez abstractC374180Eez = (AbstractC374180Eez) this.d.getValue();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AbstractC374180Eez.dl1(abstractC374180Eez, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonOperationState) obj).getOpenCategory();
                }
            }, false, false, null, new ClassroomLessonListFragment$closeWithAnimationWhenPrepared$1$2(this, null), 56);
        }
    }
}
