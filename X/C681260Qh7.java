package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.album.AlbumComponentFactoryImpl;
import com.ss.android.ugc.aweme.album.api.IAlbumComponentFactory;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.RecordPerfData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.ImageEditingActivity;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681260Qh7 {
    public static C0QLQ LIZ;

    public static void LIZ(FragmentActivity fragmentActivity, ObjectContainer diContainer, ArrayList arrayList, int i, boolean z, ArrayList arrayList2, Intent intent) {
        IAlbumComponentFactory iAlbumComponentFactoryLJ;
        String shootWay;
        String contentSource;
        String string;
        String stringExtra;
        boolean booleanExtra;
        boolean booleanExtra2;
        boolean booleanExtra3;
        ChallengeCenter challengeCenter;
        Serializable serializableExtra;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (fragmentActivity != null) {
            boolean booleanExtra4 = true;
            if (arrayList != null && !arrayList.isEmpty()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAlbumComponentFactory.class, false);
                if (serviceFromMap != null) {
                    iAlbumComponentFactoryLJ = (IAlbumComponentFactory) serviceFromMap;
                } else {
                    iAlbumComponentFactoryLJ = AlbumComponentFactoryImpl.LJ();
                }
                String str = ShortVideoConfig.LJJIIZI;
                LIZ = iAlbumComponentFactoryLJ.LIZJ(fragmentActivity, diContainer, 0, 4, 0L, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, null, null, null);
                Intent intent2 = new Intent();
                if (arrayList.size() > 1) {
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    boolean z2 = false;
                    boolean z3 = false;
                    while (it.hasNext()) {
                        if (((MediaModel) it.next()).isVideoType()) {
                            if (!z2) {
                                z2 = true;
                            }
                        } else {
                            if (!z3) {
                                z3 = true;
                            }
                            if (!z2) {
                                continue;
                            }
                        }
                        if (z3) {
                            break;
                        }
                    }
                    EditImportModel editImportModel = new EditImportModel();
                    editImportModel.setClipSourceType(C677710QbO.LIZJ(z2, z3));
                    C702560RaN.LJJI(intent2, editImportModel);
                }
                Intent intent3 = new Intent(intent);
                EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent3);
                String shootWay2 = editReportModelLIZIZ.getShootWay();
                if (shootWay2 != null && shootWay2.length() != 0) {
                    shootWay = editReportModelLIZIZ.getShootWay();
                } else {
                    shootWay = "direct_shoot";
                }
                editReportModelLIZIZ.setShootWay(shootWay);
                String shootEnterFrom = editReportModelLIZIZ.getShootEnterFrom();
                String str2 = "";
                if (shootEnterFrom == null) {
                    shootEnterFrom = "";
                }
                editReportModelLIZIZ.setEnterFrom(shootEnterFrom);
                String contentSource2 = editReportModelLIZIZ.getContentSource();
                if (contentSource2 != null && contentSource2.length() != 0) {
                    contentSource = editReportModelLIZIZ.getContentSource();
                } else {
                    contentSource = "upload";
                }
                editReportModelLIZIZ.setContentSource(contentSource);
                C702680RaZ.LJIIIIZZ(intent3, editReportModelLIZIZ);
                if (intent == null || (string = intent.getStringExtra("creation_id")) == null) {
                    string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                intent3.putExtra("creation_id", string);
                ChallengeCenter challengeCenter2 = null;
                if (intent != null) {
                    stringExtra = intent.getStringExtra("im_entrance");
                } else {
                    stringExtra = null;
                }
                intent3.putExtra("im_entrance", stringExtra);
                ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intent3);
                Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
                if (intent != null) {
                    Serializable serializableExtra2 = intent.getSerializableExtra("live_notice_struct");
                    if (serializableExtra2 != null && (serializableExtra2 instanceof InteractStickerStruct)) {
                        shortVideoContextLIZIZ.v = (InteractStickerStruct) serializableExtra2;
                    }
                    if (intent != null && (serializableExtra = intent.getSerializableExtra("flash_mob_struct")) != null && (serializableExtra instanceof InteractStickerStruct)) {
                        editReportModelLIZIZ.setFlashMobStruct((InteractStickerStruct) serializableExtra);
                    }
                }
                shortVideoContextLIZIZ.x2 = i;
                if (intent != null) {
                    challengeCenter2 = (ChallengeCenter) intent.getParcelableExtra("challenge_center");
                }
                shortVideoContextLIZIZ.P0 = challengeCenter2;
                if (challengeCenter2 == null && intent != null && (challengeCenter = C702560RaN.LJII(intent).getChallengeCenter()) != null) {
                    shortVideoContextLIZIZ.P0 = challengeCenter;
                }
                if (C019O.LIZ()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        String lngLatStr = ((MediaModel) next).getLngLatStr();
                        Intrinsics.checkNotNullExpressionValue(lngLatStr, "getLngLatStr(...)");
                        if (lngLatStr.length() > 0) {
                            arrayList3.add(next);
                        }
                    }
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, ";", null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 30, null);
                    if (strJoinToString$default == null) {
                        strJoinToString$default = "";
                    }
                    shortVideoContextLIZIZ.Q = strJoinToString$default;
                }
                intent2.putExtra("key_choose_media_data", arrayList);
                String shootWay3 = shortVideoContextLIZIZ.getEditReportModel().getShootWay();
                if (shootWay3 == null) {
                    shootWay3 = "";
                }
                intent2.putExtra("shoot_way", shootWay3);
                String str3 = shortVideoContextLIZIZ.F;
                if (str3 != null) {
                    str2 = str3;
                }
                intent2.putExtra("creation_id", str2);
                intent2.putExtra("key_short_video_context", shortVideoContextLIZIZ);
                if (intent != null) {
                    booleanExtra4 = intent.getBooleanExtra("extra_is_from_image_collection", true);
                }
                intent2.putExtra("extra_is_from_image_collection", booleanExtra4);
                if (intent != null) {
                    booleanExtra = intent.getBooleanExtra("extra_is_from_image_edit_page", false);
                } else {
                    booleanExtra = false;
                }
                intent2.putExtra("extra_is_from_image_edit_page", booleanExtra);
                if (intent != null) {
                    booleanExtra2 = intent.getBooleanExtra("extra_is_movie_studio_mode", false);
                } else {
                    booleanExtra2 = false;
                }
                intent2.putExtra("extra_is_movie_studio_mode", booleanExtra2);
                if (intent != null) {
                    booleanExtra3 = intent.getBooleanExtra("extra_is_from_smart_movie", false);
                } else {
                    booleanExtra3 = false;
                }
                intent2.putExtra("extra_is_from_smart_movie", booleanExtra3);
                intent2.putExtra("extra_is_images_force_landing_video_editing_page", z);
                intent2.putExtra("extra_images_force_landing_origin_images", arrayList2);
                if (fragmentActivity instanceof ImageEditingActivity) {
                    intent2.putExtra("extra_record_perf_data", new RecordPerfData("image_edit", null));
                }
                C0QLQ c0qlq = LIZ;
                if (c0qlq != null) {
                    c0qlq.LIZ(intent2);
                }
            }
        }
    }
}
