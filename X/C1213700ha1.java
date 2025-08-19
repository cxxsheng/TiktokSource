package X;

import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.ProductInfo;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.ScreenShotTitle;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ha1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213700ha1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C1213710ha2 c1213710ha2) {
        SearchVTagInfo searchVTagInfo;
        ProductInfo productInfo;
        Long l;
        String string;
        if (c1213710ha2 == null || (searchVTagInfo = c1213710ha2.LIZ) == null || (productInfo = searchVTagInfo.productInfo) == null || (l = productInfo.productId) == null || (string = l.toString()) == null) {
            return "";
        }
        return string;
    }

    public static String LIZIZ(C1213710ha2 c1213710ha2) {
        Integer num;
        SearchVTagInfo searchVTagInfo;
        ScreenShotTitle screenShotTitle;
        if (c1213710ha2 != null && (searchVTagInfo = c1213710ha2.LIZ) != null && (screenShotTitle = searchVTagInfo.screenShotTitle) != null) {
            num = screenShotTitle.titleType;
        } else {
            num = null;
        }
        if (num == null || num.intValue() == 1) {
            return "icon";
        }
        if (num.intValue() == 5) {
            return "video_frame";
        }
        if (num.intValue() != 2 && num.intValue() != 3 && num.intValue() != 4) {
            return "icon";
        }
        return "cover_image";
    }

    public static void LIZJ(Context context, final ScreenshotPopupItemModel model, final FrameLayout frameLayout, final FrameLayout tilteFrameLayout, final LinearLayout container, final DuxTextView textView, final String str, final String str2, final C1213720ha3 c1213720ha3, final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(tilteFrameLayout, "tilteFrameLayout");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(textView, "textView");
        BehaviorSubject behaviorSubjectLIZ = EcomScreenshotPanelEditor.LIZ();
        if (behaviorSubjectLIZ != null) {
            behaviorSubjectLIZ.subscribe(new AConsumerS113S0100000_26(new Function1<C1213710ha2, Unit>() { // from class: com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelUtils$observableEcomResult$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x00e7  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1213710ha2 r21) {
                    /*
                        Method dump skipped, instructions count: 487
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelUtils$observableEcomResult$disposable$1.invoke(java.lang.Object):java.lang.Object");
                }
            }, 22), new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(47), 22));
        }
    }
}
