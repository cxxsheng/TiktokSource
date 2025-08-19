package X;

import Y.ACListenerS34S0200000_21;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.chapter.VideoChapterMultipleClicksResetPlayExperiment;
import com.ss.android.ugc.aweme.chapter.VideoChapterResultPageUiOptimizeExperiment;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.ChapterInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Xz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870710Xz0 extends RecyclerView.ViewHolder {
    public final View a;
    public final TextView b;
    public C870730Xz2 c;
    public C870750Xz4 d;
    public Function0<Unit> e;

    public final void h2() {
        IPlayerManager iPlayerManager;
        boolean z;
        int i;
        C870730Xz2 c870730Xz2 = this.c;
        if (c870730Xz2 == null || (iPlayerManager = c870730Xz2.LJ) == null) {
            return;
        }
        Intrinsics.checkNotNull(iPlayerManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.video.IPlayerInfoProvider");
        c870730Xz2.LJII = (int) iPlayerManager.getCurrentPosition();
        C870750Xz4 c870750Xz4 = this.d;
        if (c870750Xz4 != null) {
            if (!iPlayerManager.isPlaying()) {
                iPlayerManager.resumePlay();
            }
            ChapterInfo chapterInfo = c870750Xz4.LIZ;
            int i2 = chapterInfo.timestamp;
            if (i2 >= 0 && (i = chapterInfo.endTime) > 0 && i >= i2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (((Boolean) VideoChapterMultipleClicksResetPlayExperiment.LIZ.getValue()).booleanValue()) {
                    iPlayerManager.seek((c870750Xz4.LIZ.timestamp * 100.0f) / iPlayerManager.getDuration());
                    return;
                }
                ChapterInfo chapterInfo2 = c870750Xz4.LIZ;
                int i3 = chapterInfo2.timestamp;
                int i4 = chapterInfo2.endTime;
                int i5 = c870730Xz2.LJII;
                if (i3 <= i5 && i5 <= i4) {
                    return;
                }
            }
            iPlayerManager.seek((c870750Xz4.LIZ.timestamp * 100.0f) / iPlayerManager.getDuration());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C870710Xz0(View itemView) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dc4);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ddp);
        this.b = textView;
        itemView.setTag("search_result_chapter_item");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS34S0200000_21(this, itemView, 9));
        if (VideoChapterResultPageUiOptimizeExperiment.LIZ()) {
            if (textView != null) {
                layoutParams = textView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (textView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = itemView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams2);
            }
            if (textView != null) {
                textView.setTextSize(2, 13.0f);
                textView.setMinimumWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 87, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            i = 6;
        } else {
            i = 8;
        }
        C0YN2.LJIIJ(itemView, i, true, true, true, true);
    }
}
