package X;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.ChapterData;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19Up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21590019Up {
    public static final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("homepage_pad_kids");
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "friends_watching", "playlet_center_page_stream", "homepage_playlet_stream"});

    public static boolean LIZJ(Aweme aweme) {
        ChapterData chapterData;
        ChapterData chapterData2;
        if (aweme != null && (chapterData = aweme.chapterData) != null && Boolean.valueOf(chapterData.disableEdit) != null && (chapterData2 = aweme.chapterData) != null && chapterData2.disableEdit) {
            return true;
        }
        return false;
    }

    public static void LJ(C2315608vX params) {
        List<ChapterInfo> list;
        Video video;
        int duration;
        Object next;
        DuxToastLocation duxToastTopLocation;
        DuxToastLocation duxToastTopLocation2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ != null && params.LIZIZ != null && (list = params.LIZJ) != null && !list.isEmpty() && params.LIZLLL != null && (video = params.LIZIZ.getVideo()) != null && (duration = video.getDuration()) > 0) {
            long currentPosition = params.LIZLLL.getCurrentPosition();
            Iterator<T> it = params.LIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ChapterInfo) next).timestamp > currentPosition) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ChapterInfo chapterInfo = (ChapterInfo) next;
            if (chapterInfo != null) {
                float f = ((chapterInfo.timestamp + 1000) / duration) * 100;
                if (f <= 100.0f) {
                    InterfaceC21590319Us interfaceC21590319Us = params.LIZLLL;
                    if (interfaceC21590319Us != null) {
                        interfaceC21590319Us.seek(f);
                    }
                    InterfaceC21590319Us interfaceC21590319Us2 = params.LIZLLL;
                    if (interfaceC21590319Us2 != null) {
                        interfaceC21590319Us2.LJJIL(f / 100.0f);
                    }
                    FragmentActivity fragmentActivity = params.LIZ;
                    if (fragmentActivity != null) {
                        int i = chapterInfo.timestamp;
                        boolean z = params.LJ;
                        String strLIZ = C568660MBx.LIZ(C568660MBx.LJ(i));
                        if (z) {
                            duxToastTopLocation2 = new DuxToastCenterLocation(0, 0);
                        } else {
                            duxToastTopLocation2 = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        String string = fragmentActivity.getResources().getString(R.string.__res_0x7f1111a7, strLIZ);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        duxToastV2.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent(string), null, duxToastTopLocation2, 3000, true, false, false);
                        return;
                    }
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivity2 = params.LIZ;
            if (params.LJ) {
                duxToastTopLocation = new DuxToastCenterLocation(0, 0);
            } else {
                duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            String string2 = fragmentActivity2.getString(R.string.__res_0x7f1105ca);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxToastV22.LJFF(fragmentActivity2, new DuxToastContent.DuxToastTextContent(string2), null, duxToastTopLocation, 3000, true, false, false);
        }
    }

    public static boolean LIZLLL(Aweme aweme, Integer num) {
        List<ChapterInfo> moreChapterList;
        List<Integer> list;
        List<Integer> list2;
        if (aweme == null || num == null || (moreChapterList = aweme.getMoreChapterList()) == null) {
            return false;
        }
        if (moreChapterList.size() > 0 && moreChapterList.get(0).addByClient) {
            ChapterData chapterData = aweme.chapterData;
            if (chapterData == null || (list2 = chapterData.adChapterIndexList) == null) {
                return false;
            }
            return list2.contains(Integer.valueOf(num.intValue() - 1));
        }
        ChapterData chapterData2 = aweme.chapterData;
        if (chapterData2 == null || (list = chapterData2.adChapterIndexList) == null) {
            return false;
        }
        return list.contains(num);
    }

    public static Integer LIZIZ(Long l, Aweme aweme) {
        List<ChapterInfo> moreChapterList;
        Object next;
        if (aweme == null || (moreChapterList = aweme.getMoreChapterList()) == null || moreChapterList.isEmpty() || l == null) {
            return null;
        }
        Iterator it = CollectionsKt___CollectionsKt.withIndex(moreChapterList).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ChapterInfo) ((IndexedValue) next).getValue()).timestamp > l.longValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        if (indexedValue == null) {
            return null;
        }
        int index = indexedValue.getIndex();
        Disposable disposable = ChapterUtil.LIZ;
        ChapterUtil.LJII(aweme);
        ChapterListFilterExperiment.LIZ();
        return Integer.valueOf(index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.19Ur, android.view.View$OnAttachStateChangeListener] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.045L, android.view.View$OnLayoutChangeListener] */
    public static void LIZ(boolean z, final ViewGroup delegateView, final DuxTextView targetView) {
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        C21590119Uq c21590119Uq;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(delegateView, "delegateView");
        if (z) {
            f = 9;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 7;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        float f3 = 2;
        final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (z) {
            f2 = 8;
            displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f2 = 4;
            displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        final int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
        final int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Object tag = delegateView.getTag(R.id._03g_res_0x7f0ab01c);
        if ((tag instanceof C21590119Uq) && (c21590119Uq = (C21590119Uq) tag) != null) {
            delegateView.removeOnLayoutChangeListener(c21590119Uq.LIZ);
            delegateView.removeOnAttachStateChangeListener(c21590119Uq.LIZIZ);
        }
        ?? r3 = new View.OnLayoutChangeListener() { // from class: X.045L
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (!targetView.isAttachedToWindow()) {
                    delegateView.setTouchDelegate(null);
                    return;
                }
                Rect rect = new Rect();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(targetView, iArr);
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(delegateView, iArr2);
                int i9 = iArr[0] - iArr2[0];
                int i10 = iArr[1] - iArr2[1];
                rect.top = i10;
                rect.left = i9;
                rect.right = i9 + targetView.getWidth();
                int height = i10 + targetView.getHeight();
                rect.top -= iRoundToInt2;
                rect.left -= iRoundToInt;
                rect.right += iRoundToInt3;
                rect.bottom = height + iRoundToInt4;
                delegateView.setTouchDelegate(new TouchDelegate(rect, targetView));
            }
        };
        ?? r1 = new View.OnAttachStateChangeListener() { // from class: X.19Ur
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                C21590119Uq c21590119Uq2;
                Intrinsics.checkNotNullParameter(v, "v");
                Object tag2 = v.getTag(R.id._03g_res_0x7f0ab01c);
                if ((tag2 instanceof C21590119Uq) && (c21590119Uq2 = (C21590119Uq) tag2) != null) {
                    v.removeOnLayoutChangeListener(c21590119Uq2.LIZ);
                }
                v.removeOnAttachStateChangeListener(this);
                v.setTag(R.id._03g_res_0x7f0ab01c, null);
                if (v instanceof ViewGroup) {
                    v.setTouchDelegate(null);
                }
            }
        };
        delegateView.setTag(R.id._03g_res_0x7f0ab01c, new C21590119Uq(r3, r1));
        delegateView.addOnLayoutChangeListener(r3);
        delegateView.addOnAttachStateChangeListener(r1);
    }
}
