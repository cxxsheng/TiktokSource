package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateBottomDialog;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Agg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190031Agg {
    public static MusicPlaylistCreateBottomDialog LIZ(C2190031Agg c2190031Agg, InterfaceC2190141Agr interfaceC2190141Agr, List list, String enterFrom, String str, PageContext pageContext, String str2, String str3, MusicPlaylistCreateBottomDialog.Config config, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo, String str4, boolean z, int i) {
        Serializable serializable = null;
        if ((i & 1) != 0) {
            interfaceC2190141Agr = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            enterFrom = "";
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            pageContext = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            config = null;
        }
        if ((i & 256) != 0) {
            publishPlaylistAnchorInfo = null;
        }
        if ((i & 512) != 0) {
            str4 = null;
        }
        if ((i & 1024) != 0) {
            z = false;
        }
        c2190031Agg.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        MusicPlaylistCreateBottomDialog musicPlaylistCreateBottomDialog = new MusicPlaylistCreateBottomDialog(interfaceC2190141Agr);
        Bundle bundle = new Bundle();
        bundle.putString("KEY_SPECIAL_ENTER_FROM", enterFrom);
        bundle.putString("KEY_SPECIAL_ENTER_METHOD", str);
        bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        if (list instanceof Serializable) {
            serializable = (Serializable) list;
        }
        bundle.putSerializable("KEY_SPECIAL_MUSIC_ITEMS", serializable);
        bundle.putString("KEY_SPECIAL_QUEUE_NAME", str2);
        bundle.putString("KEY_SPECIAL_GROUP_ID", str3);
        bundle.putParcelable("KEY_SPECIAL_CONFIG", config);
        bundle.putParcelable("EXTRA_KEY_PUBLISH_PLAYLIST_ANCHOR_INFO", publishPlaylistAnchorInfo);
        bundle.putString("KEY_SPECIAL_PLAYLIST_ACTIVITY_NAME", str4);
        bundle.putBoolean("mini_luna", z);
        musicPlaylistCreateBottomDialog.setArguments(bundle);
        return musicPlaylistCreateBottomDialog;
    }
}
