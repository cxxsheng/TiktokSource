package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.gallery2.playerblockcompat.GalleryViewerPlayerBlockCompat;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324300Cgj extends CommonActionHandler<C324280Cgh> {
    public final AnchorV4VM a;
    public int b;
    public boolean c;

    public C324300Cgj(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.c = true;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C324280Cgh> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Object obj;
        List listEmptyList;
        Object obj2;
        Number number;
        Object obj3;
        String str;
        Object obj4;
        Map map2;
        Object obj5;
        Long lValueOf;
        Object obj6;
        Number number2;
        Number number3;
        Intrinsics.checkNotNullParameter(action, "action");
        CheckParamResult.Companion companion = CheckParamResult.Companion;
        Long lValueOf2 = null;
        if (map != null) {
            obj = map.get("image_url_array");
        } else {
            obj = null;
        }
        if (!(obj instanceof List) || (listEmptyList = (List) obj) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (map != null) {
            obj2 = map.get("image_index");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Number) || (number = (Number) obj2) == null) {
            number = 0;
        }
        int iIntValue = number.intValue();
        if (map != null) {
            obj3 = map.get("media_type");
        } else {
            obj3 = null;
        }
        if (!(obj3 instanceof String) || (str = (String) obj3) == null) {
            str = "";
        }
        C336550D1e c336550D1e = C336550D1e.LIZ;
        if (map != null) {
            obj4 = map.get(UGCMonitor.TYPE_VIDEO);
        } else {
            obj4 = null;
        }
        if (obj4 instanceof Map) {
            map2 = (Map) obj4;
        } else {
            map2 = null;
        }
        c336550D1e.getClass();
        VideoModel videoModel = (VideoModel) C336550D1e.LIZ(VideoModel.class, map2);
        if (map != null) {
            obj5 = map.get("comment_rank");
        } else {
            obj5 = null;
        }
        if ((obj5 instanceof Number) && (number3 = (Number) obj5) != null) {
            lValueOf = Long.valueOf(number3.longValue());
        } else {
            lValueOf = null;
        }
        if (map != null) {
            obj6 = map.get("comment_id");
        } else {
            obj6 = null;
        }
        if ((obj6 instanceof Number) && (number2 = (Number) obj6) != null) {
            lValueOf2 = Long.valueOf(number2.longValue());
        }
        return companion.normalResult(new C324280Cgh(listEmptyList, iIntValue, str, videoModel, lValueOf, lValueOf2, 32));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C324280Cgh c324280Cgh, ActionUIContext actionUIContext) {
        View view;
        final VideoHolder videoHolder;
        InterfaceC333440CvT interfaceC333440CvT;
        long jIntValue;
        final C324280Cgh c324280Cgh2 = c324280Cgh;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c324280Cgh2 != null && actionUIContext != null && (view = actionUIContext.getView()) != null) {
            Context context = view.getContext();
            int iMax = Math.max(0, c324280Cgh2.LIZIZ);
            ArrayList arrayList = new ArrayList();
            VideoModel videoModel = c324280Cgh2.LIZLLL;
            if (videoModel != null) {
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
                arrayList.add(new PlayInfo(mainUrl, backupUrl, vid, width, height, jIntValue, videoModel.getPosterUrl(), false, true, false, false, false, null, false, 0L, null, null));
            }
            if (c324280Cgh2.LIZ.size() + (!arrayList.isEmpty() ? 1 : 0) != 0) {
                if (!arrayList.isEmpty()) {
                    PlayInfo playInfo = (PlayInfo) arrayList.get(0);
                    Intrinsics.checkNotNull(context);
                    videoHolder = new VideoHolder(context, null, false, true, 14);
                    ECUrlModel eCUrlModel = new ECUrlModel();
                    String posterUrl = playInfo.getPosterUrl();
                    if (posterUrl == null) {
                        posterUrl = "";
                    }
                    eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(posterUrl));
                    videoHolder.LJI(playInfo, eCUrlModel, AFLambdaS303S0000000_7.get$arr$(703));
                    videoHolder.LIZJ();
                } else {
                    videoHolder = null;
                }
                Intrinsics.checkNotNull(context);
                GalleryViewerPlayerBlockCompat galleryViewerPlayerBlockCompat = new GalleryViewerPlayerBlockCompat(context);
                if (!arrayList.isEmpty()) {
                    if (videoHolder instanceof InterfaceC333440CvT) {
                        interfaceC333440CvT = videoHolder;
                    } else {
                        interfaceC333440CvT = null;
                    }
                    galleryViewerPlayerBlockCompat.setVideoProvider(interfaceC333440CvT);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = c324280Cgh2.LIZ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(GalleryMediaModel.Companion.transferToImageModel((String) it.next(), null));
                }
                galleryViewerPlayerBlockCompat.setMedias(arrayList2, true);
                galleryViewerPlayerBlockCompat.setOnDismissListener(new OnDismissListener() { // from class: X.0Cgi
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnDismissListener
                    public final void onDismiss(int i) {
                        PlayerBlock playerBlock;
                        VideoHolder videoHolder2 = videoHolder;
                        if (videoHolder2 != null && (playerBlock = videoHolder2.l) != null) {
                            playerBlock.LJJII(true);
                        }
                        VideoHolder videoHolder3 = videoHolder;
                        if (videoHolder3 != null) {
                            videoHolder3.LJII();
                        }
                        C324300Cgj c324300Cgj = this;
                        c324300Cgj.b = 0;
                        c324300Cgj.c = true;
                    }
                });
                galleryViewerPlayerBlockCompat.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Cgg
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.OnPageSelectedListener
                    public final void onPageSelected(int i) {
                        int i2;
                        String str;
                        boolean z;
                        String str2;
                        C324300Cgj c324300Cgj = this.LIZ;
                        if (!c324300Cgj.c) {
                            c324300Cgj.b++;
                            C324280Cgh c324280Cgh3 = c324280Cgh2;
                            AnchorV4VM anchorV4VM = c324300Cgj.a;
                            int iLJI = C337620D5h.LJI(Integer.valueOf(c324280Cgh3.LIZ.size()));
                            VideoModel videoModel2 = c324280Cgh3.LIZLLL;
                            if (videoModel2 != null) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            if (i == 0 && videoModel2 != null) {
                                str = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str = UGCMonitor.TYPE_PHOTO;
                            }
                            Long l = c324280Cgh3.LJ;
                            Long l2 = c324280Cgh3.LJFF;
                            if (l2 != null && l2.longValue() >= 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C326810Ckm.LIZ.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                Pair[] pairArr = new Pair[10];
                                pairArr[0] = TuplesKt.to("comment_module", "product_comment");
                                pairArr[1] = TuplesKt.to("comment_id", c324280Cgh3.LJI);
                                pairArr[2] = TuplesKt.to("comment_rank", Integer.valueOf(i + 1));
                                pairArr[3] = TuplesKt.to("picture_num", Integer.valueOf(iLJI));
                                pairArr[4] = TuplesKt.to("video_num", Integer.valueOf(i2));
                                pairArr[5] = TuplesKt.to("user_comment_level", l);
                                pairArr[6] = TuplesKt.to("page_name", "comment_card");
                                pairArr[7] = TuplesKt.to("content_type", str);
                                pairArr[8] = TuplesKt.to("slide_order", Integer.valueOf(c324300Cgj.b));
                                if (z) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                pairArr[9] = TuplesKt.to("show_selected_comment", str2);
                                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                                anchorV4TrackerImplLIZIZ.LIZ("comment_content_slide", true, "", false, null);
                            }
                        }
                        C324300Cgj c324300Cgj2 = this.LIZ;
                        if (c324300Cgj2.c) {
                            c324300Cgj2.c = false;
                        }
                    }
                });
                galleryViewerPlayerBlockCompat.showAnimated(iMax, view);
            }
        }
    }
}
