package X;

import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Crz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331280Crz implements InterfaceC333590Cvi {
    public final AnchorV4VM LIZ;
    public final GalleryFromType LIZIZ;
    public GalleryContext LIZLLL;
    public Long LJ;
    public boolean LJFF;
    public final Set<String> LIZJ = new LinkedHashSet();
    public final Set<String> LJI = new LinkedHashSet();

    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LIZJ(int r10) {
        /*
            r9 = this;
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext r0 = r9.LIZLLL
            r3 = 0
            if (r0 == 0) goto Lb7
            java.util.List<com.bytedance.android.ec.model.GalleryMediaModel> r0 = r0.LIZ
            if (r0 == 0) goto Lb7
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r10)
            com.bytedance.android.ec.model.GalleryMediaModel r1 = (com.bytedance.android.ec.model.GalleryMediaModel) r1
        Lf:
            boolean r0 = r1 instanceof X.C332810CuS
            if (r0 == 0) goto Lb4
            X.0CuS r1 = (X.C332810CuS) r1
            if (r1 == 0) goto Lb4
            X.0Cs5 r0 = r1.LIZ
            if (r0 == 0) goto Lb4
            X.0CpK r8 = r0.getPlayInfo()
        L1f:
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext r0 = r9.LIZLLL
            r7 = 0
            r6 = 1
            if (r0 == 0) goto L55
            java.util.List<X.0CuQ> r0 = r0.LIZIZ
            if (r0 == 0) goto L55
            java.util.Iterator r5 = r0.iterator()
        L2d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb2
            java.lang.Object r4 = r5.next()
            r2 = r4
            X.0CuQ r2 = (X.C332790CuQ) r2
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r1 = r2.LIZ
            if (r1 > r10) goto L2d
            int r0 = r2.LIZIZ
            int r1 = r1 + r0
            if (r10 >= r1) goto L2d
        L48:
            X.0CuQ r4 = (X.C332790CuQ) r4
            if (r4 == 0) goto L55
            int r0 = r4.LIZ
            int r10 = r10 - r0
            int r0 = r10 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L55:
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "from_entrance"
            java.lang.String r0 = "big_picture"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r7] = r0
            if (r8 == 0) goto L6a
            java.lang.String r1 = r8.LJII()
            if (r1 != 0) goto L6c
        L6a:
            java.lang.String r1 = ""
        L6c:
            java.lang.String r0 = "video_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            java.lang.String r0 = "video_position"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 2
            r2[r0] = r1
            java.util.HashMap r2 = kotlin.collections.MapsKt.hashMapOf(r2)
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType r1 = r9.LIZIZ
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType r0 = com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType.MoreVideo
            if (r1 != r0) goto L9f
            if (r8 == 0) goto L9e
            com.bytedance.android.ec.model.response.VideoExtraInfo r0 = r8.LIZIZ()
            if (r0 == 0) goto L9e
            X.0CWA r0 = r0.LIZ()
            if (r0 == 0) goto L9e
            java.util.Map r0 = r0.LIZ()
        L99:
            if (r0 == 0) goto L9e
            r2.putAll(r0)
        L9e:
            return r2
        L9f:
            if (r8 == 0) goto L9e
            com.bytedance.android.ec.model.response.VideoExtraInfo r0 = r8.LIZIZ()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.model.response.HeadVideoExtraInfo r0 = r0.getHead()
            if (r0 == 0) goto L9e
            java.util.Map r0 = r0.getTrackMeta()
            goto L99
        Lb2:
            r4 = r3
            goto L48
        Lb4:
            r8 = r3
            goto L1f
        Lb7:
            r1 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C331280Crz.LIZJ(int):java.util.Map");
    }

    public C331280Crz(AnchorV4VM anchorV4VM, GalleryFromType galleryFromType) {
        this.LIZ = anchorV4VM;
        this.LIZIZ = galleryFromType;
    }

    public final void LJ(int i, long j, boolean z) {
        String str;
        if (j > 0) {
            Map<String, Object> mapLIZJ = LIZJ(i);
            mapLIZJ.put("duration", Long.valueOf(j));
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZJ.put("is_play_over", str);
            LIZLLL(this, "pd_video_play_time", mapLIZJ, null, null, 60);
        }
    }

    @Override // X.InterfaceC333590Cvi
    public final void LIZ(int i, String str, String str2) {
        String productId;
        CommonMeta commonMetaBl1;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("page_name", "product_detail");
        AnchorV4VM anchorV4VM = this.LIZ;
        if (anchorV4VM != null && (commonMetaBl1 = anchorV4VM.bl1()) != null) {
            productId = commonMetaBl1.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        pairArr[2] = TuplesKt.to("tab_type", "pic_recommend");
        pairArr[3] = TuplesKt.to("pic_type", Integer.valueOf(i));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (str2 != null) {
            mapHashMapOf.put("view_style", str2);
        }
        if (str != null) {
            mapHashMapOf.put("media_type", str);
        }
        LIZLLL(this, "find_similar_tab_show", mapHashMapOf, String.valueOf(str), "a1.b8094.c86220.d94403", 4);
    }

    @Override // X.InterfaceC333590Cvi
    public final void LIZIZ(int i, String str, String str2) {
        String productId;
        CommonMeta commonMetaBl1;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("page_name", "product_detail");
        AnchorV4VM anchorV4VM = this.LIZ;
        if (anchorV4VM != null && (commonMetaBl1 = anchorV4VM.bl1()) != null) {
            productId = commonMetaBl1.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        pairArr[2] = TuplesKt.to("tab_type", "pic_recommend");
        pairArr[3] = TuplesKt.to("pic_type", Integer.valueOf(i));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (str2 != null) {
            mapHashMapOf.put("view_style", str2);
        }
        if (str != null) {
            mapHashMapOf.put("media_type", str);
        }
        LIZLLL(this, "find_similar_tab_click", mapHashMapOf, null, "a1.b8094.c86220.d94403", 28);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C331280Crz r10, java.lang.String r11, java.util.Map r12, java.lang.String r13, java.lang.String r14, int r15) {
        /*
            r8 = r14
            r7 = r13
            r0 = r15 & 2
            r9 = 0
            if (r0 == 0) goto L8
            r12 = r9
        L8:
            r5 = 0
            r0 = r15 & 8
            if (r0 == 0) goto L6a
            r2 = 1
        Le:
            r0 = r15 & 16
            if (r0 == 0) goto L14
            java.lang.String r7 = ""
        L14:
            r0 = r15 & 32
            if (r0 == 0) goto L19
            r8 = r9
        L19:
            r10.getClass()
            r3 = r11
            if (r7 == 0) goto L2f
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r1 != 0) goto L30
        L2f:
            r1 = r3
        L30:
            if (r2 != 0) goto L3f
            java.util.Set<java.lang.String> r0 = r10.LJI
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L66
            java.util.Set<java.lang.String> r0 = r10.LJI
            r0.add(r1)
        L3f:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            if (r12 == 0) goto L49
            r4.putAll(r12)
        L49:
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType r1 = r10.LIZIZ
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType r0 = com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFromType.MoreVideo
            if (r1 != r0) goto L67
            java.lang.String r1 = "pdp_more_video"
        L51:
            java.lang.String r0 = "enter_source"
            r4.put(r0, r1)
            X.0Ckm r1 = X.C326810Ckm.LIZ
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r2 = r10.LIZ
            r6 = 1
            com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext r0 = r10.LIZLLL
            if (r0 == 0) goto L61
            com.bytedance.android.btm.api.model.PageFinder r9 = r0.LJIIIZ
        L61:
            r10 = 64
            X.C326810Ckm.LIZ(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L66:
            return
        L67:
            java.lang.String r1 = "pdp_head"
            goto L51
        L6a:
            r2 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C331280Crz.LIZLLL(X.0Crz, java.lang.String, java.util.Map, java.lang.String, java.lang.String, int):void");
    }
}
