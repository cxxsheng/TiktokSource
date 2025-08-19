package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.Mediatype;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.CommentType;
import com.bytedance.android.shopping.gallery2.GalleryViewer;
import com.bytedance.android.shopping.gallery2.playerblockcompat.GalleryViewerPlayerBlockCompat;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324020CgH implements InterfaceC319430CXi {
    public final AnchorV4VM a;
    public final AnchorV4CommentDisplay b;
    public final AnchorV4CommentMeta c;
    public final Context d;
    public final C0CXE e;
    public int f;
    public boolean g;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e4 A[PHI: r11
      0x02e4: PHI (r11v2 'view' android.view.View) = 
      (r11v0 'view' android.view.View)
      (r11v0 'view' android.view.View)
      (r11v0 'view' android.view.View)
      (r11v3 'view' android.view.View)
     binds: [B:139:0x029f, B:140:0x02a1, B:141:0x02a3, B:156:0x02e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x033b A[PHI: r6
      0x033b: PHI (r6v24 java.lang.Integer) = (r6v23 java.lang.Integer), (r6v30 java.lang.Integer) binds: [B:183:0x0337, B:137:0x0295] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x094a  */
    @Override // X.InterfaceC319430CXi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(android.view.View r20, com.bytedance.android.shopping.anchorv4.dto.base.Action r21, java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324020CgH.h0(android.view.View, com.bytedance.android.shopping.anchorv4.dto.base.Action, java.lang.Object):void");
    }

    public static StatTagItem LIZIZ() {
        return new StatTagItem(1L, -1L, "", "", -2L, true, "", 0L);
    }

    public static void LJI() {
        IECUserTrackerMarketingService marketingService;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("product_detail_click_comment", PostActionType.DO, "product_detail");
        }
    }

    public final PlayInfo LIZ(VideoModel videoModel) {
        long jIntValue;
        ECUrlModel remote;
        List<String> urlList;
        String str = null;
        if (videoModel == null) {
            return null;
        }
        String mainUrl = videoModel.getMainUrl();
        String backupUrl = videoModel.getBackupUrl();
        String vid = videoModel.getVid();
        long width = videoModel.getWidth();
        long height = videoModel.getHeight();
        Integer duration = videoModel.getDuration();
        if (duration != null) {
            jIntValue = duration.intValue();
        } else {
            jIntValue = 0;
        }
        ImageModel posterImage = videoModel.getPosterImage();
        if (posterImage != null && (remote = posterImage.getRemote()) != null && (urlList = remote.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return new PlayInfo(mainUrl, backupUrl, vid, width, height, jIntValue, str, false, true, false, false, false, null, false, 0L, null, null);
    }

    public final void LJFF(int i) throws JSONException {
        String str;
        AnchorV4CommentBusinessMeta businessMeta;
        String kolVideoPlaySchema;
        AnchorV4CommentBusinessMeta businessMeta2;
        List<String> kolAuthorIdList;
        Object orNull;
        AnchorV4CommentBusinessMeta businessMeta3;
        List<String> kolAwemeIdList;
        AnchorV4CommentMeta anchorV4CommentMeta = this.c;
        if (anchorV4CommentMeta != null && (businessMeta3 = anchorV4CommentMeta.getBusinessMeta()) != null && (kolAwemeIdList = businessMeta3.getKolAwemeIdList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(kolAwemeIdList, i);
        } else {
            str = null;
        }
        Object obj = "";
        if (str == null) {
            str = "";
        }
        AnchorV4CommentMeta anchorV4CommentMeta2 = this.c;
        if (anchorV4CommentMeta2 != null && (businessMeta2 = anchorV4CommentMeta2.getBusinessMeta()) != null && (kolAuthorIdList = businessMeta2.getKolAuthorIdList()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(kolAuthorIdList, i)) != null) {
            obj = orNull;
        }
        AnchorV4CommentMeta anchorV4CommentMeta3 = this.c;
        if (anchorV4CommentMeta3 != null && (businessMeta = anchorV4CommentMeta3.getBusinessMeta()) != null && (kolVideoPlaySchema = businessMeta.getKolVideoPlaySchema()) != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) kolVideoPlaySchema, (CharSequence) "#click_video_id", false, 2, (Object) null)) {
                Uri uri = Uri.parse(StringsKt__StringsJVMKt.replace$default(kolVideoPlaySchema, "#click_video_id", str, false, 4, (Object) null));
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(uri.getQueryParameter("tracker"));
                if (jSONObjectLJIJI == null) {
                    jSONObjectLJIJI = new JSONObject();
                }
                jSONObjectLJIJI.put("kol_video_id", str);
                jSONObjectLJIJI.put("kol_author_id", obj);
                jSONObjectLJIJI.put("kol_video_rank", i + 1);
                jSONObjectLJIJI.put("enter_from", "ec_goods_video_page");
                Intrinsics.checkNotNull(uri);
                kolVideoPlaySchema = SchemaUtilsKt.removeQueryParameterSafely(uri, "tracker").buildUpon().appendQueryParameter("tracker", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI)).build().toString();
                Intrinsics.checkNotNullExpressionValue(kolVideoPlaySchema, "toString(...)");
            }
            ECRouterService.INSTANCE.openSchema(this.d, kolVideoPlaySchema);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem LIZJ(int r19, boolean r20) {
        /*
            r18 = this;
            r3 = r18
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta r0 = r3.c
            r1 = 0
            if (r20 == 0) goto Lde
            if (r0 == 0) goto Lec
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Lec
            java.util.List r2 = r0.LJ()
        L13:
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta r0 = r3.c
            if (r20 == 0) goto Lcd
            if (r0 == 0) goto Ldb
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Ldb
            java.util.List r6 = r0.LJII()
        L23:
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta r0 = r3.c
            if (r20 == 0) goto Lbc
            if (r0 == 0) goto Lca
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Lca
            java.util.List r4 = r0.LJI()
        L33:
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta r0 = r3.c
            if (r20 == 0) goto Lad
            if (r0 == 0) goto Lba
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentBusinessMeta r0 = r0.getBusinessMeta()
            if (r0 == 0) goto Lba
            java.util.List r3 = r0.getTagJump()
        L43:
            r8 = 0
            r5 = r19
            if (r6 == 0) goto Laa
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r6, r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Laa
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Laa
            long r12 = r0.longValue()
        L5b:
            if (r4 == 0) goto L6f
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r4, r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L6f
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L6f
            long r8 = r0.longValue()
        L6f:
            if (r3 == 0) goto La7
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r3, r5)
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentTagStruct r0 = (com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentTagStruct) r0
            if (r0 == 0) goto La7
            long r6 = r0.getStateId()
        L7d:
            if (r2 == 0) goto L85
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r2, r5)
            java.lang.String r1 = (java.lang.String) r1
        L85:
            java.lang.String r11 = X.C337620D5h.LJIIIZ(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r11)
            r0 = 32
            r1.append(r0)
            r1.append(r8)
            java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem r5 = new com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem
            r16 = 0
            java.lang.String r15 = ""
            r14 = 0
            r5.<init>(r6, r8, r10, r11, r12, r14, r15, r16)
            return r5
        La7:
            r6 = 1
            goto L7d
        Laa:
            r12 = 0
            goto L5b
        Lad:
            if (r0 == 0) goto Lba
            com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentBusinessMeta r0 = r0.getBusinessMeta()
            if (r0 == 0) goto Lba
            java.util.List r3 = r0.getStoreTagJump()
            goto L43
        Lba:
            r3 = r1
            goto L43
        Lbc:
            if (r0 == 0) goto Lca
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Lca
            java.util.List r4 = r0.LJIILLIIL()
            goto L33
        Lca:
            r4 = r1
            goto L33
        Lcd:
            if (r0 == 0) goto Ldb
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Ldb
            java.util.List r6 = r0.LJIIZILJ()
            goto L23
        Ldb:
            r6 = r1
            goto L23
        Lde:
            if (r0 == 0) goto Lec
            X.0CgJ r0 = r0.getTrackMeta()
            if (r0 == 0) goto Lec
            java.util.List r2 = r0.LJIILJJIL()
            goto L13
        Lec:
            r2 = r1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324020CgH.LIZJ(int, boolean):com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324020CgH.LJ(int, boolean):void");
    }

    public final void LIZLLL(View view, CommentType commentType, StatTagItem statTagItem) {
        String str;
        Long lValueOf;
        long jLJII;
        C324040CgJ trackMeta;
        Long lValueOf2;
        long jLJII2;
        C324040CgJ trackMeta2;
        boolean z;
        String strLJIIJ;
        Integer numLJIJJLI;
        String str2;
        C324040CgJ trackMeta3;
        C324040CgJ trackMeta4;
        C324040CgJ trackMeta5;
        Long lValueOf3;
        C324040CgJ trackMeta6;
        Long lValueOf4;
        C324040CgJ trackMeta7;
        Long lValueOf5;
        C324040CgJ trackMeta8;
        int[] iArr = C324050CgK.LIZ;
        int i = iArr[commentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "product_comment";
                } else {
                    str = "comment_region";
                }
            } else {
                str = "selected_comment";
            }
        } else {
            str = "shop_comment";
        }
        int i2 = iArr[commentType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                AnchorV4CommentMeta anchorV4CommentMeta = this.c;
                if (anchorV4CommentMeta != null && (trackMeta8 = anchorV4CommentMeta.getTrackMeta()) != null) {
                    lValueOf5 = Long.valueOf(trackMeta8.LJIIIIZZ());
                } else {
                    lValueOf5 = null;
                }
                jLJII = C337620D5h.LJII(lValueOf5);
            } else {
                jLJII = 0;
            }
        } else {
            AnchorV4CommentMeta anchorV4CommentMeta2 = this.c;
            if (anchorV4CommentMeta2 != null && (trackMeta = anchorV4CommentMeta2.getTrackMeta()) != null) {
                lValueOf = Long.valueOf(trackMeta.LJIJ());
            } else {
                lValueOf = null;
            }
            jLJII = C337620D5h.LJII(lValueOf);
        }
        int i3 = iArr[commentType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                AnchorV4CommentMeta anchorV4CommentMeta3 = this.c;
                if (anchorV4CommentMeta3 != null && (trackMeta7 = anchorV4CommentMeta3.getTrackMeta()) != null) {
                    lValueOf4 = Long.valueOf(trackMeta7.LIZJ());
                } else {
                    lValueOf4 = null;
                }
                jLJII2 = C337620D5h.LJII(lValueOf4);
            } else {
                AnchorV4CommentMeta anchorV4CommentMeta4 = this.c;
                if (anchorV4CommentMeta4 != null && (trackMeta6 = anchorV4CommentMeta4.getTrackMeta()) != null) {
                    lValueOf3 = Long.valueOf(trackMeta6.LIZ());
                } else {
                    lValueOf3 = null;
                }
                jLJII2 = C337620D5h.LJII(lValueOf3);
            }
        } else {
            AnchorV4CommentMeta anchorV4CommentMeta5 = this.c;
            if (anchorV4CommentMeta5 != null && (trackMeta2 = anchorV4CommentMeta5.getTrackMeta()) != null) {
                lValueOf2 = Long.valueOf(trackMeta2.LJIILIIL());
            } else {
                lValueOf2 = null;
            }
            jLJII2 = C337620D5h.LJII(lValueOf2);
        }
        commentType.ordinal();
        String strCreateBtmId = "";
        if ("".length() > 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.TRUE);
            btmItemBuilder.withView(view);
            strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        }
        AnchorV4CommentMeta anchorV4CommentMeta6 = this.c;
        if (anchorV4CommentMeta6 != null && (trackMeta5 = anchorV4CommentMeta6.getTrackMeta()) != null && trackMeta5.LIZ() >= 4) {
            z = true;
        } else {
            z = false;
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.a;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("btm_id", strCreateBtmId);
            pairArr[1] = TuplesKt.to("comment_entrance", "comment_detail");
            pairArr[2] = TuplesKt.to("comment_module", str);
            pairArr[3] = TuplesKt.to("key_word_num", Long.valueOf(jLJII));
            pairArr[4] = TuplesKt.to("comment_num", Long.valueOf(jLJII2));
            AnchorV4CommentMeta anchorV4CommentMeta7 = this.c;
            if (anchorV4CommentMeta7 != null && (trackMeta4 = anchorV4CommentMeta7.getTrackMeta()) != null) {
                strLJIIJ = trackMeta4.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            pairArr[5] = TuplesKt.to("comment_module", strLJIIJ);
            AnchorV4CommentMeta anchorV4CommentMeta8 = this.c;
            if (anchorV4CommentMeta8 != null && (trackMeta3 = anchorV4CommentMeta8.getTrackMeta()) != null) {
                numLJIJJLI = trackMeta3.LJIJJLI();
            } else {
                numLJIJJLI = null;
            }
            pairArr[6] = TuplesKt.to("with_same_comment", numLJIJJLI);
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[7] = TuplesKt.to("show_selected_comment", str2);
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("click_comment_card", true, "", false, null);
        }
        C0D3C c0d3c = C0D3C.LIZ;
        AnchorV4VM vm = this.a;
        String tag = statTagItem.getTagName();
        c0d3c.getClass();
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(tag, "tag");
        HashMap map = new HashMap();
        map.put("comment_entrance", "comment_detail");
        map.put("comment_tag", tag);
        C0D3C.LIZLLL("click_comment_card", vm, map);
    }

    public C324020CgH(AnchorV4VM viewModel, AnchorV4CommentDisplay anchorV4CommentDisplay, AnchorV4CommentMeta anchorV4CommentMeta, Context context, C0CXE c0cxe) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        this.b = anchorV4CommentDisplay;
        this.c = anchorV4CommentMeta;
        this.d = context;
        this.e = c0cxe;
        this.g = true;
    }

    public final void LJII(View view, List<String> list, PlayInfo playInfo, final VideoHolder videoHolder, int i) {
        Long lValueOf;
        int i2;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        Long lLJIJI;
        boolean z;
        String str2;
        C324040CgJ trackMeta;
        C324040CgJ trackMeta2;
        C324040CgJ trackMeta3;
        MediaScrollBoxComponent commentMedias;
        List<MediaBoxElement> medias;
        MediaBoxElement mediaBoxElement;
        MediaScrollBoxComponent commentMedias2;
        List<MediaBoxElement> medias2;
        MediaScrollBoxComponent commentMedias3;
        List<MediaBoxElement> medias3;
        VideoHolder videoHolder2;
        GalleryViewerPlayerBlockCompat galleryViewerPlayerBlockCompat = new GalleryViewerPlayerBlockCompat(this.d);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            lValueOf = null;
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(GalleryMediaModel.Companion.transferToImageModel((String) it.next(), null));
            }
        }
        GalleryViewer.setMedias$default(galleryViewerPlayerBlockCompat, arrayList, false, 2, null);
        if (playInfo != null) {
            if (videoHolder instanceof InterfaceC333440CvT) {
                videoHolder2 = videoHolder;
            } else {
                videoHolder2 = null;
            }
            galleryViewerPlayerBlockCompat.setVideoProvider(videoHolder2);
        }
        galleryViewerPlayerBlockCompat.setOnDismissListener(new OnDismissListener() { // from class: X.0CgL
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
            public final void onDismiss(int i3) {
                VideoHolder videoHolder3 = videoHolder;
                if (videoHolder3 != null) {
                    videoHolder3.LJII();
                }
                C324020CgH c324020CgH = this;
                c324020CgH.f = 0;
                c324020CgH.g = true;
            }
        });
        galleryViewerPlayerBlockCompat.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0CgI
            @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
            public final void onPageSelected(int i3) {
                Integer numValueOf3;
                Integer numValueOf4;
                String str3;
                Long lLJIJI2;
                boolean z2;
                String str4;
                C324040CgJ trackMeta4;
                C324040CgJ trackMeta5;
                C324040CgJ trackMeta6;
                MediaScrollBoxComponent commentMedias4;
                List<MediaBoxElement> medias4;
                MediaBoxElement mediaBoxElement2;
                MediaScrollBoxComponent commentMedias5;
                List<MediaBoxElement> medias5;
                MediaScrollBoxComponent commentMedias6;
                List<MediaBoxElement> medias6;
                C324020CgH c324020CgH = this.LIZ;
                if (!c324020CgH.g) {
                    c324020CgH.f++;
                    AnchorV4CommentDisplay anchorV4CommentDisplay = c324020CgH.b;
                    Long lValueOf2 = null;
                    if (anchorV4CommentDisplay != null && (commentMedias6 = anchorV4CommentDisplay.getCommentMedias()) != null && (medias6 = commentMedias6.getMedias()) != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : medias6) {
                            if (((MediaBoxElement) obj).getType() == Mediatype.PHOTO.getType()) {
                                arrayList2.add(obj);
                            }
                        }
                        numValueOf3 = Integer.valueOf(arrayList2.size());
                    } else {
                        numValueOf3 = null;
                    }
                    int iLJI = C337620D5h.LJI(numValueOf3);
                    AnchorV4CommentDisplay anchorV4CommentDisplay2 = c324020CgH.b;
                    if (anchorV4CommentDisplay2 != null && (commentMedias5 = anchorV4CommentDisplay2.getCommentMedias()) != null && (medias5 = commentMedias5.getMedias()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : medias5) {
                            if (((MediaBoxElement) obj2).getType() == Mediatype.VIDEO.getType()) {
                                arrayList3.add(obj2);
                            }
                        }
                        numValueOf4 = Integer.valueOf(arrayList3.size());
                    } else {
                        numValueOf4 = null;
                    }
                    int iLJI2 = C337620D5h.LJI(numValueOf4);
                    AnchorV4CommentDisplay anchorV4CommentDisplay3 = c324020CgH.b;
                    if (anchorV4CommentDisplay3 != null && (commentMedias4 = anchorV4CommentDisplay3.getCommentMedias()) != null && (medias4 = commentMedias4.getMedias()) != null && (mediaBoxElement2 = (MediaBoxElement) CollectionsKt___CollectionsKt.getOrNull(medias4, i3)) != null && mediaBoxElement2.getType() == Mediatype.VIDEO.getType()) {
                        str3 = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str3 = UGCMonitor.TYPE_PHOTO;
                    }
                    AnchorV4CommentMeta anchorV4CommentMeta = c324020CgH.c;
                    if (anchorV4CommentMeta != null && (trackMeta6 = anchorV4CommentMeta.getTrackMeta()) != null) {
                        lLJIJI2 = trackMeta6.LJIJI();
                    } else {
                        lLJIJI2 = null;
                    }
                    AnchorV4CommentMeta anchorV4CommentMeta2 = c324020CgH.c;
                    if (anchorV4CommentMeta2 != null && (trackMeta5 = anchorV4CommentMeta2.getTrackMeta()) != null && trackMeta5.LIZ() >= 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM = c324020CgH.a;
                    c326810Ckm.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                    if (anchorV4TrackerImplLIZIZ != null) {
                        Pair[] pairArr = new Pair[10];
                        pairArr[0] = TuplesKt.to("comment_module", "product_comment");
                        AnchorV4CommentMeta anchorV4CommentMeta3 = c324020CgH.c;
                        if (anchorV4CommentMeta3 != null && (trackMeta4 = anchorV4CommentMeta3.getTrackMeta()) != null) {
                            lValueOf2 = Long.valueOf(trackMeta4.LIZLLL());
                        }
                        pairArr[1] = TuplesKt.to("comment_id", lValueOf2);
                        pairArr[2] = TuplesKt.to("comment_rank", Integer.valueOf(i3 + 1));
                        pairArr[3] = TuplesKt.to("picture_num", Integer.valueOf(iLJI));
                        pairArr[4] = TuplesKt.to("video_num", Integer.valueOf(iLJI2));
                        pairArr[5] = TuplesKt.to("user_comment_level", lLJIJI2);
                        pairArr[6] = TuplesKt.to("page_name", "comment_card");
                        pairArr[7] = TuplesKt.to("content_type", str3);
                        pairArr[8] = TuplesKt.to("slide_order", Integer.valueOf(c324020CgH.f));
                        if (z2) {
                            str4 = ProfileManager.VERSION;
                        } else {
                            str4 = "0";
                        }
                        pairArr[9] = TuplesKt.to("show_selected_comment", str4);
                        anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                        anchorV4TrackerImplLIZIZ.LIZ("comment_content_slide", true, "", false, null);
                    }
                }
                C324020CgH c324020CgH2 = this.LIZ;
                if (c324020CgH2.g) {
                    c324020CgH2.g = false;
                }
            }
        });
        if (playInfo == null || i - 1 < 0) {
            i2 = i;
        }
        galleryViewerPlayerBlockCompat.showAnimated(i2, view);
        AnchorV4CommentDisplay anchorV4CommentDisplay = this.b;
        if (anchorV4CommentDisplay != null && (commentMedias3 = anchorV4CommentDisplay.getCommentMedias()) != null && (medias3 = commentMedias3.getMedias()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : medias3) {
                if (((MediaBoxElement) obj).getType() == Mediatype.PHOTO.getType()) {
                    arrayList2.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList2.size());
        } else {
            numValueOf = null;
        }
        int iLJI = C337620D5h.LJI(numValueOf);
        AnchorV4CommentDisplay anchorV4CommentDisplay2 = this.b;
        if (anchorV4CommentDisplay2 != null && (commentMedias2 = anchorV4CommentDisplay2.getCommentMedias()) != null && (medias2 = commentMedias2.getMedias()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : medias2) {
                if (((MediaBoxElement) obj2).getType() == Mediatype.VIDEO.getType()) {
                    arrayList3.add(obj2);
                }
            }
            numValueOf2 = Integer.valueOf(arrayList3.size());
        } else {
            numValueOf2 = null;
        }
        int iLJI2 = C337620D5h.LJI(numValueOf2);
        AnchorV4CommentDisplay anchorV4CommentDisplay3 = this.b;
        if (anchorV4CommentDisplay3 != null && (commentMedias = anchorV4CommentDisplay3.getCommentMedias()) != null && (medias = commentMedias.getMedias()) != null && (mediaBoxElement = (MediaBoxElement) CollectionsKt___CollectionsKt.getOrNull(medias, i)) != null && mediaBoxElement.getType() == Mediatype.VIDEO.getType()) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = UGCMonitor.TYPE_PHOTO;
        }
        AnchorV4CommentMeta anchorV4CommentMeta = this.c;
        if (anchorV4CommentMeta != null && (trackMeta3 = anchorV4CommentMeta.getTrackMeta()) != null) {
            lLJIJI = trackMeta3.LJIJI();
        } else {
            lLJIJI = null;
        }
        AnchorV4CommentMeta anchorV4CommentMeta2 = this.c;
        if (anchorV4CommentMeta2 != null && (trackMeta2 = anchorV4CommentMeta2.getTrackMeta()) != null && trackMeta2.LIZ() >= 4) {
            z = true;
        } else {
            z = false;
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.a;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("comment_module", "product_comment");
            AnchorV4CommentMeta anchorV4CommentMeta3 = this.c;
            if (anchorV4CommentMeta3 != null && (trackMeta = anchorV4CommentMeta3.getTrackMeta()) != null) {
                lValueOf = Long.valueOf(trackMeta.LIZLLL());
            }
            pairArr[1] = TuplesKt.to("comment_id", lValueOf);
            pairArr[2] = TuplesKt.to("comment_rank", Integer.valueOf(i + 1));
            pairArr[3] = TuplesKt.to("picture_num", Integer.valueOf(iLJI));
            pairArr[4] = TuplesKt.to("video_num", Integer.valueOf(iLJI2));
            pairArr[5] = TuplesKt.to("user_comment_level", lLJIJI);
            pairArr[6] = TuplesKt.to("page_name", "comment_card");
            pairArr[7] = TuplesKt.to("content_type", str);
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[8] = TuplesKt.to("show_selected_comment", str2);
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
            anchorV4TrackerImplLIZIZ.LIZ("comment_content_click", true, "", false, null);
        }
    }
}
