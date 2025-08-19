package X;

import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomLeftBanner;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomLeftWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomRightBanner;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECDirectedFLashSaleEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECFloatingButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECHourRankEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECPlayerBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECPublicScreenBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButtonCommerce;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMain;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMore;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarTopRight;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECTopRightRow4thWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECTopRightWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.IECLayoutConstraint;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.BottomLeftBanner;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.PublicScreenBottomWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ToolbarTopRight;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.TopRightRow4thWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344161Gih {
    public static final InterfaceC15989067s LIZ(IECLayoutConstraint iECLayoutConstraint) throws Exception {
        Intrinsics.checkNotNullParameter(iECLayoutConstraint, "<this>");
        if (iECLayoutConstraint instanceof ECBottomLeftBanner) {
            return BottomLeftBanner.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECBottomRightBanner) {
            return C1614906Dw.LIZ;
        }
        if (iECLayoutConstraint instanceof ECFloatingButton) {
            return C15987067q.LIZ;
        }
        if (iECLayoutConstraint instanceof ECTopRightWidget) {
            return C06MZ.LIZ;
        }
        if (iECLayoutConstraint instanceof ECPlayerBottomWidget) {
            return C06CP.LIZ;
        }
        if (iECLayoutConstraint instanceof ECBottomLeftWidget) {
            return C06CO.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarMore) {
            return C1940007c3.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarMain) {
            return C1939907c2.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarTopRight) {
            return ToolbarTopRight.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECStartLivePreviewButtonCommerce) {
            return C2344171Gii.LIZ;
        }
        if (iECLayoutConstraint instanceof ECHourRankEntrance) {
            return C15988067r.LIZ;
        }
        if (iECLayoutConstraint instanceof ECDirectedFLashSaleEntrance) {
            return C15986067p.LIZ;
        }
        if (iECLayoutConstraint instanceof ECTopRightRow4thWidget) {
            return TopRightRow4thWidget.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECPublicScreenBottomWidget) {
            return PublicScreenBottomWidget.INSTANCE;
        }
        throw new Exception("unknown layout constraint!!");
    }
}
