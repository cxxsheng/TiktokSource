package X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Bxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309490Bxw {
    public static final IRoom LIZ() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return value;
    }

    public static final IRoom LIZJ() {
        IRoom empty_iroom;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (empty_iroom = room.getValue()) == null) {
            empty_iroom = DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        Intrinsics.checkNotNull(empty_iroom, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        return empty_iroom;
    }

    public static final boolean LJ() {
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    public static final boolean LJI() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || !iMiddlewareUserCenterUser.isTalkRoomAdmin()) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(KtvMusic ktvMusic) {
        String str;
        Intrinsics.checkNotNullParameter(ktvMusic, "<this>");
        Map<String, String> mapLJI = ktvMusic.LJI();
        if (mapLJI == null || (str = mapLJI.get("cold_start_song_source")) == null) {
            return "";
        }
        return str;
    }

    public static final List LIZLLL(MusicPanel musicPanel) {
        KtvMusic music;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
            List<String> tags = music.getTags();
            if (tags == null) {
                tags = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119eec);
            for (String str : tags) {
                if (!Intrinsics.areEqual("effect", str)) {
                    Intrinsics.areEqual(str, strLJJIII);
                    arrayList.add(str);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final void LJFF(int i, TextView textView, String str, String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str2 != null && str2.length() != 0 && str.length() != 0 && StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null) != -1) {
            SpannableString spannableString = new SpannableString(str);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, str2.length() + iIndexOf$default, 34);
            textView.setText(spannableString);
            return;
        }
        textView.setText(str);
    }
}
