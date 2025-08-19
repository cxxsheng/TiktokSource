package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.1CHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231941CHd {
    public static final /* synthetic */ int LIZ = 0;

    public static Sequence LIZ(final TagLayout tagLayout) {
        return SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.until(0, tagLayout.getChildCount())), new Function1<Integer, View>() { // from class: com.ss.android.ugc.aweme.commercialize.utils.AdTagAnim$children$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ View invoke(Integer num) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tagLayout, num.intValue());
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(TagLayout tagLayout) {
        int i;
        Long l;
        if (tagLayout == null) {
            return;
        }
        Iterator it = SequencesKt___SequencesKt.filterNotNull(LIZ(tagLayout)).iterator();
        while (true) {
            i = 8;
            if (!it.hasNext()) {
                break;
            }
            View view = (View) it.next();
            Object tag = view.getTag(R.id._2w_res_0x7f0a04d7);
            if ((tag instanceof Long) && (l = (Long) tag) != null && l.longValue() > 0) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
        Iterator it2 = LIZ(tagLayout).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((View) it2.next()).getVisibility() == 0) {
                i = 0;
                break;
            }
        }
        tagLayout.setVisibility(i);
    }

    public static void LIZJ(View tagLayout, View child, ViewGroup viewGroup) {
        Long l;
        long jLongValue;
        Intrinsics.checkNotNullParameter(tagLayout, "tagLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.getVisibility() == 0) {
            return;
        }
        Object tag = child.getTag(R.id._2w_res_0x7f0a04d7);
        if (tag instanceof Long) {
            l = (Long) tag;
        } else {
            l = null;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        child.setVisibility(0);
        if (jLongValue > 0 && tagLayout.getVisibility() == 0) {
            child.setAlpha(0.0f);
            child.animate().alpha(1.0f).setDuration(200L).start();
            return;
        }
        child.setAlpha(1.0f);
        ChangeBounds changeBounds = new ChangeBounds();
        if (viewGroup != null) {
            try {
                TransitionManager.beginDelayedTransition(viewGroup, changeBounds);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.adt9", "begdel9tra6", "java/lang/NullPointerException", ProfileManager.VERSION);
            }
        }
        tagLayout.setVisibility(0);
    }
}
