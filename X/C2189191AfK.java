package X;

import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1AfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189191AfK implements InterfaceC2189161AfH {
    public MDPageKey LIZ;
    public InterfaceC2189231AfO LIZIZ;
    public String LIZJ;
    public C2189241AfP LIZLLL;
    public Boolean LJ = Boolean.FALSE;

    @Override // X.InterfaceC2189161AfH
    public final void finish() {
        EventBus.getDefault().unregister(this);
        MDPageKey mDPageKey = this.LIZ;
        if (mDPageKey != null) {
            C2189451Afk c2189451AfkLIZJ = C2191621AjF.LIZJ(mDPageKey);
            c2189451AfkLIZJ.LIZIZ.put(this.LIZJ, null);
            c2189451AfkLIZJ.LIZJ.put(this.LIZJ, null);
            c2189451AfkLIZJ.LJ = null;
        }
        C2191521Aj5.LIZIZ = 0L;
    }

    public final void LIZIZ() {
        C2189241AfP c2189241AfP;
        boolean zBooleanValue;
        Long totalCount;
        MDPageKey mDPageKey = this.LIZ;
        if (mDPageKey == null) {
            return;
        }
        Intrinsics.checkNotNull(mDPageKey);
        MusicCollectListResponse musicCollectListResponse = C2191621AjF.LIZJ(mDPageKey).LIZIZ.get(this.LIZJ);
        if (musicCollectListResponse == null || musicCollectListResponse.status_code != 0 || (c2189241AfP = this.LIZLLL) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<MDMediaStruct> mediaList = musicCollectListResponse.getMediaList();
        if (mediaList == null) {
            mediaList = new ArrayList<>();
        }
        Iterator<MDMediaStruct> it = mediaList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MDMediaStruct next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MDMediaStruct mDMediaStruct = next;
            C2194521Anv c2194521AnvLIZIZ = C2194541Anx.LIZIZ(mDMediaStruct, c2189241AfP);
            if (c2194521AnvLIZIZ != null) {
                arrayList.add(mDMediaStruct);
                arrayList2.add(c2194521AnvLIZIZ);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList<MDMediaStruct> recommendMediaList = musicCollectListResponse.getRecommendMediaList();
        if (recommendMediaList == null) {
            recommendMediaList = new ArrayList<>();
        }
        Iterator<MDMediaStruct> it2 = recommendMediaList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            MDMediaStruct next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            MDMediaStruct mDMediaStruct2 = next2;
            C2194521Anv c2194521AnvLIZIZ2 = C2194541Anx.LIZIZ(mDMediaStruct2, c2189241AfP);
            if (c2194521AnvLIZIZ2 != null) {
                arrayList3.add(mDMediaStruct2);
                arrayList4.add(c2194521AnvLIZIZ2);
            }
        }
        if (arrayList.size() < 11 && ((totalCount = musicCollectListResponse.getTotalCount()) == null || totalCount.longValue() < 11)) {
            arrayList.addAll(new ArrayList(arrayList3.subList(0, RangesKt___RangesKt.coerceAtMost(10, arrayList3.size()))));
            arrayList2.addAll(new ArrayList(arrayList4.subList(0, RangesKt___RangesKt.coerceAtMost(10, arrayList4.size()))));
        }
        DspPlaylist dspPlaylistLIZ = C2188381Ae1.LIZ(c2189241AfP.LIZ, false);
        if (dspPlaylistLIZ != null) {
            dspPlaylistLIZ.LJ();
            dspPlaylistLIZ.LJFF(arrayList2);
            dspPlaylistLIZ.setHasMore(Intrinsics.areEqual(musicCollectListResponse.getHasMore(), Boolean.TRUE));
            C1233770i6O c1233770i6O = dspPlaylistLIZ.LJI().LIZIZ;
            String nextCursor = musicCollectListResponse.getNextCursor();
            if (nextCursor != null) {
                c1233770i6O.getClass();
                c1233770i6O.LIZ = nextCursor;
            }
            InterfaceC2189231AfO interfaceC2189231AfO = this.LIZIZ;
            if (interfaceC2189231AfO != null) {
                Boolean bool = this.LJ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                interfaceC2189231AfO.LIZ(dspPlaylistLIZ, zBooleanValue);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCollectListDataReceive(C2189221AfN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZJ, this.LIZ)) {
            return;
        }
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a A[PHI: r1
      0x002a: PHI (r1v3 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:13:0x0028, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2189161AfH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Intent r6, X.InterfaceC2189231AfO r7) {
        /*
            r5 = this;
            r5.LIZIZ = r7
            r4 = 0
            if (r6 == 0) goto L52
            java.lang.String r0 = "KEY_PAGE_KEY_INFO"
            android.os.Parcelable r0 = r6.getParcelableExtra(r0)
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = (com.ss.android.ugc.aweme.dsp.MDPageKey) r0
        Ld:
            r5.LIZ = r0
            if (r6 == 0) goto L50
            java.lang.String r0 = "KEY_SEC_USER_ID"
            java.lang.String r0 = r6.getStringExtra(r0)
        L17:
            r5.LIZJ = r0
            X.1AfP r3 = new X.1AfP
            java.lang.String r0 = "KEY_COLLECT_PLAY_LIST_TYPE"
            java.lang.String r2 = ""
            if (r6 == 0) goto L27
            java.lang.String r1 = r6.getStringExtra(r0)
            if (r1 != 0) goto L2a
        L27:
            r1 = r2
            if (r6 == 0) goto L31
        L2a:
            java.lang.String r0 = r6.getStringExtra(r0)
            if (r0 == 0) goto L31
            r2 = r0
        L31:
            r3.<init>(r1, r2)
            r5.LIZLLL = r3
            if (r6 == 0) goto L43
            java.lang.String r1 = "KEY_AUTO_PLAY"
            r0 = 0
            boolean r0 = r6.getBooleanExtra(r1, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L43:
            r5.LJ = r4
            org.greenrobot.eventbus.EventBus r0 = org.greenrobot.eventbus.EventBus.getDefault()
            r0.register(r5)
            r5.LIZIZ()
            return
        L50:
            r0 = r4
            goto L17
        L52:
            r0 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2189191AfK.LIZ(android.content.Intent, X.1AfO):void");
    }
}
