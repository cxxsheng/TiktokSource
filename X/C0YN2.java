package X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0YN2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YN2 {
    public static final View LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return (View) LIZIZ(view, SearchPlayer.class);
    }

    public static final int[] LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return iArr;
    }

    public static final C0YN1 LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return new C0YN1(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public static final boolean LJII(SearchResultParam searchResultParam) {
        FilterOption filterOption;
        if (searchResultParam == null || (filterOption = searchResultParam.getFilterOption()) == null || !filterOption.hasSelection()) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "建议使用getViewSizeToSize，返回值意义更清晰")
    public static final Pair<Integer, Integer> LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return new Pair<>(Integer.valueOf(view.getMeasuredWidth()), Integer.valueOf(view.getMeasuredHeight()));
    }

    public static final C874840YDn LIZJ(Aweme aweme) {
        String size;
        int iIndexOf$default;
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && (streamUrl = roomLIZ.getStreamUrl()) != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null) {
                size = liveCoreSDKData.getSize();
            } else {
                size = null;
            }
            int length = -1;
            if (size == null) {
                iIndexOf$default = -1;
            } else {
                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) size, 'x', 0, false, 6, (Object) null);
                length = size.length();
            }
            Intrinsics.checkNotNull(size);
            return new C874840YDn(Integer.parseInt(size.subSequence(0, iIndexOf$default).toString()), Integer.parseInt(size.subSequence(iIndexOf$default + 1, length).toString()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.too1.ViewUtilsKt", "getLiveSize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new C874840YDn(0, 0);
        }
    }

    public static final void LJIIIIZZ(final View view, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (view == null) {
            return;
        }
        TimonTransmit.android_view_View_postOnAnimation(view, new Runnable() { // from class: X.0Jc5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TimonTransmit.android_view_View_postOnAnimation(view, runnable);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.View] */
    public static final <T> T LIZIZ(View view, Class<T> type) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList linkedList = new LinkedList();
        while (!type.isAssignableFrom(((Object) view).getClass())) {
            if (((??[OBJECT, ARRAY]) view) instanceof ViewGroup) {
                ViewGroup viewGroup = (??[OBJECT, ARRAY]) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    linkedList.offer(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                }
            }
            view = (T) ((View) linkedList.poll());
            if (view == 0) {
                return null;
            }
        }
        return (T) view;
    }

    public static final C0LYJ LJ(View view, View container) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(container, "container");
        int[] iArrLIZLLL = LIZLLL(view);
        int[] iArrLIZLLL2 = LIZLLL(container);
        return new C0LYJ(iArrLIZLLL[0] - iArrLIZLLL2[0], iArrLIZLLL[1] - iArrLIZLLL2[1]);
    }

    public static final void LJIIJ(View itemView, final int i, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046e
            /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[PHI: r4
              0x004c: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0049, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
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
                    int r0 = r2
                    float r8 = X.C938603ev.LIZ(r0)
                    int r2 = (int) r8
                    boolean r1 = r1
                    if (r1 != 0) goto L48
                    boolean r0 = r3
                    if (r0 != 0) goto L48
                    int r4 = -r2
                L1b:
                    boolean r0 = r4
                    if (r0 != 0) goto L4c
                    int r5 = -r2
                L20:
                    boolean r0 = r4
                    if (r0 != 0) goto L43
                    boolean r0 = r5
                    if (r0 != 0) goto L43
                    int r6 = r10.getWidth()
                    int r6 = r6 + r2
                L2d:
                    boolean r0 = r3
                    if (r0 != 0) goto L3e
                    boolean r0 = r5
                    if (r0 != 0) goto L3e
                    int r7 = r10.getHeight()
                    int r7 = r7 + r2
                L3a:
                    r3.setRoundRect(r4, r5, r6, r7, r8)
                    return
                L3e:
                    int r7 = r10.getHeight()
                    goto L3a
                L43:
                    int r6 = r10.getWidth()
                    goto L2d
                L48:
                    r4 = 0
                    if (r1 != 0) goto L4c
                    goto L1b
                L4c:
                    r5 = 0
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10853046e.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
        itemView.setClipToOutline(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJIIL(View view, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof ViewParent) {
            for (ViewParent parent = (ViewParent) view; parent != null; parent = parent.getParent()) {
                if (parent.getParent() == null) {
                    float fLIZ = C938603ev.LIZ(i);
                    if (parent instanceof C0YN3) {
                        ((C0YN3) parent).LIZ(i2, fLIZ, z, z2, z3, z4);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void LJIIIZ(View view, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(view, "view");
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fLIZ = C938603ev.LIZ(i);
        if (z) {
            f = fLIZ;
        } else {
            f = 0.0f;
        }
        if (z2) {
            f2 = fLIZ;
        } else {
            f2 = 0.0f;
        }
        if (z3) {
            f3 = fLIZ;
        } else {
            f3 = 0.0f;
        }
        if (!z4) {
            fLIZ = 0.0f;
        }
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, fLIZ, fLIZ});
        gradientDrawable.setColor(i2);
        view.setBackground(gradientDrawable);
        if (Intrinsics.areEqual(view.getTag(R.id.w_q_res_0x7f0a9862), (Object) 1)) {
            LJIIJ(view, i, z, z2, z3, z4);
        }
    }
}
