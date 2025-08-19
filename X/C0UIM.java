package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistAdapter;

/* renamed from: X.0UIM, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LunaUserPlaylistAdapter.ItemUpdatePayLoad.values().length];
        try {
            iArr[LunaUserPlaylistAdapter.ItemUpdatePayLoad.PlayingStatus.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.col1.vie6.PlaylistViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
