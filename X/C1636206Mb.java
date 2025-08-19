package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.06Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1636206Mb {
    public static String LIZ(String str) {
        if (TextUtils.equals(ProfileManager.VERSION, str)) {
            return "com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget";
        }
        if (TextUtils.equals("2", str)) {
            return "com.bytedance.android.livesdk.interactivity.PublicScreenBottomPlaceHolder";
        }
        if (TextUtils.equals("3", str)) {
            return "com.bytedance.android.livesdk.room.placeholder.widget.RightCardPlaceHolder";
        }
        if (TextUtils.equals("4", str)) {
            return "com.bytedance.android.livesdk.room.placeholder.widget.TopRightRow4thPlaceHolder";
        }
        if (TextUtils.equals("5", str)) {
            return "com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder attachEcomRightTopWidget";
        }
        if (TextUtils.equals("6", str)) {
            return "com.bytedance.android.livesdk.room.placeholder.widget.SingleViewPlaceHolder attachShoppingShortcut";
        }
        if (TextUtils.equals("7", str)) {
            return "com.bytedance.android.live.revlink.impl.pk.widget.link.LinkCrossRoomAudienceWidget";
        }
        if (TextUtils.equals("8", str)) {
            return "com.bytedance.android.live.revlink.impl.multianchor.widget.MultiLinkAudienceWidget";
        }
        return null;
    }
}
