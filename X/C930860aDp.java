package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.vs.VsLiveSdkLiveShowMobEvent;

/* renamed from: X.0aDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930860aDp {
    public Room LIZ;
    public ItemMobParam LIZIZ;

    public final VsLiveSdkLiveShowMobEvent LIZIZ() {
        String imprId;
        LogPbBean logPbBean;
        VsLiveSdkLiveShowMobEvent vsLiveSdkLiveShowMobEvent = new VsLiveSdkLiveShowMobEvent(0);
        ItemMobParam itemMobParam = this.LIZIZ;
        if (itemMobParam != null && (logPbBean = itemMobParam.LJIILL) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        vsLiveSdkLiveShowMobEvent.LJJJI(imprId);
        LIZ(vsLiveSdkLiveShowMobEvent);
        return vsLiveSdkLiveShowMobEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent<?> r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C930860aDp.LIZ(com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent):void");
    }
}
