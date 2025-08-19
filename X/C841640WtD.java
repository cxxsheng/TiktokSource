package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841640WtD extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final OrientationType f2399m;
    public final int n;

    public C841640WtD(OrientationType orientationType) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        this.f2399m = orientationType;
        if (orientationType == OrientationType.HALF_SCREEN) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
        }
        this.n = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0077  */
    @Override // X.AbstractC843410Ww4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r10.getQuery()
            r0 = 2131386972(0x7f0a625c, float:1.8394417E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r2 = r0.view()
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r1 = r10.f2399m
            com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType r0 = com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType.HALF_SCREEN
            r9 = 1
            r8 = 0
            if (r1 != r0) goto Lec
            r0 = 1
        L1a:
            X.C829390WYs.LIZIZ(r2, r0)
            r0 = 2131242701(0x7f082ecd, float:1.8101801E38)
            r2.setImageResource(r0)
            r0 = 2131100034(0x7f060182, float:1.7812438E38)
            r2.setColorFilter(r0)
            r0 = 2131234792(0x7f080fe8, float:1.808576E38)
            r2.setBackgroundResource(r0)
            Y.ACListenerS43S0100000_6 r1 = new Y.ACListenerS43S0100000_6
            r0 = 339(0x153, float:4.75E-43)
            r1.<init>(r10, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel r0 = r10.Y()
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.bytedance.ies.ugc.aweme.classroom.bean.Course> r0 = r0.c
            java.lang.Object r7 = r0.getValue()
            com.bytedance.ies.ugc.aweme.classroom.bean.Course r7 = (com.bytedance.ies.ugc.aweme.classroom.bean.Course) r7
            r5 = 0
            if (r7 == 0) goto L77
            java.lang.Long r0 = r7.getLessonNum()
            if (r0 == 0) goto Ldf
            java.lang.Long r0 = r7.getPresetLessonNum()
            if (r0 == 0) goto Ldf
            java.lang.Long r0 = r7.getLessonNum()
            long r3 = r0.longValue()
            java.lang.Long r0 = r7.getPresetLessonNum()
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Ld2
            java.lang.Long r1 = r7.getLessonNum()
            java.lang.Long r0 = r7.getPresetLessonNum()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
        L75:
            if (r1 != 0) goto L83
        L77:
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
        L83:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r5 = r0.longValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            android.content.Context r2 = com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt.getContext(r10)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r1[r8] = r0
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r1[r9] = r0
            r0 = 2131825715(0x7f111433, float:1.9284294E38)
            java.lang.String r2 = r2.getString(r0, r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r10.getQuery()
            r1 = 2131386974(0x7f0a625e, float:1.8394422E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r0.find(r1)
            r0.text(r2)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r10.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.find(r1)
            int r0 = r10.n
            r1.textColor(r0)
            return
        Ld2:
            java.lang.Long r1 = r7.getLessonNum()
            java.lang.Long r0 = r7.getLessonNum()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L75
        Ldf:
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L75
        Lec:
            r0 = 0
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C841640WtD.s0(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
