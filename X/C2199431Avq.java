package X;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.PlaylistVideoButtonStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;
import java.text.Bidi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import t.TimonTransmit;

/* renamed from: X.1Avq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199431Avq {
    public static final PlaylistVideoPublishingSettingsStruct LIZ = C0L4C.LIZ();

    public static String LIZ(SongListInfo data) {
        SongListStatusInfo statusInfo;
        SongListStatusInfo statusInfo2;
        String reason;
        Intrinsics.checkNotNullParameter(data, "data");
        SongListStatusInfo statusInfo3 = data.getStatusInfo();
        if ((statusInfo3 != null && statusInfo3.getStatus() == 1) || ((statusInfo = data.getStatusInfo()) != null && statusInfo.getStatus() == 2)) {
            String toastUnderReview = LIZ.getToastUnderReview();
            if (toastUnderReview == null) {
                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                return PlaylistVideoPublishingSettingsStruct.TOAST_UNDER_REVIEW;
            }
            return toastUnderReview;
        }
        SongListStatusInfo statusInfo4 = data.getStatusInfo();
        if ((statusInfo4 != null && statusInfo4.getStatus() == 3) || ((statusInfo2 = data.getStatusInfo()) != null && statusInfo2.getStatus() == 6)) {
            if (data.getPrivacyStatus() == 0) {
                String toastPrivatePlaylist = LIZ.getToastPrivatePlaylist();
                if (toastPrivatePlaylist != null) {
                    return toastPrivatePlaylist;
                }
                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                return PlaylistVideoPublishingSettingsStruct.TOAST_PRIVATE_PLAYLIST;
            }
            if (data.getSongCount() <= 0) {
                String toastEmptyPlaylist = LIZ.getToastEmptyPlaylist();
                if (toastEmptyPlaylist != null) {
                    return toastEmptyPlaylist;
                }
                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                return PlaylistVideoPublishingSettingsStruct.TOAST_EMPTY_PLAYLIST;
            }
            PlaylistVideoButtonStruct playlistVideoButton = data.getPlaylistVideoButton();
            if (playlistVideoButton != null && playlistVideoButton.isDisable()) {
                PlaylistVideoButtonStruct playlistVideoButton2 = data.getPlaylistVideoButton();
                if (playlistVideoButton2 != null && (reason = playlistVideoButton2.getReason()) != null) {
                    return reason;
                }
                String toastSelfVisible = LIZ.getToastSelfVisible();
                if (toastSelfVisible != null) {
                    return toastSelfVisible;
                }
                PlaylistVideoPublishingSettingsStruct.Companion.getClass();
                return PlaylistVideoPublishingSettingsStruct.TOAST_SELF_VISIBLE;
            }
            return "";
        }
        String toastSelfVisible2 = LIZ.getToastSelfVisible();
        if (toastSelfVisible2 != null) {
            return toastSelfVisible2;
        }
        PlaylistVideoPublishingSettingsStruct.Companion.getClass();
        return PlaylistVideoPublishingSettingsStruct.TOAST_SELF_VISIBLE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(String descText, TextView textView, ViewGroup viewGroup, int i, DmtTextView dmtTextView, ImageView imageView, View view, Function3 function3, Function1 function1) {
        int i2;
        int i3;
        String strReplace;
        int i4;
        CharSequence text;
        String string;
        Intrinsics.checkNotNullParameter(descText, "descText");
        if (imageView == null || viewGroup == null || textView == null || TextUtils.isEmpty(descText)) {
            return;
        }
        if (C1069280dp5.LIZ(textView.getContext())) {
            i2 = -1;
        } else {
            i2 = -2;
        }
        boolean zBaseIsLeftToRight = new Bidi(descText, i2).baseIsLeftToRight();
        boolean zLIZ = C1069280dp5.LIZ(viewGroup.getContext());
        ViewParent parent = textView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean z = !zBaseIsLeftToRight;
        ViewCompat.setLayoutDirection((View) parent, z ? 1 : 0);
        int i5 = 3;
        if (zBaseIsLeftToRight) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        textView.setGravity(i3);
        if (!zBaseIsLeftToRight) {
            i5 = 2;
        }
        textView.setTextDirection(i5);
        viewGroup.setLayoutDirection(zLIZ ? 1 : 0);
        C1CN7 c1cn7 = C1CN9.LIZLLL;
        String strLIZLLL = new C1CAN(z).LIZ().LIZLLL(descText);
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "unicodeWrap(...)");
        if (zBaseIsLeftToRight) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 8237);
            sb.append(strLIZLLL);
            sb.append((char) 8237);
            strReplace = StringBuilderCache.release(sb);
        } else {
            strReplace = new Regex("(?<!^)(#)([a-zA-Z0-9])").replace(strLIZLLL, "\u200e$1\u200e$2");
        }
        String str = "";
        if (strReplace == null) {
            strReplace = "";
        }
        if (TextUtils.equals(textView.getText(), strReplace)) {
            return;
        }
        int i6 = 0;
        if (!TextUtils.isEmpty(textView.getText())) {
            imageView.setSelected(false);
            if (dmtTextView != null) {
                dmtTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f112c77));
            }
            imageView.setRotation(0.0f);
            textView.getLayoutParams().height = -2;
            int dimension = (int) imageView.getResources().getDimension(R.dimen.__res_0x7f07075a);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = dimension;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        int screenWidth = UIUtils.getScreenWidth(textView.getContext()) - (UnitUtils.dp2px(16.0d) * 2);
        SpannableString spannableString = new SpannableString(strReplace);
        if (dmtTextView != null && (text = dmtTextView.getText()) != null && (string = text.toString()) != null) {
            str = string;
        }
        TextPaint paint = textView.getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        C0XWU c0xwu = new C0XWU(paint, screenWidth, str, i);
        SpannableString spannableStringLIZ = c0xwu.LIZ(spannableString);
        boolean z2 = c0xwu.LJ;
        textView.setText(spannableStringLIZ);
        if (z2) {
            Intrinsics.checkNotNull(dmtTextView);
            if (!TextUtils.isEmpty(strReplace)) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            dmtTextView.setVisibility(i4);
            if (TextUtils.isEmpty(strReplace)) {
                i6 = 8;
            }
            imageView.setVisibility(i6);
            TimonTransmit.android_view_View_post(textView, new C05LN(screenWidth, spannableString, spannableStringLIZ, view, viewGroup, imageView, textView, dmtTextView, function1, function3));
        } else {
            imageView.setVisibility(8);
            Intrinsics.checkNotNull(dmtTextView);
            dmtTextView.setVisibility(8);
        }
        imageView.setContentDescription(dmtTextView.getText());
    }
}
