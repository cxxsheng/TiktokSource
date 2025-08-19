package X;

import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292480BRr {
    public static AudioTalkSettingFragment LIZ(C0BUS dialog, IRoom room, C1627510sLS c1627510sLS, DataCenter dataCenter, String requestPage) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        AudioTalkSettingFragment audioTalkSettingFragment = new AudioTalkSettingFragment();
        audioTalkSettingFragment.c = dialog;
        audioTalkSettingFragment.j = room;
        audioTalkSettingFragment.k = c1627510sLS;
        audioTalkSettingFragment.l = dataCenter;
        C293140BUf c293140BUf = audioTalkSettingFragment.u;
        if (c293140BUf != null) {
            c293140BUf.LIZ();
        }
        audioTalkSettingFragment.v = requestPage;
        return audioTalkSettingFragment;
    }
}
