package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0n1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422790n1G implements InterfaceC1643240skp, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643240skp
    public final void showPromptToast(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        C21198317qk.LIZIZ(text, 0);
    }

    @Override // X.InterfaceC1643240skp
    public final void showIconToast(String text, String status) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        HashMap map = new HashMap();
        map.put("status", status);
        map.put("text", text);
        InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        interfaceC20992016yZ.centerIconToast(contextLJI, map);
    }

    @Override // X.InterfaceC1643240skp
    public final void showImageToast(String text, String image) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(image, "image");
        try {
            List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(image, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                byte[] bArrDecode = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                byte[] bArrDecode2 = Base64.decode(((String[]) listEmptyList.toArray(new String[0]))[1], 0);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode2, 0, bArrDecode2.length);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.mis.im.toa3", "strtbit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
        }
        UIToastUtil uIToastUtil = UIToastUtil.LIZ;
        Context contextLJI = C1621630sBy.LJI();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
        uIToastUtil.getClass();
        UIToastUtil.LIZJ(contextLJI, bitmapDrawable, text);
    }
}
